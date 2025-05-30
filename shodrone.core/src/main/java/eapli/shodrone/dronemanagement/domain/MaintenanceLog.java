package eapli.shodrone.dronemanagement.domain;

import eapli.framework.domain.model.AggregateRoot;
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

    @Column
    private String maintenanceDescription;

    public MaintenanceLog() {
    }

    public MaintenanceLog(Long date, String description) {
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
    public Integer identity() {
        return this.id;
    }
}
