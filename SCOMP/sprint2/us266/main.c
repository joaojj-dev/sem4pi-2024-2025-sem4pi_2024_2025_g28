#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <unistd.h>
#include <sys/types.h>
#include <sys/wait.h>
#include <sys/select.h>
#include <pthread.h>
#include <time.h>
#include <math.h>

#define MAX_DRONES 10
#define MAX_TIME_STEPS 100
#define GRID_SIZE 50
#define SAFE_RADIUS 15

typedef struct {
    int x, y, z;
    int timestamp;
    int drone_id;
} DronePosition;

typedef struct {
    int speed_x, speed_y, speed_z;
} WindCondition;

typedef struct {
    int to_drone[2];   // pipe: main -> drone
    int from_drone[2]; // pipe: drone -> main
    pid_t pid;
} DroneProcess;

DroneProcess drones[MAX_DRONES];
int wind_x = 0, wind_y = 0, wind_z = 0;

// Reads wind data from the file environment.txt
void load_environment() {
    FILE *file = fopen("environment.txt", "r");
    if (file) {
        fscanf(file, "%d %d %d", &wind_x, &wind_y, &wind_z);
        fclose(file);
        printf("Loaded wind data: x=%d, y=%d, z=%d\n", wind_x, wind_y, wind_z);
    } else {
        printf("Failed to load environmental data. Defaulting to 0.\n");
    }
}

// Thread that periodically sends wind conditions to the drones
void *environment_updater(void *arg) {
    while (1) {
        WindCondition wind = {wind_x, wind_y, wind_z};
        for (int i = 0; i < MAX_DRONES; i++) {
            write(drones[i].to_drone[1], &wind, sizeof(WindCondition));
        }
        usleep(100000);
    }
    return NULL;
}

// Code for the drone process
void drone_simulation(int drone_id, int start_x, int start_y, int start_z) {
    int x = start_x, y = start_y, z = start_z;
    WindCondition wind;

    close(drones[drone_id].to_drone[1]);     // close write end of the main -> drone pipe
    close(drones[drone_id].from_drone[0]);   // close read end of the drone -> main pipe

    for (int t = 0; t < MAX_TIME_STEPS; t++) {
        if (read(drones[drone_id].to_drone[0], &wind, sizeof(WindCondition)) <= 0) {
            break;
        }

        x += (rand() % 3 - 1) + wind.speed_x;
        y += (rand() % 3 - 1) + wind.speed_y;
        z += (rand() % 3 - 1) + wind.speed_z;

        DronePosition pos = {x, y, z, t, drone_id};
        write(drones[drone_id].from_drone[1], &pos, sizeof(pos));
        usleep(10000);
    }

    close(drones[drone_id].from_drone[1]);
    close(drones[drone_id].to_drone[0]);
    exit(EXIT_SUCCESS);
}

int main() {
    srand(time(NULL));
    load_environment();

    for (int i = 0; i < MAX_DRONES; i++) {
        if (pipe(drones[i].to_drone) == -1 || pipe(drones[i].from_drone) == -1) {
            perror("pipe");
            exit(EXIT_FAILURE);
        }

        drones[i].pid = fork();
        if (drones[i].pid == 0) {
            for (int j = 0; j < MAX_DRONES; j++) {
                if (j != i) {
                    close(drones[j].to_drone[0]); close(drones[j].to_drone[1]);
                    close(drones[j].from_drone[0]); close(drones[j].from_drone[1]);
                }
            }
            drone_simulation(i, rand() % GRID_SIZE, rand() % GRID_SIZE, rand() % GRID_SIZE);
        } else {
            close(drones[i].to_drone[0]);
            close(drones[i].from_drone[1]);
        }
    }

    // Launch thread to send wind conditions
    pthread_t wind_thread;
    pthread_create(&wind_thread, NULL, environment_updater, NULL);

    int active_drones = MAX_DRONES;

    while (active_drones > 0) {
        fd_set read_fds;
        FD_ZERO(&read_fds);
        int max_fd = 0;

        for (int i = 0; i < MAX_DRONES; i++) {
            if (drones[i].from_drone[0] != -1) {
                FD_SET(drones[i].from_drone[0], &read_fds);
                if (drones[i].from_drone[0] > max_fd)
                    max_fd = drones[i].from_drone[0];
            }
        }

        struct timeval timeout = {.tv_sec = 0, .tv_usec = 100000};
        select(max_fd + 1, &read_fds, NULL, NULL, &timeout);

        for (int i = 0; i < MAX_DRONES; i++) {
            if (FD_ISSET(drones[i].from_drone[0], &read_fds)) {
                DronePosition pos;
                int bytes = read(drones[i].from_drone[0], &pos, sizeof(pos));
                if (bytes > 0) {
                    printf("Drone %d at (%d, %d, %d) [t=%d]\n", pos.drone_id, pos.x, pos.y, pos.z, pos.timestamp);
                } else {
                    close(drones[i].from_drone[0]);
                    close(drones[i].to_drone[1]);
                    drones[i].from_drone[0] = -1;
                    active_drones--;
                }
            }
        }
    }

    printf("Simulation completed.\n");
    return 0;
}