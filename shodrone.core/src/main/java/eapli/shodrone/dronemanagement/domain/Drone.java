package eapli.shodrone.dronemanagement.domain;

import eapli.framework.domain.model.AggregateRoot;
import jakarta.persistence.*;

import java.io.Serializable;

@Entity
public class Drone implements AggregateRoot<Integer>, Serializable {
    @Id
    @GeneratedValue (strategy = GenerationType.AUTO)
    private int DroneId;

    private final SerialNumber serialNumber;

    private final Status status;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn (name = "DRONEMODELID")
    private final DroneModel droneModel;
    
    public Drone(SerialNumber serialNumber, Status status, DroneModel droneModel) {
        if (serialNumber == null) {
            throw new IllegalArgumentException("Serial number cannot be null");
        }
        if (status == null) {
            throw new IllegalArgumentException("Status cannot be null");
        }
        if (droneModel == null) {
            throw new IllegalArgumentException("DroneModel cannot be null");
        }
        this.serialNumber = serialNumber;
        this.status = status;
        this.droneModel = droneModel;
    }

    public Drone() {
        serialNumber = new SerialNumber();
        status = null;
        droneModel = new DroneModel();
    }

    public SerialNumber serialNumber() {
        return serialNumber;
    };

    public Status status() {
        return status;
    }

    public DroneModel droneModel() {
        return droneModel;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Drone{").append("\n");
        sb.append("Drone ID: ").append(this.DroneId).append(",\n");
        sb.append("SerialNumber: ").append(serialNumber).append(",\n");
        sb.append("Status: ").append(status).append(",\n");
        sb.append("DroneModel: ").append(droneModel).append("}");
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
    public Integer identity() {
        return this.DroneId;
    }
}
