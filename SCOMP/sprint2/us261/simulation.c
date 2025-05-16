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

#define MAX_DRONES 20
#define MAX_STEPS 10   // simulation time

typedef struct {
    int x, y, z;
    int timestamp;
    int valid;         // indicates if the position is valid (1 = valid, 0 = invalid)
} DronePosition;

typedef struct {
    sem_t sem_main;                        // main semaphore to synchronize the controller (parent process)
    sem_t sem_drones[MAX_DRONES];          // semaphores to synchronize each drone
    sem_t sem_validation[MAX_DRONES];      // semaphores for validating proposed positions
    DronePosition positions[MAX_DRONES];   // current positions of the drones
    DronePosition proposals[MAX_DRONES];   // proposed positions by the drones
    int approvals[MAX_DRONES];             // approval status of proposed positions (1 = approved, 0 = rejected)
} SharedData;

// function to simulate the behavior of a drone
void simulate_drone(int id, SharedData *shared) {
    srand(time(NULL) + id * 100);

    for (int t = 0; t < MAX_STEPS; t++) {
        sem_wait(&shared->sem_drones[id]);

        DronePosition proposed;

        if (t == 0 || !shared->approvals[id]) {
            // keep the current position, if on the first step or if the last position was rejected
            proposed = shared->positions[id];
            proposed.timestamp = t;
            shared->positions[id].timestamp = t;
        } else {
            proposed.x = (rand() % 10) - 50;
            proposed.y = (rand() % 10) - 50;
            proposed.z = (rand() % 10) - 50;
            proposed.timestamp = t;
        }

        proposed.valid = 1;                     // mark the position as valid
        shared->proposals[id] = proposed;       // store the proposed position in shared memory

        sem_post(&shared->sem_main);            // notify the controller (parent process) that the position has been proposed

        sem_wait(&shared->sem_validation[id]);  // wait for the controller (parent process) to validate the position


        if (shared->approvals[id]) {
            // if the position was approved, update the current position of the drone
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

// function to check if a position is occupied by another drone
int is_position_occupied(DronePosition pos, SharedData *shared, int ignore_id) {
    for (int i = 0; i < MAX_DRONES; i++) {
        if (i == ignore_id) continue;
        DronePosition other = shared->positions[i];
        if (other.valid &&
            other.x == pos.x && other.y == pos.y && other.z == pos.z) {
            return 1;   // return 1 if the position is occupied
        }
    }
    return 0;           // return 0 if the position is free
}

int main() {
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

    // initialize semaphores and drone positions
    sem_init(&shared->sem_main, 1, 0);
    for (int i = 0; i < MAX_DRONES; i++) {
        sem_init(&shared->sem_drones[i], 1, 0);
        sem_init(&shared->sem_validation[i], 1, 0);
        shared->positions[i] = (DronePosition){0, 0, 0, 0, 1};
    }

    pid_t pids[MAX_DRONES];

    // create a process for each drone
    for (int i = 0; i < MAX_DRONES; i++) {
        pid_t pid = fork();
        if (pid == 0) {
            simulate_drone(i, shared);  // child process simulates the drone
        } else if (pid > 0) {
            pids[i] = pid;              // store the PID of the child process
        } else {
            perror("Fork failed.");
            exit(1);
        }
    }

    for (int step = 0; step < MAX_STEPS; step++) {
        printf("Step %d:\n", step + 1);

        // release drones for the current step
        for (int i = 0; i < MAX_DRONES; i++) {
            sem_post(&shared->sem_drones[i]);
        }

        // wait for all drones to propose their positions
        for (int i = 0; i < MAX_DRONES; i++) {
            sem_wait(&shared->sem_main);
        }

        // validate proposed positions
        for (int i = 0; i < MAX_DRONES; i++) {
            if (step == 0) {
                shared->approvals[i] = 1;       // approve all positions in the first step
            } else {
                DronePosition proposed = shared->proposals[i];
                int collision_detected = 0;

                // check for collisions with other drones proposed positions
                for (int j = 0; j < MAX_DRONES; j++) {
                    if (i != j && shared->proposals[j].valid &&
                        shared->proposals[j].x == proposed.x &&
                        shared->proposals[j].y == proposed.y &&
                        shared->proposals[j].z == proposed.z) {
                        collision_detected = 1;
                        break;
                    }
                }

                if (collision_detected || is_position_occupied(proposed, shared, i)) {
                    shared->approvals[i] = 0;
                    fprintf(stderr, "Error: Collision detected! Drone %d attempted to occupy an already occupied position.\n", i);

                    // terminate all child processes
                    for (int j = 0; j < MAX_DRONES; j++) {
                        kill(pids[j], SIGKILL);
                    }

                    // clean shared resources
                    for (int j = 0; j < MAX_DRONES; j++) {
                        sem_destroy(&shared->sem_drones[j]);
                        sem_destroy(&shared->sem_validation[j]);
                    }
                    sem_destroy(&shared->sem_main);

                    munmap(shared, sizeof(SharedData));
                    shm_unlink(shm_name);

                    exit(1);
                } else {
                    shared->approvals[i] = 1;   // approve the position if no collision
                }
            }
        }

        // notify drones of validation results
        for (int i = 0; i < MAX_DRONES; i++) {
            sem_post(&shared->sem_validation[i]);
        }

        for (int i = 0; i < MAX_DRONES; i++) {
            DronePosition pos = shared->positions[i];
            if (pos.valid) {
                printf("Drone %d: [%d, %d, %d]\n", i, pos.x, pos.y, pos.z);
            }
        }

        printf("-----------------------------\n");
    }

    // wait for all child processes to finish
    for (int i = 0; i < MAX_DRONES; i++) {
        int status;
        waitpid(pids[i], &status, 0);
    }

    // clean shared resources
    for (int i = 0; i < MAX_DRONES; i++) {
        sem_destroy(&shared->sem_drones[i]);
        sem_destroy(&shared->sem_validation[i]);
    }
    sem_destroy(&shared->sem_main);

    munmap(shared, sizeof(SharedData));
    shm_unlink(shm_name);

    return 0;
}