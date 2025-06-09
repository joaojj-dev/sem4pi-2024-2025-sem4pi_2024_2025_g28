#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>
#include <fcntl.h>
#include <pthread.h>
#include <sys/mman.h>
#include <sys/stat.h>
#include <string.h>
#include <time.h>

#define MAX_DRONES 200
#define SHM_NAME   "/env_shm_int3"  // Shared memory name for wind vector (vx, vy, vz)

// Pointer to shared memory storing wind direction vector
static int *windDir;  // windDir[0]=vx, [1]=vy, [2]=vz

// Utility: Generate a random integer in the range [min..max]
static int rand_int(int min, int max) {
    return min + (rand() % (max - min + 1));
}

// Environment thread: updates windDir[] every 100 ms by reading from "environment.txt"
// If the file is missing, empty, or invalid, sets windDir to (0,0,0)
void* environment_thread(void* arg) {
    (void)arg;  // Unused parameter
    const char *path = "environment.txt";

    while (1) {
        int vx = 0, vy = 0, vz = 0;
        int fd = open(path, O_RDONLY);  // Try to open the environment file
        if (fd < 0) {
            // File missing or inaccessible → set no wind
            windDir[0] = 0;
            windDir[1] = 0;
            windDir[2] = 0;
        } else {
            char line[64];
            ssize_t n = read(fd, line, sizeof(line)-1);  // Read file contents
            close(fd);
            if (n <= 0) {
                // File empty → no wind
                vx = vy = vz = 0;
            } else {
                line[n] = '\0';  // Null-terminate the string
                // Try to parse three integers; if fails, set no wind
                if (sscanf(line, "%d %d %d", &vx, &vy, &vz) != 3) {
                    vx = vy = vz = 0;
                }
            }
            // Update shared memory with wind vector
            windDir[0] = vx;
            windDir[1] = vy;
            windDir[2] = vz;
        }

        usleep(100000); // Sleep for 100 ms
    }
    return NULL;
}

// Collision detection thread:
// Every second, reads wind vector, generates drone positions with wind drift,
// prints them, and checks for exact position collisions between drones
void* collision_thread(void* arg) {
    int *p = (int*)arg;
    int numDrones = p[0];
    int simTime   = p[1];
    int minX      = p[2];
    int maxX      = p[3];
    int minY      = p[4];
    int maxY      = p[5];
    int minZ      = p[6];
    int maxZ      = p[7];

    int positions_int[MAX_DRONES][3];  // Stores final drone positions
    srand((unsigned)time(NULL));  // Seed random number generator

    for (int t = 0; t < simTime; ++t) {
        // 1) Read wind vector from shared memory
        int vx = windDir[0];
        int vy = windDir[1];
        int vz = windDir[2];

        // 2) Generate drone positions with wind drift
        for (int i = 0; i < numDrones; ++i) {
            int rx = rand_int(minX, maxX);
            int ry = rand_int(minY, maxY);
            int rz = rand_int(minZ, maxZ);
            positions_int[i][0] = rx + vx;
            positions_int[i][1] = ry + vy;
            positions_int[i][2] = rz + vz;
        }

        // 3) Print drone positions
        printf("\n--- Time %d s ---\n", t+1);
        for (int i = 0; i < numDrones; ++i) {
            printf("Drone %2d: (%d, %d, %d)\n",
                   i+1,
                   positions_int[i][0],
                   positions_int[i][1],
                   positions_int[i][2]);
        }

        // 4) Check for collisions (exact same positions)
        for (int i = 0; i < numDrones; ++i) {
            for (int j = i+1; j < numDrones; ++j) {
                if (positions_int[i][0] == positions_int[j][0] &&
                    positions_int[i][1] == positions_int[j][1] &&
                    positions_int[i][2] == positions_int[j][2]) {
                    printf(">>> COLISION: Drone %d e %d na posição (%d,%d,%d) no step  %d\n",
                           i+1, j+1,
                           positions_int[i][0],
                           positions_int[i][1],
                           positions_int[i][2],
                           t+1);
                }
            }
        }

        sleep(1);  // Wait for 1 second before next simulation step
    }

    return NULL;
}

int main(int argc, char *argv[]) {
    // Expect exactly 8 arguments (besides program name)
    if (argc != 9) {
        fprintf(stderr,
            "Usage: %s <numDrones> <simTime> <minX> <maxX> <minY> <maxY> <minZ> <maxZ>\n",
            argv[0]);
        return 1;
    }

    // Parse command-line arguments
    int numDrones = atoi(argv[1]);
    int simTime   = atoi(argv[2]);
    int minX      = atoi(argv[3]);
    int maxX      = atoi(argv[4]);
    int minY      = atoi(argv[5]);
    int maxY      = atoi(argv[6]);
    int minZ      = atoi(argv[7]);
    int maxZ      = atoi(argv[8]);

    // Validate number of drones
    if (numDrones < 1 || numDrones > MAX_DRONES) {
        fprintf(stderr, "numDrones deve ficar em [1..%d]\n", MAX_DRONES);
        return 1;
    }

    // 1) Create and map shared memory region for 3 integers (vx, vy, vz)
    int shm_fd = shm_open(SHM_NAME, O_CREAT | O_RDWR, 0666);
    if (shm_fd < 0) {
        perror("shm_open");
        return 1;
    }
    if (ftruncate(shm_fd, sizeof(int)*3) < 0) {
        perror("ftruncate");
        close(shm_fd);
        return 1;
    }
    windDir = mmap(NULL, sizeof(int)*3, PROT_READ | PROT_WRITE, MAP_SHARED, shm_fd, 0);
    if (windDir == MAP_FAILED) {
        perror("mmap");
        close(shm_fd);
        return 1;
    }
    close(shm_fd);  // Close fd; memory stays mapped

    // 2) Start environment thread
    pthread_t env_tid;
    if (pthread_create(&env_tid, NULL, environment_thread, NULL) != 0) {
        perror("pthread_create env");
        return 1;
    }

    // 3) Start collision detection thread
    pthread_t col_tid;
    int params[8] = { numDrones, simTime, minX, maxX, minY, maxY, minZ, maxZ };
    if (pthread_create(&col_tid, NULL, collision_thread, params) != 0) {
        perror("pthread_create col");
        return 1;
    }

    // 4) Wait for collision thread to finish
    pthread_join(col_tid, NULL);

    // 5) Cleanup shared memory
    munmap(windDir, sizeof(int)*3);
    shm_unlink(SHM_NAME);
    return 0;
}
