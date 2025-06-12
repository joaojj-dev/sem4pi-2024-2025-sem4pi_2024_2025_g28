# 📘 Full Documentation - User Stories SCOMP Sprint 3

This document includes the technical documentation for all implemented User Stories (US361 to US366) in the drone simulation system.

---

## 🧩 US361 - Initialize Hybrid Simulation Environment with Shared Memory

**Description:**  
Start the simulation with a multi-threaded parent process and multiple child drone processes using shared memory for communication.

**Acceptance Criteria:**
- Parent process has multiple threads
- Child processes represent drones
- Shared memory segment for coordination
- Semaphore-based synchronization

**Implementation Notes:**
- Uses `shm_open`, `mmap`, `fork`, and POSIX semaphores
- A `SharedData` struct holds state info and drone positions

---

## 🧩 US362 - Function-Specific Threads in the Parent Process

**Description:**  
Parent process must have threads for collision detection and report generation, running concurrently.

**Acceptance Criteria:**
- One thread for collision detection
- One thread for logging reports
- Threads work independently

**Implementation Notes:**
- Threads created with `pthread_create`
- Use of mutexes and condition variables

---

## 🧩 US363 - Notify Report Thread via Condition Variables

**Description:**  
Collision thread must notify the report thread using a condition variable to keep the report updated in real time.

**Acceptance Criteria:**
- Detection thread signals when a collision occurs
- Report thread waits and logs upon notification

**Implementation Notes:**
- `pthread_cond_signal` and `pthread_cond_wait` used
- Thread-safe logging to terminal and file

---

## 🧩 US364 - Implement Wind Shared Memory Mechanism

**Description:**  
Wind information is stored in a shared memory vector, which is updated by an environment thread and read by drones.

**Acceptance Criteria:**
- Shared memory holds `(vx, vy, vz)` vector
- Environment thread updates it every 100ms
- Drones adjust movement using this vector

**Implementation Notes:**
- Uses `/env_shm` shared memory
- Simple array of 3 integers

---

## 🧩 US365 - Final Simulation Report in File

**Description:**  
The simulation generates a file with all collision details and a summary at the end.

**Acceptance Criteria:**
- Report contains drone IDs, positions, time step
- Final line shows total number of collisions
- Written continuously during simulation

**Implementation Notes:**
- Uses `relatorio.txt` and standard I/O
- Triggered by condition variable signals

---

## 🧩 US366 - Integrate Environmental Influences

**Description:**  
The environment influences drones via wind, read from a file and applied to drone movement.

**Acceptance Criteria:**
- Wind values read from `environment.txt`
- Environment thread writes to shared memory
- Drones update positions accordingly

**Implementation Notes:**
- Wind affects position before each step
- File read every 100 ms by a thread

---

## ✅ Summary

All User Stories from US361 to US366 are implemented with:
- Shared memory communication
- Proper use of threads and synchronization
- File-based environment configuration
- Real-time collision handling and reporting

