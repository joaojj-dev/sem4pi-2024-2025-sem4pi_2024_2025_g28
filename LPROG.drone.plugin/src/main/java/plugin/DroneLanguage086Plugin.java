package plugin;

import lprog.DroneLanguage086Lexer;
import lprog.DroneLanguage086Parser;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

public class DroneLanguage086Plugin {

    public boolean analyzeGrammar(String filePath) {
        try {
            InputStream is = new FileInputStream(filePath);
            DroneLanguage086Lexer lexer = new DroneLanguage086Lexer(CharStreams.fromStream(is));
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            DroneLanguage086Parser parser = new DroneLanguage086Parser(tokens);

            // SilentErrorListener ignore syntax errors
            //parser.removeErrorListeners();
            //parser.addErrorListener(new SilentErrorListener());

            ParseTree tree = parser.program();

            DroneLanguage086Visitor visitor = new DroneLanguage086Visitor();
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
