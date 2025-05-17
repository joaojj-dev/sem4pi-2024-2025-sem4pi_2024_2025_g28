package eapli.shodrone.app.backoffice.console.presentation.authz.figure;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.figuremanagement.application.DecommissionFigureController;
import eapli.shodrone.figuremanagement.domain.Figure;

import java.util.List;

public class DecommissionFigureUI extends AbstractUI{
    private final DecommissionFigureController controller = new DecommissionFigureController();

    @Override
    protected boolean doShow() {
        System.out.println("You can search by category, code, description or version of a Figure. Do your search below:");
        String keyword = Console.readLine("");

        List<Figure> results = controller.searchFigures(keyword);

        if (results.isEmpty()) {
            System.out.println("No figures found.");
            return false;
        }

        System.out.println("Search Results:");
        String format = "| %-3s | %-15s | %-10s | %-25s | %-10s | %-12s |%n";
        String separator = "+-----+-----------------+------------+---------------------------+------------+--------------+";
        System.out.printf(separator + "%n");
        System.out.printf(format, "#", "Category", "Code", "Description", "Version", "Public");
        System.out.printf(separator + "%n");
        int idx = 1;
        for (Figure f : results) {
            String isPublicStr = f.isPublic() ? "Yes" : "No";
            System.out.printf(format, idx++, f.categoryName(), f.code().toString(), f.description().toString(), f.version(), isPublicStr);
        }
        System.out.printf(separator + "%n");

        int option = Console.readInteger("Select the number of the figure to be decommissioned (or 0 to cancel):");
        if (option < 1 || option > results.size()) {
            System.out.println("Operation cancelled.");
            return false;
        }

        Figure selected = results.get(option - 1);
        System.out.print("Are you sure you want to decommission the figure from the catalogue? (yes/no): ");
        String confirm = Console.readLine("").trim().toLowerCase();
        if (!confirm.equals("yes") && !confirm.equals("y")) {
            System.out.println("Operation cancelled.");
            return false;
        }

        controller.decommissionFigure(selected.id());
        System.out.println("Figure successfully decommissioned.");
        return false;
    }

    @Override
    public String headline() {
        return "Decommission Figure from the Catalogue ";
    }
}