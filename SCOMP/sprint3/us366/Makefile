envSimulator: envSimulator.o
	gcc -Wall -Wextra -g envSimulator.o -o envSimulator -lrt -pthread -lm

envSimulator.o: envSimulator.c
	gcc -Wall -Wextra -g -c envSimulator.c -o envSimulator.o

clean:
	rm -f envSimulator.o envSimulator

run: envSimulator
	./envSimulator $(ARGS)