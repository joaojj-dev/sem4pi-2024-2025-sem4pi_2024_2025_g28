package plugin;

import lprog.ShowDSLBaseListener;
import org.antlr.v4.runtime.tree.ErrorNode;

public class ShowListener extends ShowDSLBaseListener {

    private boolean isValid = true;

    @Override
    public void visitErrorNode(ErrorNode node) {
        isValid = false;
    }

    public boolean isValidDSL() {
        return isValid;
    }
}
