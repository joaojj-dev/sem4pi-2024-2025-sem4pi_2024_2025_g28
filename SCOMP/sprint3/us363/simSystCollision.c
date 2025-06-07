#include <stdio.h>
#include <stdlib.h>
#include <pthread.h>
#include <unistd.h>
#include <time.h>

#define MAX_DRONES 200
#define COLLISIONS 1000 // Maximum number of collisions to store in the array

typedef struct {
    int x, y, z;
    int active; // Flag indicating if the drone is active (1) or finished in the simulation (0)
} DronePosition;

typedef struct {
    int drone1, drone2;
    int x, y, z, t;
} CollisionEvent;

// Shared data structure used by all threads
typedef struct {
    DronePosition positions[MAX_DRONES];
    int num_drones;
    int sim_time;
    int minX, maxX, minY, maxY, minZ, maxZ;

    CollisionEvent collisions[COLLISIONS];
    int collision_count;

    pthread_mutex_t mutex; // Mutex for synchronizing access to shared data
    pthread_cond_t cond_collision;  // Condition variable to notify the report thread of new collisions
    int collision_flag;
    int finished_drones;
} SharedData;

// Struct to pass (shared data + drone id) to each drone thread
typedef struct {
    SharedData* data;
    int id;
} DroneContext;

// Thread function for each drone
void* drone_thread(void* arg) {
    DroneContext* ctx = (DroneContext*) arg;
    SharedData* data = ctx->data;
    int id = ctx->id;

    srand(time(NULL) ^ (id * 1000));
    for (int t = 0; t < data->sim_time; t++) {
        pthread_mutex_lock(&data->mutex);
        data->positions[id].x = data->minX + rand() % (data->maxX - data->minX + 1);
        data->positions[id].y = data->minY + rand() % (data->maxY - data->minY + 1);
        data->positions[id].z = data->minZ + rand() % (data->maxZ - data->minZ + 1);
        data->positions[id].active = 1;
        pthread_mutex_unlock(&data->mutex);
        sleep(1);
    }
    pthread_mutex_lock(&data->mutex);
    data->positions[id].active = 0;
    data->finished_drones++;
    pthread_mutex_unlock(&data->mutex);
    return NULL;
}

// Thread function to detect collisions
void* collision_thread(void* arg) {
    SharedData* data = arg;
    for (int t = 0; t < data->sim_time; t++) {
        pthread_mutex_lock(&data->mutex);

        printf("\nTime %d:\n", t + 1);
        for (int i = 0; i < data->num_drones; i++) {
            if (data->positions[i].active)
                printf("Drone %d: (%d,%d,%d)\n", i + 1, data->positions[i].x, data->positions[i].y, data->positions[i].z);
        }

        for (int i = 0; i < data->num_drones; i++) {
            for (int j = i + 1; j < data->num_drones; j++) {
                if (data->positions[i].active && data->positions[j].active &&
                    data->positions[i].x == data->positions[j].x &&
                    data->positions[i].y == data->positions[j].y &&
                    data->positions[i].z == data->positions[j].z) {

                    if (data->collision_count < COLLISIONS) {
                        data->collisions[data->collision_count].drone1 = i + 1;
                        data->collisions[data->collision_count].drone2 = j + 1;
                        data->collisions[data->collision_count].x = data->positions[i].x;
                        data->collisions[data->collision_count].y = data->positions[i].y;
                        data->collisions[data->collision_count].z = data->positions[i].z;
                        data->collisions[data->collision_count].t = t + 1;
                        data->collision_count++;
                        data->collision_flag = 1;
                        pthread_cond_signal(&data->cond_collision);
                    }
                }
            }
        }
        pthread_mutex_unlock(&data->mutex);
        sleep(1);
    }
    pthread_mutex_lock(&data->mutex);
    pthread_cond_broadcast(&data->cond_collision);
    pthread_mutex_unlock(&data->mutex);
    return NULL;
}

// Thread function to report detected collisions
void* report_thread(void* arg) {
    SharedData* data = arg;
    int last_reported = 0;
    while (1) {
        pthread_mutex_lock(&data->mutex);
        while (!data->collision_flag && data->finished_drones < data->num_drones) {
            pthread_cond_wait(&data->cond_collision, &data->mutex);
        }

        while (last_reported < data->collision_count) {
            CollisionEvent *ev = &data->collisions[last_reported];
            printf("REPORT: Collision between drone %d and %d at [%d,%d,%d] (t=%d)\n",
                   ev->drone1, ev->drone2, ev->x, ev->y, ev->z, ev->t);
            last_reported++;
        }
        data->collision_flag = 0;
        if (data->finished_drones >= data->num_drones)
        {
            pthread_mutex_unlock(&data->mutex);
            break;
        }
        pthread_mutex_unlock(&data->mutex);
    }
    return NULL;
}

int main(int argc, char *argv[]) {
    if (argc != 9) {
        printf("Usage: %s <num_drones> <simulation_time> <minX> <maxX> <minY> <maxY> <minZ> <maxZ>\n", argv[0]);
        exit(1);
    }

    SharedData data;
    data.num_drones = atoi(argv[1]);
    data.sim_time = atoi(argv[2]);
    data.minX = atoi(argv[3]);
    data.maxX = atoi(argv[4]);
    data.minY = atoi(argv[5]);
    data.maxY = atoi(argv[6]);
    data.minZ = atoi(argv[7]);
    data.maxZ = atoi(argv[8]);
    data.collision_count = 0;
    data.collision_flag = 0;
    data.finished_drones = 0;

    if (data.num_drones < 1 || data.num_drones > MAX_DRONES) {
        fprintf(stderr, "Number of drones must be between 1 and %d.\n", MAX_DRONES);
        exit(1);
    }

    pthread_mutex_init(&data.mutex, NULL);
    pthread_cond_init(&data.cond_collision, NULL);

    pthread_t drones[MAX_DRONES], t_collision, t_report;
    DroneContext ctx_array[MAX_DRONES];

    // Launch drone threads
    for (int i = 0; i < data.num_drones; i++) {
        data.positions[i].active = 0;
        ctx_array[i].data = &data;
        ctx_array[i].id = i;
        pthread_create(&drones[i], NULL, drone_thread, &ctx_array[i]);
    }

    // Launch collision detection thread and report thread
    pthread_create(&t_collision, NULL, collision_thread, &data);
    pthread_create(&t_report, NULL, report_thread, &data);

    // Wait for all drone threads, collision detection and report threads to finish
    for (int i = 0; i < data.num_drones; i++) pthread_join(drones[i], NULL);
    pthread_join(t_collision, NULL);
    pthread_join(t_report, NULL);

    // Clean up synchronization
    pthread_mutex_destroy(&data.mutex);
    pthread_cond_destroy(&data.cond_collision);

    return 0;
}
