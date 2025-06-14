package plugin;

import lprog.GrammarLexer;
import lprog.GrammarParser;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

public class GrammarPlugin {

    public boolean analyzeGrammar(String filePath) {
        try {
            InputStream is = new FileInputStream(filePath);
            GrammarLexer lexer = new GrammarLexer(CharStreams.fromStream(is));
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            GrammarParser parser = new GrammarParser(tokens);

            // SilentErrorListener ignore syntax errors
            //parser.removeErrorListeners();
            //parser.addErrorListener(new SilentErrorListener());

            ParseTree tree = parser.program();

            GrammarVisitor visitor = new GrammarVisitor();
            visitor.visit(tree);

            return visitor.isValid();

        } catch (IOException e) {
            System.err.println("Error reading file: " + filePath);
            e.printStackTrace();
            return false;
        }
    }

}