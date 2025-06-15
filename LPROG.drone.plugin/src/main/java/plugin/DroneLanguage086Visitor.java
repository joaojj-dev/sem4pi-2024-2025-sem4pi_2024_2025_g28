package plugin;

import lprog.DroneLanguage086BaseVisitor;
import lprog.DroneLanguage086Parser;
import lprog.GrammarParser;

import java.util.*;

public class DroneLanguage086Visitor extends DroneLanguage086BaseVisitor<Object> {

    private final Map<String, Object> variables = new HashMap<>();
    private boolean isValid = true;

    @Override
    public Object visitProgram(DroneLanguage086Parser.ProgramContext ctx) {
        try {
            return visitChildren(ctx);
        } catch (RuntimeException e) {
            isValid = false;
            System.err.println("Program error: " + e.getMessage());
            return null;
        }
    }

    @Override
    public Object visitHeader(DroneLanguage086Parser.HeaderContext ctx) {
        System.out.println("DroneOne Language Version: " + ctx.versionNumber().getText());
        return null;
    }

    @Override
    public Object visitVariableDeclaration(DroneLanguage086Parser.VariableDeclarationContext ctx) {
        try {

            String name = ctx.ID().getText();
            Object value = visit(ctx.expression());
            if ("PI".equals(name)) {
                throw new RuntimeException("Cannot assign to constant PI");
            }
            variables.put(name, value);
            System.out.println("Declared variable: " + name + " = " + formatValue(value));
        } catch (RuntimeException e) {
            isValid = false;
            System.err.println("Error in variable declaration: " + e.getMessage());
        }
        return null;
    }

    @Override
    public Object visitVectorSubtraction(DroneLanguage086Parser.VectorSubtractionContext ctx) {
        double[] a = (double[]) visit(ctx.vectorExpr(0));
        double[] b = (double[]) visit(ctx.vectorExpr(1));
        return new double[] { a[0] - b[0], a[1] - b[1], a[2] - b[2] };
    }

    @Override
    public Object visitVectorExpr(DroneLanguage086Parser.VectorExprContext ctx) {
        double x = (Double) visit(ctx.floatExpr(0));
        double y = (Double) visit(ctx.floatExpr(1));
        double z = (Double) visit(ctx.floatExpr(2));
        return new double[] { x, y, z };
    }

    @Override
    public Object visitArrayExpr(DroneLanguage086Parser.ArrayExprContext ctx) {
        List<DroneLanguage086Parser.VectorExprContext> vectors = ctx.vectorExpr();
        double[][] array = new double[vectors.size()][];
        for (int i = 0; i < vectors.size(); i++) {
            array[i] = (double[]) visit(vectors.get(i));
        }
        return array;
    }

    @Override
    public Object visitFloatExpr(DroneLanguage086Parser.FloatExprContext ctx) {
        if (ctx.NUMBER() != null) {
            return Double.parseDouble(ctx.NUMBER().getText());
        } else if (ctx.ID() != null) {
            String id = ctx.ID().getText();
            if ("PI".equals(id)) {
                return Math.PI;
            }
            if (!variables.containsKey(id)) {
                throw new RuntimeException("Undefined variable: " + id);
            }
            return variables.get(id);
        } else if (ctx.op != null) {
            double left = (Double) visit(ctx.floatExpr(0));
            double right = (Double) visit(ctx.floatExpr(1));
            switch (ctx.op.getType()) {
                case DroneLanguage086Parser.ADD: return left + right;
                case DroneLanguage086Parser.SUB: return left - right;
                case DroneLanguage086Parser.MUL: return left * right;
                case DroneLanguage086Parser.DIV: return left / right;
            }
        }
        throw new RuntimeException("Invalid float expression");
    }

    @Override
    public Object visitInstruction(DroneLanguage086Parser.InstructionContext ctx) {
        try {
            System.out.println("Instruction: " + ctx.getText());
            return visitChildren(ctx);
        } catch (RuntimeException e) {
            isValid = false;
            System.err.println("Error in instruction: " + e.getMessage());
        }
        return null;
    }

    @Override
    public Void visitProgram(GrammarParser.ProgramContext ctx) {
        return null;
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

    public Map<String, Object> getVariables() {
        return variables;
    }

    public boolean isValid() {
        return isValid;
    }
}
