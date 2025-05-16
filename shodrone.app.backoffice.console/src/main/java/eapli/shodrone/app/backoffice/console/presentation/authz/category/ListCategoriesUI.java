package eapli.shodrone.app.backoffice.console.presentation.authz.category;

import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.figuremanagement.application.ListCategoriesController;
import eapli.shodrone.figuremanagement.domain.Category;

import java.time.format.DateTimeFormatter;

public class ListCategoriesUI extends AbstractUI {

    private final ListCategoriesController controller = new ListCategoriesController();

    @Override
    protected boolean doShow() {
        System.out.println("Listing all categories:");

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy - HH:mm");
        Iterable<Category> categories = controller.listAvailableCategories();
        for (Category category : categories) {
            String status = category.status() ? "active" : "inactive";
            String formattedDate = category.creationDate().format(formatter);
            System.out.println(category.name() + " - " + status + " - Created: " + formattedDate);
        }

        return false;
    }


    @Override
    public String headline() {
        return "List Categories";
    }
}