package eapli.shodrone.customermanagement.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import eapli.shodrone.customermanagement.domain.Customer;
import eapli.shodrone.customermanagement.domain.VatNumber;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.List;


public interface CustomerRepository extends DomainRepository<VatNumber, Customer> {
    boolean checkVatNumber(VatNumber vatNumber);
    List<Customer> findAll(); // Adicionado
}
