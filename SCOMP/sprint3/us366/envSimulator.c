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
#define SHM_NAME   "/env_shm_int3"  // 3 × int para (vx,vy,vz)

static int *windDir;  // windDir[0]=vx, [1]=vy, [2]=vz

// Gera inteiro uniforme em [min..max]
static int rand_int(int min, int max) {
    return min + (rand() % (max - min + 1));
}

// Thread "environment": a cada 100 ms, tenta ler “environment.txt”,
// que deve conter 3 inteiros: “vx vy vz”
// Se o ficheiro faltar, estiver vazio ou contiver "0 0 0", define (vx,vy,vz)=(0,0,0).
void* environment_thread(void* arg) {
    (void)arg;
    const char *path = "environment.txt";

    while (1) {
        int vx = 0, vy = 0, vz = 0;
        int fd = open(path, O_RDONLY);
        if (fd < 0) {
            // Ficheiro não existe ou não pode abrir → sem vento
            windDir[0] = 0;
            windDir[1] = 0;
            windDir[2] = 0;
        } else {
            char line[64];
            ssize_t n = read(fd, line, sizeof(line)-1);
            close(fd);
            if (n <= 0) {
                // Ficheiro vazio → sem vento
                vx = vy = vz = 0;
            } else {
                line[n] = '\0';
                // Tenta ler três inteiros; se falhar, assume sem vento
                if (sscanf(line, "%d %d %d", &vx, &vy, &vz) != 3) {
                    vx = vy = vz = 0;
                }
            }
            // Mesmo se (vx,vy,vz) for (0,0,0), isso significa "sem vento"
            windDir[0] = vx;
            windDir[1] = vy;
            windDir[2] = vz;
        }

        usleep(100000); // 100 ms
    }
    return NULL;
}

// Thread de deteção de colisões (e geração de posições de drone):
// A cada 1 s:
//   - lê (vx,vy,vz) de windDir[],
//   - para cada drone i:
//       rx = rand_int(minX,maxX), ry = rand_int(minY,maxY), rz=rand_int(minZ,maxZ)
//       X_i = rx + vx; Y_i = ry + vy; Z_i = rz + vz
//   - imprime só inteiros (X_i,Y_i,Z_i) e verifica colisões exatas entre pares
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

    int positions_int[MAX_DRONES][3];
    srand((unsigned)time(NULL));

    for (int t = 0; t < simTime; ++t) {
        // 1) Lê vetor de vento (inteiros)
        int vx = windDir[0];
        int vy = windDir[1];
        int vz = windDir[2];

        // 2) Gera coordenadas e aplica drift = (vx,vy,vz)
        for (int i = 0; i < numDrones; ++i) {
            int rx = rand_int(minX, maxX);
            int ry = rand_int(minY, maxY);
            int rz = rand_int(minZ, maxZ);
            positions_int[i][0] = rx + vx;
            positions_int[i][1] = ry + vy;
            positions_int[i][2] = rz + vz;
        }

        // 3) Imprime e verifica colisões
        printf("\n--- Time %d s ---\n", t+1);
        for (int i = 0; i < numDrones; ++i) {
            printf("Drone %2d: (%d, %d, %d)\n",
                   i+1,
                   positions_int[i][0],
                   positions_int[i][1],
                   positions_int[i][2]);
        }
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

        sleep(1);
    }

    return NULL;
}

int main(int argc, char *argv[]) {
    if (argc != 9) {
        fprintf(stderr,
            "Usage: %s <numDrones> <simTime> <minX> <maxX> <minY> <maxY> <minZ> <maxZ>\n",
            argv[0]);
        return 1;
    }
    int numDrones = atoi(argv[1]);
    int simTime   = atoi(argv[2]);
    int minX      = atoi(argv[3]);
    int maxX      = atoi(argv[4]);
    int minY      = atoi(argv[5]);
    int maxY      = atoi(argv[6]);
    int minZ      = atoi(argv[7]);
    int maxZ      = atoi(argv[8]);

    if (numDrones < 1 || numDrones > MAX_DRONES) {
        fprintf(stderr, "numDrones deve ficar em [1..%d]\n", MAX_DRONES);
        return 1;
    }

    // 1) Cria/mapeia memória partilhada para 3 × int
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
    close(shm_fd);

    // 2) Lança thread de ambiente
    pthread_t env_tid;
    if (pthread_create(&env_tid, NULL, environment_thread, NULL) != 0) {
        perror("pthread_create env");
        return 1;
    }

    // 3) Lança thread de colisão (envia parâmetros via array)
    pthread_t col_tid;
    int params[8] = { numDrones, simTime, minX, maxX, minY, maxY, minZ, maxZ };
    if (pthread_create(&col_tid, NULL, collision_thread, params) != 0) {
        perror("pthread_create col");
        return 1;
    }

    // 4) Aguarda terminar collision_thread
    pthread_join(col_tid, NULL);

    // 5) Cleanup
    munmap(windDir, sizeof(int)*3);
    shm_unlink(SHM_NAME);
    return 0;
}
