package eapli.shodrone.dronemanagement.domain;

import eapli.framework.domain.model.AggregateRoot;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.io.Serializable;
import java.util.Objects;

@Entity
public class MaintenanceLog implements AggregateRoot<Integer>, Serializable {
    @Id
    @GeneratedValue (strategy = GenerationType.AUTO)
    int id;

    public MaintenanceLog() {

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
