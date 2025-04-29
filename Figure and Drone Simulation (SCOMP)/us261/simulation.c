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

#define MAX_DRONES 3
#define MAX_STEPS 10

typedef struct {
    int x, y, z;
    int timestamp;
    int valid;
    int proposed;
} DronePosition;

typedef struct {
    sem_t sem_main;
    sem_t sem_drones[MAX_DRONES];
    sem_t sem_validation[MAX_DRONES];
    DronePosition positions[MAX_DRONES];
    DronePosition proposals[MAX_DRONES];
    int approvals[MAX_DRONES];
    int current_step;
} SharedData;

void simulate_drone(int id, SharedData *shared) {
    srand(time(NULL) + id * 100);

    for (int t = 0; t < MAX_STEPS; t++) {
        sem_wait(&shared->sem_drones[id]);

        DronePosition proposed;

        if (t == 0 || !shared->approvals[id]) {
            proposed = shared->positions[id];
            proposed.timestamp = t;
            shared->positions[id].timestamp = t;
        } else {
            proposed.x = (rand() % 101) - 50;
            proposed.y = (rand() % 101) - 50;
            proposed.z = (rand() % 101) - 50;
            proposed.timestamp = t;
        }

        proposed.valid = 1;
        shared->proposals[id] = proposed;

        sem_post(&shared->sem_main);

        sem_wait(&shared->sem_validation[id]);

        if (shared->approvals[id]) {
            shared->positions[id] = shared->proposals[id];
        } else {
            printf("Posição ocupada: Drone %d -> posição proposta (%d, %d, %d) rejeitada\n",
                   id,
                   shared->proposals[id].x,
                   shared->proposals[id].y,
                   shared->proposals[id].z);

            shared->positions[id].timestamp = t;
        }
        sleep(1);
    }

    exit(0);
}

int is_position_occupied(DronePosition pos, SharedData *shared, int ignore_id) {
    for (int i = 0; i < MAX_DRONES; i++) {
        if (i == ignore_id) continue;
        DronePosition other = shared->positions[i];
        if (other.valid &&
            other.x == pos.x && other.y == pos.y && other.z == pos.z) {
            return 1;
        }
    }
    return 0;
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

    sem_init(&shared->sem_main, 1, 0);
    for (int i = 0; i < MAX_DRONES; i++) {
        sem_init(&shared->sem_drones[i], 1, 0);
        sem_init(&shared->sem_validation[i], 1, 0);
        shared->positions[i] = (DronePosition){0, 0, 0, 0, 1};
    }

    pid_t pids[MAX_DRONES];

    for (int i = 0; i < MAX_DRONES; i++) {
        pid_t pid = fork();
        if (pid == 0) {
            simulate_drone(i, shared);
        } else if (pid > 0) {
            pids[i] = pid;
        } else {
            perror("Fork failed.");
            exit(1);
        }
    }

    for (int step = 0; step < MAX_STEPS; step++) {
        printf("Step %d:\n", step + 1);

        for (int i = 0; i < MAX_DRONES; i++) {
            sem_post(&shared->sem_drones[i]);
        }

        for (int i = 0; i < MAX_DRONES; i++) {
            sem_wait(&shared->sem_main);
        }

        for (int i = 0; i < MAX_DRONES; i++) {
            if (step == 0) {
                shared->approvals[i] = 1;
            } else {
                DronePosition proposed = shared->proposals[i];
                if (is_position_occupied(proposed, shared, i)) {
                    shared->approvals[i] = 0;

                    fprintf(stderr, "Erro: Colisão detectada! Drone %d tentou ocupar uma posição já ocupada.\n", i);

                    for (int j = 0; j < MAX_DRONES; j++) {
                        kill(pids[j], SIGKILL);
                    }

                    for (int j = 0; j < MAX_DRONES; j++) {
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

    for (int i = 0; i < MAX_DRONES; i++) {
        int status;
        waitpid(pids[i], &status, 0);
    }

    for (int i = 0; i < MAX_DRONES; i++) {
        sem_destroy(&shared->sem_drones[i]);
        sem_destroy(&shared->sem_validation[i]);
    }
    sem_destroy(&shared->sem_main);

    munmap(shared, sizeof(SharedData));
    shm_unlink(shm_name);

    return 0;
}