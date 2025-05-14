package eapli.shodrone.figuremanagement.application;


import eapli.shodrone.figuremanagement.domain.Category;
import eapli.framework.io.util.Console;

public class AddCategoryUI {

    private final CategoryController controller;

    public AddCategoryUI(CategoryController controller) {
        this.controller = controller;
    }

    public boolean show() {
        System.out.println("\n--- Add New Category ---");

        final String name = Console.readLine("Category Name:");

        try {
            Category category = controller.addCategory(name);
            System.out.println("Category added successfully: " + category);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        }

        return false;
    }
}