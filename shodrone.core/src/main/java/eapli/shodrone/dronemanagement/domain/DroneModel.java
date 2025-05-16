package eapli.shodrone.dronemanagement.domain;

import eapli.framework.domain.model.AggregateRoot;
import jakarta.persistence.Column;
import jakarta.persistence.Id;

import java.io.Serializable;

public class DroneModel implements AggregateRoot<ModelName>, Serializable {

    @Id
    private int id;
    @Column
    private final Manufacturer manufacturer;
    @Column
    private final ModelName modelName;
    @Column
    private final ProgrammingLanguage programmingLanguage;

    DroneModel(Manufacturer manufacturer, ModelName modelName, ProgrammingLanguage language) {
        this.manufacturer = manufacturer;
        this.modelName = modelName;
        this.programmingLanguage = language;
    }

    @Override
    public boolean sameAs(Object other) {
        return false;
    }

    @Override
    public ModelName identity() {
        return null;
    }
}
