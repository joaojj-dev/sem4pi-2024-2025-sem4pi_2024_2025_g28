package eapli.shodrone.app.backoffice.console.presentation.showmanagement;

import eapli.framework.actions.Action;

public class RegisterShowProposalAction implements Action {

    @Override
    public boolean execute() {
        return new RegisterShowProposalUI().show();
    }
}