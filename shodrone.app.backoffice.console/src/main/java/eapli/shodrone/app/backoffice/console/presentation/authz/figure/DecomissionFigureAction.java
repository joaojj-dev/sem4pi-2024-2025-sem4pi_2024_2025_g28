package eapli.shodrone.app.backoffice.console.presentation.authz.figure;

import eapli.framework.actions.Action;

public class DecomissionFigureAction implements Action{
    @Override
    public boolean execute() {
        return new DecommissionFigureUI().show();
    }
}
