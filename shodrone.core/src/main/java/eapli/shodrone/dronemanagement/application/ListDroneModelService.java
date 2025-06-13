package eapli.shodrone.dronemanagement.application;

import eapli.shodrone.dronemanagement.domain.DroneModel;
import eapli.shodrone.dronemanagement.repositories.DroneModelRepository;
import persistence.PersistenceContext;

public class ListDroneModelService {
    private final DroneModelRepository droneModelRepository = PersistenceContext.repositories().droneModels();

    public Iterable<DroneModel> ListDroneModel() {
        return droneModelRepository.findAll();
    }

    public boolean ExistsDroneModel(Integer id) {
        return droneModelRepository.containsOfIdentity(id);
    }
}
