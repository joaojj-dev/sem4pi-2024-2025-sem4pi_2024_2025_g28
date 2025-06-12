package eapli.shodrone.showmanagement.application;

import eapli.shodrone.customermanagement.domain.Customer;

import java.nio.file.Path;
import java.util.List;

public class SendShowProposalController {

    private final SendShowProposalService service = new SendShowProposalService();

    public List<Customer> listCustomers() {
        return service.listCustomers();
    }

    public List<Path> listCustomerProposals(Customer customer) {
        return service.listCustomerProposals(customer);
    }

    public void moveProposalToInbox(Path proposalFile) {
        service.moveProposalToInbox(proposalFile);
    }
}