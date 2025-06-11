package eapli.shodrone.app.backoffice.console.presentation.drone;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.dronemanagement.application.AddMaintenanceTypeController;
import eapli.shodrone.dronemanagement.application.ListMaintenanceTypeController;
import eapli.shodrone.dronemanagement.domain.MaintenanceType;

public class ListMaintenanceTypeUI extends AbstractUI {
    private final ListMaintenanceTypeController controller = new ListMaintenanceTypeController();

    @Override
    protected boolean doShow() {
        for (MaintenanceType type :controller.listMaintenanceType()){
            System.out.println(type);
        }

        return false;
    }

    @Override
    public String headline() {
        return "Maintenance Types:";
    }
}
