package eapli.shodrone.dronemanagement.domain;

import jakarta.persistence.Embeddable;

@Embeddable
public class Manufacturer {
    private final String manufacturerName;

    public Manufacturer(String manufacturerName) {
        this.manufacturerName = manufacturerName;
    }

    public Manufacturer() {
        this.manufacturerName = "";
    }

    @Override
    public String toString() {
        return manufacturerName;
    }
}
