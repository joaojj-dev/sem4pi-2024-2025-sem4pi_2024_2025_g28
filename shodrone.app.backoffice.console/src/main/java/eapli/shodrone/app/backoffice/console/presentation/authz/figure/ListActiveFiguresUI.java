package eapli.shodrone.app.backoffice.console.presentation.authz.figure;

import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.figuremanagement.application.FigureService;
import eapli.shodrone.figuremanagement.domain.Figure;

import java.util.List;

public class ListActiveFiguresUI extends AbstractUI {

    private final FigureService service = new FigureService();

    @Override
    protected boolean doShow() {
        List<Figure> figures = service.listAllPublicFigures();

        if (figures.isEmpty()) {
            System.out.println("There are no public figures in the Catalogue.");
        } else {
            System.out.println("Public figures in the Catalogue:");
            for (Figure f : figures) {
                System.out.printf("Category: %s | Code: %s | Description: %s | Version: %s\n",
                        f.categoryName(), f.code().toString(), f.description().toString(), f.version());
            }
        }
        return false;
    }

    @Override
    public String headline() {
        return "List Active Figures in the Catalogue";
    }
}