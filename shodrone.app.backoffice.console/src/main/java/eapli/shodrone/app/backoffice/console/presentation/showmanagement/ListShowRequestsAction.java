package eapli.shodrone.app.backoffice.console.presentation.showmanagement;

import eapli.framework.actions.Action;

public class ListShowRequestsAction implements Action {

    @Override
    public boolean execute() {
        return new ListShowRequestsUI().show();
    }
}