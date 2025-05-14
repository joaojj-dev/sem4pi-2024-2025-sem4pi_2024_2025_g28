package eapli.shodrone.figuremanagement.application;


import eapli.shodrone.figuremanagement.domain.Category;

import java.util.List;

public class CategoryController {
    private final CategoryService service;

    public CategoryController(CategoryService service) {
        this.service = service;
    }

    public Category addCategory(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Category name is required");
        }
        return service.addCategory(name);
    }

    public List<Category> listAllCategories() {
        return service.getAllCategories();
    }
}