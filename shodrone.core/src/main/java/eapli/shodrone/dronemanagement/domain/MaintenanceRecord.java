package eapli.shodrone.dronemanagement.domain;

import eapli.framework.domain.model.AggregateRoot;
import jakarta.persistence.*;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

@Entity
public class MaintenanceRecord implements AggregateRoot<Integer>, Serializable {
    @Id
    @GeneratedValue (strategy = GenerationType.AUTO)
    private int maintenanceRecordId;

    @Column
    private Date maintenanceDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "DRONEID", nullable = false)
    private Drone drone;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn (name = "MAINTENANCETYPE_MAINTENANCETYPEID")
    private MaintenanceType maintenanceType;

    @Column
    private String maintenanceDescription;

    public MaintenanceRecord() {
        this.maintenanceDate = new Date();
        this.maintenanceDescription = null;
        this.maintenanceType = null;
    }

    public MaintenanceRecord(Date date, String description, MaintenanceType type, Drone drone) {

        this.maintenanceDate = Objects.requireNonNullElseGet(date, Date::new);
        if (description == null)
            throw new IllegalArgumentException("description must not be null");
        this.maintenanceDescription = description;
        if (type == null) {
            throw new IllegalArgumentException("maintenance type must not be null");
        }

        this.maintenanceType = type;
        this.drone = drone;
    }

    public Date recordDate(){
        return this.maintenanceDate;
    }

    public String recordDescription() {
        return this.maintenanceDescription;
    }

    public MaintenanceType recordType() {
        return this.maintenanceType;
    }


    @Override
    public boolean sameAs(Object other) {
        return other.getClass() == MaintenanceRecord.class && Objects.equals(((MaintenanceRecord) other).identity(), this.identity());
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder()
                .append(this.maintenanceDescription)
                .append("|")
                .append(this.recordDate())
                .append("|")
                .append(this.maintenanceType);
        return sb.toString();
    }

    @Override
    public Integer identity() {
        return this.maintenanceRecordId;
    }
}
