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
            System.out.println("Não existem figuras públicas no catálogo.");
        } else {
            System.out.println("Figuras públicas no catálogo:");
            for (Figure f : figures) {
                System.out.printf("Categoria: %s | Código: %s | Descrição: %s | Versão: %s\n",
                        f.categoryName(), f.code().toString(), f.description().toString(), f.version());
            }
        }
        return false;
    }

    @Override
    public String headline() {
        return "Listar Figuras Ativas do Catálogo";
    }
}