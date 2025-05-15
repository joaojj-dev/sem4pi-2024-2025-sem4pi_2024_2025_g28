package eapli.shodrone.app.backoffice.console.presentation.authz.category;

import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.figuremanagement.application.EditCategoryController;
import eapli.shodrone.figuremanagement.domain.Category;

public class EditCategoryUI extends AbstractUI {

    private final EditCategoryController controller = new EditCategoryController();

    @Override
    protected boolean doShow() {
        final String currentName = Console.readLine("Current Category Name");
        final String newName = Console.readLine("New Category Name");

        try {
            Category updated = controller.editCategory(currentName, newName);
            System.out.println("Category updated successfully:\n" + updated);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (final IntegrityViolationException | ConcurrencyException e) {
            System.out.println("That category name is already in use or the category does not exist.");
        }

        return false;
    }

    @Override
    public String headline() {
        return "Edit Category";
    }
}
