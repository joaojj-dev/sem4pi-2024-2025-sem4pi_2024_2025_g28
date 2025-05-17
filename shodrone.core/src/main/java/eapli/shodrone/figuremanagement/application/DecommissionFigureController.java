package eapli.shodrone.figuremanagement.application;

import eapli.shodrone.figuremanagement.domain.Figure;
import eapli.shodrone.figuremanagement.repositories.FigureRepository;
import persistence.PersistenceContext;

import java.util.List;
import java.util.stream.Collectors;

public class DecommissionFigureController {
    private final FigureRepository figureRepository = PersistenceContext.repositories().figures();

    public List<Figure> searchFigures(String keyword) {
        return figureRepository.searchFigures(null, keyword)
                .stream()
                .filter(f -> !f.isDecommissioned())
                .collect(Collectors.toList());
    }

    public void decommissionFigure(Long figureId) {
        Figure figure = figureRepository.ofIdentity(figureId)
                .orElseThrow(() -> new IllegalArgumentException("Figure not found."));
        figure.decommission();
        figureRepository.save(figure);
    }
}