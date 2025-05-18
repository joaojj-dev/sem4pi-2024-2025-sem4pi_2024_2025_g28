#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>
#include <signal.h>
#include <fcntl.h>
#include <sys/wait.h>
#include <sys/ipc.h>
#include <sys/shm.h>
#include <string.h>

#define MAX_DRONES 8
#define MAX_TIME 5
#define SIZE 4
#define COLLISION_THRESHOLD 2

typedef struct {
    int drone_id;
} Cell;

int shm_id;
Cell *space;
FILE *reportFile;

void cleanup() {
    shmctl(shm_id, IPC_RMID, NULL);
}

int get_index(int t, int x, int y, int z) {
    if (x < 0 || y < 0 || z < 0 || x >= SIZE || y >= SIZE || z >= SIZE) {
        fprintf(stderr, "ERRO: coordenada fora dos limites: [%d,%d,%d]\n", x, y, z);
        exit(1);
    }
    return t * SIZE * SIZE * SIZE + x * SIZE * SIZE + y * SIZE + z;
}

int check_collision(int t, int x, int y, int z, int drone_id) {
    int idx = get_index(t, x, y, z);
    if (space[idx].drone_id != -1 && space[idx].drone_id != drone_id) {
        return space[idx].drone_id;
    }
    space[idx].drone_id = drone_id;
    return -1;
}

int main() {
    atexit(cleanup);

    // Criação de memória partilhada
    shm_id = shmget(IPC_PRIVATE, sizeof(Cell) * MAX_TIME * SIZE * SIZE * SIZE, IPC_CREAT | 0666);
    if (shm_id < 0) exit(1);
    space = shmat(shm_id, NULL, 0);

    // Inicializar memória
    int total_cells = MAX_TIME * SIZE * SIZE * SIZE;
    for (int i = 0; i < total_cells; i++) {
        space[i].drone_id = -1;
    }    

    int pipes[MAX_DRONES][2];
    pid_t drone_pids[MAX_DRONES];

    reportFile = fopen("report.txt", "w");

    for (int i = 0; i < MAX_DRONES; i++) {
        pipe(pipes[i]);
        if ((drone_pids[i] = fork()) == 0) {
            // Processo filho: drone
            char write_fd[10], id_str[10];
            sprintf(write_fd, "%d", pipes[i][1]);
            sprintf(id_str, "%d", i);
            execl("./drone", "drone", write_fd, id_str, NULL);
            exit(1);
        }
        close(pipes[i][1]);
    }

    fprintf(reportFile, "Total number of Drones:%d\n", MAX_DRONES);

    int collisions = 0;
    int terminate = 0;
    int failed = 0;

    for (int t = 0; t < MAX_TIME && !terminate; t++) {
        for (int i = 0; i < MAX_DRONES; i++) {
            int buf[4];
            read(pipes[i][0], buf, sizeof(buf));
            
            int x = buf[0], y = buf[1], z = buf[2], id = buf[3];
            printf("SIMULATOR: Recebido drone %d em [%d,%d,%d] (t=%d)\n", id, x, y, z, t);
            fprintf(reportFile,"SIMULATOR: Recebido drone %d em [%d,%d,%d] (t=%d)\n", id, x, y, z, t);

            if (x >= SIZE || y >= SIZE || z >= SIZE || x < 0 || y < 0 || z < 0) {
                fprintf(stderr, "ERRO: Drone %d enviou posição inválida [%d,%d,%d]\n", id, x, y, z);
                fprintf(reportFile, "ERRO: Drone %d enviou posição inválida [%d,%d,%d]\n", id, x, y, z);
                continue;
            }

            int other = check_collision(t, x, y, z, id);
            if (other != -1) {
                collisions++;
                printf("COLISÃO entre drone %d e %d na posição [%d,%d,%d] no tempo %d\n", id, other, x, y, z, t);
                fprintf(reportFile, "COLISÃO entre drone %d e %d na posição [%d,%d,%d] no tempo %d\n", id, other, x, y, z, t);
                kill(drone_pids[i], SIGUSR1);
                kill(drone_pids[other], SIGUSR1);
            }

            if (collisions >= COLLISION_THRESHOLD) {
                printf("Número máximo de colisões atingido. A terminar drones.\n");
                fprintf(reportFile, "Número máximo de colisões atingido. A terminar drones.\n");
                fprintf(reportFile, "Simulação falhada\n");
                for (int j = 0; j < MAX_DRONES; j++) {
                    kill(drone_pids[j], SIGTERM);
                }
                terminate = 1;
                failed = 1;
                break;
            }
        }
        sleep(1);
    }

    if(!failed) {
        fprintf(reportFile, "Simulação Terminou Com Sucesso");
    }

    for (int i = 0; i < MAX_DRONES; i++) wait(NULL);
    return 0;
}