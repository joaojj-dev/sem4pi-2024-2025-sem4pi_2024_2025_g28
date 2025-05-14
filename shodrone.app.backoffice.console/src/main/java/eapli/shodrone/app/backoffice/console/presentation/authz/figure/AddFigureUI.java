package eapli.shodrone.app.backoffice.console.presentation.figure;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.figuremanagement.application.AddFigureController;
import eapli.shodrone.figuremanagement.application.ListCategoriesController;
import eapli.shodrone.figuremanagement.domain.Category;

public class AddFigureUI extends AbstractUI {

    private final AddFigureController controller = new AddFigureController();
    private final ListCategoriesController listCategoriesController = new ListCategoriesController();

    @Override
    protected boolean doShow() {
        System.out.println("Available Categories:");
        Iterable<Category> categories = listCategoriesController.listAvailableCategories();
        categories.forEach(category -> System.out.println("- " + category.name()));

        final String categoryName = Console.readLine("Select a Category");
        final String code = Console.readLine("Code");
        final String description = Console.readLine("Description");
        final String version = Console.readLine("Version");
        final boolean isPublic = Console.readBoolean("Is the figure public? (true/false)");

        try {
            controller.addFigure(code, description, categoryName, version, isPublic);
            System.out.println("Figure added successfully.");
        } catch (Exception e) {
            System.out.println("Error adding figure: " + e.getMessage());
        }

        return false;
    }

    @Override
    public String headline() {
        return "Add Figure to the Catalogue";
    }
}