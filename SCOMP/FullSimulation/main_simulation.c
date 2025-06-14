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
#include "collision_event.h"

#define MAX_DRONES 200
#define MAX_COLLISIONS 1000
#define SHM_NAME "/sim_shm"
#define ENV_SHM_NAME "/env_shm"

// Structure to hold the position and status of a drone
typedef struct {
    int x, y, z;
    int active; // Active flag: 1 if drone is active, 0 otherwise
} DronePosition;

// Shared data structure in shared memory accessible by all processes/threads
typedef struct {
    pthread_mutex_t mutex;
    pthread_cond_t cond;
    sem_t sem_main;
    sem_t sem_drones[MAX_DRONES];
    DronePosition positions[MAX_DRONES];
    int num_drones, sim_steps;
    int minX, maxX, minY, maxY, minZ, maxZ;
    CollisionEvent collisions[MAX_COLLISIONS];
    int total_collisions;
    int tempo_actual;
    int terminate;
    int sim_terminated;
} SharedData;

int *wind;

// Thread to repeatedly read the wind vector from "environment.txt" every 100ms
void* environment_thread(void* arg) {
    (void)arg;
    while (1) {
        FILE *f = fopen("environment.txt", "r");
        int vx=0, vy=0, vz=0;
        if (f && fscanf(f, "%d %d %d", &vx, &vy, &vz) == 3) {
            wind[0] = vx; wind[1] = vy; wind[2] = vz;
            fclose(f);
        } else {
            wind[0] = wind[1] = wind[2] = 0; // Default wind to zero if read fails
            if (f) fclose(f);
        }
        usleep(100000);
    }
    return NULL;
}

// Thread to detect collisions between drones and log collision events
void* collision_thread(void* arg) {
    SharedData *data = (SharedData*)arg;
    while (1) {
        pthread_mutex_lock(&data->mutex);
        if (data->sim_terminated) {
            pthread_mutex_unlock(&data->mutex);
            return NULL; // Exit if simulation finished
        }
        int t = data->tempo_actual;
        int collisions_step = 0;
        printf("\n--- Time Step %d ---\n", t + 1);
        printf("Current Wind: (%d, %d, %d)\n", wind[0], wind[1], wind[2]);
        for (int i = 0; i < data->num_drones; i++) {
            DronePosition p = data->positions[i];
            if (p.active) {
                printf("Drone %2d: (%d, %d, %d)\n", i + 1, p.x, p.y, p.z);
            }
        }
        // Check for collisions by comparing each drone to all others
        for (int i = 0; i < data->num_drones; i++) {
            for (int j = i + 1; j < data->num_drones; j++) {
                if (data->positions[i].active && data->positions[j].active &&
                    data->positions[i].x == data->positions[j].x &&
                    data->positions[i].y == data->positions[j].y &&
                    data->positions[i].z == data->positions[j].z) {
                    if (data->total_collisions < MAX_COLLISIONS) {
                        // Create collision event and store it
                        CollisionEvent event = {
                            i+1, j+1,
                            data->positions[i].x,
                            data->positions[i].y,
                            data->positions[i].z,
                            t+1
                        };
                        send_collision_events(&event, 1);
                        data->collisions[data->total_collisions++] = event;
                        collisions_step++;
                        printf(">>> COLLISION DETECTED: Drone %d and Drone %d at (%d,%d,%d)\n",
                            i+1, j+1,
                            data->positions[i].x,
                            data->positions[i].y,
                            data->positions[i].z);
                        pthread_cond_signal(&data->cond);
                    }
                    // Stop simulation if max collisions reached
                    if (data->total_collisions >= data->terminate) {
                        printf("Maximum number of collisions reached. Ending simulation.\n");
                        data->sim_terminated = 1;
                        pthread_mutex_unlock(&data->mutex);
                        return NULL;
                    }
                }
            }
        }
        printf("Total collisions until now: %d (Current Step: %d)\n", data->total_collisions, collisions_step);
        pthread_mutex_unlock(&data->mutex);
        sleep(1);
    }
    return NULL;
}

// Thread responsible for writing collision events to "report.txt" file
void* relatorio_thread(void* arg) {
    SharedData *data = (SharedData*)arg;
    FILE *f = fopen("report.txt", "w");
    int last = 0;
    while (1) {
        pthread_mutex_lock(&data->mutex);
        // Wait until new collision events are added or simulation ends
        while (last >= data->total_collisions && !data->sim_terminated)
            pthread_cond_wait(&data->cond, &data->mutex);
        // Write all new collisions to file
        while (last < data->total_collisions) {
            CollisionEvent *e = &data->collisions[last++];
            fprintf(f, "COLLISION: Drone %d and %d at (%d,%d,%d) [t=%d]\n",
                    e->drone1, e->drone2, e->x, e->y, e->z, e->t);
        }
        // Close report and exit if simulation ended
        if (data->sim_terminated) {
            fprintf(f, "\nSimulation finished. Total collisions: %d\n", data->total_collisions);
            fclose(f);
            pthread_mutex_unlock(&data->mutex);
            return NULL;
        }
        pthread_mutex_unlock(&data->mutex);
    }
}

