package eapli.shodrone.app.backoffice.console.presentation.drone;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.dronemanagement.application.AddDroneController;
import eapli.shodrone.dronemanagement.application.AddMaintenanceTypeController;
import eapli.shodrone.dronemanagement.application.GetDroneModelController;
import eapli.shodrone.dronemanagement.application.ListDroneModelController;
import eapli.shodrone.dronemanagement.domain.Drone;
import eapli.shodrone.dronemanagement.domain.DroneModel;
import eapli.shodrone.dronemanagement.domain.SerialNumber;
import eapli.shodrone.dronemanagement.domain.Status;

import java.util.Arrays;

public class AddMaintenanceTypeUI extends AbstractUI {
    private final AddMaintenanceTypeController controller = new AddMaintenanceTypeController();

    @Override
    protected boolean doShow() {
        String description = Console.readLine("MaintenanceTypeDescription");

        try {
            this.controller.addMaintenanceType(description);
        } catch (final IllegalArgumentException iae) {
            iae.printStackTrace();
        }

        return false;
    }

    @Override
    public String headline() {
        return "Add MaintenanceType";
    }
}
