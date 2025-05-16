package eapli.shodrone.persistence.impl.jpa;

import eapli.shodrone.customermanagement.domain.ShowRequest;
import eapli.shodrone.customermanagement.repositories.ShowRequestRepository;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;

import jakarta.persistence.TypedQuery;
import java.util.List;

public class JpaShowRequestRepository extends JpaAutoTxRepository<ShowRequest, Long, Long> implements ShowRequestRepository {

    public JpaShowRequestRepository(final String persistenceUnitName) {
        super(persistenceUnitName, null);
    }

    @Override
    public List<ShowRequest> findByCustomerVatNumber(String vatNumber) {
        final TypedQuery<ShowRequest> query = entityManager().createQuery(
                "SELECT sr FROM ShowRequest sr WHERE sr.customer.vatNumber = :vatNumber", ShowRequest.class);
        query.setParameter("vatNumber", vatNumber);
        return query.getResultList();
    }
}