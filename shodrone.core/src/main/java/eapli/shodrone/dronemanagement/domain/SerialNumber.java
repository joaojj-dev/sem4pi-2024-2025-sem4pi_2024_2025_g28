package eapli.shodrone.dronemanagement.domain;

import jakarta.persistence.Embeddable;

@Embeddable
public class SerialNumber implements Comparable<SerialNumber> {

    private final String serialNumber;

    public SerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public SerialNumber() {
        serialNumber = "";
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
