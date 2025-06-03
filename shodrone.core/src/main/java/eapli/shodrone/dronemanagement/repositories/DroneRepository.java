package eapli.shodrone.dronemanagement.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import eapli.shodrone.dronemanagement.domain.Drone;
import eapli.shodrone.dronemanagement.domain.DroneModel;
import eapli.shodrone.dronemanagement.domain.SerialNumber;

import java.util.List;
import java.util.Optional;

public interface DroneRepository extends DomainRepository<Integer, Drone> {
    boolean existsById(Integer Number);
    boolean existsBySerialNumber(SerialNumber Number);
    List<Drone> findAllDrones();
    List<Drone> findByModel(DroneModel model);
    Optional<Drone> findById(Integer id); // Add this method
    Iterable<Drone> findAll();
}