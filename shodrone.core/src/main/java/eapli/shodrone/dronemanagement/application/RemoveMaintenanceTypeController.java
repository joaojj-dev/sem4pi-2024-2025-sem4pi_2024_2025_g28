package eapli.shodrone.dronemanagement.application;

import eapli.shodrone.dronemanagement.domain.MaintenanceType;
import eapli.shodrone.dronemanagement.repositories.MaintenanceTypeRepository;
import persistence.PersistenceContext;

import java.util.Optional;

public class RemoveMaintenanceTypeController {

    private final MaintenanceTypeRepository repository = PersistenceContext.repositories().maintenanceTypes();

    public void RemoveMaintenanceType(Integer id) {
        Optional<MaintenanceType> maintenanceType = repository.ofIdentity(id);
        maintenanceType.ifPresent(repository::delete);
    }
}
