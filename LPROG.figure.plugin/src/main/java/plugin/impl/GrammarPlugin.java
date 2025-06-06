/*package plugin.impl;

import lprog.GrammarLexer;
import lprog.GrammarParser;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.ParseTree;
import plugin.FigurePlugin;

public class GrammarPlugin implements FigurePlugin {
    @Override
    public String getLanguageName() {
        return "Grammar";
    }

    @Override
    public boolean validateProgram(String program) {
        try {
            GrammarLexer lexer = new GrammarLexer(CharStreams.fromString(program));
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            GrammarParser parser = new GrammarParser(tokens);

            parser.removeErrorListeners();
            parser.addErrorListener(new BaseErrorListener() {
                @Override
                public void syntaxError(Recognizer<?, ?> recognizer, Object offendingSymbol, int line, int charPositionInLine, String msg, RecognitionException e) {
                    throw new RuntimeException(String.format("Erro de sintaxe na linha %d:%d - %s", line, charPositionInLine, msg));
                }
            });

            ParseTree tree = parser.program();
            return tree != null;
        } catch (Exception e) {
            System.err.println("Erro ao validar o programa: " + e.getMessage());
            return false;
        }
    }
}*/