// Function executed by each drone process
void drone_process(int id, SharedData *data) {
    srand(time(NULL) ^ (getpid()<<4));
    for (int step = 0; step < data->sim_steps; step++) {
        sem_wait(&data->sem_drones[id]); // Wait for main process to signal start of step

        pthread_mutex_lock(&data->mutex);
        // Update drone position randomly within the defined 3D space plus current wind vector
        data->positions[id].x = data->minX + rand() % (data->maxX - data->minX + 1) + wind[0];
        data->positions[id].y = data->minY + rand() % (data->maxY - data->minY + 1) + wind[1];
        data->positions[id].z = data->minZ + rand() % (data->maxZ - data->minZ + 1) + wind[2];
        data->positions[id].active = 1;
        pthread_mutex_unlock(&data->mutex);

        sem_post(&data->sem_main);  // Signal main process that position update is done
    }
    exit(0);
}

int main() {
    int num_drones, steps, minX, maxX, minY, maxY, minZ, maxZ, max_col;
    printf("Number of drones: "); scanf("%d", &num_drones);
    printf("Number of time steps: "); scanf("%d", &steps);
    printf("Min X: "); scanf("%d", &minX);
    printf("Max X: "); scanf("%d", &maxX);
    printf("Min Y: "); scanf("%d", &minY);
    printf("Max Y: "); scanf("%d", &maxY);
    printf("Min Z: "); scanf("%d", &minZ);
    printf("Max Z: "); scanf("%d", &maxZ);
    printf("Maximum collisions before ending simulation: "); scanf("%d", &max_col);
    printf("Read all input OK. Starting simulation\n");

    // Setup shared memory for shared data
    int fd = shm_open(SHM_NAME, O_CREAT|O_RDWR, 0666);
    ftruncate(fd, sizeof(SharedData));
    SharedData *data = mmap(NULL, sizeof(SharedData), PROT_READ|PROT_WRITE, MAP_SHARED, fd, 0);

    // Initialize mutex for shared memory with process shared attribute
    pthread_mutexattr_t mattr; pthread_mutexattr_init(&mattr);
    pthread_mutexattr_setpshared(&mattr, PTHREAD_PROCESS_SHARED);
    pthread_mutex_init(&data->mutex, &mattr);

    // Initialize condition variable
    pthread_condattr_t cattr; pthread_condattr_init(&cattr);
    pthread_condattr_setpshared(&cattr, PTHREAD_PROCESS_SHARED);
    pthread_cond_init(&data->cond, &cattr);

    // Initialize semaphores: one main semaphore, and one per drone
    sem_init(&data->sem_main, 1, 0);
    for (int i = 0; i < num_drones; i++)
        sem_init(&data->sem_drones[i], 1, 0);

    // Initialize simulation parameters in shared data
    data->num_drones = num_drones; data->sim_steps = steps;
    data->minX = minX; data->maxX = maxX;
    data->minY = minY; data->maxY = maxY;
    data->minZ = minZ; data->maxZ = maxZ;
    data->total_collisions = 0;
    data->tempo_actual = 0;
    data->terminate = max_col;
    data->sim_terminated = 0;

    // Setup shared memory for wind environment vector (x,y,z)
    int env_fd = shm_open(ENV_SHM_NAME, O_CREAT|O_RDWR, 0666);
    ftruncate(env_fd, sizeof(int)*3);
    wind = mmap(NULL, sizeof(int)*3, PROT_READ|PROT_WRITE, MAP_SHARED, env_fd, 0);

    // Start environment, collision detection, and report threads
    pthread_t t_amb, t_col, t_rep;
    pthread_create(&t_amb, NULL, environment_thread, NULL);
    pthread_create(&t_col, NULL, collision_thread, data);
    pthread_create(&t_rep, NULL, relatorio_thread, data);

    // Fork a child process for each drone running the drone behavior function
    pid_t children[MAX_DRONES];
    for (int i = 0; i < num_drones; i++) {
        if ((children[i] = fork()) == 0)
            drone_process(i, data);
    }

    int success = 0;

    // Main loop for each simulation step
    for (int step = 0; step < steps; step++) {
        pthread_mutex_lock(&data->mutex);
        data->tempo_actual = step;
        pthread_mutex_unlock(&data->mutex);
        // Signal all drones to perform their move for this step
        for (int i = 0; i < num_drones; i++) sem_post(&data->sem_drones[i]);

        // Wait for all drones to finish their update
        for (int i = 0; i < num_drones; i++) sem_wait(&data->sem_main);

        // End early if max collisions reached
        if (data->total_collisions >= max_col) {
            success = 1;
            break;
        }
        sleep(1);
    }

    // Signal simulation end to all threads and processes
    pthread_mutex_lock(&data->mutex);
    data->sim_terminated = 1;
    pthread_cond_broadcast(&data->cond);
    pthread_mutex_unlock(&data->mutex);

    // Terminate all drone processes cleanly
    for (int i = 0; i < num_drones; i++) kill(children[i], SIGTERM);
    for (int i = 0; i < num_drones; i++) waitpid(children[i], NULL, 0);

    // Wait for threads to finish
    pthread_join(t_col, NULL);
    pthread_join(t_rep, NULL);
    pthread_cancel(t_amb);

    // Cleanup shared memory
    munmap(data, sizeof(SharedData)); shm_unlink(SHM_NAME);
    munmap(wind, sizeof(int)*3); shm_unlink(ENV_SHM_NAME);

    printf("Simulation concluded with sucess. Verify the file 'report.txt' for details.");
    return success;
}
