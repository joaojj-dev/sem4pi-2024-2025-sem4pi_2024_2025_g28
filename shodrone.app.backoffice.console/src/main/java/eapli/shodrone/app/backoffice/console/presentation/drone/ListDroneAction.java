package eapli.shodrone.app.backoffice.console.presentation.drone;

import eapli.framework.actions.Action;

public class ListDroneAction implements Action {

    @Override
    public boolean execute() {
        return new ListDroneUI().show();
    }
}
