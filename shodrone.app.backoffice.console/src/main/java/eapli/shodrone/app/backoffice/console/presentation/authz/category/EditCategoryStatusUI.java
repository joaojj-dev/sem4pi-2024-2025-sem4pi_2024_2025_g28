package eapli.shodrone.app.backoffice.console.presentation.authz.category;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.figuremanagement.application.EditCategoryStatusController;
import eapli.shodrone.figuremanagement.domain.Category;

import java.util.ArrayList;
import java.util.List;

public class EditCategoryStatusUI extends AbstractUI {

    private final EditCategoryStatusController controller = new EditCategoryStatusController();

    @Override
    protected boolean doShow() {
        Iterable<Category> categories = controller.listCategories();

        List<Category> categoryList = new ArrayList<>();
        int index = 1;
        System.out.println("Available Categories:");
        for (Category cat : categories) {
            categoryList.add(cat);
            System.out.printf("%d. %s [Status: %s]%n", index++, cat.name(), cat.status() ? "Active" : "Inactive");
        }

        if (categoryList.isEmpty()) {
            System.out.println("No categories found.");
            return false;
        }

        System.out.printf("Select a category to edit [1-%d]: ", categoryList.size());
        final int choice = Console.readInteger("");

        if (choice < 1 || choice > categoryList.size()) {
            System.out.println("Invalid option.");
            return false;
        }

        final Category selectedCategory = categoryList.get(choice - 1);

        if (selectedCategory.status()) {
            final String confirm = Console.readLine("Category is active. Do you want to deactivate it? (y/n)");
            if (confirm.equalsIgnoreCase("y")) {
                controller.updateStatus(selectedCategory.name(), false);
                System.out.println("Category deactivated.");
            } else {
                System.out.println("Operation canceled.");
            }
        } else {
            final String confirm = Console.readLine("Category is inactive. Do you want to activate it? (y/n)");
            if (confirm.equalsIgnoreCase("y")) {
                controller.updateStatus(selectedCategory.name(), true);
                System.out.println("Category activated.");
            } else {
                System.out.println("Operation canceled.");
            }
        }

        return false;
    }

    @Override
    public String headline() {
        return "Edit Category Status";
    }
}
