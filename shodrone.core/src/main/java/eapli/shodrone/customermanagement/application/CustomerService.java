package eapli.shodrone.customermanagement.application;

import eapli.framework.general.domain.model.Designation;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.shodrone.customermanagement.domain.*;
import eapli.shodrone.customermanagement.repositories.CustomerRepository;
import org.springframework.stereotype.Service;
import persistence.PersistenceContext;
import usermanagement.domain.ShodroneRoles;

@Service
public class CustomerService {
    private final AuthorizationService authz;
    private final CustomerRepository customerRepository;

    public CustomerService() {
        this.authz = AuthzRegistry.authorizationService();
        this.customerRepository = PersistenceContext.repositories().customers();
    }

    public Customer registerCustomer(final String name, final String vatNumber, final String street,
                                     final String zipCode, final String phoneNumber) {

        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_MANAGER, ShodroneRoles.CRM_COLLABORATOR);


        System.out.println("Registering customer...");
        System.out.println("Name: " + name);
        System.out.println("Vat Number: " + vatNumber);
        System.out.println("Street: " + street);
        System.out.println("Zip Code: " + zipCode);
        System.out.println("Phone Number: " + phoneNumber);

        return customerRepository.save(new Customer(Designation.valueOf(name),VatNumber.valueOf(vatNumber),
                Address.valueOf(street, zipCode), CustomerStatus.valueOf("CREATED"), PhoneNumber.valueOf(phoneNumber)));
    }
}