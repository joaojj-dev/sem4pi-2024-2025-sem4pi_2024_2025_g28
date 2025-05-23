package eapli.shodrone.persistence.impl.jpa;

import eapli.shodrone.showmanagement.domain.entities.ShowRequest;
import eapli.shodrone.showmanagement.repositories.ShowRequestRepository;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import eapli.shodrone.customermanagement.domain.Customer;
import jakarta.persistence.TypedQuery;
import java.util.List;
import java.util.Optional;

public class JpaShowRequestRepository extends JpaAutoTxRepository<ShowRequest, Long, Long> implements ShowRequestRepository {

    public JpaShowRequestRepository(final String persistenceUnitName) {
        super(persistenceUnitName, null);
    }

    @Override
    public List<ShowRequest> findByCustomer(Customer customer) {
        final TypedQuery<ShowRequest> query = entityManager().createQuery(
                "SELECT sr FROM ShowRequest sr WHERE sr.customer = :customer", ShowRequest.class);
        query.setParameter("customer", customer);
        return query.getResultList();
    }

    @Override
    public Optional<ShowRequest> ofIdentity(Long id) {
        final TypedQuery<ShowRequest> query = entityManager().createQuery(
                "SELECT sr FROM ShowRequest sr WHERE sr.id = :id", ShowRequest.class);
        query.setParameter("id", id);
        return query.getResultStream().findFirst();
    }
}