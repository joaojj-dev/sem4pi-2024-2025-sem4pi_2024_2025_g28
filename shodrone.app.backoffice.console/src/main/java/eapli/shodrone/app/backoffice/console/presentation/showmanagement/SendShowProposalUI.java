package eapli.shodrone.app.backoffice.console.presentation.showmanagement;

import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.io.util.Console;
import eapli.shodrone.customermanagement.domain.Customer;
import eapli.shodrone.showmanagement.application.SendShowProposalController;

import java.nio.file.Path;
import java.util.List;

public class SendShowProposalUI extends AbstractUI {

    private final SendShowProposalController controller = new SendShowProposalController();

    @Override
    protected boolean doShow() {
        List<Customer> customers = controller.listCustomers();
        if (customers.isEmpty()) {
            System.out.println("There is no registered customers.");
            return false;
        }
        System.out.println("Available customers:");
        for (int i = 0; i < customers.size(); i++) {
            Customer c = customers.get(i);
            System.out.printf("%d - %s (VAT: %s)\n", i + 1, c.name(), c.vatNumber());
        }
        int custIdx = Console.readInteger("Select the customer (by number):") - 1;
        if (custIdx < 0 || custIdx >= customers.size()) {
            System.out.println("Invalid option.");
            return false;
        }
        Customer selectedCustomer = customers.get(custIdx);

        List<Path> validFiles = controller.listCustomerProposals(selectedCustomer);
        if (validFiles.isEmpty()) {
            System.out.println("No show proposals for the selected customer.");
            return false;
        }

        System.out.println("Available proposals for selected customer:");
        for (int i = 0; i < validFiles.size(); i++) {
            System.out.printf("%d - %s\n", i + 1, validFiles.get(i).getFileName());
        }
        int fileIdx = Console.readInteger("Select file (by number):") - 1;
        if (fileIdx < 0 || fileIdx >= validFiles.size()) {
            System.out.println("Invalid option.");
            return false;
        }
        Path selectedFile = validFiles.get(fileIdx);

        try {
            controller.moveProposalToInbox(selectedFile);
            System.out.println("Proposal sent successfully to client!");
        } catch (Exception e) {
            System.out.println("Error moving file: " + e.getMessage());
            return false;
        }

        return true;
    }

    @Override
    public String headline() {
        return "Send Show Proposal to Customer";
    }
}