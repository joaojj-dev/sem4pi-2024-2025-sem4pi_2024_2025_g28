package eapli.shodrone.dronemanagement.domain;

import jakarta.persistence.Embeddable;

@Embeddable
public class SerialNumber implements Comparable<SerialNumber> {

    private final String serialNumber;

    public SerialNumber(String serialNumber) {
        if (serialNumber == null) {
            throw new IllegalArgumentException("Serial number cannot be null");
        }
        if (serialNumber.isEmpty()) {
            throw new IllegalArgumentException("Serial number cannot be empty");
        }

        this.serialNumber = serialNumber;
    }

    public SerialNumber() {
        serialNumber = "Empty";
    }

    @Override
    public String toString() {
        return serialNumber;
    }

    @Override
    public int compareTo(SerialNumber o) {
        if (this.serialNumber.equals(o.serialNumber)) {
            return 0;
        }
        return this.serialNumber.compareTo(o.serialNumber);
    }
}
