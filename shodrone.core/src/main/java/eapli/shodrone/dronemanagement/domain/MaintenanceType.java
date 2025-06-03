package eapli.shodrone.dronemanagement.domain;

import eapli.framework.domain.model.AggregateRoot;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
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
    private final String maintenanceTypeDescription;

    @Getter
    @OneToMany(mappedBy = "maintenanceType", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MaintenanceLog> records = new ArrayList<>();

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

    public void addLog(MaintenanceLog log) {
        this.records.add(log);
        this.isEditable = false;
    };

    public String Description() {
        return this.maintenanceTypeDescription;
    }

    public void removeLog(int index) {
        this.records.remove(index);
    }

    public MaintenanceLog latestLog() {
        return this.records.get(this.records.size() - 1);
    }

    public Iterable<MaintenanceLog> ListLogs() {
        return this.records;
    }

    public int numLogs() {
        return this.records.size();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.maintenanceTypeDescription).append("{\n");
        for (MaintenanceLog log : this.records) {
            sb.append(log).append("\n");
        }
        sb.append("}");
        return sb.toString();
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
