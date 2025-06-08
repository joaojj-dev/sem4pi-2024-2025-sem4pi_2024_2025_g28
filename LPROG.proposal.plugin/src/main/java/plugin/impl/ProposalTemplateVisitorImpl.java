package plugin.impl;

import lprog.ProposalTemplateBaseVisitor;
import lprog.ProposalTemplateParser;

public class ProposalTemplateVisitorImpl extends ProposalTemplateBaseVisitor<Void> {
    @Override
    public Void visitProgram(ProposalTemplateParser.ProgramContext ctx) {
        System.out.println("Visitando programa...");
        return super.visitProgram(ctx);
    }
}