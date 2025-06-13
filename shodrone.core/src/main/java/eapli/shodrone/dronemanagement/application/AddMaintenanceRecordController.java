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

        System.out.println("here1");
        Optional<MaintenanceType> type = typeRepository.findById(idType);
        System.out.println("here2");

        if (type.isEmpty()) {
            throw new IllegalArgumentException("Maintenance type id is invalid");
        }

        System.out.println("here3");

        Optional<Drone> drone = droneRepository.findById(droneId);

        System.out.println("here4");
        if (drone.isEmpty()) {
            throw new IllegalArgumentException("Drone id is invalid");
        }

        System.out.println("here5");
        MaintenanceRecord saved = repository.save(new MaintenanceRecord(null, description, type.get(), drone.get()));

        System.out.println("here6");
        drone.get().addRecord(saved);

        System.out.println("here7");
        type.get().Edited();
        return saved;
    }
}
