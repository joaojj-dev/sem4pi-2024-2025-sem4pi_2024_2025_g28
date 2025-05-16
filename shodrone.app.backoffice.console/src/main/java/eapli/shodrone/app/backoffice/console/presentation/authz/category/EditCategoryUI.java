package eapli.shodrone.app.backoffice.console.presentation.authz.category;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.figuremanagement.application.EditCategoryController;
import eapli.shodrone.figuremanagement.domain.Category;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class EditCategoryUI extends AbstractUI {

    private final EditCategoryController controller = new EditCategoryController();

    @Override
    protected boolean doShow() {
        Iterable<Category> inactiveCategories = controller.listInactiveCategories();

        List<Category> categoryList = new ArrayList<>();
        int index = 1;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy - HH:mm");

        System.out.println("Inactive Categories:");
        for (Category cat : inactiveCategories) {
            categoryList.add(cat);
            String formattedDate = cat.creationDate().format(formatter);
            System.out.printf("%d. %s (Created: %s)%n", index++, cat.name(), formattedDate);
        }

        if (categoryList.isEmpty()) {
            System.out.println("No inactive categories available to edit.");
            return false;
        }

        int option = Console.readInteger("Select the category to edit [1-" + categoryList.size() + "]: ");
        if (option < 1 || option > categoryList.size()) {
            System.out.println("Invalid selection.");
            return false;
        }

        Category selected = categoryList.get(option - 1);
        String newName = Console.readLine("Enter new name for the category: ");

        try {
            controller.editCategory(selected.name(), newName);
            System.out.println("Category edited successfully.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        return false;
    }

    @Override
    public String headline() {
        return "Edit Inactive Category";
    }
}
