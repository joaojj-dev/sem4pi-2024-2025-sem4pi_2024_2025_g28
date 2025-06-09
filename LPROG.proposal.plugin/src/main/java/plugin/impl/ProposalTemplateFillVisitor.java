package plugin.impl;

import lprog.ProposalTemplateBaseVisitor;
import lprog.ProposalTemplateParser;
import org.antlr.v4.runtime.tree.TerminalNode;

import java.util.Map;

public class ProposalTemplateFillVisitor extends ProposalTemplateBaseVisitor<StringBuilder> {
    private final Map<String, String> data;
    private final StringBuilder result = new StringBuilder();

    public ProposalTemplateFillVisitor(Map<String, String> data) {
        this.data = data;
    }

    @Override
    public StringBuilder visitProgram(ProposalTemplateParser.ProgramContext ctx) {
        return visitChildren(ctx);
    }

    @Override
    public StringBuilder visitTerminal(TerminalNode node) {
        String text = node.getText();
        StringBuilder sb = new StringBuilder();
        if (data.containsKey(text)) {
            sb.append(data.get(text));
        } else {
            sb.append(text);
        }
        return sb;
    }

    @Override
    protected StringBuilder aggregateResult(StringBuilder aggregate, StringBuilder nextResult) {
        if (aggregate == null) aggregate = new StringBuilder();
        if (nextResult != null) aggregate.append(nextResult);
        return aggregate;
    }

    @Override
    protected StringBuilder defaultResult() {
        return new StringBuilder();
    }
}