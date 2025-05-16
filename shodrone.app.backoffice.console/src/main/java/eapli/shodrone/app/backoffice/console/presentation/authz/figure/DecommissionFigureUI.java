package eapli.shodrone.app.backoffice.console.presentation.authz.figure;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.figuremanagement.application.DecommissionFigureController;
import eapli.shodrone.figuremanagement.domain.Figure;

import java.util.List;
import java.util.stream.Collectors;

public class DecommissionFigureUI extends AbstractUI{
    private final DecommissionFigureController controller = new DecommissionFigureController();

    @Override
    protected boolean doShow() {
        System.out.println("You can search by category, code, description or version of a Figure.Do your search below:");
        String keyword = Console.readLine("");

        List<Figure> results = controller.searchFigures(keyword)
                .stream()
                .filter(Figure::isPublic)
                .collect(Collectors.toList());

        if (results.isEmpty()) {
            System.out.println("No figures found.");
            return false;
        }

        System.out.println("Search Results:");
        int idx = 1;
        for (Figure f : results) {
            String isPublicStr = f.isPublic() ? "Yes" : "No";
            System.out.printf("%d) Category: %s | Code: %s | Description: %s | Version: %s | Public Figure: %s\n",
                    idx++, f.categoryName(), f.code().toString(), f.description().toString(), f.version(), isPublicStr);
        }

        int option = Console.readInteger("Select the number of the figure to be decommissioned (or 0 to cancel):");
        if (option < 1 || option > results.size()) {
            System.out.println("Operation cancelled.");
            return false;
        }

        Figure selected = results.get(option - 1);
        System.out.printf("Are you sure you want to decommission the figure from the catalogue? '%s'? (yes/no): ", selected.code());
        String confirm = Console.readLine("").trim().toLowerCase();
        if (!confirm.equals("yes") && !confirm.equals("y")) {
            System.out.println("Operation cancelled.");
            return false;
        }

        controller.decommissionFigure(selected.categoryName());
        System.out.println("Figure successfully decommissioned.");
        return false;
    }

    @Override
    public String headline() {
        return "Decommission Figure from the Catalogue ";
    }
}
