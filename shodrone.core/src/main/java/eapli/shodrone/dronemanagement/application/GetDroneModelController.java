package eapli.shodrone.dronemanagement.application;

import eapli.shodrone.dronemanagement.domain.DroneModel;
import eapli.shodrone.dronemanagement.domain.Manufacturer;
import eapli.shodrone.dronemanagement.domain.ModelName;
import eapli.shodrone.dronemanagement.domain.ProgrammingLanguage;
import eapli.shodrone.dronemanagement.repositories.DroneModelRepository;
import persistence.PersistenceContext;

public class GetDroneModelController {
    private final DroneModelRepository droneModelRepository = PersistenceContext.repositories().droneModels();

    public DroneModel getDroneModel(Integer id) {
        return droneModelRepository.ofIdentity(id).orElse(null);
    }
}
