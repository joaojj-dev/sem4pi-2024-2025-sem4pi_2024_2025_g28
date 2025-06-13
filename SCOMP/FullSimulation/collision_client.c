#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <unistd.h>
#include <arpa/inet.h>
#include "collision_event.h"

#define SERVER_IP "172.18.159.181"
#define SERVER_PORT 12345


void send_collision_events(CollisionEvent *events, int num_events) {
    static int sock = -1;
    static struct sockaddr_in server_addr;

    if (sock == -1) {
        sock = socket(AF_INET, SOCK_STREAM, 0);
        if (sock < 0) {
            perror("Erro ao criar socket");
            return;
        }

        server_addr.sin_family = AF_INET;
        server_addr.sin_port = htons(SERVER_PORT);
        inet_pton(AF_INET, SERVER_IP, &server_addr.sin_addr);

        if (connect(sock, (struct sockaddr*)&server_addr, sizeof(server_addr)) < 0) {
            perror("Erro ao conectar ao servidor");
            close(sock);
            sock = -1;
            return;
        }
    }

    for (int i = 0; i < num_events; i++) {
        char message[256];
        uint16_t message_length;

        snprintf(message, sizeof(message), "COLISION: Drone %d and %d at (%d,%d,%d) [t=%d]",
                 events[i].drone1, events[i].drone2, events[i].x, events[i].y, events[i].z, events[i].t);

        message_length = htons(strlen(message)); // Prefixa o comprimento da mensagem
        send(sock, &message_length, sizeof(message_length), 0); // Envia o comprimento
        send(sock, message, strlen(message), 0); // Envia a mensagem
    }
}