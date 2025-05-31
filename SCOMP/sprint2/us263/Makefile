all:	simulator drone

simulator:	simulator.o
	gcc -Wall -Wextra -g simulator.o -o simulator -lrt

drone:	drone.o
	gcc -Wall -Wextra -g drone.o -o drone -lrt

simulator.o:	simulator.c
	gcc -Wall -Wextra -g -c simulator.c -o simulator.o

drone.o:	drone.c
	gcc -Wall -Wextra -g -c drone.c -o drone.o

clean:
	rm -f *.o simulator drone

run: simulator
	./simulator $(ARGS)