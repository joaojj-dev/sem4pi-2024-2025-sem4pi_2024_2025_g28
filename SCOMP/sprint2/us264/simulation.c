#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>
#include <sys/wait.h>
#include <sys/mman.h>
#include <fcntl.h>
#include <semaphore.h>
#include <time.h>

#define MAX_DRONES 3
#define MAX_STEPS 10
#define STEP_DURATION 1 // duração de cada passo em segundos

typedef struct {
    int x, y, z;
    int valid;
} DronePosition;

typedef struct {
    sem_t sem_main;
    sem_t sem_drones[MAX_DRONES];
    DronePosition positions[MAX_DRONES];
} SharedData;

void simulate_drone(int id, SharedData *shared) {
    srand(time(NULL) + id);
    for (int step = 0; step < MAX_STEPS; step++) {
        sem_wait(&shared->sem_drones[id]);

        // Simula uma nova posição
        shared->positions[id].x = rand() % 100;
        shared->positions[id].y = rand() % 100;
        shared->positions[id].z = rand() % 100;
        shared->positions[id].valid = 1;

        printf("Drone %d propôs posição: [%d, %d, %d]\n", id, shared->positions[id].x, shared->positions[id].y, shared->positions[id].z);

        sem_post(&shared->sem_main);
    }
    exit(0);
}

int main() {
    SharedData *shared = mmap(NULL, sizeof(SharedData), PROT_READ | PROT_WRITE, MAP_SHARED | MAP_ANONYMOUS, -1, 0);
    if (shared == MAP_FAILED) {
        perror("mmap falhou");
        exit(1);
    }

    sem_init(&shared->sem_main, 1, 0);
    for (int i = 0; i < MAX_DRONES; i++) {
        sem_init(&shared->sem_drones[i], 1, 0);
        shared->positions[i] = (DronePosition){0, 0, 0, 0};
    }

    pid_t pids[MAX_DRONES];
    for (int i = 0; i < MAX_DRONES; i++) {
        if ((pids[i] = fork()) == 0) {
            simulate_drone(i, shared);
        }
    }

    for (int step = 0; step < MAX_STEPS; step++) {
        printf("Passo %d:\n", step + 1);

        struct timespec start, end;
        clock_gettime(CLOCK_MONOTONIC, &start);

        for (int i = 0; i < MAX_DRONES; i++) {
            sem_post(&shared->sem_drones[i]);
        }

        for (int i = 0; i < MAX_DRONES; i++) {
            sem_wait(&shared->sem_main);
        }

        for (int i = 0; i < MAX_DRONES; i++) {
            DronePosition pos = shared->positions[i];
            printf("Drone %d: [%d, %d, %d]\n", i, pos.x, pos.y, pos.z);
        }

        clock_gettime(CLOCK_MONOTONIC, &end);
        long elapsed = (end.tv_sec - start.tv_sec) * 1000 + (end.tv_nsec - start.tv_nsec) / 1000000;
        if (elapsed < STEP_DURATION * 1000) {
            usleep((STEP_DURATION * 1000 - elapsed) * 1000);
        }

        printf("-----------------------------\n");
    }

    for (int i = 0; i < MAX_DRONES; i++) {
        waitpid(pids[i], NULL, 0);
        sem_destroy(&shared->sem_drones[i]);
    }
    sem_destroy(&shared->sem_main);
    munmap(shared, sizeof(SharedData));

    return 0;
}
