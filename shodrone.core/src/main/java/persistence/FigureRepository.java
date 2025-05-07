package persistence;

import eapli.shodrone.utentemanagement.domain.Figure;

import java.util.List;
import java.util.Optional;

public interface FigureRepository {
    List<Figure> findAllActive();
    List<Figure> searchByCategoryOrKeyword(String category, String keyword);
    void save(Figure figure);
    Optional<Figure> findByCode(String code);
}
