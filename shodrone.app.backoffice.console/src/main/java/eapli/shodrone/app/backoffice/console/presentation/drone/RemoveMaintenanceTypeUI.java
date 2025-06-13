package eapli.shodrone.app.backoffice.console.presentation.drone;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.dronemanagement.application.ListMaintenanceTypeService;
import eapli.shodrone.dronemanagement.application.RemoveMaintenanceTypeController;
import eapli.shodrone.dronemanagement.domain.MaintenanceType;

public class RemoveMaintenanceTypeUI extends AbstractUI {
    private final ListMaintenanceTypeService listcontroller = new ListMaintenanceTypeService();
    private final RemoveMaintenanceTypeController removeController = new RemoveMaintenanceTypeController();

    @Override
    protected boolean doShow() {

        for (MaintenanceType d: listcontroller.listMaintenanceType()) {
            System.out.println(d);
        }

        Integer id = Console.readInteger("Choose MaintenanceType ID to remove: ");

        removeController.RemoveMaintenanceType(id);

        return false;
    }

    @Override
    public String headline() {
        return "MaintenanceTypes:";
    }
}
