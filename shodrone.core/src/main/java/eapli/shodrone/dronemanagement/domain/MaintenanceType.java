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

    @OneToMany(mappedBy = "MaintenanceType", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MaintenanceLog> records = new ArrayList<>();

    public MaintenanceType(){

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
