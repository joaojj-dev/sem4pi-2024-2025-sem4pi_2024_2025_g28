package eapli.shodrone.persistence.impl.jpa;

import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import eapli.shodrone.Application;
import eapli.shodrone.dronemanagement.domain.Drone;
import eapli.shodrone.dronemanagement.domain.SerialNumber;
import eapli.shodrone.dronemanagement.repositories.DroneRepository;
import jakarta.persistence.TypedQuery;

import java.util.List;
import java.util.Optional;

public class JpaDroneRepository extends JpaAutoTxRepository<Drone, Integer, Integer> implements DroneRepository {

    public JpaDroneRepository(String persistenceUnitName) {
        super(persistenceUnitName, Application.settings().getExtendedPersistenceProperties(), "categoryName");
    }

    @Override
    public boolean existsById(Integer Number) {
        final TypedQuery<Long> query = entityManager().createQuery(
                "SELECT COUNT(f) FROM Drone f WHERE f.serialNumber = :Number", Long.class);
        query.setParameter("Number", Number);
        return query.getSingleResult() > 0;
    }

    @Override
    public boolean existsBySerialNumber(SerialNumber Number) {
        final TypedQuery<Long> query = entityManager().createQuery(
                "select COUNT(f) FROM Drone f WHERE f.serialNumber.serialNumber = :Number ", Long.class);
        query.setParameter("Number", Number);
        return query.getSingleResult() > 0;
    };

    @Override
    public List<Drone> findAllDrones() {
        final TypedQuery<Drone> query = entityManager().createQuery(
                "SELECT d FROM Drone d", Drone.class);
        return query.getResultList();
    }

    @Override
    public Optional<Drone> findById(Integer id) // Add this method
    {
        final TypedQuery<Drone> query = entityManager().createQuery(
                "select DroneId FROM Drone WHERE DroneId = :id",Drone.class);
        query.setParameter("id", id);
        return query.getResultList().stream().findFirst();
    }

    @Override
    public Iterable<Drone> findAll() {
        final TypedQuery<Drone> query = entityManager().createQuery(
                "select f FROM Drone f",Drone.class);
        return query.getResultList();
    }
}