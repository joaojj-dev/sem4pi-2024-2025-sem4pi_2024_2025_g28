package eapli.shodrone.persistence.impl.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import eapli.shodrone.showmanagement.domain.ProposalTemplate;
import eapli.shodrone.showmanagement.repositories.ProposalTemplateRepository;

import java.util.List;

public class JpaProposalTemplateRepository extends JpaAutoTxRepository<ProposalTemplate, Long, Long>
        implements ProposalTemplateRepository {

    public JpaProposalTemplateRepository(final TransactionalContext autoTx) {
        super(autoTx, null);
    }

    public JpaProposalTemplateRepository(final String persistenceUnitName) {
        super(persistenceUnitName, null);
    }
}