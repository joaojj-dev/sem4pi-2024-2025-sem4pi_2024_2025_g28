package eapli.shodrone.persistence.impl.jpa;

import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import eapli.shodrone.Application;
import eapli.shodrone.dronemanagement.domain.Drone;
import eapli.shodrone.dronemanagement.domain.MaintenanceType;
import eapli.shodrone.dronemanagement.domain.SerialNumber;
import eapli.shodrone.dronemanagement.repositories.DroneRepository;
import eapli.shodrone.dronemanagement.repositories.MaintenanceTypeRepository;
import jakarta.persistence.TypedQuery;

import java.util.List;
import java.util.Optional;

public class JpaMaintenanceTypeRepository extends JpaAutoTxRepository<MaintenanceType, Integer, Integer> implements MaintenanceTypeRepository {

    public JpaMaintenanceTypeRepository(String persistenceUnitName) {
        super(persistenceUnitName, Application.settings().getExtendedPersistenceProperties(), "MaintenanceTypeId");
    }

    @Override
    public boolean existsById(Integer id) {
        final TypedQuery<Long> query = entityManager().createQuery(
                "SELECT COUNT(f) FROM MaintenanceType f WHERE f.MaintenanceTypeId = :Number", Long.class);
        query.setParameter("Number", id);
        return query.getSingleResult() > 0;
    }

    @Override
    public List<MaintenanceType> findAllMaintenanceTypes() {
        final TypedQuery<MaintenanceType> query = entityManager().createQuery(
                "SELECT d FROM MaintenanceType d", MaintenanceType.class);
        return query.getResultList();
    }

    @Override
    public Optional<MaintenanceType> findById(Integer id) // Add this method
    {
        final TypedQuery<MaintenanceType> query = entityManager().createQuery(
                "select MaintenanceTypeId FROM MaintenanceType WHERE MaintenanceTypeId = :id", MaintenanceType.class);
        query.setParameter("id", id);
        return query.getResultList().stream().findFirst();
    }
}