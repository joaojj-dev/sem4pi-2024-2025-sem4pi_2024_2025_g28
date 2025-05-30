package eapli.shodrone.persistence.impl.inmemory;

import eapli.framework.infrastructure.repositories.impl.inmemory.InMemoryDomainRepository;
import eapli.shodrone.dronemanagement.domain.Drone;
import eapli.shodrone.dronemanagement.domain.MaintenanceType;
import eapli.shodrone.dronemanagement.domain.SerialNumber;
import eapli.shodrone.dronemanagement.repositories.DroneRepository;
import eapli.shodrone.dronemanagement.repositories.MaintenanceTypeRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.StreamSupport;

public class InMemoryMaintenanceTypeRepository extends InMemoryDomainRepository<MaintenanceType, Integer> implements MaintenanceTypeRepository {

    @Override
    public boolean existsById(Integer id) {
        return StreamSupport.stream(match(e -> e.identity().equals(id)).spliterator(), false)
                .findFirst()
                .isPresent();
    }

    @Override
    public List<MaintenanceType> findAllMaintenanceTypes() {
        return new ArrayList<>(data().values());
    }

    @Override
    public Optional<MaintenanceType> findById(Integer id) {
        return StreamSupport.stream(match(e -> e.identity().equals(id)).spliterator(), false)
                .findFirst();
    }
}