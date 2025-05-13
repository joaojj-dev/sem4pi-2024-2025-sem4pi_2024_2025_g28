package eapli.shodrone.customermanagement.application;

import eapli.framework.actions.Action;
import eapli.shodrone.customermanagement.domain.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class RegisterCustomerAction implements Action {

    private final CustomerService customerService;

    @Autowired
    public RegisterCustomerAction(CustomerService customerService) {
        this.customerService = customerService;
    }

    public void execute(String name, String email, String phone, String vat, String street, String city,
                        String zipCode, String country, String role, String representativeEmail, CustomerStatus status) {
        PhoneNumber phoneNumber = new PhoneNumber(phone);
        VatNumber vatNumber = new VatNumber(vat);
        Address address = new Address(street, city, zipCode, country);
        Position position = new Position(role);
        Representative representative = new Representative(representativeEmail);

        customerService.registerCustomer(name, email, phoneNumber, representative, vatNumber, position, address, status);
    }

    @Override
    public boolean execute() {
        return false;
    }
}