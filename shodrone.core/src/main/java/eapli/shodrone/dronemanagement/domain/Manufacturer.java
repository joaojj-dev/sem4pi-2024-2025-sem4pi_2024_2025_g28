package eapli.shodrone.dronemanagement.domain;

import jakarta.persistence.Embeddable;

@Embeddable
public class Manufacturer {
    private final String manufacturerName;

    public Manufacturer(String manufacturerName) {
        if (manufacturerName == null) {
            throw new IllegalArgumentException("Manufacturer name cannot be null");
        }
        if (manufacturerName.isEmpty()) {
            throw new IllegalArgumentException("Manufacturer name cannot be empty");
        }
        this.manufacturerName = manufacturerName;
    }

    public Manufacturer() {
        this.manufacturerName = "Empty";
    }

    @Override
    public String toString() {
        return manufacturerName;
    }
}
