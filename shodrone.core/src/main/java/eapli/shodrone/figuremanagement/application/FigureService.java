package eapli.shodrone.figuremanagement.application;

import eapli.shodrone.figuremanagement.domain.Figure;
import eapli.shodrone.figuremanagement.repositories.FigureRepository;
import persistence.PersistenceContext;

import java.util.List;

public class FigureService {

    private final FigureRepository repository = PersistenceContext.repositories().figures();

    public List<Figure> listAllPublicFigures() {
        return repository.findAllActive();
    }
}