package eapli.shodrone.figuremanagement.application;

import eapli.shodrone.figuremanagement.domain.Category;

public class EditCategoryController {

    private final CategoryService categoryService = new CategoryService();

    public Category editCategory(final String currentName, final String newName) {
        return categoryService.editCategory(currentName, newName);
    }
}
