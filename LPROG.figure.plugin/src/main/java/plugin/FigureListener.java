package plugin;

import org.antlr.v4.runtime.tree.ErrorNode;

public class FigureListener extends FigureMainListenerDSl {

    private boolean isValid = true;

    @Override
    public void visitErrorNode(ErrorNode node) {
        isValid = false;
    }

    public boolean isValidDSL() {
        return isValid;
    }
}