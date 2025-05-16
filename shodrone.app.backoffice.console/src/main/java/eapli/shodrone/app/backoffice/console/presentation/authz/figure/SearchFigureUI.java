package eapli.shodrone.app.backoffice.console.presentation.authz.figure;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.figuremanagement.application.SearchFigureController;
import eapli.shodrone.figuremanagement.domain.Figure;

import java.util.List;

public class SearchFigureUI extends AbstractUI {

    private final SearchFigureController controller = new SearchFigureController();

    @Override
    protected boolean doShow() {
        System.out.println("Pode pesquisar por categoria, código, descrição ou versão (ignora acentos e maiúsculas/minúsculas).");
        String keyword = Console.readLine("");

        List<Figure> results = controller.searchFigures(null, keyword);

        if (results.isEmpty()) {
            System.out.println("Nenhuma figura encontrada.");
        } else {
            System.out.println("Resultados da pesquisa:");
            for (Figure f : results) {
                String isPublicStr = f.isPublic() ? "Yes" : "No";
                System.out.printf("Categoria: %s | Código: %s | Descrição: %s | Versão: %s | Pública: %s\n",
                        f.categoryName(), f.code().toString(), f.description().toString(), f.version(), isPublicStr);
            }
        }
        return false;
    }

    @Override
    public String headline() {
        return "Pesquisar Catálogo de Figuras";
    }
}