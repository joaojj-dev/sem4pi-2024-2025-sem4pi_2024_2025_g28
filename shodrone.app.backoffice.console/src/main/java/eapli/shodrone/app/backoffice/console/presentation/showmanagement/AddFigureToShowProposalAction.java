package eapli.shodrone.app.backoffice.console.presentation.showmanagement;

import eapli.framework.actions.Action;
import eapli.shodrone.persistence.impl.jpa.JpaRepositoryFactory;
import eapli.shodrone.showmanagement.application.AddFigureToShowProposalController;
import eapli.shodrone.showmanagement.application.AddFigureToShowProposalService;

public class AddFigureToShowProposalAction implements Action {

    @Override
    public boolean execute() {
        var repoFactory = new JpaRepositoryFactory();
        var figureRepo = repoFactory.figures();
        var proposalRepo = repoFactory.showProposals();

        var service = new AddFigureToShowProposalService(proposalRepo, figureRepo);
        var controller = new AddFigureToShowProposalController(service);

        return new AddFigureToShowProposalUI(controller).show();
    }
}
