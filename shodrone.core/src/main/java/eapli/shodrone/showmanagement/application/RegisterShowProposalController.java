package eapli.shodrone.showmanagement.application;

import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.shodrone.showmanagement.domain.entities.ShowProposal;
import eapli.shodrone.showmanagement.domain.entities.ShowRequest;
import eapli.shodrone.showmanagement.domain.valueObjects.ShowProposalStatus;
import eapli.shodrone.showmanagement.repositories.ShowProposalRepository;
import eapli.shodrone.showmanagement.repositories.ShowRequestRepository;
import eapli.shodrone.dronemanagement.domain.Drone;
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

    public ShowProposal registerShowProposal(LocalDate date, LocalTime time, ShowProposalStatus status, ShowRequest showRequest, List<Drone> drones) {
        String collaboratorName = getCurrentCollaboratorName();
        if (drones == null || drones.isEmpty()) {
            throw new IllegalArgumentException("A lista de drones não pode ser nula ou vazia.");
        }
        ShowProposal showProposal = new ShowProposal(date, time, status, showRequest, drones, collaboratorName);
        showProposalRepository.save(showProposal);
        return showProposal;
    }

    private String getCurrentCollaboratorName() {
        SystemUser currentUser = AuthzRegistry.authorizationService().session()
                .orElseThrow(() -> new IllegalStateException("No authenticated user"))
                .authenticatedUser();
        return currentUser.name().toString();
    }
}