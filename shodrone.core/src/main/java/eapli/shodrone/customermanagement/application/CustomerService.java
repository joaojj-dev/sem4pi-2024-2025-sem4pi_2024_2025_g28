package eapli.shodrone.customermanagement.application;

import eapli.shodrone.customermanagement.domain.*;
import eapli.shodrone.customermanagement.repositories.CustomerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Transactional
    public Customer registerCustomer(String name, String email, PhoneNumber phoneNumber,
                                     Representative representative, VatNumber vatNumber,
                                     Position position, Address address, CustomerStatus status) {
        Customer customer = new Customer();
        customer.setName(name);
        customer.setEmail(email);
        customer.setPhoneNumber(phoneNumber);
        customer.setRepresentative(representative);
        customer.setVatNumber(vatNumber);
        customer.setPosition(position);
        customer.setAddress(address);
        customer.setStatus(status);
        return customerRepository.save(customer);
    }
}