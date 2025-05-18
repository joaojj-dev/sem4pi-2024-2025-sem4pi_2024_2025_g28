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

    public DroneModel(Manufacturer manufacturer, ModelName modelName, ProgrammingLanguage programmingLanguage) {
        if (manufacturer == null) {
            throw new IllegalArgumentException("Manufacturer cannot be null");
        }
        if (modelName == null) {
            throw new IllegalArgumentException("ModelName cannot be null");
        }
        if (programmingLanguage == null) {
            throw new IllegalArgumentException("ProgrammingLanguage cannot be null");
        }
        this.manufacturer = manufacturer;
        this.modelName = modelName;
        this.programmingLanguage = programmingLanguage;
    }

    public DroneModel() {
        this.modelName = new ModelName();
        this.manufacturer = new Manufacturer();
        this.programmingLanguage = new ProgrammingLanguage();
    }

    public Manufacturer Manufacturer() {
        return manufacturer;
    }

    public ModelName ModelName() {
        return modelName;
    }

    public ProgrammingLanguage ProgrammingLanguage() {
        return programmingLanguage;
    }

    @Override
    public boolean sameAs(Object other) {
        if (other.getClass() != this.getClass()) {
            return false;
        }
        DroneModel o = (DroneModel) other;
        return this.DroneModelId == o.DroneModelId
                &&this.modelName.equals(o.modelName)
                && this.manufacturer.equals(o.manufacturer)
                && this.programmingLanguage.equals(o.programmingLanguage);
    }

    @Override
    public boolean equals (Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof DroneModel)) {
            return false;
        }
        DroneModel o = (DroneModel) other;
        return this.modelName.equals(o.modelName)
                && this.manufacturer.equals(o.manufacturer)
                && this.programmingLanguage.equals(o.programmingLanguage);
    }

    public ModelName Name() {
        return modelName;
    }

    @Override
    public Integer identity() {
        return this.DroneModelId;
    }

    @Override
    public String toString() {
        return "DroneModel{" + "\n\tDroneModelId=" + DroneModelId
                + ",\n\tmodelName=" + modelName
                + ",\n\tmanufacturer=" + manufacturer
                + ",\n\tprogrammingLanguage=" + programmingLanguage
                + "\n}";
    }


}
