all: us362

us362: us362.c
	gcc -Wall -Wextra -g -pthread us362.c -o us362

clean:
	rm -f us362

run: us362
	./us362 $(ARGS)
