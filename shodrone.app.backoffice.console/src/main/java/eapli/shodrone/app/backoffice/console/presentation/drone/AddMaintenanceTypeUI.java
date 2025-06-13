package eapli.shodrone.app.backoffice.console.presentation.drone;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.dronemanagement.application.AddMaintenanceTypeController;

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
