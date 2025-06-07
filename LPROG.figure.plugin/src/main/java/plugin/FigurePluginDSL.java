package plugin;

import lprog.FigureLexer;
import lprog.FigureParser;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.ParseTreeWalker;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

public class FigurePluginDSL {

    public boolean analyzeFigureDSL(String filePath) {
        try {
            InputStream is = new FileInputStream(filePath);
            FigureLexer lexer = new FigureLexer(CharStreams.fromStream(is));
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            FigureParser parser = new FigureParser(tokens);
            ParseTree tree = parser.program();
            FigureListener listener = new FigureListener();
            ParseTreeWalker.DEFAULT.walk(listener, tree);

            return listener.isValidDSL();

        } catch (IOException e) {
            System.err.println("Error reading file: " + filePath);
            e.printStackTrace();
            return false;
        } catch (Exception e) {
            System.err.println("An error occurred during parsing: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}