#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>
#include <signal.h>
#include <string.h>
#include <time.h>

int drone_id;

void handle_sigusr1(int sig) {
    sigset_t block;
    sigemptyset(&block);
    sigaddset(&block, SIGTERM);
    sigprocmask(SIG_BLOCK, &block, NULL);

    printf("DRONE %d: Collision detected! Notifying the user...\n", drone_id);
    sleep(1);
    sigprocmask(SIG_UNBLOCK, &block, NULL);
}

int main(int argc, char *argv[]) {
    if (argc != 10) {
        fprintf(stderr, "ERROR: Correct syntax: %s <fd> <drone_id> <minX> <maxX> <minY> <maxY> <minZ> <maxZ> <max_time>\n", argv[0]);
        exit(1);
    }

    int fd = atoi(argv[1]);
    drone_id = atoi(argv[2]);
    int minX = atoi(argv[3]);
    int maxX = atoi(argv[4]);
    int minY = atoi(argv[5]);
    int maxY = atoi(argv[6]);
    int minZ = atoi(argv[7]);
    int maxZ = atoi(argv[8]);
    int max_time = atoi(argv[9]);

    if (fd <= 0 || drone_id < 1 || minX > maxX || minY > maxY || minZ > maxZ || max_time < 1) {
        fprintf(stderr, "ERROR: invalid arguments\n");
        exit(1);
    }

    struct sigaction sa;
    sa.sa_handler = handle_sigusr1;
    sigemptyset(&sa.sa_mask);
    sa.sa_flags = 0;
    sigaction(SIGUSR1, &sa, NULL);

    srand(time(NULL) + drone_id);

    for (int t = 0; t < max_time; t++) {
        int pos[4];
        pos[0] = minX + rand() % (maxX - minX + 1); // x
        pos[1] = minY + rand() % (maxY - minY + 1); // y
        pos[2] = minZ + rand() % (maxZ - minZ + 1); // z
        pos[3] = drone_id;

        if (write(fd, pos, sizeof(pos)) != sizeof(pos)) {
            fprintf(stderr, "ERROR: Failed to send drone position %d\n", drone_id);
            exit(1);
        }
        printf("DRONE %d send position [%d, %d, %d]\n", drone_id, pos[0], pos[1], pos[2]);
        sleep(1);
    }

    return 0;
}