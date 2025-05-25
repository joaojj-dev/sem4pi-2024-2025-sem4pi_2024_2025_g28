package eapli.shodrone.app.backoffice.console.presentation.showmanagement;

import eapli.framework.actions.Action;

public class SendShowProposalAction implements Action {

    @Override
    public boolean execute() {
        return new SendShowProposalUI().show();
    }
}