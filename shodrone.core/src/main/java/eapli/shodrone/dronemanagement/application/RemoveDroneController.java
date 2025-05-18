package eapli.shodrone.dronemanagement.application;

import eapli.shodrone.dronemanagement.domain.Drone;
import eapli.shodrone.dronemanagement.repositories.DroneRepository;
import persistence.PersistenceContext;

import java.util.Optional;

public class RemoveDroneController {

    private final DroneRepository droneRepository = PersistenceContext.repositories().drones();

    public void RemoveDrone(Integer id) {
        Optional<Drone> drone = droneRepository.ofIdentity(id);
        drone.ifPresent(droneRepository::delete);
    }
}
