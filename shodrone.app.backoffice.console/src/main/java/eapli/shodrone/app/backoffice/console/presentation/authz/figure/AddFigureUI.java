package eapli.shodrone.app.backoffice.console.presentation.authz.figure;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.figuremanagement.application.ListCustomersController;
import eapli.shodrone.figuremanagement.application.AddFigureController;
import eapli.shodrone.figuremanagement.application.ListCategoriesController;
import eapli.shodrone.customermanagement.domain.Customer;
import eapli.shodrone.figuremanagement.domain.Category;

import java.util.ArrayList;
import java.util.List;

public class AddFigureUI extends AbstractUI {

    private final AddFigureController controller = new AddFigureController();
    private final ListCategoriesController listCategoriesController = new ListCategoriesController();
    private final ListCustomersController listCustomersController = new ListCustomersController();

    @Override
    protected boolean doShow() {
        String isForCustomer = Console.readLine("Is this figure for a specific customer? (yes/no)");
        boolean isPublic;
        Customer selectedCustomer = null;

        if (isForCustomer.trim().equalsIgnoreCase("yes") || isForCustomer.trim().equalsIgnoreCase("y")) {
            isPublic = false;

            Iterable<Customer> customersIterable = listCustomersController.listActiveCustomers();
            List<Customer> customers = new ArrayList<>();
            int idx = 1;
            System.out.println("Available Customers:");
            for (Customer c : customersIterable) {
                customers.add(c);
                System.out.printf("%d - Name: %s (VAT Number: %s)%n", idx++, c.name(), c.vatNumber());
            }
            if (customers.isEmpty()) {
                System.out.println("No active customers available.");
                return false;
            }
            int customerOption = -1;
            while (customerOption < 1 || customerOption > customers.size()) {
                customerOption = Console.readInteger("Select a Customer (through the number)");
                if (customerOption < 1 || customerOption > customers.size()) {
                    System.out.println("Invalid option. Please select a valid customer number.");
                }
            }
            selectedCustomer = customers.get(customerOption - 1);
        } else if (isForCustomer.trim().equalsIgnoreCase("no") || isForCustomer.trim().equalsIgnoreCase("n")) {
            isPublic = true;
        } else {
            System.out.println("Invalid option. Operation cancelled.");
            return false;
        }

        System.out.println("Available Categories:");
        Iterable<Category> categoriesIterable = listCategoriesController.listActiveCategories();
        List<Category> categories = new ArrayList<>();
        int idx = 1;
        for (Category category : categoriesIterable) {
            categories.add(category);
            System.out.println(idx + " - " + category.name());
            idx++;
        }

        int categoryOption = -1;
        while (categoryOption < 1 || categoryOption > categories.size()) {
            categoryOption = Console.readInteger("Select a Category (through the number)");
            if (categoryOption < 1 || categoryOption > categories.size()) {
                System.out.println("Invalid option. Please select a valid category number.");
            }
        }
        String categoryName = categories.get(categoryOption - 1).name();

        final String code = Console.readLine("Code");
        final String description = Console.readLine("Description");
        final String version = Console.readLine("Version");

        try {
            controller.addFigure(code, description, categoryName, version, isPublic, selectedCustomer);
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