package eapli.shodrone.dronemanagement.application;

import eapli.shodrone.dronemanagement.domain.Drone;
import eapli.shodrone.dronemanagement.domain.DroneModel;
import eapli.shodrone.dronemanagement.domain.SerialNumber;
import eapli.shodrone.dronemanagement.domain.Status;
import eapli.shodrone.dronemanagement.repositories.DroneModelRepository;
import eapli.shodrone.dronemanagement.repositories.DroneRepository;
import persistence.PersistenceContext;

public class AddDroneController {
    private final DroneRepository droneRepository = PersistenceContext.repositories().drones();
    private final DroneModelRepository droneModelRepository = PersistenceContext.repositories().droneModels();

    public Drone addDrone(SerialNumber serialNumber, Status status, DroneModel droneModel) {

        boolean droneModelFound = droneModelRepository.ofIdentity(droneModel.identity()).isPresent();

        if (!droneModelFound) {
            throw new IllegalArgumentException("DroneModel " + droneModel + " does not exist");
        }

        boolean exists = droneRepository.existsBySerialNumber(serialNumber);

        if (exists) {
            throw new IllegalArgumentException("Serial number already exists");
        }

        final var drone = new Drone(serialNumber, status, droneModel);
        return droneRepository.save(drone);
    }
}
