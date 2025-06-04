#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>
#include <pthread.h>
#include <semaphore.h>
#include <fcntl.h>
#include <sys/mman.h>
#include <signal.h>
#include <sys/wait.h>
#include <string.h>
#include <time.h>

#define MAX_DRONES 200

typedef struct {
    int x, y, z;
    int valid;
} DronePosition;

typedef struct {
    pthread_mutex_t mutex;
    pthread_cond_t cond;
    sem_t sem_main;
    sem_t sem_drones[MAX_DRONES];
    DronePosition positions[MAX_DRONES];
    int num_drones;
    int sim_steps;
    int minX, maxX, minY, maxY, minZ, maxZ;
} SharedData;

// Logger thread: prints drone positions every second/time step
void* logger_thread(void* arg) {
    SharedData* shared = (SharedData*)arg;
    for (int step = 0; step < shared->sim_steps; step++) {
        pthread_mutex_lock(&shared->mutex);
        printf("\nTime %d: \n", step + 1);
        for (int i = 0; i < shared->num_drones; i++) {
            DronePosition pos = shared->positions[i];
            if (pos.valid)
                printf("Drone %d: (%d,%d,%d) \n", i + 1, pos.x, pos.y, pos.z);
        }
        printf("\n");
        pthread_mutex_unlock(&shared->mutex);
        sleep(1);
    }
    return NULL;
}

void drone_sigterm_handler(int signum) {
    exit(0);
}

// Drone process: proposes and updates its position
void drone_process(int id, SharedData* shared) {
    signal(SIGTERM, drone_sigterm_handler);
    srand(time(NULL) ^ (getpid()<<16) ^ (id * 100));
    for (int step = 0; step < shared->sim_steps; step++) {
        sem_wait(&shared->sem_drones[id]);
        pthread_mutex_lock(&shared->mutex);

        if (step == 0) {
            shared->positions[id].valid = 1;
        } else {
            shared->positions[id].x = shared->minX + rand() % (shared->maxX - shared->minX + 1);
            shared->positions[id].y = shared->minY + rand() % (shared->maxY - shared->minY + 1);
            shared->positions[id].z = shared->minZ + rand() % (shared->maxZ - shared->minZ + 1);
            shared->positions[id].valid = 1;
        }

        pthread_mutex_unlock(&shared->mutex);
        sem_post(&shared->sem_main);
    }
    exit(0);
}

int main(int argc, char *argv[]) {
    if (argc != 9) {
        fprintf(stderr, "Usage: %s <num_drones> <simulation_time> <minX> <maxX> <minY> <maxY> <minZ> <maxZ>\n", argv[0]);
        exit(1);
    }

    int num_drones = atoi(argv[1]);
    int sim_steps = atoi(argv[2]);
    int minX = atoi(argv[3]);
    int maxX = atoi(argv[4]);
    int minY = atoi(argv[5]);
    int maxY = atoi(argv[6]);
    int minZ = atoi(argv[7]);
    int maxZ = atoi(argv[8]);

    if (num_drones < 1 || num_drones > MAX_DRONES) {
        fprintf(stderr, "Number of drones must be between 1 and %d.\n", MAX_DRONES);
        exit(1);
    }

    // shared memory
    int shm_fd = shm_open("/hybrid_sim", O_CREAT | O_RDWR, 0666);
    ftruncate(shm_fd, sizeof(SharedData));
    SharedData* shared = mmap(NULL, sizeof(SharedData), PROT_READ | PROT_WRITE, MAP_SHARED, shm_fd, 0);

    // init mutex, cond, semaphores
    pthread_mutexattr_t mattr;
    pthread_mutexattr_init(&mattr);
    pthread_mutexattr_setpshared(&mattr, PTHREAD_PROCESS_SHARED);
    pthread_mutex_init(&shared->mutex, &mattr);

    pthread_condattr_t cattr;
    pthread_condattr_init(&cattr);
    pthread_condattr_setpshared(&cattr, PTHREAD_PROCESS_SHARED);
    pthread_cond_init(&shared->cond, &cattr);

    sem_init(&shared->sem_main, 1, 0);
    for (int i = 0; i < num_drones; i++) {
        sem_init(&shared->sem_drones[i], 1, 0);
        shared->positions[i].x = 0;
        shared->positions[i].y = 0;
        shared->positions[i].z = 0;
        shared->positions[i].valid = 1;
    }

    // store simulation parameters in shared memory
    shared->num_drones = num_drones;
    shared->sim_steps = sim_steps;
    shared->minX = minX;
    shared->maxX = maxX;
    shared->minY = minY;
    shared->maxY = maxY;
    shared->minZ = minZ;
    shared->maxZ = maxZ;

    // parent threads
    pthread_t logger;
    pthread_create(&logger, NULL, logger_thread, shared);

    // launch drone processes
    pid_t pids[MAX_DRONES];
    for (int i = 0; i < num_drones; i++) {
        pid_t pid = fork();
        if (pid == 0) {
            drone_process(i, shared);
        } else {
            pids[i] = pid;
        }
    }

    // parent loop: coordinate steps
    for (int step = 0; step < sim_steps; step++) {
        for (int i = 0; i < num_drones; i++)
            sem_post(&shared->sem_drones[i]);
        for (int i = 0; i < num_drones; i++)
            sem_wait(&shared->sem_main);
    }

    for (int i = 0; i < num_drones; i++)
        kill(pids[i], SIGTERM);

    // wait for drones and logger
    for (int i = 0; i < num_drones; i++) 
        waitpid(pids[i], NULL, 0);
    pthread_join(logger, NULL);

    // cleanup
    pthread_mutex_destroy(&shared->mutex);
    pthread_cond_destroy(&shared->cond);
    sem_destroy(&shared->sem_main);

    for (int i = 0; i < num_drones; i++)
        sem_destroy(&shared->sem_drones[i]);

    munmap(shared, sizeof(SharedData));
    shm_unlink("/hybrid_sim");
    return 0;
}