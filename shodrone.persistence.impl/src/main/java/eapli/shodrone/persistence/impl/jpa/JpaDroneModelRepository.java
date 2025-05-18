package eapli.shodrone.persistence.impl.jpa;

import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import eapli.shodrone.Application;
import eapli.shodrone.dronemanagement.domain.Drone;
import eapli.shodrone.dronemanagement.domain.DroneModel;
import eapli.shodrone.dronemanagement.domain.SerialNumber;
import eapli.shodrone.dronemanagement.repositories.DroneModelRepository;
import eapli.shodrone.dronemanagement.repositories.DroneRepository;
import jakarta.persistence.TypedQuery;

import java.util.List;
import java.util.Optional;

public class JpaDroneModelRepository extends JpaAutoTxRepository<DroneModel, Integer, Integer> implements DroneModelRepository {

    public JpaDroneModelRepository(String persistenceUnitName) {
        super(persistenceUnitName, Application.settings().getExtendedPersistenceProperties(), "DRONEMODELID");
    }

    @Override
    public Optional<DroneModel> findByName(String modelName) {
        final TypedQuery<DroneModel> query = entityManager().createQuery(
                "SELECT m FROM DroneModel m WHERE m.modelName.modelName = :modelName", DroneModel.class);
        query.setParameter("modelName", modelName);
        return query.getResultList().stream().findFirst();
    }

    @Override
    public Iterable<DroneModel> findAll() {
        final TypedQuery<DroneModel> query = entityManager().createQuery(
                "SELECT m FROM DroneModel m", DroneModel.class);
        return query.getResultList();
    }

    @Override
    public Optional<DroneModel> exists(DroneModel droneModel) {
        final TypedQuery<DroneModel> query = entityManager().createQuery(
                "SELECT m FROM DroneModel m WHERE m.modelName.modelName = :modelName AND m.manufacturer.manufacturerName = :manufacturer AND m.programmingLanguage.programmingLanguage = :programmingLanguage", DroneModel.class);
        query.setParameter("modelName", droneModel.ModelName().toString());
        query.setParameter("manufacturer", droneModel.Manufacturer().toString());
        query.setParameter("programmingLanguage", droneModel.ProgrammingLanguage().toString());
        return query.getResultList().stream().findFirst();
    }

    @Override
    public Optional<DroneModel> findById(Integer id) {
        final TypedQuery<DroneModel> query = entityManager().createQuery(
                "SELECT m FROM DroneModel m WHERE m.DroneModelId = :id", DroneModel.class);
        query.setParameter("id", id);
        return query.getResultList().stream().findFirst();
    }
}