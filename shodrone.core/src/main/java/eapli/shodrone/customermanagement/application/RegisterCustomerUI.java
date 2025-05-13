package eapli.shodrone.customermanagement.application;

import eapli.framework.io.util.Console;
import eapli.shodrone.customermanagement.domain.CustomerStatus;

public class RegisterCustomerUI {

    private final RegisterCustomerAction action;

    public RegisterCustomerUI(RegisterCustomerAction action) {
        this.action = action;
    }

    public boolean show() {
        System.out.println("\n--- Register Customer ---");

        final String name = Console.readLine("Name:");
        final String email = Console.readLine("Email:");
        final String phone = Console.readLine("Phone Number:");
        final String vat = Console.readLine("VAT Number:");
        final String street = Console.readLine("Street:");
        final String city = Console.readLine("City:");
        final String zipCode = Console.readLine("Post Code:");
        final String country = Console.readLine("Country:");
        final String position = Console.readLine("Role:");
        final String representativeName = Console.readLine("Representative Email:");

        System.out.println("\nAvailable Status:");
        for (CustomerStatus status : CustomerStatus.values()) {
            System.out.println("- " + status.name());
        }
        final String statusInput = Console.readLine("Choose Status:");

        try {
            CustomerStatus status = CustomerStatus.valueOf(statusInput.toUpperCase());
            if (status == null) {
                throw new IllegalArgumentException("Invalid status selected!");
            }
            action.execute(name, email, phone, vat, street, city, zipCode, country, position, representativeName, status);
            System.out.println("Customer registered successfully!");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid status selected!");
        } catch (Exception e) {
            System.out.println("Error registering customer: " + e.getMessage());
        }

        return false;
    }
}