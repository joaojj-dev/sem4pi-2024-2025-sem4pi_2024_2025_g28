package lprog;

import lprog.GrammarLexer;
import lprog.GrammarParser;
import org.antlr.v4.gui.TreeViewer;

import javax.swing.*;
import java.util.List;
import plugin.PluginLoader;
import plugin.DronePlugin;
import plugin.impl.GrammarPlugin;

import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.BaseErrorListener;
import org.antlr.v4.runtime.Recognizer;
import org.antlr.v4.runtime.RecognitionException;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;
import java.util.stream.Collectors;
public class Main {
    public static void main(String[] args) {
        try {
            PluginLoader loader = new PluginLoader();
            loader.registerPlugin(new GrammarPlugin());

            Path resourcesPath = Paths.get("LPROG.drone.plugin/src/main/resources");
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

            DronePlugin plugin = loader.getPluginByLanguage("Grammar");
            if (plugin != null) {
                try {
                    GrammarLexer lexer = new GrammarLexer(CharStreams.fromString(program));
                    CommonTokenStream tokens = new CommonTokenStream(lexer);
                    GrammarParser parser = new GrammarParser(tokens);

                    parser.removeErrorListeners();
                    parser.addErrorListener(new BaseErrorListener() {
                        @Override
                        public void syntaxError(Recognizer<?, ?> recognizer, Object offendingSymbol, int line, int charPositionInLine, String msg, RecognitionException e) {
                            System.err.printf("Erro de sintaxe na linha %d:%d - %s%n", line, charPositionInLine, msg);
                        }
                    });

                    ParseTree tree = parser.program();
                    System.out.println("Árvore de análise gerada com sucesso.");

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
                System.out.println("Plugin para a linguagem 'Grammar' não encontrado.");
            }
        } catch (Exception e) {
            System.err.println("Erro inesperado: " + e.getMessage());
        }
    }
}