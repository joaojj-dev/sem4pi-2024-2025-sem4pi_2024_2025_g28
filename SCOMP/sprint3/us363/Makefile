all:simSystCollision

simSystCollision:simSystCollision.c
	gcc -Wall -Wextra -g simSystCollision.c -o simSystCollision -pthread

clean:
	rm -f simSystCollision

run:simSystCollision
	./simSystCollision $(ARGS)