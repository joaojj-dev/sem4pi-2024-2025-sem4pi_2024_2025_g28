package eapli.shodrone.dronemanagement.application;

import eapli.shodrone.dronemanagement.domain.Drone;
import eapli.shodrone.dronemanagement.repositories.DroneRepository;
import persistence.PersistenceContext;

public class ListDroneService {
    private final DroneRepository droneRepository = PersistenceContext.repositories().drones();

    public Iterable<Drone> ListDrone() {
        return droneRepository.findAllDrones();
    }

    public boolean ExistsDrone(Integer id) {
        return droneRepository.existsById(id);
    }
}
