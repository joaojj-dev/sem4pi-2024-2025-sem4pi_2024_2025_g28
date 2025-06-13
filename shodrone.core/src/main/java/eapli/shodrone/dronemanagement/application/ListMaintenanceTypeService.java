package eapli.shodrone.dronemanagement.application;

import eapli.shodrone.dronemanagement.domain.MaintenanceType;
import eapli.shodrone.dronemanagement.repositories.MaintenanceTypeRepository;
import persistence.PersistenceContext;

import java.util.List;

public class ListMaintenanceTypeService {
    private final MaintenanceTypeRepository maintenanceTypeRepository = PersistenceContext.repositories().maintenanceTypes();

    public List<MaintenanceType> listMaintenanceType() {
        return maintenanceTypeRepository.findAllMaintenanceTypes();
    }

    public boolean ExistsMaintenanceType(Integer id) {
        return maintenanceTypeRepository.existsById(id);
    }
}
