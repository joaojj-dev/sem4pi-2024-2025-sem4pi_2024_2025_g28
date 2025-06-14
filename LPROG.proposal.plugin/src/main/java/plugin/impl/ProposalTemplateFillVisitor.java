package plugin.impl;

import lprog.ProposalTemplateBaseVisitor;
import lprog.ProposalTemplateParser;
import org.antlr.v4.runtime.tree.TerminalNode;

import java.util.Map;

public class ProposalTemplateFillVisitor extends ProposalTemplateBaseVisitor<StringBuilder> {
    private final Map<String, String> data;

    public ProposalTemplateFillVisitor(Map<String, String> data) {
        this.data = data;
    }

    @Override
    public StringBuilder visitProgram(ProposalTemplateParser.ProgramContext ctx) {
        return visitChildren(ctx);
    }

    @Override
    public StringBuilder visitDroneListPT(ProposalTemplateParser.DroneListPTContext ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append(ctx.getStart().getText()).append(System.lineSeparator());

        // MODEL_PLACEHOLDER child(2), separator child(3), QUANTITY_PLACEHOLDER child(4), suffix child(5)
        String separator = ctx.getChild(3).getText();  // " – "
        String suffix    = ctx.getChild(5).getText();  // " unidades."

        String[] modelos     = data.getOrDefault("[model]",    "").split("\\r?\\n");
        String[] quantidades = data.getOrDefault("[quantity]", "").split("\\r?\\n");

        for (int i = 0; i < modelos.length; i++) {
            String modelo = modelos[i].trim();
            String qtd    = i < quantidades.length ? quantidades[i].trim() : "";
            sb.append(modelo)
                    .append(separator)
                    .append(qtd)
                    .append(suffix)
                    .append(System.lineSeparator());
        }
        sb.append(System.lineSeparator());
        return sb;
    }

    @Override
    public StringBuilder visitDroneListEN(ProposalTemplateParser.DroneListENContext ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append(ctx.getStart().getText()).append(System.lineSeparator());

        String separator = ctx.getChild(3).getText();  // " – "
        String suffix = ctx.getChild(5).getText();  // " units."

        String[] modelos = data.getOrDefault("[model]","").split("\\r?\\n");
        String[] quantidades = data.getOrDefault("[quantity]", "").split("\\r?\\n");

        for (int i = 0; i < modelos.length; i++) {
            String modelo = modelos[i].trim();
            String qtd    = i < quantidades.length ? quantidades[i].trim() : "";
            sb.append(modelo)
                    .append(separator)
                    .append(qtd)
                    .append(suffix)
                    .append(System.lineSeparator());
        }
        sb.append(System.lineSeparator());
        return sb;
    }

    @Override
    public StringBuilder visitFigureListPT(ProposalTemplateParser.FigureListPTContext ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append(ctx.getStart().getText()).append(System.lineSeparator());

        // child(2) = POSITION_IN_SHOW_PLACEHOLDER, child(3) = " – ", child(4) = FIGURE_NAME_PLACEHOLDER
        String separator = ctx.getChild(3).getText();  // agora apanha corretamente " – "

        String[] posicoes = data.getOrDefault("[position in show]", "").split("\\r?\\n");
        String[] figuras  = data.getOrDefault("[figure name]",     "").split("\\r?\\n");

        for (int i = 0; i < posicoes.length; i++) {
            sb.append(posicoes[i].trim())
                    .append(separator)
                    .append(i < figuras.length ? figuras[i].trim() : "")
                    .append(System.lineSeparator());
        }
        sb.append(System.lineSeparator());
        return sb;
    }

    @Override
    public StringBuilder visitFigureListEN(ProposalTemplateParser.FigureListENContext ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append(ctx.getStart().getText()).append(System.lineSeparator());

        String separator = ctx.getChild(3).getText();  // " – "

        String[] posicoes = data.getOrDefault("[position in show]", "").split("\\r?\\n");
        String[] figuras  = data.getOrDefault("[figure name]",     "").split("\\r?\\n");

        for (int i = 0; i < posicoes.length; i++) {
            sb.append(posicoes[i].trim())
                    .append(separator)
                    .append(i < figuras.length ? figuras[i].trim() : "")
                    .append(System.lineSeparator());
        }
        sb.append(System.lineSeparator());
        return sb;
    }

    @Override
    public StringBuilder visitTerminal(TerminalNode node) {
        String text = node.getText();
        if ("<EOF>".equals(text)) {
            return new StringBuilder();
        }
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