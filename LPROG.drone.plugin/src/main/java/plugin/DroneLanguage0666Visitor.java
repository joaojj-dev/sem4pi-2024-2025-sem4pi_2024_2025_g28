package plugin;

import lprog.DroneLanguage0666BaseVisitor;
import lprog.DroneLanguage0666Parser;

import java.util.*;

public class DroneLanguage0666Visitor extends DroneLanguage0666BaseVisitor<Object> {
    private final Map<String, Object> variables = new HashMap<>();
    private boolean validProgram = true;

    public boolean isValidProgram() {
        return validProgram;
    }

    @Override
    public Object visitProgram(DroneLanguage0666Parser.ProgramContext ctx) {
        try {
            visitChildren(ctx);
            return null;
        } catch (RuntimeException e) {
            validProgram = false;
            System.err.println("Error: " + e.getMessage());
            return null;
        }
    }

    @Override
    public Object visitVariableDeclaration(DroneLanguage0666Parser.VariableDeclarationContext ctx) {
        String name = ctx.ID().getText();
        Object value = visit(ctx.expression());
        System.out.println("Declared variable: " + name + " = " + formatValue(value));
        variables.put(name, value);
        return null;
    }

    @Override
    public Object visitVectorExpression(DroneLanguage0666Parser.VectorExpressionContext ctx) {
        return visit(ctx.vectorExpr());
    }

    @Override
    public Object visitVectorSubtraction(DroneLanguage0666Parser.VectorSubtractionContext ctx) {
        List<Double> left = (List<Double>) visit(ctx.vectorExpr(0));
        List<Double> right = (List<Double>) visit(ctx.vectorExpr(1));
        List<Double> result = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            result.add(left.get(i) - right.get(i));
        }
        return result;
    }

    @Override
    public Object visitArrayExpression(DroneLanguage0666Parser.ArrayExpressionContext ctx) {
        List<Object> vectors = new ArrayList<>();
        for (DroneLanguage0666Parser.VectorExprContext vecCtx : ctx.arrayExpr().vectorExpr()) {
            vectors.add(visit(vecCtx));
        }
        return vectors;
    }

    @Override
    public Object visitVectorExpr(DroneLanguage0666Parser.VectorExprContext ctx) {
        List<Double> vector = new ArrayList<>();
        vector.add((Double) visit(ctx.floatExpr(0)));
        vector.add((Double) visit(ctx.floatExpr(1)));
        vector.add((Double) visit(ctx.floatExpr(2)));
        return vector;
    }

    @Override
    public Object visitFloatExpr(DroneLanguage0666Parser.FloatExprContext ctx) {
        if (ctx.NUMBER() != null) {
            return Double.parseDouble(ctx.NUMBER().getText());
        } else if (ctx.op != null) {
            double left = (Double) visit(ctx.floatExpr(0));
            double right = (Double) visit(ctx.floatExpr(1));
            switch (ctx.op.getType()) {
                case DroneLanguage0666Parser.ADD: return left + right;
                case DroneLanguage0666Parser.SUB: return left - right;
                case DroneLanguage0666Parser.MUL: return left * right;
                case DroneLanguage0666Parser.DIV: return left / right;
            }
        } else if (ctx.PI() != null) {
            return Math.PI;
        } else if (ctx.ID() != null) {
            String id = ctx.ID().getText();
            if ("PI".equals(id)) return Math.PI;
            if (!variables.containsKey(id)) {
                throw new RuntimeException("Undefined variable: " + id);
            }
            return variables.get(id);
        }
        throw new RuntimeException("Invalid float expression");
    }

    @Override
    public Object visitInstructionsSection(DroneLanguage0666Parser.InstructionsSectionContext ctx) {
        System.out.println("instruction: " + ctx.getText());
        return super.visitInstructionsSection(ctx);
    }

    @Override
    public Object visitInstruction(DroneLanguage0666Parser.InstructionContext ctx) {
        visitChildren(ctx);
        return null;
    }

    public Map<String, Object> Objects() {
        return variables;
    }

    public boolean isValid(){
        return validProgram;
    }

    private String formatValue(Object value) {
        if (value instanceof double[]) {
            return Arrays.toString((double[]) value);
        } else if (value instanceof double[][]) {
            StringBuilder sb = new StringBuilder("[");
            for (double[] vec : (double[][]) value) {
                sb.append(Arrays.toString(vec)).append(", ");
            }
            if (sb.length() > 1) sb.setLength(sb.length() - 2);
            return sb.append("]").toString();
        }
        return value.toString();
    }
}