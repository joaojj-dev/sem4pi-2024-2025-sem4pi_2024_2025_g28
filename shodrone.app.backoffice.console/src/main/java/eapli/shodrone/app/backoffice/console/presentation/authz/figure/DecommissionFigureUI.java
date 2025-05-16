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
        System.out.println("Pode pesquisar por categoria, código, descrição ou versão (ignora acentos e maiúsculas/minúsculas).");
        String keyword = Console.readLine("");

        List<Figure> results = controller.searchFigures(keyword)
                .stream()
                .filter(Figure::isPublic)
                .collect(Collectors.toList());

        if (results.isEmpty()) {
            System.out.println("Nenhuma figura encontrada.");
            return false;
        }

        System.out.println("Resultados da pesquisa:");
        int idx = 1;
        for (Figure f : results) {
            String isPublicStr = f.isPublic() ? "Yes" : "No";
            System.out.printf("%d) Categoria: %s | Código: %s | Descrição: %s | Versão: %s | Pública: %s\n",
                    idx++, f.categoryName(), f.code().toString(), f.description().toString(), f.version(), isPublicStr);
        }

        int option = Console.readInteger("Selecione o número da figura a descomissionar (0 para cancelar):");
        if (option < 1 || option > results.size()) {
            System.out.println("Operação cancelada.");
            return false;
        }

        Figure selected = results.get(option - 1);
        System.out.printf("Tem a certeza que pretende descomissionar a figura com código '%s'? (yes/no): ", selected.code());
        String confirm = Console.readLine("").trim().toLowerCase();
        if (!confirm.equals("yes") && !confirm.equals("y")) {
            System.out.println("Operação cancelada.");
            return false;
        }

        controller.decommissionFigure(selected.categoryName());
        System.out.println("Figura descomissionada com sucesso.");
        return false;
    }

    @Override
    public String headline() {
        return "Descomissionar Figura do Catálogo";
    }
}
