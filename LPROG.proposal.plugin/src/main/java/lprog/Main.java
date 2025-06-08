package lprog;

import org.antlr.v4.gui.TreeViewer;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.ParseTree;
import plugin.ProposalPlugin;
import plugin.PluginLoader;
import plugin.impl.ProposalTemplatePlugin;
import plugin.impl.ProposalTemplateVisitorImpl;

import javax.swing.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        try {
            PluginLoader loader = new PluginLoader();
            loader.registerPlugin(new ProposalTemplatePlugin());

            Path resourcesPath = Paths.get("LPROG.proposal.plugin/src/main/resources");
            List<String> files = Files.list(resourcesPath)
                    .filter(Files::isRegularFile)
                    .map(path -> path.getFileName().toString())
                    .collect(Collectors.toList());

            if (files.isEmpty()) {
                System.out.println("Nenhum ficheiro encontrado na pasta src/main/resources.");
                return;
            }

            System.out.println("Ficheiros disponíveis:");
            for (int i = 0; i < files.size(); i++) {
                System.out.printf("%d - %s%n", i + 1, files.get(i));
            }

            Scanner scanner = new Scanner(System.in);
            System.out.print("Selecione o número do ficheiro desejado: ");
            int choice = scanner.nextInt();

            if (choice < 1 || choice > files.size()) {
                System.out.println("Escolha inválida.");
                return;
            }

            String selectedFile = files.get(choice - 1);
            String inputFile = resourcesPath.resolve(selectedFile).toString();
            String program = new String(Files.readAllBytes(Paths.get(inputFile)));

            ProposalPlugin plugin = loader.getPluginByLanguage("ProposalTemplate");
            if (plugin != null) {
                try {
                    ProposalTemplateLexer lexer = new ProposalTemplateLexer(CharStreams.fromString(program));
                    CommonTokenStream tokens = new CommonTokenStream(lexer);
                    ProposalTemplateParser parser = new ProposalTemplateParser(tokens);

                    parser.removeErrorListeners();
                    parser.addErrorListener(new BaseErrorListener() {
                        @Override
                        public void syntaxError(Recognizer<?, ?> recognizer, Object offendingSymbol, int line, int charPositionInLine, String msg, RecognitionException e) {
                            System.err.printf("Erro de sintaxe na linha %d:%d - %s%n", line, charPositionInLine, msg);
                        }
                    });

                    ParseTree tree = parser.program();
                    System.out.println("Árvore de análise gerada com sucesso.");

                    // ---> ADIÇÃO: usar o ProposalTemplateVisitorImpl
                    ProposalTemplateVisitorImpl visitor = new ProposalTemplateVisitorImpl();
                    visitor.visit(tree);

                    // Mostrar a árvore visualmente
                    TreeViewer viewer = new TreeViewer(List.of(parser.getRuleNames()), tree);
                    JFrame frame = new JFrame("Árvore de Análise");
                    frame.add(viewer);
                    frame.setSize(800, 600);
                    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                    frame.setVisible(true);
                } catch (Exception e) {
                    System.err.println("Erro ao processar o programa: " + e.getMessage());
                }
            } else {
                System.out.println("Plugin para a linguagem 'ProposalTemplate' não encontrado.");
            }
        } catch (Exception e) {
            System.err.println("Erro inesperado: " + e.getMessage());
        }
    }
}
