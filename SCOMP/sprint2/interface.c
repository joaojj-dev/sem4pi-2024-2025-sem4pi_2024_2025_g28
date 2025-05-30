#include <stdio.h>
#include <stdlib.h>

void show_menu() {
    printf("\n\n=== Drone Simulation System ===\n");
    printf("Select an option:\n\n");
    printf("1. Start simulation (US261)\n");
    printf("2. Capture drone movements (US262)\n");
    printf("3. Detect collisions in real-time (US263)\n");
    printf("4. Synchronize drone execution (US264)\n");
    printf("5. Generate simulation report (US265)\n");
    printf("6. Include environmental factors (US266)\n");
    printf("0. Exit\n\n");
    printf("Option: ");
}

void run_make(const char *dir, int numDrones, int simulationTime) {
    char cmd[256];
    snprintf(cmd, sizeof(cmd), "make -C %s run ARGS=\"%d %d\"", dir, numDrones, simulationTime);
    int status = system(cmd);
    if (status == -1) {
        perror("Failed to execute make");
    }
}

int main() {
    int choice, numDrones, simulationTime;

    printf("How many drones do you want for the simulation? ");
    scanf("%d", &numDrones);

    printf("For how long (in seconds) do you want the simulation? ");
    scanf("%d", &simulationTime);

    do {
        show_menu();
        scanf("%d", &choice);

        switch(choice) {
            case 1:
                run_make("us261", numDrones, simulationTime);
                break;/*
            case 2:
                run_make("us262");
                break;
            case 3:
                run_make("us263");
                break;
            case 4:
                run_make("us264");
                break;
            case 5:
                run_make("us265");
                break;
            case 6:
                run_make("us266");
                break;*/
            case 0:
                printf("Exiting program.\n");
                break;
            default:
                printf("Invalid option. Please try again.\n");
        }

    } while (choice != 0);

    return 0;
}