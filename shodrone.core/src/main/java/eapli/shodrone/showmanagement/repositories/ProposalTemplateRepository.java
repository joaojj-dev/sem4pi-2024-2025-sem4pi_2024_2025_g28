package eapli.shodrone.showmanagement.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import eapli.shodrone.showmanagement.domain.ProposalTemplate;

import java.util.List;

public interface ProposalTemplateRepository extends DomainRepository<Long, ProposalTemplate> {
    List<ProposalTemplate> findByState(String state);
}