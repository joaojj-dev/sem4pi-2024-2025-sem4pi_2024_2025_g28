#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>
#include <sys/wait.h>
#include <sys/mman.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <semaphore.h>
#include <time.h>
#include <signal.h>

#define MAX_DRONES_LIMIT 200

typedef struct {
    int x, y, z;
    int timestamp;
    int valid;
} DronePosition;

typedef struct {
    sem_t sem_main;
    sem_t sem_drones[MAX_DRONES_LIMIT];
    sem_t sem_validation[MAX_DRONES_LIMIT];
    DronePosition positions[MAX_DRONES_LIMIT];
    DronePosition proposals[MAX_DRONES_LIMIT];
    int approvals[MAX_DRONES_LIMIT];
} SharedData;

// function to simulate the behavior of a drone
void simulate_drone(int id, SharedData *shared, int steps, int minX, int maxX, int minY, int maxY, int minZ, int maxZ) {
    srand(time(NULL) + id * 100);

    for (int t = 0; t < steps; t++) {
        sem_wait(&shared->sem_drones[id]);

        DronePosition proposed;

        if (t == 0 || !shared->approvals[id]) {
            proposed = shared->positions[id];
            proposed.timestamp = t;
            shared->positions[id].timestamp = t;
        } else {
            proposed.x = minX + rand() % (maxX - minX + 1);
            proposed.y = minY + rand() % (maxY - minY + 1);
            proposed.z = minZ + rand() % (maxZ - minZ + 1);
            proposed.timestamp = t;
        }

        proposed.valid = 1;
        shared->proposals[id] = proposed;

        sem_post(&shared->sem_main);

        sem_wait(&shared->sem_validation[id]);

        if (shared->approvals[id]) {
            shared->positions[id] = shared->proposals[id];
        } else {
            printf("Occupied position: Drone %d -> proposed position (%d, %d, %d) rejected\n", id,
                   shared->proposals[id].x,
                   shared->proposals[id].y,
                   shared->proposals[id].z);

            shared->positions[id].timestamp = t;
        }

        sleep(1);
    }

    exit(0);
}

int is_position_occupied(DronePosition pos, SharedData *shared, int ignore_id, int num_drones) {
    for (int i = 0; i < num_drones; i++) {
        if (i == ignore_id) continue;
        DronePosition other = shared->positions[i];
        if (other.valid &&
            other.x == pos.x && other.y == pos.y && other.z == pos.z) {
            return 1;
        }
    }
    return 0;
}

int main(int argc, char *argv[]) {
    if (argc != 9) {
        printf("Usage: %s <num_drones> <simulation_time> <minX> <maxX> <minY> <maxY> <minZ> <maxZ>\n", argv[0]);
        exit(1);
    }

    int num_drones = atoi(argv[1]);
    int simulation_time = atoi(argv[2]);
    int minX = atoi(argv[3]);
    int maxX = atoi(argv[4]);
    int minY = atoi(argv[5]);
    int maxY = atoi(argv[6]);
    int minZ = atoi(argv[7]);
    int maxZ = atoi(argv[8]);

    if (num_drones < 1 || num_drones > MAX_DRONES_LIMIT) {
        printf("Number of drones must be between 1 and %d.\n", MAX_DRONES_LIMIT);
        exit(1);
    }

    if (simulation_time < 1) {
        printf("Simulation time must be at least 1.\n");
        exit(1);
    }

    const char *shm_name = "/drone_sim_shared_mem";
    int shm_fd = shm_open(shm_name, O_CREAT | O_RDWR, 0666);
    if (shm_fd == -1) {
        perror("Shm_open failed.");
        exit(1);
    }

    if (ftruncate(shm_fd, sizeof(SharedData)) == -1) {
        perror("Ftruncate failed.");
        exit(1);
    }

    SharedData *shared = mmap(NULL, sizeof(SharedData), PROT_READ | PROT_WRITE, MAP_SHARED, shm_fd, 0);
    if (shared == MAP_FAILED) {
        perror("Mmap failed.");
        exit(1);
    }

    sem_init(&shared->sem_main, 1, 0);
    for (int i = 0; i < num_drones; i++) {
        sem_init(&shared->sem_drones[i], 1, 0);
        sem_init(&shared->sem_validation[i], 1, 0);
        shared->positions[i] = (DronePosition){0, 0, 0, 0, 1};
    }

    pid_t pids[MAX_DRONES_LIMIT];

    for (int i = 0; i < num_drones; i++) {
        pid_t pid = fork();
        if (pid == 0) {
            simulate_drone(i, shared, simulation_time, minX, maxX, minY, maxY, minZ, maxZ);
        } else if (pid > 0) {
            pids[i] = pid;
        } else {
            perror("Fork failed.");
            exit(1);
        }
    }

    for (int step = 0; step < simulation_time; step++) {
        printf("Step %d:\n", step + 1);

        for (int i = 0; i < num_drones; i++) {
            sem_post(&shared->sem_drones[i]);
        }

        for (int i = 0; i < num_drones; i++) {
            sem_wait(&shared->sem_main);
        }

        for (int i = 0; i < num_drones; i++) {
            if (step == 0) {
                shared->approvals[i] = 1;
            } else {
                DronePosition proposed = shared->proposals[i];
                int collision_detected = 0;

                for (int j = 0; j < num_drones; j++) {
                    if (i != j && shared->proposals[j].valid &&
                        shared->proposals[j].x == proposed.x &&
                        shared->proposals[j].y == proposed.y &&
                        shared->proposals[j].z == proposed.z) {
                        collision_detected = 1;
                        break;
                    }
                }

                if (collision_detected || is_position_occupied(proposed, shared, i, num_drones)) {
                    shared->approvals[i] = 0;
                    fprintf(stderr, "Error: Collision detected! Drone %d attempted to occupy an already occupied position.\n", i);

                    for (int j = 0; j < num_drones; j++) {
                        kill(pids[j], SIGKILL);
                    }

                    for (int j = 0; j < num_drones; j++) {
                        sem_destroy(&shared->sem_drones[j]);
                        sem_destroy(&shared->sem_validation[j]);
                    }
                    sem_destroy(&shared->sem_main);

                    munmap(shared, sizeof(SharedData));
                    shm_unlink(shm_name);

                    exit(1);
                } else {
                    shared->approvals[i] = 1;
                }
            }
        }

        for (int i = 0; i < num_drones; i++) {
            sem_post(&shared->sem_validation[i]);
        }

        for (int i = 0; i < num_drones; i++) {
            DronePosition pos = shared->positions[i];
            if (pos.valid) {
                printf("Drone %d: [%d, %d, %d]\n", i, pos.x, pos.y, pos.z);
            }
        }

        printf("-----------------------------\n");
    }

    for (int i = 0; i < num_drones; i++) {
        int status;
        waitpid(pids[i], &status, 0);
    }

    for (int i = 0; i < num_drones; i++) {
        sem_destroy(&shared->sem_drones[i]);
        sem_destroy(&shared->sem_validation[i]);
    }
    sem_destroy(&shared->sem_main);

    munmap(shared, sizeof(SharedData));
    shm_unlink(shm_name);

    return 0;
}