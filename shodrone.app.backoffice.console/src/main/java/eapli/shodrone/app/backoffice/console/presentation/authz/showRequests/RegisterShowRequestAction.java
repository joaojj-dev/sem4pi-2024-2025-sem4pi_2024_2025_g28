package eapli.shodrone.app.backoffice.console.presentation.authz.showRequests;

import eapli.framework.actions.Action;

public class RegisterShowRequestAction implements Action {

    @Override
    public boolean execute() {
        return new RegisterShowRequestUI().show();
    }
}