#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>
#include <signal.h>
#include <fcntl.h>
#include <sys/wait.h>
#include <sys/mman.h>
#include <sys/stat.h>
#include <string.h>
#include <semaphore.h>
#include <errno.h>

// struct for each cell in the 3D space
typedef struct {
    int drone_id; // ID of the drone present in the cell (-1 if empty cell)
} Cell;

int shm_fd;
Cell *space;
sem_t *sem_drone;

void cleanup(int max_time, int size) {
    munmap(space, sizeof(Cell) * max_time * size * size * size);
    close(shm_fd);
    shm_unlink("/space3d");
    sem_close(sem_drone);
    sem_unlink("/mem_sem");
}

// Calculates the linear index for 3D position and time
int get_index(int t, int x, int y, int z, int size, int max_time) {
    if (x < 0 || y < 0 || z < 0 || x >= size || y >= size || z >= size) {
        fprintf(stderr, "ERROR: coordinate outside the limits: [%d,%d,%d]\n", x, y, z);
        exit(1);
    }
    return t * size * size * size + x * size * size + y * size + z;
}

// Checks collision at position (x, y, z) at time t
int check_collision(int t, int x, int y, int z, int drone_id, int size, int max_time) {
    sem_wait(sem_drone);

    int position = get_index(t, x, y, z, size, max_time);
    if (position < 0 || position >= max_time * size * size * size) {
        fprintf(stderr, "ERROR: index outside the limits: %d\n", position);
        sem_post(sem_drone);
        exit(1);
    }

    int result = -1;
    if (space[position].drone_id != -1 && space[position].drone_id != drone_id) {
        result = space[position].drone_id;
    } else {
        space[position].drone_id = drone_id;
    }

    sem_post(sem_drone);
    return result;
}

int main(int argc, char *argv[]) {
    if (argc != 10) {
        printf("Usage: %s <num_drones> <simulation_time> <minX> <maxX> <minY> <maxY> <minZ> <maxZ> <collision_limit>\n", argv[0]);
        exit(1);
    }

    int num_drones = atoi(argv[1]);
    int max_time = atoi(argv[2]);
    int minX = atoi(argv[3]);
    int maxX = atoi(argv[4]);
    int minY = atoi(argv[5]);
    int maxY = atoi(argv[6]);
    int minZ = atoi(argv[7]);
    int maxZ = atoi(argv[8]);
    int collision_limit = atoi(argv[9]);

    int sizeX = maxX - minX + 1;
    int sizeY = maxY - minY + 1;
    int sizeZ = maxZ - minZ + 1;

    if (num_drones < 1 || max_time < 1 || sizeX < 1 || sizeY < 1 || sizeZ < 1 || collision_limit < 1) {
        fprintf(stderr, "ERROR: All parameters must be positive integers.\n");
        exit(1);
    }

    // Register cleanup with parameters
    atexit((void (*)(void))cleanup);

    // Creating shared memory for 3D space
    shm_fd = shm_open("/space3d", O_CREAT | O_RDWR, 0666);
    if (shm_fd == -1) {
        perror("shm_open");
        exit(1);
    }
    if (ftruncate(shm_fd, sizeof(Cell) * max_time * sizeX * sizeY * sizeZ) == -1) {
        perror("ftruncate");
        exit(1);
    }
    space = mmap(NULL, sizeof(Cell) * max_time * sizeX * sizeY * sizeZ, PROT_READ | PROT_WRITE, MAP_SHARED, shm_fd, 0);
    if (space == MAP_FAILED) {
        perror("mmap");
        exit(1);
    }

    int total_cells = max_time * sizeX * sizeY * sizeZ;
    for (int i = 0; i < total_cells; i++) {
        space[i].drone_id = -1;
    }

    // Create semaphore
    sem_drone = sem_open("/mem_sem", O_CREAT, 0644, 1);
    if (sem_drone == SEM_FAILED) {
        perror("sem_open");
        shm_unlink("/space3d");
        exit(1);
    }

    int pipes[num_drones][2];
    pid_t drone_pids[num_drones];

    // Creating drone processes
    for (int i = 0; i < num_drones; i++) {
        if (pipe(pipes[i]) == -1) {
            perror("pipe");
            exit(1);
        }
        if ((drone_pids[i] = fork()) < 0) {
            perror("fork");
            exit(1);
        }
        if (drone_pids[i] == 0) {
            char write_fd[10], id_str[10], minX_str[10], maxX_str[10], minY_str[10], maxY_str[10], minZ_str[10], maxZ_str[10], max_time_str[10];
            sprintf(write_fd, "%d", pipes[i][1]);
            sprintf(id_str, "%d", i + 1);
            sprintf(minX_str, "%d", minX);
            sprintf(maxX_str, "%d", maxX);
            sprintf(minY_str, "%d", minY);
            sprintf(maxY_str, "%d", maxY);
            sprintf(minZ_str, "%d", minZ);
            sprintf(maxZ_str, "%d", maxZ);
            sprintf(max_time_str, "%d", max_time);
            execl("./drone", "drone", write_fd, id_str, minX_str, maxX_str, minY_str, maxY_str, minZ_str, maxZ_str, max_time_str, NULL);
            perror("execl");
            exit(1);
        }
        close(pipes[i][1]);
    }

    int collisions = 0;
    int terminate = 0;

    for (int t = 0; t < max_time && !terminate; t++) {
        for (int i = 0; i < num_drones; i++) {
            int droneinfo[4];
            ssize_t bytes_read = read(pipes[i][0], droneinfo, sizeof(droneinfo));
            if (bytes_read != sizeof(droneinfo)) {
                fprintf(stderr, "ERROR: Fail to read drone data %d. Readed bytes: %zd\n", i + 1, bytes_read);
                continue;
            }

            int x = droneinfo[0], y = droneinfo[1], z = droneinfo[2], id = droneinfo[3];
            printf("SIMULATOR: Drone %d in position [%d,%d,%d] TIME (t=%d)\n", id, x, y, z, t);

            if (x < minX || x > maxX || y < minY || y > maxY || z < minZ || z > maxZ) {
                fprintf(stderr, "ERROR: Drone %d send invalid position [%d,%d,%d]\n", id, x, y, z);
                continue;
            }

            int other = check_collision(t, x - minX, y - minY, z - minZ, id, sizeX, max_time);
            if (other != -1) {
                collisions++;
                printf("COLLISION between drone %d and %d in position [%d,%d,%d] at time %d\n", id, other, x, y, z, t);
                kill(drone_pids[i], SIGUSR1);
                kill(drone_pids[other - 1], SIGUSR1);
            }

            if (collisions >= collision_limit) {
                printf("Maximum number of collisions reached. Ending drones.\n");
                for (int j = 0; j < num_drones; j++) {
                    kill(drone_pids[j], SIGTERM);
                }
                terminate = 1;
                break;
            }
        }
        sleep(1);
    }

    for (int i = 0; i < num_drones; i++) wait(NULL);

    cleanup(max_time, sizeX);

    return 0;
}