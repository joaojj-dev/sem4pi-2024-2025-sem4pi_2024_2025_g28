package eapli.shodrone.dronemanagement.domain;

public class ModelName implements Comparable<ModelName> {

    private final String modelName;

    ModelName(String modelName) {
        this.modelName = modelName;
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
