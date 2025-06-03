package eapli.shodrone.showmanagement.application;

import eapli.shodrone.showmanagement.domain.entities.ShowProposal;
import eapli.shodrone.showmanagement.repositories.ShowProposalRepository;

import java.util.List;

public class AddVideoToProposalService {
    private final ShowProposalRepository repository;

    public AddVideoToProposalService(ShowProposalRepository repository) {
        this.repository = repository;
    }

    public void addVideoToProposal(Long proposalId, String videoLink) {
        ShowProposal proposal = repository.ofIdentity(proposalId)
                .orElseThrow(() -> new IllegalArgumentException("Proposal not found"));

        proposal.addVideoLink(videoLink);
        repository.save(proposal);
    }

    public List<ShowProposal> listAllProposals() {
        return (List<ShowProposal>) repository.findAll();
    }
}