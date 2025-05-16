package eapli.shodrone.dronemanagement.domain;

import eapli.framework.domain.model.AggregateRoot;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;

import java.io.Serializable;

public class Drone implements AggregateRoot<SerialNumber>, Serializable {
    @Id
    private final SerialNumber serialNumber;
    @Column
    private final Status status;
    @JoinColumn
    private final DroneModel droneModel;
    
    Drone(SerialNumber serialNumber, Status status, DroneModel droneModel) {
        this.serialNumber = serialNumber;
        this.status = status;
        this.droneModel = droneModel;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("SerialNumber: ").append(serialNumber);
        sb.append(", Status: ").append(status);
        sb.append(", DroneModel: ").append(droneModel);
        return sb.toString();
    }

    @Override
    public boolean sameAs(Object other) {
        if (!(other instanceof Drone)) {
            return false;
        }
        final Drone that = (Drone) other;
        return this.serialNumber.equals(that.serialNumber);
    }

    @Override
    public SerialNumber identity() {
        return this.serialNumber;
    }
}
