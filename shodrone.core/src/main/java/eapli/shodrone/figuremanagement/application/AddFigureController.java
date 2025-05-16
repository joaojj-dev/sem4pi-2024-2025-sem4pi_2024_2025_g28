package eapli.shodrone.figuremanagement.application;

import eapli.framework.general.domain.model.Designation;
import eapli.shodrone.figuremanagement.domain.*;
import eapli.shodrone.figuremanagement.repositories.CategoryRepository;
import eapli.shodrone.figuremanagement.repositories.FigureRepository;
import persistence.PersistenceContext;

import java.util.Optional;

public class AddFigureController {

    private final FigureRepository figureRepository = PersistenceContext.repositories().figures();
    private final CategoryRepository categoryRepository = PersistenceContext.repositories().categories();

    public Figure addFigure(String code, String description, String categoryName, String version, boolean isPublic) {
        final var category = categoryRepository.ofIdentity(String.valueOf(categoryName))
                .orElseThrow(() -> new IllegalArgumentException("Category not found"));

        if (figureRepository.existsByCategoryName(category.identity())) {
            throw new IllegalArgumentException("A figure with this category already exists");
        }

        final var figure = new Figure(category, new Description(description), new Code(code), version);
        figure.setPublic(isPublic);
        Figure savedFigure = figureRepository.save(figure);

        // Atualiza o status da categoria para true e guarda
        category.setStatus(true);
        categoryRepository.save(category);

        return savedFigure;
    }
}