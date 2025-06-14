package eapli.shodrone.app.backoffice.console.presentation.drone;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.dronemanagement.application.AddMaintenanceTypeController;
import eapli.shodrone.dronemanagement.application.CanEditMaintenanceTypeService;
import eapli.shodrone.dronemanagement.application.EditMaintenanceTypeController;
import eapli.shodrone.dronemanagement.application.ListMaintenanceTypeService;
import eapli.shodrone.dronemanagement.domain.MaintenanceType;

public class EditMaintenanceTypeUI extends AbstractUI {
    private final EditMaintenanceTypeController controller = new EditMaintenanceTypeController();
    private final ListMaintenanceTypeService ListService = new ListMaintenanceTypeService();
    private final CanEditMaintenanceTypeService canEditService = new CanEditMaintenanceTypeService();

    @Override
    protected boolean doShow() {

        for (MaintenanceType d: ListService.listMaintenanceType()) {
            System.out.println(d);
        }

        Integer id = 0;

        do {

            id = Console.readInteger("Choose MaintenanceType ID to Edit: ");

            while (!ListService.ExistsMaintenanceType(id)) {
                id = Console.readInteger("Invalid ID choose again: ");
            }
        }while (!canEditService.canEditMaintenanceType(id));


        String description = Console.readLine("new Description: ");

        try {
            this.controller.editMaintenanceType(id, description);
        } catch (final IllegalArgumentException iae) {
            iae.printStackTrace();
        }

        return false;
    }

    @Override
    public String headline() {
        return "Edit MaintenanceType:";
    }
}
