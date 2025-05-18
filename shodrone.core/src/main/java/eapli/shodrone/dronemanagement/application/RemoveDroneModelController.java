package eapli.shodrone.dronemanagement.application;

import eapli.shodrone.dronemanagement.domain.DroneModel;
import eapli.shodrone.dronemanagement.repositories.DroneModelRepository;
import persistence.PersistenceContext;

import java.util.Optional;

public class RemoveDroneModelController {

    private final DroneModelRepository droneModelRepository = PersistenceContext.repositories().droneModels();

    public void RemoveDroneModel(Integer id) {
        Optional<DroneModel> droneModel = droneModelRepository.ofIdentity(id);
        droneModel.ifPresent(droneModelRepository::delete);
    }
}
