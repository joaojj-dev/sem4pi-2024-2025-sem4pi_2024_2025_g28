hybridSimulation: hybridSimulation.o
	gcc -Wall -Wextra -g hybridSimulation.o -o hybridSimulation -lrt -pthread

hybridSimulation.o: hybridSimulation.c
	gcc -Wall -Wextra -g -c hybridSimulation.c -o hybridSimulation.o

clean:
	rm -f hybridSimulation.o hybridSimulation

run: hybridSimulation
	./hybridSimulation $(ARGS)