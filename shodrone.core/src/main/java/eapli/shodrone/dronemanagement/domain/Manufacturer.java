package eapli.shodrone.dronemanagement.domain;

public class Manufacturer {
    private final String manufacturerName;

    Manufacturer(String manufacturerName) {
        this.manufacturerName = manufacturerName;
    }

    @Override
    public String toString() {
        return manufacturerName;
    }
}
