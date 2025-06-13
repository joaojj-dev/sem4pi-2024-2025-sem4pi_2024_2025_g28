package eapli.shodrone.persistence.impl.inmemory;

import eapli.framework.infrastructure.repositories.impl.inmemory.InMemoryDomainRepository;
import eapli.shodrone.dronemanagement.domain.MaintenanceRecord;
import eapli.shodrone.dronemanagement.domain.MaintenanceType;
import eapli.shodrone.dronemanagement.repositories.MaintenanceRecordRepository;
import eapli.shodrone.dronemanagement.repositories.MaintenanceTypeRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.StreamSupport;

public class InMemoryMaintenanceRecordRepository extends InMemoryDomainRepository<MaintenanceRecord, Integer> implements MaintenanceRecordRepository {

    @Override
    public boolean existsById(Integer id) {
        return StreamSupport.stream(match(e -> e.identity().equals(id)).spliterator(), false)
                .findFirst()
                .isPresent();
    }

    @Override
    public List<MaintenanceRecord> findAllMaintenanceRecords() {
        return new ArrayList<>(data().values());
    }

    @Override
    public Optional<MaintenanceRecord> findById(Integer id) {
        return StreamSupport.stream(match(e -> e.identity().equals(id)).spliterator(), false)
                .findFirst();
    }
}