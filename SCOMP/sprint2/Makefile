.PHONY: all clean run build-us

all: build-us interface

interface: interface.c
	gcc -Wall -Wextra -g interface.c -o interface

clean:
	rm -f interface

run: all
	./interface

build-us:
	@for dir in us261 us262 us263 us264 us265 us266; do \
		echo "Building in $$dir..."; \
		make -C $$dir; \
	done