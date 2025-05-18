#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>
#include <signal.h>
#include <string.h>
#include <time.h>

#define SIZE 4  // same as SIZE constant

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
    // Arguments validation
    if (argc != 3) {
        fprintf(stderr, "ERROR: Correct syntax: %s <fd> <drone_id>\n", argv[0]);
        exit(1);
    }

    //Conversion of file descriptor and validation
    int fd = atoi(argv[1]);
    if (fd <= 0) {
        fprintf(stderr, "ERROR: invalid file descriptor %s\n", argv[1]);
        exit(1);
    }

    // Drone ID conversion and validation
    drone_id = atoi(argv[2]);
    if (drone_id < 1) { // drone id starts with 1
        fprintf(stderr, "ERROR: invalid drone id %s\n", argv[2]);
        exit(1);
    }

    struct sigaction sa;
    sa.sa_handler = handle_sigusr1;
    sigemptyset(&sa.sa_mask);
    sa.sa_flags = 0;
    sigaction(SIGUSR1, &sa, NULL);

    srand(time(NULL) + drone_id);

    // Main loop: send drone position in each time step
    for (int t = 0; t < 5; t++) { // same as MAX_TIME constant
        int pos[4];
        pos[0] = rand() % SIZE; // x
        pos[1] = rand() % SIZE; // y
        pos[2] = rand() % SIZE; // z
        pos[3] = drone_id;

        // Write the pipe position to the simulator
        if (write(fd, pos, sizeof(pos)) != sizeof(pos)) {
            fprintf(stderr, "ERROR: Failed to send drone position %d\n", drone_id);
            exit(1);
        }
        printf("DRONE %d send position [%d, %d, %d]\n", drone_id, pos[0], pos[1], pos[2]);
        sleep(1); // 1 second delay before send the next position
    }

    return 0;
}