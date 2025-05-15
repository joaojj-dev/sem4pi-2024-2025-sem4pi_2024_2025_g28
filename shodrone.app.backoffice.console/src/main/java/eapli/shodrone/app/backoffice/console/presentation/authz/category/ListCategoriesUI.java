package eapli.shodrone.app.backoffice.console.presentation.authz.category;

import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.figuremanagement.application.ListCategoriesController;
import eapli.shodrone.figuremanagement.domain.Category;

public class ListCategoriesUI extends AbstractUI {

    private final ListCategoriesController controller = new ListCategoriesController();

    @Override
    protected boolean doShow() {
        System.out.println("Listing all categories:");

        Iterable<Category> categories = controller.listAvailableCategories();
        for (Category category : categories) {
            String status = category.status() ? "active" : "inactive";
            System.out.println(category.name() + " - " + status);
        }

        return false;
    }

    @Override
    public String headline() {
        return "List Categories";
    }
}