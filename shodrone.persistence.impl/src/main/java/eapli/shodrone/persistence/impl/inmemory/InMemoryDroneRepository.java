package eapli.shodrone.persistence.impl.inmemory;

import eapli.framework.infrastructure.repositories.impl.inmemory.InMemoryDomainRepository;
import eapli.shodrone.dronemanagement.domain.Drone;
import eapli.shodrone.dronemanagement.domain.DroneModel;
import eapli.shodrone.dronemanagement.domain.SerialNumber;
import eapli.shodrone.dronemanagement.repositories.DroneRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

public class InMemoryDroneRepository extends InMemoryDomainRepository<Drone, Integer> implements DroneRepository {

    @Override
    public boolean existsById(Integer Number) {
        return StreamSupport.stream(match(e -> e.identity().equals(Number)).spliterator(), false)
                .findFirst()
                .isPresent();
    }

    @Override
    public boolean existsBySerialNumber(SerialNumber Number) {
        return StreamSupport.stream(match(e -> e.serialNumber().equals(Number)).spliterator(), false)
                .findFirst()
                .isPresent();
    }

    @Override
    public List<Drone> findAllDrones() {
        return new ArrayList<>(data().values());
    }

    @Override
    public List<Drone> findByModel(DroneModel model) {
        return StreamSupport.stream(match(e -> e.droneModel().sameAs(model)).spliterator(), false).collect(Collectors.toList());
    }
}