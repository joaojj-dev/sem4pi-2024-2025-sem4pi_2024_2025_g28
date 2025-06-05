
package eapli.shodrone.showmanagement.application;

import eapli.shodrone.showmanagement.domain.entities.ShowProposal;
import eapli.shodrone.figuremanagement.domain.Figure;
import eapli.shodrone.showmanagement.repositories.ShowProposalRepository;
import eapli.shodrone.figuremanagement.repositories.FigureRepository;
import persistence.PersistenceContext;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

public class AddFigureToShowProposalController {
    private final AddFigureToShowProposalService service;
    private final ShowProposalRepository showProposalRepo = PersistenceContext.repositories().showProposals();
    private final FigureRepository figureRepo = PersistenceContext.repositories().figures();

    public AddFigureToShowProposalController(AddFigureToShowProposalService service) {
        this.service = service;
    }

    public void addFigure(Long proposalId, Long figureId) {
        service.addFigureToProposal(proposalId, figureId);
    }

    public List<ShowProposal> listShowProposals() {
        return StreamSupport.stream(showProposalRepo.findAll().spliterator(), false)
                .collect(Collectors.toList());
    }

    public List<Figure> listFigures() {
        return StreamSupport.stream(figureRepo.findAll().spliterator(), false)
                .collect(Collectors.toList());
    }
}