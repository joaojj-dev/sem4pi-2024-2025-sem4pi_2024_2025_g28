# This file contains an explanation of how this User Story of the SCOMP project was developed.


## Description

User Story US261 describes the simulation of the coordinated movement of multiple drones, with collision checking, using shared memory and traffic lights for synchronization between processes.

***
## Solution Architecture
The system simulates 3 drones (MAX_DRONES) for 10 time steps (MAX_STEPS). Each drone is represented by a child process created from fork() and synchronized with the main process via semaphores.

### Key components:
#### Shared Memory: 
Used to store the current and proposed positions of the drones, approvals and semaphores.

#### Semaphores:
sem_drones[i]: signals drone i that it can propose a new position.
     
sem_main: signals the main process that the drone has finished its proposal.
     
sem_validation[i]: unblocks drone i with the validation of its proposal.


*** 
## Expected behavior
Each drone tries to move randomly without colliding with the others.

If two drones attempt to occupy the same position, a collision is detected and the system is shut down immediately.

Synchronization ensures that all drones act in an orderly fashion and that the shared state is not corrupted.

***
## Conclusion
This code effectively demonstrates:

- The use of concurrency with processes.

- Coordination and mutual exclusion with POSIX semaphores.

- Use of shared memory for communication between processes.

- Detection of critical errors (collisions) with appropriate handling.
