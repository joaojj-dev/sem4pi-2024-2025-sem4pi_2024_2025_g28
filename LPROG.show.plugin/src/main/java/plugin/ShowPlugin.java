package plugin;


import lprog.ShowDSLLexer;
import lprog.ShowDSLParser;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.ParseTreeWalker;


public class ShowPlugin {

    public boolean analyzeFigureDSL(String showFile) {
        try {
            ShowDSLLexer lexer = new ShowDSLLexer(CharStreams.fromString(showFile));
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            ShowDSLParser parser = new ShowDSLParser(tokens);
            ParseTree tree = parser.show();
            ShowListener listener = new ShowListener();
            ParseTreeWalker.DEFAULT.walk(listener, tree);

            return listener.isValidDSL();

        } catch (Exception e) {
            System.err.println("An error occurred during parsing: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}
