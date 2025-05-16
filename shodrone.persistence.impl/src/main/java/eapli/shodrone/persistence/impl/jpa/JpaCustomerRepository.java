package eapli.shodrone.persistence.impl.jpa;

import eapli.shodrone.Application;
import eapli.shodrone.customermanagement.domain.Customer;
import eapli.shodrone.customermanagement.domain.VatNumber;
import eapli.shodrone.customermanagement.repositories.CustomerRepository;
import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import jakarta.persistence.TypedQuery;
import java.util.List;


public class JpaCustomerRepository extends JpaAutoTxRepository<Customer, VatNumber, VatNumber> implements CustomerRepository {

    public JpaCustomerRepository(final TransactionalContext autoTx) {
        super(autoTx, "id");
    }

    public JpaCustomerRepository(final String puname) {
        super(puname, Application.settings().getExtendedPersistenceProperties(), "id");
    }

    @Override
    public boolean checkVatNumber(VatNumber vatNumber) {
        final TypedQuery<Long> query = entityManager().createQuery(
                "SELECT COUNT(c) FROM Customer c WHERE c.vatNumber = :vatNumber", Long.class);
        query.setParameter("vatNumber", vatNumber);
        return query.getSingleResult() > 0;
    }

    @Override
    public List<Customer> findAll() {
        final TypedQuery<Customer> query = entityManager().createQuery(
                "SELECT c FROM Customer c", Customer.class);
        return query.getResultList();
    }
}
