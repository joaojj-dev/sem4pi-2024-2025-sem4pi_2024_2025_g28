package plugin;

import lprog.FigureBaseVisitor;
import lprog.FigureParser;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class FigureVisitor extends FigureBaseVisitor<Void> {
    private boolean isValid = true;

    private final Map<String, Double> variables = new HashMap<>();
    private final Set<String> declaredFiguresAndDrones = new HashSet<>();

    public boolean isValid() {
        return isValid;
    }

    @Override
    public Void visitDroneTypeDeclaration(FigureParser.DroneTypeDeclarationContext ctx) {
        String droneType = ctx.ID().getText();

        if (droneType == null || droneType.isEmpty()) {
            System.err.println("Erro: tipo de drone não pode ser vazio.");
            isValid = false;
            return null;
        }

        declaredFiguresAndDrones.add(droneType);
        return null;
    }

    @Override
    public Void visitVelocityDeclaration(FigureParser.VelocityDeclarationContext ctx) {
        String id = ctx.ID().getText();
        double value = evaluateExpression(ctx.positiveExpression().expression());

        if (value < 0) {
            System.err.printf("1Erro: velocidade '%s' não pode ser negativa (%.2f)%n", id, value);
            isValid = false;
            return null;
        }

        variables.put(id, value);
        return null;
    }

    @Override
    public Void visitCircleDeclaration(FigureParser.CircleDeclarationContext ctx) {
        try {
            String circleId = ctx.ID(0).getText();
            declaredFiguresAndDrones.add(circleId);

            for (int i = 1; i < ctx.ID().size(); i++) {
                String varName = ctx.ID(i).getText();
                if (!variables.containsKey(varName)) {
                    throw new RuntimeException("Erro: variável '" + varName + "' usada antes da declaração.");
                }
            }

            if (ctx.vectorParam() != null) {
                visit(ctx.vectorParam());
            }

            if (ctx.positiveExpression() != null) {
                evaluateExpression(ctx.positiveExpression().expression());
            }

        } catch (RuntimeException e) {
            System.err.println(e.getMessage());
            isValid = false;
        }

        return null;
    }

    @Override
    public Void visitCircumferenceDeclaration(FigureParser.CircumferenceDeclarationContext ctx) {
        try {
            String circumferenceId = ctx.ID(0).getText();
            declaredFiguresAndDrones.add(circumferenceId);

            for (int i = 1; i < ctx.ID().size(); i++) {
                String varName = ctx.ID(i).getText();
                if (!variables.containsKey(varName)) {
                    throw new RuntimeException("Erro: variável '" + varName + "' usada antes da declaração.");
                }
            }

            if (ctx.vectorParam() != null) {
                visit(ctx.vectorParam());
            }

            if (ctx.positiveExpression() != null) {
                evaluateExpression(ctx.positiveExpression().expression());
            }

        } catch (RuntimeException e) {
            System.err.println(e.getMessage());
            isValid = false;
        }

        return null;
    }

    @Override
    public Void visitPause(FigureParser.PauseContext ctx) {
        double duration = evaluateExpression(ctx.positiveExpression().expression());
        if (duration < 0) {
            System.err.printf("Erro: duração de pausa inválida (%.2f).%n", duration);
            isValid = false;
        }
        return null;
    }

    @Override
    public Void visitVector(FigureParser.VectorContext ctx) {
        try {
            double x = Double.parseDouble(ctx.NUMBER(0).getText());
            double y = Double.parseDouble(ctx.NUMBER(1).getText());
            double z = Double.parseDouble(ctx.NUMBER(2).getText());
        } catch (NumberFormatException e) {
            System.err.println("Erro: valores do vetor inválidos.");
            isValid = false;
        }
        return null;
    }

    @Override
    public Void visitDistanceDeclaration(FigureParser.DistanceDeclarationContext ctx) {
        String id = ctx.ID().getText();
        double value;

        try {
            value = evaluateExpression(ctx.positiveExpression().expression());
        } catch (RuntimeException e) {
            System.err.println(e.getMessage());
            isValid = false;
            return null;
        }

        if (value < 0) {
            System.err.printf("2Erro: distância '%s' não pode ser negativa (%.2f)%n", id, value);
            isValid = false;
        }

        variables.put(id, value);
        return null;
    }

    @Override
    public Void visitLineDeclaration(FigureParser.LineDeclarationContext ctx) {
        try {
            String lineId = ctx.ID(0).getText();
            declaredFiguresAndDrones.add(lineId);

            for (int i = 1; i < ctx.ID().size(); i++) {
                String varName = ctx.ID(i).getText();
                if (!variables.containsKey(varName) && !declaredFiguresAndDrones.contains(varName)) {
                    throw new RuntimeException("Erro: variável '" + varName + "' usada antes da declaração.");
                }
            }

            if (ctx.vectorParam() != null) {
                visit(ctx.vectorParam());
            }

            if (ctx.positiveExpression() != null) {
                evaluateExpression(ctx.positiveExpression().expression());
            }

        } catch (RuntimeException e) {
            System.err.println(e.getMessage());
            isValid = false;
        }

        return null;
    }

    @Override
    public Void visitRectangleDeclaration(FigureParser.RectangleDeclarationContext ctx) {
        try {
            String rectId = ctx.ID(0).getText();
            declaredFiguresAndDrones.add(rectId);

            for (int i = 1; i < ctx.ID().size(); i++) {
                String varName = ctx.ID(i).getText();
                if (!variables.containsKey(varName) && !declaredFiguresAndDrones.contains(varName)) {
                    throw new RuntimeException("Erro: variável '" + varName + "' usada antes da declaração.");
                }
            }
        } catch (RuntimeException e) {
            System.err.println(e.getMessage());
            isValid = false;
        }

        return null;
    }

    @Override
    public Void visitStatement(FigureParser.StatementContext ctx) {
        String id = ctx.ID().getText();

        if (!declaredFiguresAndDrones.contains(id)) {
            System.err.printf("Erro: figura '%s' usada antes da declaração.%n", id);
            isValid = false;
        }

        return visit(ctx.methodCall());
    }

    @Override
    public Void visitMethodCall(FigureParser.MethodCallContext ctx) {
        if (ctx.LIGHTSON() != null) {
            if (ctx.color() == null) {
                System.err.println("Erro: 'lightsOn' requer uma cor.");
                isValid = false;
            }
        } else if (ctx.LIGHTSOFF() != null) {
            // Sem validação extra
        } else if (ctx.MOVE() != null) {
            for (FigureParser.VectorParamContext paramCtx : ctx.vectorParam()) {
                visit(paramCtx);
            }
            double dur = evaluateExpression(ctx.expression(0));
            double vel = evaluateExpression(ctx.expression(1));
            if (dur < 0 || vel < 0) {
                System.err.printf("Erro: 'move' com duração (%.2f) ou velocidade (%.2f) inválida.%n", dur, vel);
                isValid = false;
            }
        } else if (ctx.MOVEPOS() != null) {
            for (FigureParser.VectorParamContext paramCtx : ctx.vectorParam()) {
                visit(paramCtx);
            }
        }

        return null;
    }

    @Override
    public Void visitVectorParam(FigureParser.VectorParamContext ctx) {
        if (ctx.vector() != null) {
            visit(ctx.vector());
        } else if (ctx.ID() != null) {
        }
        return null;
    }

    private double evaluateExpression(FigureParser.ExpressionContext ctx) {
        if (ctx.NUMBER() != null) {
            return Double.parseDouble(ctx.NUMBER().getText());
        } else if (ctx.PI() != null) {
            return Math.PI;
        } else if (ctx.ID() != null) {
            String varName = ctx.ID().getText();
            if (!variables.containsKey(varName)) {
                throw new RuntimeException("7Erro: variável '" + varName + "' usada antes da declaração.");
            }
            return variables.get(varName);
        } else if (ctx.operation != null) {
            double left = evaluateExpression(ctx.expression(0));
            double right = evaluateExpression(ctx.expression(1));
            return switch (ctx.operation.getText()) {
                case "+" -> left + right;
                case "-" -> left - right;
                case "*" -> left * right;
                case "/" -> {
                    if (right == 0) {
                        throw new RuntimeException("Erro: divisão por zero.");
                    }
                    yield left / right;
                }
                default -> throw new RuntimeException("Operador desconhecido: " + ctx.operation.getText());
            };
        } else {
            throw new RuntimeException("Expressão inválida.");
        }
    }
}