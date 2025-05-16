package eapli.shodrone.app.backoffice.console.presentation.customermanagement;

import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.customermanagement.application.RegisterCustomerController;
import eapli.shodrone.customermanagement.domain.Customer;

public class RegisterCustomerUI extends AbstractUI {

    private final RegisterCustomerController controller = new RegisterCustomerController();

    @Override
    protected boolean doShow() {

        final String name = Console.readLine("Name");
        final String vatNumber = Console.readLine("Vat Number");
        final String street = Console.readLine("Street");
        final String zipCode = Console.readLine("Zip Code");
        final String phoneNumber = Console.readLine("Phone Number");

        try {
            Customer customer = this.controller.registerCustomer(name, vatNumber, street, zipCode, phoneNumber);
        } catch (final IntegrityViolationException | ConcurrencyException e) {
            System.out.println("That vatNumber is already in use.");
        }

        return false;
    }

    @Override
    public String headline() {
        return "Register Customer";
    }
}