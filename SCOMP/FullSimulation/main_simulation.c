#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>
#include <pthread.h>
#include <semaphore.h>
#include <fcntl.h>
#include <sys/mman.h>
#include <signal.h>
#include <sys/wait.h>
#include <string.h>
#include <time.h>
#include "collision_event.h"

// Adiciona o protótipo da função do cliente de colisão

#define MAX_DRONES 200
#define MAX_COLISOES 1000
#define SHM_NAME "/sim_shm"
#define ENV_SHM_NAME "/env_shm"

typedef struct {
    int x, y, z;
    int ativo;
} DronePosition;

typedef struct {
    pthread_mutex_t mutex;
    pthread_cond_t cond;
    sem_t sem_main;
    sem_t sem_drones[MAX_DRONES];
    DronePosition posicoes[MAX_DRONES];
    int num_drones, sim_steps;
    int minX, maxX, minY, maxY, minZ, maxZ;
    CollisionEvent colisoes[MAX_COLISOES];
    int total_colisoes;
    int tempo_atual;
    int terminar;
    int sim_terminada;
} SharedData;

int *wind;

void* ambiente_thread(void* arg) {
    (void)arg;
    while (1) {
        FILE *f = fopen("environment.txt", "r");
        int vx=0, vy=0, vz=0;
        if (f && fscanf(f, "%d %d %d", &vx, &vy, &vz) == 3) {
            wind[0] = vx; wind[1] = vy; wind[2] = vz;
            fclose(f);
        } else {
            wind[0] = wind[1] = wind[2] = 0;
            if (f) fclose(f);
        }
        usleep(100000);
    }
    return NULL;
}

void* colisao_thread(void* arg) {
    SharedData *data = (SharedData*)arg;
    while (1) {
        pthread_mutex_lock(&data->mutex);
        if (data->sim_terminada) {
            pthread_mutex_unlock(&data->mutex);
            return NULL;
        }
        int t = data->tempo_atual;
        int colisoes_step = 0;
        printf("\n--- Time Step %d ---\n", t + 1);
        printf("Current Wind: (%d, %d, %d)\n", wind[0], wind[1], wind[2]);
        for (int i = 0; i < data->num_drones; i++) {
            DronePosition p = data->posicoes[i];
            if (p.ativo) {
                printf("Drone %2d: (%d, %d, %d)\n", i + 1, p.x, p.y, p.z);
            }
        }
        for (int i = 0; i < data->num_drones; i++) {
            for (int j = i + 1; j < data->num_drones; j++) {
                if (data->posicoes[i].ativo && data->posicoes[j].ativo &&
                    data->posicoes[i].x == data->posicoes[j].x &&
                    data->posicoes[i].y == data->posicoes[j].y &&
                    data->posicoes[i].z == data->posicoes[j].z) {
                    if (data->total_colisoes < MAX_COLISOES) {
                        CollisionEvent event = {
                            i+1, j+1,
                            data->posicoes[i].x,
                            data->posicoes[i].y,
                            data->posicoes[i].z,
                            t+1
                        };
                        send_collision_events(&event, 1); // Envia o evento
                        data->colisoes[data->total_colisoes++] = event;
                        colisoes_step++;
                        printf(">>> COLISION DETECTED: Drone %d and Drone %d at (%d,%d,%d)\n",
                            i+1, j+1,
                            data->posicoes[i].x,
                            data->posicoes[i].y,
                            data->posicoes[i].z);
                        pthread_cond_signal(&data->cond);
                    }
                    if (data->total_colisoes >= data->terminar) {
                        printf("Maximum number of collisions reached. Ending simulation.\n");
                        data->sim_terminada = 1;
                        pthread_mutex_unlock(&data->mutex);
                        return NULL;
                    }
                }
            }
        }
        printf("Total colisions until now: %d (Current Step: %d)\n", data->total_colisoes, colisoes_step);
        pthread_mutex_unlock(&data->mutex);
        sleep(1);
    }
    return NULL;
}

void* relatorio_thread(void* arg) {
    SharedData *data = (SharedData*)arg;
    FILE *f = fopen("report.txt", "w");
    int last = 0;
    while (1) {
        pthread_mutex_lock(&data->mutex);
        while (last >= data->total_colisoes && !data->sim_terminada)
            pthread_cond_wait(&data->cond, &data->mutex);
        while (last < data->total_colisoes) {
            CollisionEvent *e = &data->colisoes[last++];
            fprintf(f, "COLISION: Drone %d and %d at (%d,%d,%d) [t=%d]\n",
                    e->drone1, e->drone2, e->x, e->y, e->z, e->t);
        }
        if (data->sim_terminada) {
            fprintf(f, "\nSimulation finished. Total colisions: %d\n", data->total_colisoes);
            fclose(f);
            pthread_mutex_unlock(&data->mutex);
            return NULL;
        }
        pthread_mutex_unlock(&data->mutex);
    }
}

