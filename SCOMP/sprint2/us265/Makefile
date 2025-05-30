all:	simulator drone

simulator:	simulator.o
	gcc -Wall -Wextra -g simulator.o -o simulator -lrt

drone:	drone.o
	gcc -Wall -Wextra -g drone.o -o drone

simulator.o:	simulator.c
	gcc -Wall -g -c simulator.c -o simulator.o

drone.o:	drone.c
	gcc -Wall -g -c drone.c -o drone.o

clean:
	rm -f *.o simulator drone

run:	simulator
	./simulator