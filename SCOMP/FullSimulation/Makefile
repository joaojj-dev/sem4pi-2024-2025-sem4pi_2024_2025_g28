all: simulacao

simulacao: main_simulation.o collision_client.o
	gcc -Wall -pthread -lrt -o simulacao main_simulation.o collision_client.o

main_simulation.o: main_simulation.c
	gcc -Wall -pthread -lrt -c main_simulation.c

collision_client.o: collision_client.c
	gcc -Wall -pthread -lrt -c collision_client.c

run: simulacao
	./simulacao

clean:
	rm -f main_simulation.o collision_client.o simulacao
