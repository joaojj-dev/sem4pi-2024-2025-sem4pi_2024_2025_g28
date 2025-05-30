main: main.o
	gcc -Wall -Wextra -g main.o -o main -pthread

main.o: main.c
	gcc -Wall -Wextra -g -c main.c -o main.o

clean:
	rm -f main.o main

run: main
	./main