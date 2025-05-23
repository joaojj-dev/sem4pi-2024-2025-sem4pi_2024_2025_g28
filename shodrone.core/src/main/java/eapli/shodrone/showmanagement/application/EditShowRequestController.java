package eapli.shodrone.showmanagement.application;

import eapli.shodrone.showmanagement.domain.entities.ShowRequest;
import eapli.shodrone.showmanagement.repositories.ShowRequestRepository;
import persistence.PersistenceContext;

public class EditShowRequestController {

    private final ShowRequestRepository repository = PersistenceContext.repositories().showRequests();

    public ShowRequest findShowRequestById(Long id) {
        return repository.ofIdentity(id).orElse(null);
    }

    public void updateShowRequest(ShowRequest showRequest) {
        repository.save(showRequest);
    }
}