package eapli.shodrone.customermanagement.application;

import eapli.shodrone.customermanagement.domain.Customer;
import eapli.shodrone.customermanagement.domain.ShowRequest;
import eapli.shodrone.customermanagement.repositories.ShowRequestRepository;
import persistence.PersistenceContext;

import java.util.ArrayList;
import java.util.List;

public class RegisterShowRequestController {

    private final ShowRequestRepository showRequestRepository = PersistenceContext.repositories().showRequests();

    public List<Customer> listAllCustomers() {
        List<Customer> customers = new ArrayList<>();
        PersistenceContext.repositories().customers().findAll().forEach(customers::add);
        return customers;
    }

    public void registerShowRequest(Customer customer, String description, int numberDrones, String duration, String place, String time) {
        ShowRequest showRequest = new ShowRequest(customer, description, numberDrones, duration, place, time);
        showRequestRepository.save(showRequest);
    }
}