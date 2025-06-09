#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>
#include <pthread.h>
#include <string.h>
#include <sys/types.h>
#include <sys/wait.h>
#include <fcntl.h>
#include <time.h>

#define MAX_DRONES_LIMIT 200  // Safety limit for drone count

// Structure representing each drone's position
typedef struct {
    int drone_id;
    int x, y, z;
    int timestamp;
} DronePosition;

// Linked list node for storing drone positions
typedef struct Node {
    DronePosition pos;
    struct Node* next;
} Node;

Node* position_list = NULL;  // Shared linked list for position logs
pthread_mutex_t list_mutex = PTHREAD_MUTEX_INITIALIZER;  // Mutex for thread safety
pthread_cond_t new_data_cond = PTHREAD_COND_INITIALIZER; // Condition variable to notify threads

int running = 1;              // Flag to indicate simulation status
FILE* report_file;            // File pointer for the collision report

// Simulation parameters (set from user input via CLI args)
int MAX_DRONES;
int MAX_STEPS;
int minX, maxX, minY, maxY, minZ, maxZ;

// Thread function: detects collisions by scanning the shared position list
void* collision_detector(void* arg) {
    while (1) {
        pthread_mutex_lock(&list_mutex);

        // Wait until data arrives or simulation ends
        while (position_list == NULL && running) {
            pthread_cond_wait(&new_data_cond, &list_mutex);
        }

        // Break if simulation has ended and no data left
        if (!running && position_list == NULL) {
            pthread_mutex_unlock(&list_mutex);
            break;
        }

        // O(n^2) collision detection within current list
        Node* a = position_list;
        while (a) {
            Node* b = a->next;
            while (b) {
                if (a->pos.x == b->pos.x &&
                    a->pos.y == b->pos.y &&
                    a->pos.z == b->pos.z &&
                    a->pos.timestamp == b->pos.timestamp) {
                    fprintf(report_file, "Collision: Drone %d & %d at (%d,%d,%d) t=%d\n",
                            a->pos.drone_id, b->pos.drone_id,
                            a->pos.x, a->pos.y, a->pos.z,
                            a->pos.timestamp);
                }
                b = b->next;
            }
            a = a->next;
        }

        // Clear the list after processing
        Node* temp;
        while (position_list) {
            temp = position_list;
            position_list = position_list->next;
            free(temp);
        }

        pthread_mutex_unlock(&list_mutex);
    }
    return NULL;
}

// Thread function: waits for simulation end and finalizes report
void* report_writer(void* arg) {
    pthread_mutex_lock(&list_mutex);
    while (running) {
        pthread_cond_wait(&new_data_cond, &list_mutex);
    }
    pthread_mutex_unlock(&list_mutex);
    fprintf(report_file, "Simulation complete.\n");
    fclose(report_file);
    return NULL;
}

// Simulates a drone process: sends positions to parent through pipe
void drone_process(int id, int write_fd) {
    srand(time(NULL) ^ (getpid() << 16)); // Randomize seed
    for (int t = 0; t < MAX_STEPS; t++) {
        DronePosition pos = {
            .drone_id = id,
            .x = minX + rand() % (maxX - minX + 1),
            .y = minY + rand() % (maxY - minY + 1),
            .z = minZ + rand() % (maxZ - minZ + 1),
            .timestamp = t
        };
        write(write_fd, &pos, sizeof(pos));
        usleep(10000); // Delay to simulate movement
    }
    close(write_fd);
    exit(0);
}

int main(int argc, char* argv[]) {
    // Validate and parse CLI arguments
    if (argc != 9) {
        fprintf(stderr, "Usage: %s <numDrones> <simulationTimeSec> <minX> <maxX> <minY> <maxY> <minZ> <maxZ>\n", argv[0]);
        return 1;
    }

    MAX_DRONES = atoi(argv[1]);
    if (MAX_DRONES < 1 || MAX_DRONES > MAX_DRONES_LIMIT) {
        fprintf(stderr, "Invalid drone count (1–%d allowed).\n", MAX_DRONES_LIMIT);
        return 1;
    }

    int simSeconds = atoi(argv[2]);
    MAX_STEPS = simSeconds * 10; // 10 steps per second

    minX = atoi(argv[3]);
    maxX = atoi(argv[4]);
    minY = atoi(argv[5]);
    maxY = atoi(argv[6]);
    minZ = atoi(argv[7]);
    maxZ = atoi(argv[8]);

    if (minX > maxX || minY > maxY || minZ > maxZ) {
        fprintf(stderr, "Invalid coordinate ranges.\n");
        return 1;
    }

    int pipes[MAX_DRONES][2];
    pid_t pids[MAX_DRONES];

    report_file = fopen("collision_report.txt", "w");
    if (!report_file) {
        perror("Failed to open report file");
        exit(EXIT_FAILURE);
    }

    // Launch background threads
    pthread_t collision_thread, writer_thread;
    pthread_create(&collision_thread, NULL, collision_detector, NULL);
    pthread_create(&writer_thread, NULL, report_writer, NULL);

    // Fork child processes for drones
    for (int i = 0; i < MAX_DRONES; i++) {
        pipe(pipes[i]);
        if ((pids[i] = fork()) == 0) {
            close(pipes[i][0]);
            drone_process(i, pipes[i][1]);
        } else {
            close(pipes[i][1]);
        }
    }

    // Main loop: read positions from child processes
    DronePosition pos;
    int active = MAX_DRONES;

    while (active > 0) {
        for (int i = 0; i < MAX_DRONES; i++) {
            ssize_t bytes = read(pipes[i][0], &pos, sizeof(pos));
            if (bytes == sizeof(pos)) {
                Node* new_node = malloc(sizeof(Node));
                new_node->pos = pos;
                new_node->next = NULL;

                pthread_mutex_lock(&list_mutex);
                new_node->next = position_list;
                position_list = new_node;
                pthread_cond_signal(&new_data_cond);
                pthread_mutex_unlock(&list_mutex);
            } else if (bytes == 0) {
                close(pipes[i][0]);
                pipes[i][0] = -1;
                active--;
            }
        }
    }

    // Notify threads to terminate
    pthread_mutex_lock(&list_mutex);
    running = 0;
    pthread_cond_broadcast(&new_data_cond);
    pthread_mutex_unlock(&list_mutex);

    // Wait for threads to finish
    pthread_join(collision_thread, NULL);
    pthread_join(writer_thread, NULL);

    // Wait for all children
    for (int i = 0; i < MAX_DRONES; i++) {
        waitpid(pids[i], NULL, 0);
    }

    printf("Simulation finished. Report written to 'collision_report.txt'\n");
    return 0;
}
