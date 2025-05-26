package eapli.shodrone.persistence.impl.inmemory;

import eapli.framework.infrastructure.repositories.impl.inmemory.InMemoryDomainRepository;
import eapli.shodrone.showmanagement.domain.ProposalTemplate;
import eapli.shodrone.showmanagement.repositories.ProposalTemplateRepository;

import java.util.List;

public class InMemoryProposalTemplateRepository extends InMemoryDomainRepository<ProposalTemplate, Long>
        implements ProposalTemplateRepository {

    static {
        InMemoryInitializer.init();
    }

    @Override
    public ProposalTemplate save(ProposalTemplate entity) {
        return super.save(entity);
    }

    @Override
    public List<ProposalTemplate> findByState(String state) {
        return (List<ProposalTemplate>) match(e -> e.state().equals(state));
    }
}