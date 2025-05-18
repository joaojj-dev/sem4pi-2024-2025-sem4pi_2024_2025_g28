package eapli.shodrone.dronemanagement.application;

import eapli.shodrone.dronemanagement.domain.*;
import eapli.shodrone.dronemanagement.repositories.DroneModelRepository;
import eapli.shodrone.dronemanagement.repositories.DroneRepository;
import persistence.PersistenceContext;

public class AddDroneModelController {
    private final DroneModelRepository droneModelRepository = PersistenceContext.repositories().droneModels();

    public DroneModel addDroneModel(ModelName modelName, Manufacturer manufacturer, ProgrammingLanguage programmingLanguage) {

        boolean alreadyExists = droneModelRepository.exists(new DroneModel(manufacturer, modelName, programmingLanguage)).isPresent();

        if (alreadyExists) {
            throw new IllegalArgumentException("DroneModel already exists");
        }

        final var drone = new DroneModel(manufacturer, modelName, programmingLanguage);
        return droneModelRepository.save(drone);
    }
}
