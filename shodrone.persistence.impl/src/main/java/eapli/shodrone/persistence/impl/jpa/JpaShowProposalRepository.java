package eapli.shodrone.persistence.impl.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import eapli.shodrone.showmanagement.domain.entities.ShowProposal;
import eapli.shodrone.showmanagement.domain.entities.ShowRequest;
import eapli.shodrone.showmanagement.repositories.ShowProposalRepository;
import jakarta.persistence.TypedQuery;

import java.util.List;
import java.util.Optional;

public class JpaShowProposalRepository extends JpaAutoTxRepository<ShowProposal, Long, Long> implements ShowProposalRepository {

    public JpaShowProposalRepository(final TransactionalContext autoTx) {
        super(autoTx, null);
    }

    public JpaShowProposalRepository(final String persistenceUnitName) {
        super(persistenceUnitName, null);
    }

    @Override
    public Optional<ShowProposal> ofIdentity(Long id) {
        final TypedQuery<ShowProposal> query = entityManager().createQuery(
                "SELECT sp FROM ShowProposal sp WHERE sp.id = :id", ShowProposal.class);
        query.setParameter("id", id);
        return query.getResultStream().findFirst();
    }

    @Override
    public List<ShowProposal> findAll() {
        final TypedQuery<ShowProposal> query = entityManager().createQuery(
                "SELECT sp FROM ShowProposal sp", ShowProposal.class);
        return query.getResultList();
    }

    @Override
    public List<ShowProposal> findByShowRequest(ShowRequest showRequest) {
        final TypedQuery<ShowProposal> query = entityManager().createQuery(
                "SELECT sp FROM ShowProposal sp WHERE sp.showRequest = :showRequest", ShowProposal.class);
        query.setParameter("showRequest", showRequest);
        return query.getResultList();
    }
}