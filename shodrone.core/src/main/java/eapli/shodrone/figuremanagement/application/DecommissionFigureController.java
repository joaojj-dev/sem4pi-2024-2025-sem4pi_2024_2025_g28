package eapli.shodrone.figuremanagement.application;

import eapli.shodrone.figuremanagement.domain.Figure;
import eapli.shodrone.figuremanagement.repositories.FigureRepository;
import persistence.PersistenceContext;

import java.util.List;

public class DecommissionFigureController {
    private final FigureRepository figureRepository = PersistenceContext.repositories().figures();

    public List<Figure> searchFigures(String keyword) {
        return figureRepository.searchFigures(null, keyword);
    }

    public void decommissionFigure(String categoryName) {
        Figure figure = figureRepository.ofIdentity(categoryName)
                .orElseThrow(() -> new IllegalArgumentException("Figura não encontrada"));
        figure.setPublic(false);
        figureRepository.save(figure);
    }
}
