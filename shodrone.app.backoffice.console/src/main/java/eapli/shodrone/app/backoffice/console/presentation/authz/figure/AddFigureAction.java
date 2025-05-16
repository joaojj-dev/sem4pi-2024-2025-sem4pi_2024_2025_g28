package eapli.shodrone.app.backoffice.console.presentation.authz.figure;

import eapli.framework.actions.Action;

public class AddFigureAction implements Action {

    @Override
    public boolean execute() {
        return new eapli.shodrone.app.backoffice.console.presentation.authz.figure.AddFigureUI().show();
    }
}