package eapli.shodrone.persistence.impl.inmemory;

import eapli.framework.infrastructure.repositories.impl.inmemory.InMemoryDomainRepository;
import eapli.shodrone.customermanagement.domain.Customer;
import eapli.shodrone.customermanagement.domain.VatNumber;
import eapli.shodrone.customermanagement.repositories.CustomerRepository;
import java.util.*;


public class InMemoryCustomerRepository extends InMemoryDomainRepository<Customer, VatNumber> implements CustomerRepository {

    static {
        InMemoryInitializer.init();
    }

    @Override
    public boolean checkVatNumber(VatNumber vatNumber) {
        return findById(vatNumber).isPresent();
    }

    @Override
    public List<Customer> findAll() {
        return new ArrayList<>(data().values());
    }
}
