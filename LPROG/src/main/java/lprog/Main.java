package lprog;

import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;
import org.antlr.v4.gui.Trees;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {
            // Caminho para o arquivo de entrada
            String inputFile = "C:\\Users\\dinis\\IdeaProjects\\sem4pi-2024-2025-sem4pi_2024_2025_g28\\LPROG\\src\\main\\java\\lprog\\input.txt";
            String input = new String(Files.readAllBytes(Paths.get(inputFile)));

            // Criação do lexer e parser
            GrammarLexer lexer = new GrammarLexer(CharStreams.fromString(input));
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            GrammarParser parser = new GrammarParser(tokens);

            // Parse da entrada
            ParseTree tree = parser.prog();

            // Exibição da árvore de análise em uma interface gráfica
            System.out.println("Árvore de análise: " + tree.toStringTree(parser));
            Trees.inspect(tree, List.of(parser.getRuleNames()));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}