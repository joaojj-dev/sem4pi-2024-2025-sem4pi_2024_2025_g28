package eapli.shodrone.app.backoffice.console.presentation.authz.showRequests;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.customermanagement.domain.Customer;
import eapli.shodrone.customermanagement.domain.ShowRequest;
import eapli.shodrone.customermanagement.repositories.CustomerRepository;
import eapli.shodrone.customermanagement.repositories.ShowRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

public class ListShowRequestsUI extends AbstractUI {

    @Autowired
    private ShowRequestRepository showRequestRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Override
    protected boolean doShow() {
        System.out.println("Listing Show Requests for a Client...");

        // Listar clientes com IDs visuais
        List<Customer> customers = (List<Customer>) customerRepository.findAll();
        if (customers.isEmpty()) {
            System.out.println("No customers available.");
            return false;
        }

        System.out.println("Available Customers:");
        for (int i = 0; i < customers.size(); i++) {
            Customer customer = customers.get(i);
            System.out.printf("[%d] Name: %s, VAT: %s%n", i + 1, customer.name(), customer.vatNumber());
        }

        final int customerIndex = Console.readInteger("Enter the number of the Customer:") - 1;

        if (customerIndex < 0 || customerIndex >= customers.size()) {
            System.out.println("Invalid selection.");
            return false;
        }

        Customer selectedCustomer = customers.get(customerIndex);

        // Buscar Show Requests do cliente selecionado
        List<ShowRequest> showRequests = showRequestRepository.findByCustomerVatNumber(selectedCustomer.vatNumber().toString());

        if (showRequests.isEmpty()) {
            System.out.println("No Show Requests found for the selected Customer.");
        } else {
            System.out.println("Available Show Requests:");
            for (ShowRequest request : showRequests) {
                System.out.printf("ID: %d, Place: %s, Time: %s, Drones: %d, Duration: %s, Description: %s, Status: %s%n",
                        request.id(), request.place(), request.time(), request.numberDrones(),
                        request.duration(), request.description(), request.status());
            }

            final Long selectedId = Console.readLong("Enter the ID of the Show Request to edit (or 0 to cancel):");
            if (selectedId != 0) {
                editShowRequest(selectedId);
            }
        }

        return true;
    }

    private void editShowRequest(Long showRequestId) {
        System.out.printf("Editing Show Request with ID: %d...%n", showRequestId);
    }

    @Override
    public String headline() {
        return "List and Edit Show Requests";
    }
}