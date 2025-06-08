package plugin.impl;

import lprog.ProposalTemplateLexer;
import lprog.ProposalTemplateParser;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.ParseTree;
import plugin.ProposalPlugin;

public class ProposalTemplatePlugin implements ProposalPlugin {
    @Override
    public String getLanguageName() {
        return "ProposalTemplate";
    }

    @Override
    public boolean validateProgram(String program) {
        try {
            ProposalTemplateLexer lexer = new ProposalTemplateLexer(CharStreams.fromString(program));
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            ProposalTemplateParser parser = new ProposalTemplateParser(tokens);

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
}