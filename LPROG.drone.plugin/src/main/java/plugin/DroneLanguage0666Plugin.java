package plugin;

import lprog.DroneLanguage0666Lexer;
import lprog.DroneLanguage0666Parser;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

public class DroneLanguage0666Plugin {

    public boolean analyzeGrammar(String filePath) {
        try {
            InputStream is = new FileInputStream(filePath);
            DroneLanguage0666Lexer lexer = new DroneLanguage0666Lexer(CharStreams.fromStream(is));
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            DroneLanguage0666Parser parser = new DroneLanguage0666Parser(tokens);

            // SilentErrorListener ignore syntax errors
            //parser.removeErrorListeners();
            //parser.addErrorListener(new SilentErrorListener());

            ParseTree tree = parser.program();

            DroneLanguage0666Visitor visitor = new DroneLanguage0666Visitor();
            visitor.visit(tree);

            //System.out.println(visitor.Objects());

            return visitor.isValid();

        } catch (IOException e) {
            System.err.println("Error reading file: " + filePath);
            e.printStackTrace();
            return false;
        }
    }
}
