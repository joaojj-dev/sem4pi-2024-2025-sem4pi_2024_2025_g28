package eapli.shodrone.app.backoffice.console.presentation.authz.figure;

import eapli.framework.actions.Action;

public class SearchFigureAction implements Action {
    @Override
    public boolean execute() {
        return new SearchFigureUI().show();
    }
}