package eapli.shodrone.dronemanagement.application;

import eapli.shodrone.dronemanagement.domain.Drone;
import eapli.shodrone.dronemanagement.repositories.DroneRepository;
import persistence.PersistenceContext;

public class ListDroneController {
    private final DroneRepository droneRepository = PersistenceContext.repositories().drones();

    public Iterable<Drone> ListDrone() {
        return droneRepository.findAllDrones();
    }
}
