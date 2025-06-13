package eapli.shodrone.dronemanagement.application;

import eapli.shodrone.dronemanagement.domain.MaintenanceType;
import eapli.shodrone.dronemanagement.repositories.MaintenanceTypeRepository;
import persistence.PersistenceContext;

import java.util.Optional;

public class CanEditMaintenanceTypeService {
    private final MaintenanceTypeRepository maintenanceTypeRepository = PersistenceContext.repositories().maintenanceTypes();

    public boolean canEditMaintenanceType(Integer id) {
        Optional<MaintenanceType> type = maintenanceTypeRepository.findById(id);
        if (type.isEmpty()) {
            throw new IllegalArgumentException("Maintenance type id is invalid");
        }
        return type.get().isEditable();
    }
}
