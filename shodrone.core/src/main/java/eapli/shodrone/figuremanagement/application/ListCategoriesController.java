package eapli.shodrone.figuremanagement.application;

import eapli.shodrone.figuremanagement.domain.Category;
import eapli.shodrone.figuremanagement.repositories.CategoryRepository;
import persistence.PersistenceContext;

public class ListCategoriesController {

    private final CategoryRepository categoryRepository = PersistenceContext.repositories().categories();

    public Iterable<Category> listAvailableCategories() {
        return categoryRepository.findAll();
    }
    public Iterable<Category> listInactiveCategories() {
        return categoryRepository.findInactiveCategories();
    }
}