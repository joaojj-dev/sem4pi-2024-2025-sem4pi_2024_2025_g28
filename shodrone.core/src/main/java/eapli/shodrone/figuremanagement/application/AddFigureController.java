package eapli.shodrone.figuremanagement.application;

import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.shodrone.figuremanagement.domain.*;
import eapli.shodrone.figuremanagement.repositories.CategoryRepository;
import eapli.shodrone.figuremanagement.repositories.FigureRepository;
import eapli.shodrone.customermanagement.domain.Customer;
import persistence.PersistenceContext;

public class AddFigureController {

    private final FigureRepository figureRepository = PersistenceContext.repositories().figures();
    private final CategoryRepository categoryRepository = PersistenceContext.repositories().categories();

    public Figure addFigure(String code, String description, String categoryName, String version, boolean isPublic, Customer customer) {
        final var category = categoryRepository.ofIdentity(categoryName)
                .orElseThrow(() -> new IllegalArgumentException("Category not found"));

        if (!category.status()) {
            throw new IllegalArgumentException("Category is not active");
        }

        if (figureRepository.existsDuplicate(categoryName, code, description, version)) {
            throw new IllegalArgumentException("There is already created a figure with those data in Figure Catalogue! Please try again.");
        }

        SystemUser currentUser = AuthzRegistry.authorizationService().session()
                .orElseThrow(() -> new IllegalStateException("No authenticated user"))
                .authenticatedUser();

        final var figure = new Figure(category, new Description(description), new Code(code), version, isPublic, customer, currentUser);
        return figureRepository.save(figure);
    }
}