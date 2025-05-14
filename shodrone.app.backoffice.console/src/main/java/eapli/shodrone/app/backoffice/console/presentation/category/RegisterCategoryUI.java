package eapli.shodrone.app.backoffice.console.presentation.category;


import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.figuremanagement.application.RegisterCategoryController;
import eapli.shodrone.figuremanagement.domain.Category;

public class RegisterCategoryUI extends AbstractUI {

    private final RegisterCategoryController controller = new RegisterCategoryController();

    @Override
    protected boolean doShow() {
        final String name = Console.readLine("Name");
        final boolean status = Console.readBoolean("Status (true/false)");

        try {
            Category category = this.controller.registerCategory(name, status);
            System.out.println("Category added successfully: " + category);
        } catch (final IntegrityViolationException | ConcurrencyException e) {
            System.out.println("That category name is already in use.");
        }

        return false;
    }

    @Override
    public String headline() {
        return "Register Category";
    }
}
