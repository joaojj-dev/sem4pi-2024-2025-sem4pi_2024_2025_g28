package eapli.shodrone.app.backoffice.console.presentation.drone;

import eapli.framework.actions.Action;

public class AddMaintenanceTypeAction implements Action {

    @Override
    public boolean execute() {
        return new AddMaintenanceTypeUI().show();
    }
}
