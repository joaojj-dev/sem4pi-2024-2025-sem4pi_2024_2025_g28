package eapli.shodrone.dronemanagement.application;

import eapli.shodrone.dronemanagement.domain.Drone;
import eapli.shodrone.dronemanagement.domain.SerialNumber;
import eapli.shodrone.dronemanagement.domain.Status;
import eapli.shodrone.dronemanagement.repositories.DroneModelRepository;
import eapli.shodrone.dronemanagement.repositories.DroneRepository;
import persistence.PersistenceContext;

public class AddDroneController {
    private final DroneRepository droneRepository = PersistenceContext.repositories().drones();
    private final DroneModelRepository droneModelRepository = PersistenceContext.repositories().droneModels();

    public Drone addDrone(SerialNumber serialNumber, Status status, Integer droneModelid) {

        boolean droneModelFound = droneModelRepository.ofIdentity(droneModelid).isPresent();

        if (!droneModelFound) {
            throw new IllegalArgumentException("DroneModel of id:" + droneModelid + " does not exist");
        }

        boolean exists = droneRepository.existsBySerialNumber(serialNumber);

        if (exists) {
            throw new IllegalArgumentException("Serial number already exists");
        }

        final var drone = new Drone(serialNumber, status, droneModelRepository.ofIdentity(droneModelid).get());
        return droneRepository.save(drone);
    }
}
