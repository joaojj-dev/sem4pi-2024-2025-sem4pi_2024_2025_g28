package eapli.shodrone.customermanagement.application;

import eapli.shodrone.customermanagement.domain.ShowRequest;
import eapli.shodrone.customermanagement.repositories.ShowRequestRepository;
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