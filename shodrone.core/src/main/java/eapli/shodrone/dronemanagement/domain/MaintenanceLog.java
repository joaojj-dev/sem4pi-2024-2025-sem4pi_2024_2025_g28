package eapli.shodrone.dronemanagement.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.shodrone.showmanagement.domain.entities.ShowProposal;
import jakarta.persistence.*;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

@Entity
public class MaintenanceLog implements AggregateRoot<Integer>, Serializable {
    @Id
    @GeneratedValue (strategy = GenerationType.AUTO)
    private int id;

    @Column
    private Date maintenanceDate;

    @ManyToOne(optional = false)
    private MaintenanceType maintenanceType;

    @Column
    private String maintenanceDescription;

    public MaintenanceLog() {
        this.maintenanceDate = new Date();
        this.maintenanceDescription = null;
    }

    public MaintenanceLog(Long date, String description) {
        if (date == null) {
            this.maintenanceDate = new Date();
        }
        this.maintenanceDescription = description;
    }

    public Date logDate(){
        return this.maintenanceDate;
    }

    public String logDescription() {
        return this.maintenanceDescription;
    }


    @Override
    public boolean sameAs(Object other) {
        return other.getClass() == MaintenanceLog.class && Objects.equals(((MaintenanceLog) other).identity(), this.identity());
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.maintenanceDescription).append("|").append(this.logDate());
        return sb.toString();
    }

    @Override
    public Integer identity() {
        return this.id;
    }
}
