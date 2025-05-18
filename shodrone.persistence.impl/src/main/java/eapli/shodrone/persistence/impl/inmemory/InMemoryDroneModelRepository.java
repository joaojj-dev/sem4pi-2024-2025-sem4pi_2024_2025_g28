package eapli.shodrone.persistence.impl.inmemory;

import eapli.framework.infrastructure.repositories.impl.inmemory.InMemoryDomainRepository;
import eapli.shodrone.dronemanagement.domain.Drone;
import eapli.shodrone.dronemanagement.domain.DroneModel;
import eapli.shodrone.dronemanagement.domain.SerialNumber;
import eapli.shodrone.dronemanagement.repositories.DroneModelRepository;
import eapli.shodrone.dronemanagement.repositories.DroneRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.StreamSupport;

public class InMemoryDroneModelRepository extends InMemoryDomainRepository<DroneModel, Integer> implements DroneModelRepository {

    @Override
    public Optional<DroneModel> findByName(String Name) {
        return StreamSupport.stream(match(e -> e.Name().toString().equals(Name)).spliterator(), false)
                .findFirst();
    }

    @Override
    public Iterable<DroneModel> findAll() {
        return new ArrayList<>(data().values());
    }

    @Override
    public Optional<DroneModel> exists(DroneModel droneModel) {
        return StreamSupport.stream(match(e -> e.equals(droneModel)).spliterator(), false)
                .findFirst();
    }

    @Override
    public Optional<DroneModel> findById(Integer id) {
        return StreamSupport.stream(match(e -> e.identity().equals(id)).spliterator(), false)
                .findFirst();
    }
}