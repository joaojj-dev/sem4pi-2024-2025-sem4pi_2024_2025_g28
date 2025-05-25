package eapli.shodrone.showmanagement.application;

import eapli.shodrone.showmanagement.domain.entities.ShowProposal;
import eapli.shodrone.showmanagement.domain.entities.ShowRequest;
import eapli.shodrone.showmanagement.domain.valueObjects.Date;
import eapli.shodrone.showmanagement.domain.valueObjects.Time;
import eapli.shodrone.showmanagement.domain.valueObjects.ShowProposalStatus;
import eapli.shodrone.showmanagement.repositories.ShowProposalRepository;
import eapli.shodrone.showmanagement.repositories.ShowRequestRepository;
import persistence.PersistenceContext;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class RegisterShowProposalController {

    private final ShowProposalRepository showProposalRepository = PersistenceContext.repositories().showProposals();
    private final ShowRequestRepository showRequestRepository = PersistenceContext.repositories().showRequests();

    public List<ShowRequest> listAllShowRequests() {
        List<ShowRequest> showRequests = new ArrayList<>();
        showRequestRepository.findAll().forEach(showRequests::add);
        return showRequests;
    }

    public void registerShowProposal(LocalDate date, LocalTime time, ShowProposalStatus status, ShowRequest showRequest, int totalDrones) {
        ShowProposal showProposal = new ShowProposal(date, time, status, showRequest, totalDrones);
        showProposalRepository.save(showProposal);
    }
}