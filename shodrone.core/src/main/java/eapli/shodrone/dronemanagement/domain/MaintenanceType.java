package eapli.shodrone.dronemanagement.domain;

import eapli.framework.domain.model.AggregateRoot;
import jakarta.persistence.*;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
public class MaintenanceType implements AggregateRoot<Integer>, Serializable {
    @Id
    @GeneratedValue (strategy = GenerationType.AUTO)
    private int id;

    @Column
    private boolean isEditable = true;

    @Column
    private String maintenanceTypeDescription;

    @OneToMany(mappedBy = "MaintenanceType", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MaintenanceLog> records = new ArrayList<>();

    public MaintenanceType(){

    }

    public MaintenanceType(String description){
    }

    public void addLog(MaintenanceLog log) {

    };

    public void removeLog(int index) {

    }

    public Iterable<MaintenanceLog> ListLogs() {
        return null;
    }

    public int numLogs() {
        return 0;
    }

    public MaintenanceLog latestLog() {
        return null;
    }

    public boolean isEditable(){
        return false;
    }

    @Override
    public boolean sameAs(Object other) {
        return other.getClass() == MaintenanceType.class && Objects.equals(((MaintenanceType) other).identity(), this.identity());
    }

    @Override
    public Integer identity() {
        return id;
    }
}
