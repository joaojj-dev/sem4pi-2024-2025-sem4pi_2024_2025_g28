package eapli.shodrone.dronemanagement.application;

import eapli.shodrone.dronemanagement.domain.MaintenanceType;
import eapli.shodrone.dronemanagement.repositories.MaintenanceTypeRepository;
import persistence.PersistenceContext;

public class AddMaintenanceTypeController {
    private final MaintenanceTypeRepository maintenanceTypeRepository = PersistenceContext.repositories().maintenanceTypes();

    public MaintenanceType addMaintenanceType(String description) {
        return maintenanceTypeRepository.save(new MaintenanceType(description));
    }
}
