#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>
#include <signal.h>
#include <string.h>
#include <time.h>

#define SIZE 4

int drone_id;

void handle_sigusr1(int sig) {
    sigset_t block;
    sigemptyset(&block);
    sigaddset(&block, SIGTERM);
    sigprocmask(SIG_BLOCK, &block, NULL);

    printf("DRONE %d: Colisão detetada! A notificar utilizador...\n", drone_id);
    sleep(1);
    sigprocmask(SIG_UNBLOCK, &block, NULL);
}

int main(int argc, char *argv[]) {
    int fd = atoi(argv[1]);
    drone_id = atoi(argv[2]);

    struct sigaction sa;
    sa.sa_handler = handle_sigusr1;
    sigemptyset(&sa.sa_mask);
    sa.sa_flags = 0;
    sigaction(SIGUSR1, &sa, NULL);

    srand(time(NULL) + drone_id);

    for (int t = 0; t < 5; t++) {
        int pos[4];

        pos[0] = rand() % SIZE;
        pos[1] = rand() % SIZE;
        pos[2] = rand() % SIZE;

        pos[3] = drone_id;

        write(fd, pos, sizeof(pos));
        printf("DRONE %d enviou posição [%d, %d, %d]\n", drone_id, pos[0], pos[1], pos[2]);
        sleep(1);
    }

    return 0;
}