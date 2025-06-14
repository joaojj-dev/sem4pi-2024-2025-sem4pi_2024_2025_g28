package plugin;

import lprog.FigureBaseVisitor;
import lprog.FigureParser;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class FigureVisitor extends FigureBaseVisitor<Void> {
    private boolean isValid = true;
    private double lastExpressionResult;

    private final Map<String, Double> variables = new HashMap<>();
    private final Set<String> declaredFiguresAndDrones = new HashSet<>();

    public boolean isValid() {
        return isValid;
    }

    @Override
    public Void visitProgram(FigureParser.ProgramContext ctx) {
        visit(ctx.header());

        for (FigureParser.DeclarationContext declarationCtx : ctx.declaration()) {
            visit(declarationCtx);
        }

        if (ctx.beforeBlock() == null) {
            System.err.println("Error: 'before' block is missing.");
            isValid = false;
            return null;
        }

        visit(ctx.beforeBlock());

        visit(ctx.executionBlock());

        if (ctx.afterBlock() == null) {
            System.err.println("Error: 'after' block is missing.");
            isValid = false;
            return null;
        }

        visit(ctx.afterBlock());

        return null;
    }

    @Override
    public Void visitHeader(FigureParser.HeaderContext ctx) {
        if (ctx.versionNumber() == null) {
            System.err.println("Error: DSL header must contain a valid version number.");
            isValid = false;
        } else {
            visit(ctx.versionNumber());
        }
        return null;
    }

    @Override
    public Void visitVersionNumber(FigureParser.VersionNumberContext ctx) {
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
    public Void visitDeclaration(FigureParser.DeclarationContext ctx) {
        if (ctx.droneTypeDeclaration() != null) {
            visit(ctx.droneTypeDeclaration());
        } else if (ctx.positionDeclaration() != null) {
            visit(ctx.positionDeclaration());
        } else if (ctx.velocityDeclaration() != null) {
            visit(ctx.velocityDeclaration());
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
    public Void visitDroneTypeDeclaration(FigureParser.DroneTypeDeclarationContext ctx) {
        String droneType = ctx.ID() != null ? ctx.ID().getText() : null;

        if (droneType == null || droneType.isEmpty()) {
            System.err.println("Error: Drone type must be a valid identifier.");
            isValid = false;
            return null;
        }

        declaredFiguresAndDrones.add(droneType);
        return null;
    }

    @Override
    public Void visitPositionDeclaration(FigureParser.PositionDeclarationContext ctx) {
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

        declaredFiguresAndDrones.add(positionId);
        visit(ctx.vector());
        return null;
    }

    @Override
    public Void visitVelocityDeclaration(FigureParser.VelocityDeclarationContext ctx) {
        String id = ctx.ID().getText();
        double value = evaluateExpression(ctx.positiveExpression().expression());

        if (value < 0) {
            System.err.printf("Error: Velocity '%s' cannot be negative (%.2f)%n", id, value);
            isValid = false;
            variables.put(id, 0.0);
            return null;
        }

        variables.put(id, value);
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
            System.err.printf("Error: Distance '%s' cannot be negative (%.2f)%n", id, value);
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

            visit(ctx.vectorParam());

            double value = evaluateExpression(ctx.positiveExpression().expression());
            if (value <= 0) {
                throw new RuntimeException("Error: Positive expression in Line declaration must be greater than zero.");
            }

            String droneType = ctx.ID(1).getText();
            if (!declaredFiguresAndDrones.contains(droneType)) {
                throw new RuntimeException("Error: DroneType '" + droneType + "' used before declaration.");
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

            visit(ctx.vectorParam());

            double value1 = evaluateExpression(ctx.positiveExpression(0).expression());
            double value2 = evaluateExpression(ctx.positiveExpression(1).expression());
            if (value1 <= 0 || value2 <= 0) {
                throw new RuntimeException("Error: Positive expressions in Rectangle declaration must be greater than zero.");
            }

            String droneType = ctx.ID(1).getText();
            if (!declaredFiguresAndDrones.contains(droneType)) {
                throw new RuntimeException("Error: DroneType '" + droneType + "' used before declaration.");
            }

        } catch (RuntimeException e) {
            System.err.println(e.getMessage());
            isValid = false;
        }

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
                    throw new RuntimeException("Error: Variable '" + varName + "' used before declaration.");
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
                    throw new RuntimeException("Error: Variable '" + varName + "' used before declaration.");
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
    public Void visitExpression(FigureParser.ExpressionContext ctx) {
        double result;
        if (ctx.NUMBER() != null) {
            result = Double.parseDouble(ctx.NUMBER().getText());
        } else if (ctx.PI() != null) {
            result = Math.PI;
        } else if (ctx.ID() != null) {
            String varName = ctx.ID().getText();
            if (!variables.containsKey(varName)) {
                System.err.printf("Error: Variable '%s' used before declaration.%n", varName);
                isValid = false;
                result = 0.0;
            } else {
                result = variables.get(varName);
            }
        } else if (ctx.operation != null) {
            visitExpression(ctx.expression(0));
            double left = lastExpressionResult;
            visitExpression(ctx.expression(1));
            double right = lastExpressionResult;
            result = switch (ctx.operation.getText()) {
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
        lastExpressionResult = result;
        return null;
    }

    @Override
    public Void visitPositiveExpression(FigureParser.PositiveExpressionContext ctx) {
        visitExpression(ctx.expression());
        return null;
    }

    @Override
    public Void visitVector(FigureParser.VectorContext ctx) {
        try {
            if (ctx.NUMBER(0) == null || ctx.NUMBER(1) == null || ctx.NUMBER(2) == null) {
                System.err.println("Error: Vector contains invalid or missing values.");
                isValid = false;
                return null;
            }

            String xText = ctx.NUMBER(0).getText();
            String yText = ctx.NUMBER(1).getText();
            String zText = ctx.NUMBER(2).getText();

            if (!xText.matches("-?\\d+(\\.\\d+)?") || !yText.matches("-?\\d+(\\.\\d+)?") || !zText.matches("-?\\d+(\\.\\d+)?")) {
                System.err.println("Error: Vector contains invalid or missing values.");
                isValid = false;
                return null;
            }

            double x = Double.parseDouble(xText);
            double y = Double.parseDouble(yText);
            double z = Double.parseDouble(zText);

        } catch (RuntimeException e) {
            System.err.println("Error: Vector contains invalid or missing values.");
            isValid = false;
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

    @Override
    public Void visitBeforeBlock(FigureParser.BeforeBlockContext ctx) {
        if (!ctx.ENDBEFORE().getText().equals("endbefore")) {
            System.err.println("Error: 'before' block must end with 'endbefore'.");
            isValid = false;
            return null;
        }

        for (FigureParser.BeforeElementContext elementCtx : ctx.beforeElement()) {
            visit(elementCtx);
        }
        return null;
    }

    @Override
    public Void visitGroupBlock(FigureParser.GroupBlockContext ctx) {
        if (ctx.GROUP() == null) {
            System.err.println("Erro: O bloco 'group' deve começar com 'group'.");
            isValid = false;
            return null;
        }

        if (ctx.ENDGROUP() == null) {
            System.err.println("Erro: O bloco 'group' deve terminar com 'endgroup'.");
            isValid = false;
            return null;
        }

        if (ctx.statementBlock() == null || ctx.statementBlock().statement().isEmpty()) {
            System.err.println("Erro: O bloco 'group' não pode estar vazio.");
            isValid = false;
            return null;
        }

        for (FigureParser.StatementContext statementCtx : ctx.statementBlock().statement()) {
            String id = statementCtx.ID().getText();
            if (!declaredFiguresAndDrones.contains(id)) {
                System.err.println("Erro: Figura '" + id + "' usada antes da declaração.");
                isValid = false;
            }
        }

        return visitChildren(ctx);
    }

    @Override
    public Void visitAfterBlock(FigureParser.AfterBlockContext ctx) {
        if (!ctx.ENDAFTER().getText().equals("endafter")) {
            System.err.println("Error: 'after' block must end with 'endafter'.");
            isValid = false;
            return null;
        }

        for (FigureParser.AfterElementContext elementCtx : ctx.afterElement()) {
            visit(elementCtx);
        }
        return null;
    }

    @Override
    public Void visitExecutionBlock(FigureParser.ExecutionBlockContext ctx) {
        for (FigureParser.ExecutionElementContext elementCtx : ctx.executionElement()) {
            visit(elementCtx);
        }
        return null;
    }

    @Override
    public Void visitExecutionElement(FigureParser.ExecutionElementContext ctx) {
        if (ctx.statement() != null) {
            visit(ctx.statement());
        } else if (ctx.pause() != null) {
            visit(ctx.pause());
        } else if (ctx.groupBlock() != null) {
            visit(ctx.groupBlock());
        }
        return null;
    }

    @Override
    public Void visitBeforeElement(FigureParser.BeforeElementContext ctx) {
        if (ctx.statement() != null) {
            visit(ctx.statement());
        } else if (ctx.groupBlock() != null) {
            visit(ctx.groupBlock());
        }
        return null;
    }

    @Override
    public Void visitAfterElement(FigureParser.AfterElementContext ctx) {
        if (ctx.statement() != null) {
            visit(ctx.statement());
        } else if (ctx.groupBlock() != null) {
            visit(ctx.groupBlock());
        }
        return null;
    }

    @Override
    public Void visitStatementBlock(FigureParser.StatementBlockContext ctx) {
        for (FigureParser.StatementContext statementCtx : ctx.statement()) {
            visit(statementCtx);
        }
        return null;
    }

    @Override
    public Void visitStatement(FigureParser.StatementContext ctx) {
        try {
            String figureId = ctx.ID().getText();
            if (!declaredFiguresAndDrones.contains(figureId)) {
                throw new RuntimeException("Error: Variable or figure '" + figureId + "' used before declaration.");
            }

            if (ctx.methodCall() == null) {
                throw new RuntimeException("Error: Invalid method call for figure '" + figureId + "'.");
            }

            visit(ctx.methodCall());
        } catch (RuntimeException e) {
            System.err.println(e.getMessage());
            isValid = false;
        }
        return null;
    }

    @Override
    public Void visitMethodCall(FigureParser.MethodCallContext ctx) {
        if (ctx.LIGHTSON() != null) {
            if (ctx.color() == null) {
                System.err.println("Error: 'lightsOn' requires a valid color (RED, GREEN, YELLOW).");
                isValid = false;
            } else {
                String color = ctx.color().getText();
                if (!color.equals("RED") && !color.equals("GREEN") && !color.equals("YELLOW")) {
                    System.err.printf("Error: Invalid color '%s' for 'lightsOn'.%n", color);
                    isValid = false;
                }
            }
        } else if (ctx.LIGHTSOFF() != null) {
            // Handle lightsOff logic if needed
        } else if (ctx.MOVE() != null) {
            for (FigureParser.VectorParamContext paramCtx : ctx.vectorParam()) {
                visit(paramCtx);
            }
            double dur = evaluateExpression(ctx.expression(0));
            double vel = evaluateExpression(ctx.expression(1));
            if (dur < 0 || vel < 0) {
                System.err.printf("Error: 'move' with invalid duration (%.2f) or velocity (%.2f).%n", dur, vel);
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
    public Void visitPause(FigureParser.PauseContext ctx) {
        double duration = evaluateExpression(ctx.positiveExpression().expression());
        if (duration < 0) {
            System.err.printf("Error: Invalid pause duration (%.2f).%n", duration);
            isValid = false;
        }
        return null;
    }

    @Override
    public Void visitColor(FigureParser.ColorContext ctx) {
        System.out.println("Color: " + ctx.getText());
        return null;
    }

    @Override
    public Void visitDivMulOperation(FigureParser.DivMulOperationContext ctx) {
        double left = evaluateExpression(ctx.expression(0));
        double right = evaluateExpression(ctx.expression(1));
        double result = switch (ctx.getChild(1).getText()) {
            case "*" -> left * right;
            case "/" -> {
                if (right == 0) {
                    System.err.println("Error: Division by zero.");
                    isValid = false;
                    yield 0;
                }
                yield left / right;
            }
            default -> throw new RuntimeException("Operador desconhecido: " + ctx.getChild(1).getText());
        };
        System.out.println("Operation result: " + result);
        return null;
    }

    @Override
    public Void visitAddSubOperation(FigureParser.AddSubOperationContext ctx) {
        double left = evaluateExpression(ctx.expression(0));
        double right = evaluateExpression(ctx.expression(1));
        double result = switch (ctx.getChild(1).getText()) {
            case "+" -> left + right;
            case "-" -> left - right;
            default -> throw new RuntimeException("Unknown operator: " + ctx.getChild(1).getText());
        };
        System.out.println("Operation result: " + result);
        return null;
    }

    @Override
    public Void visitId(FigureParser.IdContext ctx) {
        System.out.println("Identifier: " + ctx.getText());
        return null;
    }

    @Override
    public Void visitNumber(FigureParser.NumberContext ctx) {
        System.out.println("Number: " + ctx.getText());
        return null;
    }

    @Override
    public Void visitSpace(FigureParser.SpaceContext ctx) {
        // Espaços são ignorados, conforme definido na gramática.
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
}