package eapli.shodrone.customermanagement.repositories;

import eapli.shodrone.customermanagement.domain.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

}