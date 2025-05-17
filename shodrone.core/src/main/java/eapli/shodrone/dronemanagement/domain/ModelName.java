package eapli.shodrone.dronemanagement.domain;

import jakarta.persistence.Embeddable;

@Embeddable
public class ModelName implements Comparable<ModelName> {

    private final String modelName;

    public ModelName(String modelName) {
        this.modelName = modelName;
    }

    public ModelName() {
        modelName = "";
    }

    @Override
    public String toString() {
        return modelName;
    }

    @Override
    public int compareTo(ModelName o) {
        return this.modelName.compareTo(o.modelName);
    }
}
