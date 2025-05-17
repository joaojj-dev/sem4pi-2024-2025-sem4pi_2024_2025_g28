package eapli.shodrone.figuremanagement.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import eapli.framework.general.domain.model.Designation;
import eapli.shodrone.figuremanagement.domain.Figure;

import java.util.List;

public interface FigureRepository extends DomainRepository<Long, Figure> {
    boolean existsByCategoryName(String categoryName);
    List<Figure> findAllActive();
    List<Figure> searchFigures(String category, String keyword);
    boolean existsDuplicate(String categoryName, String code, String description, String version); //for duplicate figures
}