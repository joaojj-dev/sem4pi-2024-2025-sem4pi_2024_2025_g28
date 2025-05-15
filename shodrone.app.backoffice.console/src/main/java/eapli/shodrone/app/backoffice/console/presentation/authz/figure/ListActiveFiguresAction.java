package eapli.shodrone.app.backoffice.console.presentation.authz.figure;

import eapli.framework.actions.Action;

public class ListActiveFiguresAction implements Action {
    @Override
    public boolean execute() {
        return new ListActiveFiguresUI().show();
    }
}