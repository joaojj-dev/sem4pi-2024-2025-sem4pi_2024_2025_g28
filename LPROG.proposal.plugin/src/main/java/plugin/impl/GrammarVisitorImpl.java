package plugin.impl;

import lprog.GrammarBaseVisitor;
import lprog.GrammarParser;

public class GrammarVisitorImpl extends GrammarBaseVisitor<Void> {
    @Override
    public Void visitProgram(GrammarParser.ProgramContext ctx) {
        System.out.println("Visitando programa...");
        return super.visitProgram(ctx);
    }
}