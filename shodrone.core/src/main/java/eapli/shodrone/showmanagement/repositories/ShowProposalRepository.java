package eapli.shodrone.showmanagement.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import eapli.shodrone.showmanagement.domain.entities.ShowProposal;
import eapli.shodrone.showmanagement.domain.entities.ShowRequest;

import java.util.List;

public interface ShowProposalRepository extends DomainRepository<Long, ShowProposal> {
    List<ShowProposal> findByShowRequest(ShowRequest showRequest);
}