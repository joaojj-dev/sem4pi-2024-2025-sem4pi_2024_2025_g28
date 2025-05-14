package eapli.shodrone.figuremanagement.application;

import eapli.shodrone.figuremanagement.domain.Category;

public class RegisterCategoryController {

    private final CategoryService categoryService = new CategoryService();

    public Category registerCategory(final String name, final boolean status) {
        return categoryService.addCategory(name, status);
    }
}