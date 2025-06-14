package eapli.shodrone.app.backoffice.console.presentation.drone;

import eapli.framework.actions.Action;

public class EditMaintenanceTypeAction implements Action {

    @Override
    public boolean execute() {
        return new EditMaintenanceTypeUI().show();
    }
}
