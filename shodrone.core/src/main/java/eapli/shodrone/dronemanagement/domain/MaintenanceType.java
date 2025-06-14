package eapli.shodrone.dronemanagement.domain;

import eapli.framework.domain.model.AggregateRoot;
import jakarta.persistence.*;
import lombok.Getter;
import java.io.Serializable;
import java.util.Objects;

@Entity
public class MaintenanceType implements AggregateRoot<Integer>, Serializable {
    @Id
    @GeneratedValue (strategy = GenerationType.AUTO)
    private int MaintenanceTypeId;

    @Getter
    @Column
    private boolean isEditable = true;

    @Column
    private String maintenanceTypeDescription;

    public MaintenanceType(){
        this.maintenanceTypeDescription = "No Description";
    }

    public MaintenanceType(String description){
        if (description == null) {
            throw(new IllegalArgumentException("Maintenance Type Description must not be null"));
        }
        if (description.isBlank()) {
            throw(new IllegalArgumentException("Maintenance Type Description must have a length grater than 0"));
        }
        this.maintenanceTypeDescription = description;
    }

    public String Description() {
        return this.maintenanceTypeDescription;
    }

    public void Edited() {
        this.isEditable = false;
    }

    public void Edit(String description) {
        if (!this.isEditable()) {
            return;
        }
        if (description == null) {
            throw(new IllegalArgumentException("Maintenance Type Description must not be null"));
        }
        if (description.isBlank()) {
            throw(new IllegalArgumentException("Maintenance Type Description must not be Empty"));
        }
        this.maintenanceTypeDescription = description;
    }


    @Override
    public String toString() {
        return this.maintenanceTypeDescription + "|" + identity();
    }

    @Override
    public boolean sameAs(Object other) {
        return other.getClass() == MaintenanceType.class && Objects.equals(((MaintenanceType) other).identity(), this.identity());
    }

    @Override
    public Integer identity() {
        return this.MaintenanceTypeId;
    }
}
