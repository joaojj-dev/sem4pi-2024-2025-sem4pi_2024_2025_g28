package eapli.shodrone.figuremanagement.application;

import eapli.shodrone.figuremanagement.domain.Figure;
import eapli.shodrone.figuremanagement.repositories.FigureRepository;
import persistence.PersistenceContext;

import java.util.List;

public class SearchFigureController {

    private final FigureRepository repository = PersistenceContext.repositories().figures();

    public List<Figure> searchFigures(String category, String keyword) {
        return repository.searchFigures(category, keyword);
    }
}