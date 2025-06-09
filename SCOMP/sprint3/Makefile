.PHONY: all clean run build-us

all: interface

interface: interface.c
	gcc -Wall -Wextra -g interface.c -o interface

clean:
	rm -f interface

run: interface
	./interface

build-us:
	@for dir in us361 us362 us363 us366; do \
		echo "Building in $$dir..."; \
		make -C $$dir; \
	done
