package eapli.shodrone.app.backoffice.console.presentation.showmanagement;

import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.io.util.Console;
import eapli.shodrone.showmanagement.application.AddVideoToProposalService;
import eapli.shodrone.showmanagement.domain.entities.ShowProposal;

import java.util.List;

public class AddVideoToProposalUI extends AbstractUI {
    private final AddVideoToProposalService service;

    public AddVideoToProposalUI(AddVideoToProposalService service) {
        this.service = service;
    }

    @Override
    protected boolean doShow() {
        List<ShowProposal> proposals = service.listAllProposals();
        if (proposals.isEmpty()) {
            System.out.println("No Show Proposals available.");
            return false;
        }

        System.out.println("Available Show Proposals:");
        for (int i = 0; i < proposals.size(); i++) {
            ShowProposal proposal = proposals.get(i);
            System.out.printf("[%d] ID: %d | Date: %s | Status: %s%n", i + 1, proposal.identity(), proposal.date(), proposal.status());
        }

        final int proposalIndex = Console.readInteger("Select the number of the Show Proposal:") - 1;

        if (proposalIndex < 0 || proposalIndex >= proposals.size()) {
            System.out.println("Invalid selection.");
            return false;
        }

        ShowProposal selectedProposal = proposals.get(proposalIndex);

        final String videoLink = Console.readLine("Enter video link:");

        try {
            service.addVideoToProposal(selectedProposal.identity(), videoLink);
            System.out.println("Video link added successfully!");
        } catch (Exception e) {
            System.out.println("Error adding video link: " + e.getMessage());
        }

        return true;
    }

    @Override
    public String headline() {
        return "Add Video to Show Proposal";
    }
}