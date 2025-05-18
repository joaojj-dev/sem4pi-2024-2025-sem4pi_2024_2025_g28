package eapli.shodrone.app.backoffice.console.presentation.drone;

import eapli.framework.actions.Action;

public class RemoveDroneAction implements Action {
    @Override
    public boolean execute() {
        return new RemoveDroneUI().show();
    }
}