void drone_processo(int id, SharedData *data) {
    srand(time(NULL) ^ (getpid()<<4));
    for (int step = 0; step < data->sim_steps; step++) {
        sem_wait(&data->sem_drones[id]);
        pthread_mutex_lock(&data->mutex);
        data->posicoes[id].x = data->minX + rand() % (data->maxX - data->minX + 1) + wind[0];
        data->posicoes[id].y = data->minY + rand() % (data->maxY - data->minY + 1) + wind[1];
        data->posicoes[id].z = data->minZ + rand() % (data->maxZ - data->minZ + 1) + wind[2];
        data->posicoes[id].ativo = 1;
        pthread_mutex_unlock(&data->mutex);
        sem_post(&data->sem_main);
    }
    exit(0);
}

int main() {
    int num_drones, steps, minX, maxX, minY, maxY, minZ, maxZ, max_col;
    printf("Number of drones: "); scanf("%d", &num_drones);
    printf("Number of time steps: "); scanf("%d", &steps);
    printf("Min X: "); scanf("%d", &minX);
    printf("Max X: "); scanf("%d", &maxX);
    printf("Min Y: "); scanf("%d", &minY);
    printf("Max Y: "); scanf("%d", &maxY);
    printf("Min Z: "); scanf("%d", &minZ);
    printf("Max Z: "); scanf("%d", &maxZ);
    printf("Maximum colisions before ending simulation: "); scanf("%d", &max_col);
    printf("Read all input OK. Starting simulation\n");

    int fd = shm_open(SHM_NAME, O_CREAT|O_RDWR, 0666);
    ftruncate(fd, sizeof(SharedData));
    SharedData *data = mmap(NULL, sizeof(SharedData), PROT_READ|PROT_WRITE, MAP_SHARED, fd, 0);

    pthread_mutexattr_t mattr; pthread_mutexattr_init(&mattr);
    pthread_mutexattr_setpshared(&mattr, PTHREAD_PROCESS_SHARED);
    pthread_mutex_init(&data->mutex, &mattr);

    pthread_condattr_t cattr; pthread_condattr_init(&cattr);
    pthread_condattr_setpshared(&cattr, PTHREAD_PROCESS_SHARED);
    pthread_cond_init(&data->cond, &cattr);

    sem_init(&data->sem_main, 1, 0);
    for (int i = 0; i < num_drones; i++)
        sem_init(&data->sem_drones[i], 1, 0);

    data->num_drones = num_drones; data->sim_steps = steps;
    data->minX = minX; data->maxX = maxX;
    data->minY = minY; data->maxY = maxY;
    data->minZ = minZ; data->maxZ = maxZ;
    data->total_colisoes = 0;
    data->tempo_atual = 0;
    data->terminar = max_col;
    data->sim_terminada = 0;

    int env_fd = shm_open(ENV_SHM_NAME, O_CREAT|O_RDWR, 0666);
    ftruncate(env_fd, sizeof(int)*3);
    wind = mmap(NULL, sizeof(int)*3, PROT_READ|PROT_WRITE, MAP_SHARED, env_fd, 0);

    pthread_t t_amb, t_col, t_rep;
    pthread_create(&t_amb, NULL, ambiente_thread, NULL);
    pthread_create(&t_col, NULL, colisao_thread, data);
    pthread_create(&t_rep, NULL, relatorio_thread, data);

    pid_t filhos[MAX_DRONES];
    for (int i = 0; i < num_drones; i++) {
        if ((filhos[i] = fork()) == 0)
            drone_processo(i, data);
    }

    int success = 0;

    for (int step = 0; step < steps; step++) {
        pthread_mutex_lock(&data->mutex);
        data->tempo_atual = step;
        pthread_mutex_unlock(&data->mutex);
        for (int i = 0; i < num_drones; i++) sem_post(&data->sem_drones[i]);
        for (int i = 0; i < num_drones; i++) sem_wait(&data->sem_main);
        if (data->total_colisoes >= max_col) {
		success = 1;
		break;
	}
        sleep(1);
    }

    pthread_mutex_lock(&data->mutex);
    data->sim_terminada = 1;
    pthread_cond_broadcast(&data->cond);
    pthread_mutex_unlock(&data->mutex);

    for (int i = 0; i < num_drones; i++) kill(filhos[i], SIGTERM);
    for (int i = 0; i < num_drones; i++) waitpid(filhos[i], NULL, 0);
    pthread_join(t_col, NULL);
    pthread_join(t_rep, NULL);
    pthread_cancel(t_amb);

    munmap(data, sizeof(SharedData)); shm_unlink(SHM_NAME);
    munmap(wind, sizeof(int)*3); shm_unlink(ENV_SHM_NAME);

    printf("Simulation concluded with sucess. Verify the file 'report.txt' for details.");
    return success;
}
