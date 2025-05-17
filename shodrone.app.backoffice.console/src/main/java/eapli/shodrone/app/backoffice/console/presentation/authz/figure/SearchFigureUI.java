package eapli.shodrone.app.backoffice.console.presentation.authz.figure;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.figuremanagement.application.SearchFigureController;
import eapli.shodrone.figuremanagement.domain.Figure;

import java.util.List;
import java.util.stream.Collectors;

public class SearchFigureUI extends AbstractUI {

    private final SearchFigureController controller = new SearchFigureController();

    @Override
    protected boolean doShow() {
        System.out.println("You can search by category, code, description or version of a Figure. Do your search below");
        String keyword = Console.readLine("");

        List<Figure> results = controller.searchFigures(null, keyword)
                .stream()
                .filter(f -> !f.isDecommissioned())
                .collect(Collectors.toList());

        if (results.isEmpty()) {
            System.out.println("No figures found.");
        } else {
            System.out.println("Search Results:");
            String format = "| %-15s | %-10s | %-25s | %-10s | %-12s |%n";
            String separator = "+-----------------+------------+---------------------------+------------+--------------+";
            System.out.printf(separator + "%n");
            System.out.printf(format, "Category", "Code", "Description", "Version", "Public");
            System.out.printf(separator + "%n");
            for (Figure f : results) {
                String isPublicStr = f.isPublic() ? "Yes" : "No";
                System.out.printf(format, f.categoryName(), f.code().toString(), f.description().toString(), f.version(), isPublicStr);
            }
            System.out.printf(separator + "%n");
        }
        return false;
    }

    @Override
    public String headline() {
        return "Search in the Figure Catalogue";
    }
}