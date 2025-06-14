package eapli.shodrone.dronemanagement.application;

import eapli.shodrone.dronemanagement.domain.MaintenanceType;
import eapli.shodrone.dronemanagement.repositories.MaintenanceTypeRepository;
import persistence.PersistenceContext;

public class EditMaintenanceTypeController {
    private final MaintenanceTypeRepository maintenanceTypeRepository = PersistenceContext.repositories().maintenanceTypes();

    public void editMaintenanceType(Integer id, String description) {
        MaintenanceType type = maintenanceTypeRepository.ofIdentity(id).get();
        type.Edit(description);
        maintenanceTypeRepository.save(type);
    }
}
