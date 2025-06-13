package eapli.shodrone.app.backoffice.console.presentation.drone;

import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.dronemanagement.application.ListMaintenanceTypeService;
import eapli.shodrone.dronemanagement.domain.MaintenanceType;

public class ListMaintenanceTypeUI extends AbstractUI {
    private final ListMaintenanceTypeService controller = new ListMaintenanceTypeService();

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
