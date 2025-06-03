package eapli.shodrone.app.backoffice.console.presentation.showmanagement;

import eapli.framework.actions.Action;
import eapli.shodrone.persistence.impl.jpa.JpaRepositoryFactory;
import eapli.shodrone.showmanagement.application.AddVideoToProposalService;

public class AddVideoToProposalAction implements Action {
    @Override
    public boolean execute() {
        var repository = new JpaRepositoryFactory().showProposals();
        var service = new AddVideoToProposalService(repository);
        return new AddVideoToProposalUI(service).show();
    }
}