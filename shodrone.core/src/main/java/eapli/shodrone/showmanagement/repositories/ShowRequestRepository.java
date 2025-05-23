package eapli.shodrone.showmanagement.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import eapli.shodrone.customermanagement.domain.Customer;
import eapli.shodrone.showmanagement.domain.entities.ShowRequest;

import java.util.List;

public interface ShowRequestRepository extends DomainRepository<Long, ShowRequest> {
    List<ShowRequest> findByCustomer(Customer customer);
}