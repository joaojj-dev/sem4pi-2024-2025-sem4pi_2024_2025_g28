package eapli.shodrone.showmanagement.application;

import eapli.shodrone.figuremanagement.domain.Figure;
import eapli.shodrone.figuremanagement.repositories.FigureRepository;
import eapli.shodrone.showmanagement.domain.entities.SequenceOfFigures;
import eapli.shodrone.showmanagement.domain.entities.ShowProposal;
import eapli.shodrone.showmanagement.domain.valueObjects.Sequence;
import eapli.shodrone.showmanagement.repositories.ShowProposalRepository;

import java.util.ArrayList;
import java.util.List;

public class AddFigureToShowProposalService {
    private final ShowProposalRepository showProposalRepo;
    private final FigureRepository figureRepo;

    public AddFigureToShowProposalService(ShowProposalRepository showProposalRepo, FigureRepository figureRepo) {
        this.showProposalRepo = showProposalRepo;
        this.figureRepo = figureRepo;
    }

    public void addFigureToProposal(Long proposalId, Long figureId) {
        ShowProposal proposal = showProposalRepo.ofIdentity(proposalId)
                .orElseThrow(() -> new IllegalArgumentException("Proposta não encontrada"));
        Figure figure = figureRepo.ofIdentity(figureId)
                .orElseThrow(() -> new IllegalArgumentException("Figura não encontrada"));

        // Verifica se a última figura é igual à que se pretende adicionar
        List<SequenceOfFigures> sequences = proposal.sequencesOfFigures();
        if (!sequences.isEmpty()) {
            SequenceOfFigures last = sequences.get(sequences.size() - 1);
            if (last.figures().get(last.figures().size() - 1).id().equals(figureId)) {
                throw new IllegalArgumentException("Não pode adicionar a mesma figura em posições consecutivas.");
            }
        }

        // Cria nova sequência (podes adaptar o Sequence conforme necessário)
        Sequence sequence = new Sequence(String.valueOf(sequences.size() + 1));        List<Figure> figures = new ArrayList<>();
        figures.add(figure);
        SequenceOfFigures newSequence = new SequenceOfFigures(sequence, proposal, figures);

        sequences.add(newSequence);
        showProposalRepo.save(proposal);
    }
}