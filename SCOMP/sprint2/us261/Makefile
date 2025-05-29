simulation: simulation.o
	gcc -Wall -Wextra -g simulation.o -o simulation -lrt

simulation.o: simulation.c
	gcc -Wall -Wextra -g -c simulation.c -o simulation.o

clean:
	rm -f simulation.o simulation

run: simulation
	./simulation $(ARGS)