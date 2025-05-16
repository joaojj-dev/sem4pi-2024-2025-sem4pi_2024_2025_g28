package eapli.shodrone.app.backoffice.console.presentation.authz.showRequests;

import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.io.util.Console;
import eapli.shodrone.customermanagement.application.RegisterShowRequestController;
import eapli.shodrone.customermanagement.domain.Customer;

import java.util.List;

public class RegisterShowRequestUI extends AbstractUI {

    private final RegisterShowRequestController controller = new RegisterShowRequestController();

    @Override
    protected boolean doShow() {
        System.out.println("Registering a new Show Request...");

        // Listar clientes para seleção
        List<Customer> customers = controller.listAllCustomers();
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

        // Capturar os dados do Show Request
        final String description = Console.readLine("Description:");
        final int numberDrones = Console.readInteger("Number of Drones:");
        final String duration = Console.readLine("Duration (e.g., 2h30m):");
        final String place = Console.readLine("Place:");
        final String time = Console.readLine("Time (e.g., 14:00):");

        try {
            controller.registerShowRequest(selectedCustomer, description, numberDrones, duration, place, time);
            System.out.println("Show Request registered successfully!");
        } catch (Exception e) {
            System.out.println("Error registering Show Request: " + e.getMessage());
        }

        return true;
    }

    @Override
    public String headline() {
        return "Register Show Request";
    }
}