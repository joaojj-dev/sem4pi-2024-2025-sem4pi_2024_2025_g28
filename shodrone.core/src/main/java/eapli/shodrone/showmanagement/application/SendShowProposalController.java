package eapli.shodrone.showmanagement.application;

import eapli.shodrone.showmanagement.domain.entities.ShowProposal;
import eapli.shodrone.showmanagement.repositories.ShowProposalRepository;
import persistence.PersistenceContext;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class SendShowProposalController {

    private final ShowProposalRepository repository = PersistenceContext.repositories().showProposals();

    public void sendProposal(Long proposalId) {
        ShowProposal proposal = repository.ofIdentity(proposalId)
                .orElseThrow(() -> new IllegalArgumentException("Show Proposal not found"));

        String document = generateProposalDocument(proposal);

        saveToFile(proposalId, document);
    }

    private String generateProposalDocument(ShowProposal proposal) {
        return String.format("Proposal for Show: %s\nDate: %s\nTime: %s\nVideo Link: %s",
                proposal.showRequest().description(),
                proposal.date(),
                proposal.time(),
                "http://example.com/video-preview");
    }

    private void saveToFile(Long proposalId, String document) {
        String fileName = String.format("shodrone.core/src/main/customerInbox/showproposal_%d.txt", proposalId);
        File file = new File(fileName);

        try (FileWriter writer = new FileWriter(file)) {
            writer.write(document);
            System.out.println("Show Proposal sent successfully!");
        } catch (IOException e) {
            throw new RuntimeException("Error saving the proposal file: " + e.getMessage(), e);
        }
    }
}