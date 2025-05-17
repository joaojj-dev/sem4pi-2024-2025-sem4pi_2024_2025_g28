package eapli.shodrone.figuremanagement.application;

import eapli.shodrone.customermanagement.domain.Customer;
import eapli.shodrone.customermanagement.repositories.CustomerRepository;
import persistence.PersistenceContext;

import java.util.List;
import java.util.stream.Collectors;

public class ListCustomersController {

    private final CustomerRepository customerRepository = PersistenceContext.repositories().customers();

    public List<Customer> listActiveCustomers() {
        return customerRepository.findAll()
                .stream()
                .filter(c -> c.status() != null && "CREATED".equalsIgnoreCase(c.status().toString()))
                .collect(Collectors.toList());
    }
}