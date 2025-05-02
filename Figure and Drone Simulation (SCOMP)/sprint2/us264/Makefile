simulation: simulation.o
	gcc simulation.o -o simulation

simulation.o: simulation.c
	gcc -Wall -g -c simulation.c -o simulation.o

clean:
	rm -f simulation.o simulation

run: simulation
	./simulation