package plugin;

import lprog.FigureBaseListener;
import org.antlr.v4.runtime.tree.ErrorNode;

public class FigureListener extends FigureBaseListener {

    private boolean isValid = true;

    @Override
    public void visitErrorNode(ErrorNode node) {
        isValid = false;
    }

    public boolean isValidDSL() {
        return isValid;
    }
}