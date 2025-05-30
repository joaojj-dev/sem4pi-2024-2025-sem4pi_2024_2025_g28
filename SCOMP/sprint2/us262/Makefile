simulation: drone_sim.o
	gcc -Wall -Wextra -g drone_sim.o -o simulation -lm -lrt

drone_sim.o: drone_sim.c
	gcc -Wall -Wextra -g -c drone_sim.c -o drone_sim.o

clean:
	rm -f drone_sim.o simulation

run: simulation
	./simulation
