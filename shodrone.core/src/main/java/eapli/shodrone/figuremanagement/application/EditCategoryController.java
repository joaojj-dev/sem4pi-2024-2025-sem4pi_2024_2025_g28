package eapli.shodrone.figuremanagement.application;

import eapli.shodrone.figuremanagement.domain.Category;

public class EditCategoryController {

    private final CategoryService service = new CategoryService();

    public Iterable<Category> listInactiveCategories() {
        return service.getInactiveCategories();
    }

    public void editCategory(String currentName, String newName) {
        if (currentName.equals(newName)) {
            throw new IllegalArgumentException("New name must be different from the current name.");
        }

        if (service.findByName(newName) != null) {
            throw new IllegalArgumentException("A category with the new name already exists.");
        }

        service.deleteCategory(currentName);
        service.addCategory(newName);
    }
}
