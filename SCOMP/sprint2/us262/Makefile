simulation: drone_sim.o
	gcc drone_sim.o -o simulation -lm

drone_sim.o: drone_sim.c
	gcc -Wall -g -c drone_sim.c -o drone_sim.o

clean:
	rm -f drone_sim.o simulation

run: simulation
	./simulation
