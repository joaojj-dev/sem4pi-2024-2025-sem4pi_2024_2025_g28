#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <unistd.h>
#include <sys/types.h>
#include <sys/wait.h>
#include <sys/select.h>
#include <time.h>
#include <math.h>

#define MAX_DRONES 10
#define MAX_TIME_STEPS 100
#define GRID_SIZE 50    // Smaller grid for more collisions
#define SAFE_RADIUS 15  // Starting spread

typedef struct {
    int x, y, z;
    int timestamp;
    int drone_id;
} DronePosition;

typedef struct {
    DronePosition positions[MAX_TIME_STEPS];
    int pipe_fd[2];
    pid_t pid;
} DroneProcess;

typedef struct {
    int drone_id[GRID_SIZE][GRID_SIZE][GRID_SIZE];
} PositionMatrix;

DroneProcess drones[MAX_DRONES];
PositionMatrix position_matrix;
int simulation_time = 0;

void init_position_matrix() {
    memset(&position_matrix, -1, sizeof(position_matrix));
}

int clamp(int value, int min, int max) {
    if (value < min) return min;
    if (value > max) return max;
    return value;
}

void process_movement(int drone_id, int x, int y, int z) {
    // Ensure position is within bounds
    x = clamp(x, 0, GRID_SIZE-1);
    y = clamp(y, 0, GRID_SIZE-1);
    z = clamp(z, 0, GRID_SIZE-1);

    // Check for collision
    if (position_matrix.drone_id[x][y][z] != -1 &&
        position_matrix.drone_id[x][y][z] != drone_id) {
        printf("Collision: Drone %d and %d at (%d,%d,%d) t=%d\n",
               drone_id, position_matrix.drone_id[x][y][z],
               x, y, z, simulation_time);
    }

    // Update position
    position_matrix.drone_id[x][y][z] = drone_id;
}

void drone_simulation(int drone_id, int start_x, int start_y, int start_z) {
    close(drones[drone_id].pipe_fd[0]);

    int x = start_x, y = start_y, z = start_z;

    for (int t = 0; t < MAX_TIME_STEPS; t++) {
        // Small, controlled movements (-1 to +1)
        x += rand() % 3 - 1;
        y += rand() % 3 - 1;
        z += rand() % 3 - 1;

        DronePosition pos = {
            .x = x, .y = y, .z = z,
            .timestamp = t,
            .drone_id = drone_id
        };

        write(drones[drone_id].pipe_fd[1], &pos, sizeof(pos));
        usleep(10000); // Slower movement
    }

    close(drones[drone_id].pipe_fd[1]);
    exit(EXIT_SUCCESS);
}

int main() {
    srand(time(NULL));
    init_position_matrix();

    // Arrange drones in a sphere pattern
    for (int i = 0; i < MAX_DRONES; i++) {
        double angle1 = 2 * M_PI * i / MAX_DRONES;
        double angle2 = M_PI * i / MAX_DRONES;
        int start_x = GRID_SIZE/2 + SAFE_RADIUS * cos(angle1) * sin(angle2);
        int start_y = GRID_SIZE/2 + SAFE_RADIUS * sin(angle1) * sin(angle2);
        int start_z = GRID_SIZE/2 + SAFE_RADIUS * cos(angle2);

        // Ensure starting positions are valid
        start_x = clamp(start_x, 0, GRID_SIZE-1);
        start_y = clamp(start_y, 0, GRID_SIZE-1);
        start_z = clamp(start_z, 0, GRID_SIZE-1);

        pipe(drones[i].pipe_fd);
        drones[i].pid = fork();

        if (drones[i].pid == 0) {
            drone_simulation(i, start_x, start_y, start_z);
        } else {
            close(drones[i].pipe_fd[1]);
        }
    }

    // Main simulation loop
    int active_drones = MAX_DRONES;
    while (active_drones > 0) {
        fd_set read_fds;
        FD_ZERO(&read_fds);
        int max_fd = 0;

        for (int i = 0; i < MAX_DRONES; i++) {
            if (drones[i].pipe_fd[0] != -1) {
                FD_SET(drones[i].pipe_fd[0], &read_fds);
                if (drones[i].pipe_fd[0] > max_fd) max_fd = drones[i].pipe_fd[0];
            }
        }

        struct timeval timeout = {.tv_sec = 0, .tv_usec = 100000};
        select(max_fd + 1, &read_fds, NULL, NULL, &timeout);

        for (int i = 0; i < MAX_DRONES; i++) {
            if (FD_ISSET(drones[i].pipe_fd[0], &read_fds)) {
                DronePosition pos;
                if (read(drones[i].pipe_fd[0], &pos, sizeof(pos)) > 0) {
                    process_movement(pos.drone_id, pos.x, pos.y, pos.z);
                    simulation_time = pos.timestamp;
                } else {
                    close(drones[i].pipe_fd[0]);
                    drones[i].pipe_fd[0] = -1;
                    active_drones--;
                }
            }
        }
    }

    printf("Simulation completed. Total time: %d\n", simulation_time);
    return 0;
}