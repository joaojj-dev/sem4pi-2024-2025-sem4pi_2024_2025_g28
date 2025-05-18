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

#define MAX_DRONES 8
#define MAX_TIME 5 // max steps in the simulation
#define SIZE 4 // size of each coordinate of the simulated space
#define COLLISION_LIMIT 2

// struct for each cell in the 3D space
typedef struct {
    int drone_id; // ID of the drone present in the cell (-1 if empty cell)
} Cell;

int shm_fd;
Cell *space;
sem_t *sem_drone;

void cleanup() {
    munmap(space, sizeof(Cell) * MAX_TIME * SIZE * SIZE * SIZE);
    close(shm_fd);
    shm_unlink("/space3d");
    sem_close(sem_drone);
    sem_unlink("/mem_sem");
}

// Calculates the linear index for 3D position and time
int get_index(int t, int x, int y, int z) {
    if (x < 0 || y < 0 || z < 0 || x >= SIZE || y >= SIZE || z >= SIZE) {
        fprintf(stderr, "ERROR: coordinate outside the limits: [%d,%d,%d]\n", x, y, z);
        exit(1);
    }
    return t * SIZE * SIZE * SIZE + x * SIZE * SIZE + y * SIZE + z;
}

// Checks collision at position (x, y, z) at time t
int check_collision(int t, int x, int y, int z, int drone_id) {
    sem_wait(sem_drone);

    int position = get_index(t, x, y, z);
    if (position < 0 || position >= MAX_TIME * SIZE * SIZE * SIZE) {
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

int main() {
    atexit(cleanup); // call automatically cleanup function when program terminates

    // Creating shared memory for 3D space
    shm_fd = shm_open("/space3d", O_CREAT | O_RDWR, 0666);
    if (shm_fd == -1) {
        perror("shm_open");
        exit(1);
    }
    if (ftruncate(shm_fd, sizeof(Cell) * MAX_TIME * SIZE * SIZE * SIZE) == -1) {
        perror("ftruncate");
        exit(1);
    }
    space = mmap(NULL, sizeof(Cell) * MAX_TIME * SIZE * SIZE * SIZE,PROT_READ | PROT_WRITE, MAP_SHARED, shm_fd, 0);
    if (space == MAP_FAILED) {
        perror("mmap");
        exit(1);
    }

    int total_cells = MAX_TIME * SIZE * SIZE * SIZE;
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

    int pipes[MAX_DRONES][2];      // Pipes for communicating with drones
    pid_t drone_pids[MAX_DRONES];  // PIDs of drone processes

    // Creating drone processes
    for (int i = 0; i < MAX_DRONES; i++) {
        if (pipe(pipes[i]) == -1) {
            perror("pipe");
            exit(1);
        }
        if ((drone_pids[i] = fork()) < 0) {
            perror("fork");
            exit(1);
        }
        if (drone_pids[i] == 0) {
            char write_fd[10], id_str[10];
            sprintf(write_fd, "%d", pipes[i][1]);
            sprintf(id_str, "%d", i + 1);
            execl("./drone", "drone", write_fd, id_str, NULL);
            perror("execl");
            exit(1);
        }
        close(pipes[i][1]);
    }

    int collisions = 0;
    int terminate = 0;  // Flag to close the simulation earlier than expected

    // Simulation main loop
    for (int t = 0; t < MAX_TIME && !terminate; t++) {
        for (int i = 0; i < MAX_DRONES; i++) {
            int droneinfo[4];
            ssize_t bytes_read = read(pipes[i][0], droneinfo, sizeof(droneinfo));
            if (bytes_read != sizeof(droneinfo)) {
                fprintf(stderr, "ERROR: Fail to read drone data %d. Readed bytes: %zd\n", i + 1, bytes_read);
                continue;
            }

            int x = droneinfo[0], y = droneinfo[1], z = droneinfo[2], id = droneinfo[3];
            printf("SIMULATOR: Drone %d in position [%d,%d,%d] TIME (t=%d)\n", id, x, y, z, t);

            if (x >= SIZE || y >= SIZE || z >= SIZE || x < 0 || y < 0 || z < 0) {
                fprintf(stderr, "ERROR: Drone %d send invalid position [%d,%d,%d]\n", id, x, y, z);
                continue;
            }

            int other = check_collision(t, x, y, z, id);
            if (other != -1) {
                collisions++;
                printf("COLLISION between drone %d and %d in position [%d,%d,%d] at time %d\n", id, other, x, y, z, t);
                kill(drone_pids[i], SIGUSR1);
                kill(drone_pids[other - 1], SIGUSR1);
            }

            if (collisions >= COLLISION_LIMIT) {
                printf("Maximum number of collisions reached. Ending drones.\n");
                for (int j = 0; j < MAX_DRONES; j++) {
                    kill(drone_pids[j], SIGTERM);
                }
                terminate = 1;
                break;
            }
        }
        sleep(1); // 1 second delay between each time step
    }

    for (int i = 0; i < MAX_DRONES; i++) wait(NULL);
    return 0;
}