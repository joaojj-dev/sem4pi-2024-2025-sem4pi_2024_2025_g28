package eapli.shodrone.dronemanagement.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import eapli.shodrone.dronemanagement.domain.DroneModel;
import eapli.shodrone.dronemanagement.domain.ModelName;
import eapli.shodrone.dronemanagement.domain.SerialNumber;
import eapli.shodrone.figuremanagement.domain.Category;
import jakarta.persistence.criteria.CriteriaBuilder;

import java.util.Optional;

public interface DroneModelRepository extends DomainRepository<Integer, DroneModel> {
    Optional<DroneModel> findByName(String Name);
    Iterable<DroneModel> findAll();

    Optional<DroneModel> exists(DroneModel droneModel);
}