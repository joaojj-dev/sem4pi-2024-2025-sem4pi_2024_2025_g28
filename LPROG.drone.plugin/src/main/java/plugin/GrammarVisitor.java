package plugin;

import lprog.GrammarBaseVisitor;
import lprog.GrammarParser;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class GrammarVisitor extends GrammarBaseVisitor<Void> {
    private boolean isValid = true;

    private final Map<String, Double> variables = new HashMap<>();
    private final Set<String> declaredDrones = new HashSet<>();

    public boolean isValid() {
        return isValid;
    }

    @Override
    public Void visitProgram(GrammarParser.ProgramContext ctx) {
        visit(ctx.header());

        for (GrammarParser.DeclarationContext declarationCtx : ctx.declaration()) {
            visit(declarationCtx);
        }

        if (ctx.beforeBlock() != null) {
            visit(ctx.beforeBlock());
        }

        visit(ctx.executionBlock());

        if (ctx.afterBlock() != null) {
            visit(ctx.afterBlock());
        }

        return null;
    }

    @Override
    public Void visitHeader(GrammarParser.HeaderContext ctx) {
        if (ctx.versionNumber() == null) {
            System.err.println("Error: The DSL header must contain a valid version number.");
            isValid = false;
        } else {
            visit(ctx.versionNumber());
        }
        return null;
    }

    @Override
    public Void visitVersionNumber(GrammarParser.VersionNumberContext ctx) {
        try {
            String version = ctx.getText();
            if (!version.matches("\\d+(\\.\\d+)+")) {
                throw new RuntimeException("Error: Invalid version number '" + version + "'.");
            }
        } catch (RuntimeException e) {
            System.err.println(e.getMessage());
            isValid = false;
        }
        return null;
    }

    @Override
    public Void visitDeclaration(GrammarParser.DeclarationContext ctx) {
        if (ctx.droneTypeDeclaration() != null) {
            visit(ctx.droneTypeDeclaration());
        } else if (ctx.positionDeclaration() != null) {
            visit(ctx.positionDeclaration());
        } else if (ctx.speedDeclaration() != null) {
            visit(ctx.speedDeclaration());
        } else if (ctx.distanceDeclaration() != null) {
            visit(ctx.distanceDeclaration());
        } else if (ctx.lineDeclaration() != null) {
            visit(ctx.lineDeclaration());
        } else if (ctx.rectangleDeclaration() != null) {
            visit(ctx.rectangleDeclaration());
        } else if (ctx.circleDeclaration() != null) {
            visit(ctx.circleDeclaration());
        } else if (ctx.circumferenceDeclaration() != null) {
            visit(ctx.circumferenceDeclaration());
        } else {
            System.err.println("Error: Unknown declaration type.");
            isValid = false;
        }
        return null;
    }

    @Override
    public Void visitDroneTypeDeclaration(GrammarParser.DroneTypeDeclarationContext ctx) {
        String droneType = ctx.ID() != null ? ctx.ID().getText() : null;

        if (droneType == null || droneType.isEmpty()) {
            System.err.println("Error: Drone type must be a valid identifier.");
            isValid = false;
            return null;
        }

        declaredDrones.add(droneType);
        return null;
    }

    @Override
    public Void visitPositionDeclaration(GrammarParser.PositionDeclarationContext ctx) {
        if (ctx.ID() == null) {
            System.err.println("Error: Position identifier not provided.");
            isValid = false;
            return null;
        }

        String positionId = ctx.ID().getText();

        if (positionId.matches("\\d+")) {
            System.err.printf("Error: Position identifier '%s' cannot be a number.%n", positionId);
            isValid = false;
            return null;
        }

        declaredDrones.add(positionId);
        visit(ctx.vector());
        return null;
    }

    @Override
    public Void visitSpeedDeclaration(GrammarParser.SpeedDeclarationContext ctx) {
        String id = ctx.ID().getText();
        double value = evaluateExpression(ctx.expression());

        if (value < 0) {
            System.err.printf("Error: Speed '%s' cannot be negative (%.2f)%n", id, value);
            isValid = false;
            variables.put(id, 0.0);
            return null;
        }

        variables.put(id, value);
        return null;
    }

    @Override
    public Void visitDistanceDeclaration(GrammarParser.DistanceDeclarationContext ctx) {
        String id = ctx.ID().getText();
        double value;

        try {
            value = evaluateExpression(ctx.expression());
        } catch (RuntimeException e) {
            System.err.println(e.getMessage());
            isValid = false;
            return null;
        }

        if (value < 0) {
            System.err.printf("Error: Distance '%s' cannot be negative (%.2f)%n", id, value);
            isValid = false;
        }

        variables.put(id, value);
        return null;
    }

    @Override
    public Void visitLineDeclaration(GrammarParser.LineDeclarationContext ctx) {
        try {
            String lineId = ctx.ID(0).getText();
            declaredDrones.add(lineId);

            visit(ctx.vectorParameter());

            double value = evaluateExpression(ctx.expression());
            if (value <= 0) {
                throw new RuntimeException("Error: Positive expression in line declaration must be greater than zero.");
            }

            String droneType = ctx.ID(1).getText();
            if (!declaredDrones.contains(droneType)) {
                throw new RuntimeException("Error: Drone type '" + droneType + "' used before declaration.");
            }

        } catch (RuntimeException e) {
            System.err.println(e.getMessage());
            isValid = false;
        }

        return null;
    }

    @Override
    public Void visitRectangleDeclaration(GrammarParser.RectangleDeclarationContext ctx) {
        try {
            String rectId = ctx.ID(0).getText();
            declaredDrones.add(rectId);

            visit(ctx.vectorParameter());

            double value1 = evaluateExpression(ctx.expression(0));
            double value2 = evaluateExpression(ctx.expression(1));
            if (value1 <= 0 || value2 <= 0) {
                throw new RuntimeException("Error: Positive expressions in rectangle declaration must be greater than zero.");
            }

            String droneType = ctx.ID(1).getText();
            if (!declaredDrones.contains(droneType)) {
                throw new RuntimeException("Error: Drone type '" + droneType + "' used before declaration.");
            }

        } catch (RuntimeException e) {
            System.err.println(e.getMessage());
            isValid = false;
        }

        return null;
    }

    @Override
    public Void visitCircleDeclaration(GrammarParser.CircleDeclarationContext ctx) {
        try {
            String circleId = ctx.ID(0).getText();
            declaredDrones.add(circleId);

            for (int i = 1; i < ctx.ID().size(); i++) {
                String varName = ctx.ID(i).getText();
                if (!declaredDrones.contains(varName)) {
                    throw new RuntimeException("Error: Drone type '" + varName + "' used before declaration.");
                }
            }

            if (ctx.vectorParameter() != null) {
                visit(ctx.vectorParameter());
            }

            if (ctx.expression() != null) {
                evaluateExpression(ctx.expression());
            }

        } catch (RuntimeException e) {
            System.err.println(e.getMessage());
            isValid = false;
        }

        return null;
    }

    @Override
    public Void visitCircumferenceDeclaration(GrammarParser.CircumferenceDeclarationContext ctx) {
        try {
            String circumferenceId = ctx.ID(0).getText();
            declaredDrones.add(circumferenceId);

            for (int i = 1; i < ctx.ID().size(); i++) {
                String varName = ctx.ID(i).getText();
                if (!declaredDrones.contains(varName)) {
                    throw new RuntimeException("Error: Drone type '" + varName + "' used before declaration.");
                }
            }

            if (ctx.vectorParameter() != null) {
                visit(ctx.vectorParameter());
            }

            if (ctx.expression() != null) {
                evaluateExpression(ctx.expression());
            }

        } catch (RuntimeException e) {
            System.err.println(e.getMessage());
            isValid = false;
        }

        return null;
    }

    @Override
    public Void visitVector(GrammarParser.VectorContext ctx) {
        try {
            if (ctx.NUMBER(0) == null || ctx.NUMBER(1) == null || ctx.NUMBER(2) == null) {
                System.err.println("Error: The vector contains invalid or missing values.");
                isValid = false;
                return null;
            }

            String xText = ctx.NUMBER(0).getText();
            String yText = ctx.NUMBER(1).getText();
            String zText = ctx.NUMBER(2).getText();

            if (!xText.matches("-?\\d+(\\.\\d+)?") || !yText.matches("-?\\d+(\\.\\d+)?") || !zText.matches("-?\\d+(\\.\\d+)?")) {
                System.err.println("Error: The vector contains invalid or missing values.");
                isValid = false;
                return null;
            }

            double x = Double.parseDouble(xText);
            double y = Double.parseDouble(yText);
            double z = Double.parseDouble(zText);

        } catch (RuntimeException e) {
            System.err.println("Error: The vector contains invalid or missing values.");
            isValid = false;
        }
        return null;
    }

    @Override
    public Void visitVectorParameter(GrammarParser.VectorParameterContext ctx) {
        if (ctx.vector() != null) {
            visit(ctx.vector());
        } else if (ctx.ID() != null) {
        }
        return null;
    }

    private double evaluateExpression(GrammarParser.ExpressionContext ctx) {
        if (ctx.NUMBER() != null) {
            return Double.parseDouble(ctx.NUMBER().getText());
        } else if (ctx.PI() != null) {
            return Math.PI;
        } else if (ctx.ID() != null) {
            String varName = ctx.ID().getText();
            if (!variables.containsKey(varName)) {
                System.err.printf("Error: Variable '%s' used before declaration.%n", varName);
                isValid = false;
                return 0.0;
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
                        System.err.println("Error: Division by zero.");
                        isValid = false;
                        yield 0.0;
                    }
                    yield left / right;
                }
                default -> throw new RuntimeException("Unknown operator: " + ctx.operation.getText());
            };
        } else {
            throw new RuntimeException("Invalid expression.");
        }
    }

    @Override
    public Void visitMethodCall(GrammarParser.MethodCallContext ctx) {
        if (ctx.LIGHTSON() != null) {
            if (ctx.color() == null) {
                return null;
            }
            String color = ctx.color().getText();
            if (!Set.of("RED", "GREEN", "YELLOW").contains(color)) {
                System.err.printf("Error: Invalid color '%s' for 'lightsOn'.%n", color);
                isValid = false;
            }
        }
        return null;
    }
}