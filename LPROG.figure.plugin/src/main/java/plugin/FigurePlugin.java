package plugin;

import lprog.FigureLexer;
import lprog.FigureParser;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

public class FigurePlugin {

    public boolean analyzeFigure(String filePath) {
        try {
            InputStream is = new FileInputStream(filePath);
            FigureLexer lexer = new FigureLexer(CharStreams.fromStream(is));
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            FigureParser parser = new FigureParser(tokens);

            // SilentErrorListener ignore syntax errors
            //parser.removeErrorListeners();
            //parser.addErrorListener(new SilentErrorListener());

            ParseTree tree = parser.program();

            FigureVisitor visitor = new FigureVisitor();
            visitor.visit(tree);

            return visitor.isValid();

        } catch (IOException e) {
            System.err.println("Error reading file: " + filePath);
            e.printStackTrace();
            return false;
        }
    }

}