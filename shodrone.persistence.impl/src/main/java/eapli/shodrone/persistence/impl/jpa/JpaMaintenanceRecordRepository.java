package eapli.shodrone.persistence.impl.jpa;

import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import eapli.shodrone.Application;
import eapli.shodrone.dronemanagement.domain.MaintenanceRecord;
import eapli.shodrone.dronemanagement.domain.MaintenanceType;
import eapli.shodrone.dronemanagement.repositories.MaintenanceRecordRepository;
import eapli.shodrone.dronemanagement.repositories.MaintenanceTypeRepository;
import jakarta.persistence.TypedQuery;

import java.util.List;
import java.util.Optional;

public class JpaMaintenanceRecordRepository extends JpaAutoTxRepository<MaintenanceRecord, Integer, Integer> implements MaintenanceRecordRepository {

    public JpaMaintenanceRecordRepository(String persistenceUnitName) {
        super(persistenceUnitName, Application.settings().getExtendedPersistenceProperties(), "id");
    }

    @Override
    public boolean existsById(Integer id) {
        final TypedQuery<Long> query = entityManager().createQuery(
                "SELECT COUNT(f) FROM MaintenanceRecord f WHERE f.maintenanceRecordId = :Number", Long.class);
        query.setParameter("Number", id);
        return query.getSingleResult() > 0;
    }

    @Override
    public List<MaintenanceRecord> findAllMaintenanceRecords() {
        final TypedQuery<MaintenanceRecord> query = entityManager().createQuery(
                "SELECT r FROM MaintenanceRecord r", MaintenanceRecord.class);
        return query.getResultList();
    }

    @Override
    public Optional<MaintenanceRecord> findById(Integer id) // Add this method
    {
        final TypedQuery<MaintenanceRecord> query = entityManager().createQuery(
                "select maintenanceRecordId FROM MaintenanceRecord WHERE maintenanceRecordId = :id", MaintenanceRecord.class);
        query.setParameter("id", id);
        return query.getResultList().stream().findFirst();
    }
}