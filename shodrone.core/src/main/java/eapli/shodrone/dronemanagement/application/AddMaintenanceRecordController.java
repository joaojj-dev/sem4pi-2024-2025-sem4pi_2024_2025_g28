package eapli.shodrone.dronemanagement.application;

import eapli.shodrone.dronemanagement.domain.Drone;
import eapli.shodrone.dronemanagement.domain.MaintenanceRecord;
import eapli.shodrone.dronemanagement.domain.MaintenanceType;
import eapli.shodrone.dronemanagement.repositories.DroneRepository;
import eapli.shodrone.dronemanagement.repositories.MaintenanceRecordRepository;
import eapli.shodrone.dronemanagement.repositories.MaintenanceTypeRepository;
import persistence.PersistenceContext;

import java.util.Optional;

public class AddMaintenanceRecordController {
    private final MaintenanceRecordRepository repository = PersistenceContext.repositories().maintenanceRecords();
    private final MaintenanceTypeRepository typeRepository = PersistenceContext.repositories().maintenanceTypes();
    private final DroneRepository droneRepository = PersistenceContext.repositories().drones();

    public MaintenanceRecord addMaintenanceRecord(String description, Integer idType, Integer droneId) {

        Optional<MaintenanceType> type = typeRepository.findById(idType);

        if (type.isEmpty()) {
            throw new IllegalArgumentException("Maintenance type id is invalid");
        }

        Optional<Drone> drone = droneRepository.findById(droneId);

        if (drone.isEmpty()) {
            throw new IllegalArgumentException("Drone id is invalid");
        }

        MaintenanceRecord saved = repository.save(new MaintenanceRecord(null, description, type.get(), drone.get()));

        drone.get().addRecord(saved);

        type.get().Edited();
        return saved;
    }
}
