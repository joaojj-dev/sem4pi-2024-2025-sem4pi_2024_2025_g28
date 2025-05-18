package eapli.shodrone.app.backoffice.console.presentation.drone;

import eapli.framework.actions.Action;

public class AddDroneModelAction implements Action {

    @Override
    public boolean execute() {
        return new AddDroneModelUI().show();
    }
}
