package eapli.shodrone.app.backoffice.console.presentation.showmanagement;

import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.io.util.Console;
import eapli.shodrone.showmanagement.application.RegisterShowRequestController;
import eapli.shodrone.customermanagement.domain.Customer;
import eapli.shodrone.showmanagement.domain.valueObjects.Description;
import eapli.shodrone.showmanagement.domain.valueObjects.NumberDrones;
import eapli.shodrone.showmanagement.domain.valueObjects.Duration;
import eapli.shodrone.showmanagement.domain.valueObjects.Place;
import eapli.shodrone.showmanagement.domain.valueObjects.Time;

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
        final String descriptionInput = Console.readLine("Description:");
        final Description description = new Description(descriptionInput);

        NumberDrones numberDrones = null;
        while (numberDrones == null) {
            try {
                final int numberDronesInput = Console.readInteger("Number of Drones:");
                numberDrones = new NumberDrones(numberDronesInput);
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid number of drones. It cannot be negative. Please try again.");
            }
        }

        Duration duration = null;
        while (duration == null) {
            try {
                final String durationInput = Console.readLine("Duration (HH:mm):");
                String[] durationParts = durationInput.split(":");
                int durationHours = Integer.parseInt(durationParts[0]);
                int durationMinutes = Integer.parseInt(durationParts[1]);
                duration = new Duration(durationHours, durationMinutes);
            } catch (Exception e) {
                System.out.println("Invalid duration format. Please use HH:mm.");
            }
        }

        final String placeInput = Console.readLine("Place:");
        final Place place = new Place(placeInput);

        Time time = null;
        while (time == null) {
            try {
                final String timeInput = Console.readLine("Time (HH:mm):");
                String[] timeParts = timeInput.split(":");
                int timeHours = Integer.parseInt(timeParts[0]);
                int timeMinutes = Integer.parseInt(timeParts[1]);
                time = new Time(timeHours, timeMinutes);
            } catch (Exception e) {
                System.out.println("Invalid time format. Please use HH:mm.");
            }
        }

        try {
            controller.registerShowRequest(
                    selectedCustomer,
                    description.description(),
                    numberDrones.numberDrones(),
                    duration.toString(),
                    time.toString(),
                    place.place()
            );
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