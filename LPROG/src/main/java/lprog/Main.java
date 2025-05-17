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
            String inputFile = "C:\\Users\\dinis\\IdeaProjects\\sem4pi-2024-2025-sem4pi_2024_2025_g28\\LPROG\\src\\main\\java\\lprog\\input.txt";
            String input = new String(Files.readAllBytes(Paths.get(inputFile)));

            GrammarLexer lexer = new GrammarLexer(CharStreams.fromString(input));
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

            System.out.println("Árvore de análise: " + tree.toStringTree(parser));
            Trees.inspect(tree, List.of(parser.getRuleNames()));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}