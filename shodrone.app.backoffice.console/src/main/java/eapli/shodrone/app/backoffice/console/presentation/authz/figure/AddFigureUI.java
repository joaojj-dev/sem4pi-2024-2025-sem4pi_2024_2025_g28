package eapli.shodrone.app.backoffice.console.presentation.authz.figure;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.figuremanagement.application.AddFigureController;
import eapli.shodrone.figuremanagement.application.ListCategoriesController;
import eapli.shodrone.figuremanagement.domain.Category;

import java.util.ArrayList;
import java.util.List;

public class AddFigureUI extends AbstractUI {

    private final AddFigureController controller = new AddFigureController();
    private final ListCategoriesController listCategoriesController = new ListCategoriesController();

    @Override
    protected boolean doShow() {
        System.out.println("Available Categories:");
        Iterable<Category> categoriesIterable = listCategoriesController.listInactiveCategories();
        List<Category> categories = new ArrayList<>();
        int idx = 1;
        for (Category category : categoriesIterable) {
            categories.add(category);
            System.out.println(idx + " - " + category.name());
            idx++;
        }

        int categoryOption = -1;
        while (categoryOption < 1 || categoryOption > categories.size()) {
            categoryOption = Console.readInteger("Select a Category (number)");
            if (categoryOption < 1 || categoryOption > categories.size()) {
                System.out.println("Invalid option. Please select a valid category number.");
            }
        }
        String categoryName = categories.get(categoryOption - 1).name();

        final String code = Console.readLine("Code");
        final String description = Console.readLine("Description");
        final String version = Console.readLine("Version");

        Boolean isPublic = null;
        while (isPublic == null) {
            String input = Console.readLine("Is the figure public? (yes/no)").trim().toLowerCase();
            if (input.equals("y") || input.equals("yes")) {
                isPublic = true;
            } else if (input.equals("n") || input.equals("no")) {
                isPublic = false;
            } else {
                System.out.println("Invalid input. Please enter 'y' for yes or 'n' for no.");
            }
        }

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