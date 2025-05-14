package eapli.shodrone.figuremanagement.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import eapli.shodrone.figuremanagement.domain.Category;
import eapli.framework.general.domain.model.Designation;

public interface CategoryRepository extends DomainRepository<Designation, Category> {
    boolean existsByName(Designation name);
}