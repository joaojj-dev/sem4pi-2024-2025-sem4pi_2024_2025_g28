package eapli.shodrone.customermanagement.application;

import eapli.framework.domain.repositories.DomainRepository;
import eapli.shodrone.customermanagement.domain.ShowRequest;
import eapli.shodrone.customermanagement.repositories.CustomerRepository;
import eapli.shodrone.customermanagement.repositories.ShowRequestRepository;
import eapli.shodrone.customermanagement.domain.Customer;

import persistence.PersistenceContext;

import java.util.List;

public class ListShowRequestsController {

    private final ShowRequestRepository showRequestRepository = PersistenceContext.repositories().showRequests();
    private final CustomerRepository customerRepository = PersistenceContext.repositories().customers();

    public List<ShowRequest> listShowRequestsByCustomer(Customer customer) {
        return showRequestRepository.findByCustomer(customer);
    }

    public List<eapli.shodrone.customermanagement.domain.Customer> listAllCustomers() {
        return customerRepository.findAll();
    }
}