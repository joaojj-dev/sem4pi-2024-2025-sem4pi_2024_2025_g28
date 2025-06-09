#include <stdio.h>
#include <stdlib.h>

void show_menu() {
    printf("\n\n=== Drone Simulation System ===\n");
    printf("Select an option:\n\n");
    printf("1. Initialize hybrid simulation environment (US361)\n");
    printf("2. Implement function-specific threads and create report (US362)\n");
    printf("3. Notify Report Thread via condition variables upon Collision (US363)\n");
    printf("4. Integrate Environmental Influences into simulation (US366)\n");
    printf("0. Exit\n\n");
    printf("Option: ");
}

void run_make(const char *dir, int numDrones, int simulationTime, int minX, int maxX, int minY, int maxY, int minZ, int maxZ) {
    char cmd[512];
    snprintf(cmd, sizeof(cmd), "make -C %s run ARGS=\"%d %d %d %d %d %d %d %d\"",
             dir, numDrones, simulationTime, minX, maxX, minY, maxY, minZ, maxZ);
    int status = system(cmd);
    if (status == -1) {
        perror("Failed to execute make");
    }
}

int main() {
    int choice, numDrones, simulationTime;
    int minX, maxX, minY, maxY, minZ, maxZ;

    printf("How many drones do you want for the simulation? (Max 200 drones): ");
    scanf("%d", &numDrones);
    while (numDrones < 1 || numDrones > 200) {
        printf("Invalid number of drones. Please enter a number between 1 and 200: ");
        scanf("%d", &numDrones);
    }

    printf("For how long (in seconds) do you want the simulation? ");
    scanf("%d", &simulationTime);

    printf("Now you have to choose the range of the drones.\n");
    printf("Enter the minimum range X of the drones (in meters): ");
    scanf("%d", &minX);
    printf("Enter the maximum range X of the drones (in meters): ");
    scanf("%d", &maxX);

    printf("Enter the minimum range Y of the drones (in meters): ");
    scanf("%d", &minY);
    printf("Enter the maximum range Y of the drones (in meters): ");
    scanf("%d", &maxY);

    printf("Enter the minimum range Z of the drones (in meters): ");
    scanf("%d", &minZ);
    printf("Enter the maximum range Z of the drones (in meters): ");
    scanf("%d", &maxZ);

    do {
        show_menu();
        scanf("%d", &choice);

        switch(choice) {
            case 1:
                run_make("us361", numDrones, simulationTime, minX, maxX, minY, maxY, minZ, maxZ);
                break;
            case 2:
                run_make("us362", numDrones, simulationTime, minX, maxX, minY, maxY, minZ, maxZ);
                break;
            case 3:
                run_make("us363", numDrones, simulationTime, minX, maxX, minY, maxY, minZ, maxZ);
                break;
            case 4:
                run_make("us366", numDrones, simulationTime, minX, maxX, minY, maxY, minZ, maxZ);
                break;
            case 0:
                printf("Exiting program.\n");
                break;
            default:
                printf("Invalid option. Please try again.\n");
        }

    } while (choice != 0);

    return 0;
}