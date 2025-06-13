#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <unistd.h>
#include <arpa/inet.h>

#define SERVER_IP "172.18.159.181"
#define SERVER_PORT 12345

void send_collision_event(int drone1, int drone2, int x, int y, int z, int t) {
	int sock;
	struct sockaddr_in server_addr;
	char buffer[256];

	if ((sock = socket(AF_INET, SOCK_STREAM, 0)) < 0) return;

	server_addr.sin_family = AF_INET;
	server_addr.sin_port = htons(SERVER_PORT);
	inet_pton(AF_INET, SERVER_IP, &server_addr.sin_addr);

	if (connect(sock, (struct sockaddr*)&server_addr, sizeof(server_addr)) < 0) {
		close(sock);
		return;
	}

	snprintf(buffer, sizeof(buffer), "COLISION: Drone %d and %d at (%d,%d,%d) [t=%d]\n",
			 drone1, drone2, x, y, z, t);

	send(sock, buffer, strlen(buffer), 0);
	close(sock);
}