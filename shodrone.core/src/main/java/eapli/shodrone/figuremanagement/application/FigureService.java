package eapli.shodrone.figuremanagement.application;

import eapli.shodrone.utentemanagement.domain.Figure;
import persistence.FigureRepository;

import java.util.List;

public class FigureService {
    private final FigureRepository repository;

    public FigureService(FigureRepository repository) {
        this.repository = repository;
    }

    public List<Figure> listActiveFigures() {
        return repository.findAllActive();
    }

    public List<Figure> searchFigures(String category, String keyword) {
        return repository.searchByCategoryOrKeyword(category, keyword);
    }

    public void addFigure(Figure figure) {
        repository.save(figure);
    }

    public void decommissionFigure(String code) {
        Figure figure = repository.findByCode(code)
                .orElseThrow(() -> new IllegalArgumentException("Figure not found"));
        figure.setStatus("decommissioned");
        repository.save(figure);
    }
}