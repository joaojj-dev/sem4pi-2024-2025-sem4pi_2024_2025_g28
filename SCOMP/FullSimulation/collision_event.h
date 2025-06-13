#ifndef COLLISION_EVENT_H
#define COLLISION_EVENT_H

typedef struct {
    int drone1, drone2;
    int x, y, z, t;
} CollisionEvent;

void send_collision_events(CollisionEvent *events, int num_events);

#endif