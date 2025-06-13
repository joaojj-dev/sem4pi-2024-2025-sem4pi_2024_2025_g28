package eapli.shodrone.dronemanagement.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import eapli.shodrone.dronemanagement.domain.MaintenanceRecord;

import java.util.List;
import java.util.Optional;

public interface MaintenanceRecordRepository extends DomainRepository<Integer, MaintenanceRecord> {
    boolean existsById(Integer id);
    List<MaintenanceRecord> findAllMaintenanceRecords();
    public Optional<MaintenanceRecord> findById(Integer id);
}