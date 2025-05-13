package eapli.shodrone.customermanagement.application;

import eapli.shodrone.customermanagement.domain.Customer;

public class RegisterCustomerController {

    private final CustomerService customerService = new CustomerService();

    public Customer registerCustomer(final String name, final String vatNumber,
                                     final String street, final String zipCode, final String phoneNumber) {

        return customerService.registerCustomer(name, vatNumber, street, zipCode, phoneNumber);

    }

}