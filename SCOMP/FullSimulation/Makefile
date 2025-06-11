CC = gcc
CFLAGS = -Wall -pthread -lrt
TARGET = main_simulation

all: $(TARGET)

$(TARGET): main_simulation.c
	$(CC) $(CFLAGS) -o $(TARGET) main_simulation.c

run: $(TARGET)
	./$(TARGET)

clean:
	rm -f $(TARGET) relatorio.txt

.PHONY: all clean run
