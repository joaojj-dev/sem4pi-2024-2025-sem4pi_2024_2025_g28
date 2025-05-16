package eapli.shodrone.figuremanagement.application;

import eapli.shodrone.figuremanagement.domain.*;
import eapli.shodrone.figuremanagement.repositories.CategoryRepository;
import eapli.shodrone.figuremanagement.repositories.FigureRepository;
import persistence.PersistenceContext;

public class AddFigureController {

    private final FigureRepository figureRepository = PersistenceContext.repositories().figures();
    private final CategoryRepository categoryRepository = PersistenceContext.repositories().categories();

    public Figure addFigure(String code, String description, String categoryName, String version, boolean isPublic) {
        final var category = categoryRepository.ofIdentity(categoryName)
                .orElseThrow(() -> new IllegalArgumentException("Category not found"));

        if (!category.status()) {
            throw new IllegalArgumentException("Category is not active");
        }

        final var figure = new Figure(category, new Description(description), new Code(code), version);
        figure.setPublic(isPublic);
        return figureRepository.save(figure);
    }
}