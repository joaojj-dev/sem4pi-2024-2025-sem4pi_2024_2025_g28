package plugin.impl;

import lprog.ShowProposalDocLexer;
import lprog.ShowProposalDocParser;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.ParseTree;
import plugin.ProposalPlugin;

public class ShowProposalDocPlugin implements ProposalPlugin {
    @Override
    public String getLanguageName() {
        return "ShowProposalDoc";
    }

    @Override
    public boolean validateProgram(String program) {
        try {
            ShowProposalDocLexer lexer = new ShowProposalDocLexer(CharStreams.fromString(program));
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            ShowProposalDocParser parser = new ShowProposalDocParser(tokens);

            parser.removeErrorListeners();
            parser.addErrorListener(new BaseErrorListener() {
                @Override
                public void syntaxError(Recognizer<?, ?> recognizer, Object offendingSymbol, int line, int charPositionInLine, String msg, RecognitionException e) {
                    throw new RuntimeException(String.format("Syntax error in line %d:%d - %s", line, charPositionInLine, msg));
                }
            });

            ParseTree tree = parser.program();
            return tree != null;
        } catch (Exception e) {
            System.err.println("ShowProposalDoc validation error: " + e.getMessage());
            return false;
        }
    }
}