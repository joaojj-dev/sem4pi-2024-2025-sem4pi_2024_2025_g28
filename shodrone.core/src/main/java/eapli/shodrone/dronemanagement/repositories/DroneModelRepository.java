package eapli.shodrone.dronemanagement.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import eapli.shodrone.dronemanagement.domain.DroneModel;
import eapli.shodrone.dronemanagement.domain.ModelName;
import eapli.shodrone.figuremanagement.domain.Category;
import jakarta.persistence.criteria.CriteriaBuilder;

import java.util.Optional;

public interface DroneModelRepository extends DomainRepository<Integer, DroneModel> {
    Optional<DroneModel> findById(Integer id);
    Optional<DroneModel> findByName(String Name);
    Iterable<DroneModel> findAll();
}