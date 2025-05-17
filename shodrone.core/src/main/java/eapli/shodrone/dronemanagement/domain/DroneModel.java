package eapli.shodrone.dronemanagement.domain;

import eapli.framework.domain.model.AggregateRoot;
import jakarta.persistence.*;

import java.io.Serializable;

@Entity
public class DroneModel implements AggregateRoot<Integer>, Serializable {

    @Id
    @GeneratedValue (strategy = GenerationType.AUTO)
    private int DroneModelId;

    private ModelName modelName;

    private Manufacturer manufacturer;

    private ProgrammingLanguage programmingLanguage;

    public DroneModel(Manufacturer manufacturer, ModelName modelName, ProgrammingLanguage language) {
        this.manufacturer = manufacturer;
        this.modelName = modelName;
        this.programmingLanguage = language;
    }

    public DroneModel() {
        this.modelName = new ModelName();
        this.manufacturer = new Manufacturer();
        this.programmingLanguage = new ProgrammingLanguage();
    }

    @Override
    public boolean sameAs(Object other) {

        return false;
    }

    public ModelName Name() {
        return modelName;
    }

    @Override
    public Integer identity() {
        return this.DroneModelId;
    }
}
