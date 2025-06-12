CC=gcc
CFLAGS=-Wall -pthread
LDFLAGS=-lrt

SRCS=main_simulation.c collision_client.c
TARGET=simulacao

all: $(TARGET)

$(TARGET): $(SRCS)
	$(CC) $(CFLAGS) $(SRCS) -o $(TARGET) $(LDFLAGS)

run: $(TARGET)
	./$(TARGET)

clean:
	rm -f $(TARGET) *.o