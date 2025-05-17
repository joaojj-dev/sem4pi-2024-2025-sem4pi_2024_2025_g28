package eapli.shodrone.app.backoffice.console.presentation.authz.figure;

import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.figuremanagement.application.FigureService;
import eapli.shodrone.figuremanagement.domain.Figure;

import java.util.List;
import java.util.stream.Collectors;

public class ListActiveFiguresUI extends AbstractUI {

    private final FigureService service = new FigureService();

    @Override
    protected boolean doShow() {
        List<Figure> figures = service.listAllPublicFigures()
                .stream()
                .filter(f -> !f.isDecommissioned())
                .collect(Collectors.toList());

        if (figures.isEmpty()) {
            System.out.println("There are no public figures in the Catalogue.");
        } else {
            System.out.println("Public figures in the Catalogue:");
            String format = "| %-15s | %-10s | %-25s | %-10s |%n";
            String separator = "+-----------------+------------+---------------------------+------------+";
            System.out.println(separator);
            System.out.printf(format, "Category", "Code", "Description", "Version");
            System.out.println(separator);
            for (Figure f : figures) {
                System.out.printf(format, f.categoryName(), f.code().toString(), f.description().toString(), f.version());
            }
            System.out.println(separator);
        }
        return false;
    }

    @Override
    public String headline() {
        return "List Active Figures in the Catalogue";
    }
}