package eapli.shodrone.customermanagement.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import eapli.shodrone.customermanagement.domain.Customer;
import eapli.shodrone.customermanagement.domain.ShowRequest;
import eapli.shodrone.customermanagement.domain.VatNumber;

import java.util.List;

public interface ShowRequestRepository extends DomainRepository<Long, ShowRequest> {
    List<ShowRequest> findByCustomer(Customer customer);
}