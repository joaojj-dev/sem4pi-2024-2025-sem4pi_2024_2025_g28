package eapli.shodrone.app.backoffice.console.presentation.showmanagement;

import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.io.util.Console;
import eapli.shodrone.showmanagement.application.SendShowProposalController;

public class SendShowProposalUI extends AbstractUI {

    private final SendShowProposalController controller = new SendShowProposalController();

    @Override
    protected boolean doShow() {
        final Long proposalId = Console.readLong("Enter the Show Proposal ID:");

        try {
            controller.sendProposal(proposalId);
        } catch (Exception e) {
            System.out.println("Error sending Show Proposal: " + e.getMessage());
        }

        return true;
    }

    @Override
    public String headline() {
        return "Send Show Proposal";
    }
}