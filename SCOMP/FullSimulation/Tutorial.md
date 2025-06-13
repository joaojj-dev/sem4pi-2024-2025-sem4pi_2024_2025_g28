# Drone Simulation - SCOMP Project Sprint 3

This project simulates a fleet of drones that move in 3D, communicate via shared memory, and interact with the environment. The program detects collisions between drones and generates a final report.

---

## 📦 Requirements

- A Linux system or WSL (Windows Subsystem for Linux)
- `gcc` (C compiler) installed
- `make` installed
- You need to have BackOfficeServerSocket running before compiling
- Its in this folder (shodrone.app.backoffice.console/src/main/java/BackOfficeServer)
---

## 🛠️ How to Compile and Run

1. **Open the terminal** in the project folder  
2. **Run the command:**

```bash
make run
```

This command:
- Compiles the program
- Starts the simulation

---

## 🧑‍💻 During Execution

The program will ask you to input the following data:

1. Number of drones (e.g., 20)  
2. Number of time steps (e.g., 10)  
3. Minimum and maximum value for each coordinate (X, Y, Z)  
4. Maximum number of allowed collisions before stopping the simulation

Example input:
```
Num drones: 10
Num steps: 8
Min X: 0
Max X: 5
Min Y: 0
Max Y: 5
Min Z: 0
Max Z: 5
Max colisoes antes de terminar: 20
```

During the simulation, you will see on the terminal:
- The current time step
- The position of each drone
- Detected collisions
- Total number of collisions so far

---

## 🌪️ `environment.txt` File

This file simulates wind in the environment. It must be in the same directory as the program.

Example content:
```
1 2 -1
```

This means:
- Wind on X axis = +1  
- Wind on Y axis = +2  
- Wind on Z axis = -1

The wind is read every 100 ms and affects the drones’ movement.

---

## 📄 Final Report

At the end of the simulation, a file called `relatorio.txt` will be created, which contains:
- A list of collisions with details (involved drones, coordinates, timestamp)
- Total number of collisions

---

## 🧹 Cleaning Up

To delete the executable and the generated report, run:

```bash
make clean
```

---

## ❓ Questions?
If you need help, contact the project supervisor or check the source files.

Happy simulation! 🚁
