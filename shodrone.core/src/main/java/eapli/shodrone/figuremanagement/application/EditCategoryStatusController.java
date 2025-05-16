package eapli.shodrone.figuremanagement.application;

import eapli.shodrone.figuremanagement.domain.Category;

public class EditCategoryStatusController {

    private final CategoryService service = new CategoryService();

    public Iterable<Category> listCategories() {
        return service.getAllCategories();
    }

    public Category findCategoryByName(String name) {
        return service.findByName(name);
    }

    public Category updateStatus(String name, boolean newStatus) {
        return service.updateStatus(name, newStatus);
    }
}
