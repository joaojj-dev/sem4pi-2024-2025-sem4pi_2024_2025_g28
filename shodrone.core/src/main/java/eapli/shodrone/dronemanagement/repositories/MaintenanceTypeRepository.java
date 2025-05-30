package eapli.shodrone.dronemanagement.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import eapli.shodrone.dronemanagement.domain.Drone;
import eapli.shodrone.dronemanagement.domain.MaintenanceType;
import eapli.shodrone.dronemanagement.domain.SerialNumber;

import java.util.List;
import java.util.Optional;

public interface MaintenanceTypeRepository extends DomainRepository<Integer, MaintenanceType> {
    boolean existsById(Integer id);
    List<MaintenanceType> findAllMaintenanceTypes();
    public Optional<MaintenanceType> findById(Integer id);
}