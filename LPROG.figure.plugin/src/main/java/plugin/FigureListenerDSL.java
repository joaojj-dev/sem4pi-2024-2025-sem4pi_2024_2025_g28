package plugin;

import lprog.FigureParser;

import org.antlr.v4.runtime.tree.ParseTreeListener;

public interface FigureListenerDSL extends ParseTreeListener {

    void enterProgram(FigureParser.ProgramContext ctx);

    void exitProgram(FigureParser.ProgramContext ctx);

    void enterHeader(FigureParser.HeaderContext ctx);

    void exitHeader(FigureParser.HeaderContext ctx);

    void enterVersionNumber(FigureParser.VersionNumberContext ctx);

    void exitVersionNumber(FigureParser.VersionNumberContext ctx);

    void enterDeclaration(FigureParser.DeclarationContext ctx);

    void exitDeclaration(FigureParser.DeclarationContext ctx);

    void enterDroneTypeDeclaration(FigureParser.DroneTypeDeclarationContext ctx);

    void exitDroneTypeDeclaration(FigureParser.DroneTypeDeclarationContext ctx);

    void enterPositionDeclaration(FigureParser.PositionDeclarationContext ctx);

    void exitPositionDeclaration(FigureParser.PositionDeclarationContext ctx);

    void enterVelocityDeclaration(FigureParser.VelocityDeclarationContext ctx);

    void exitVelocityDeclaration(FigureParser.VelocityDeclarationContext ctx);

    void enterDistanceDeclaration(FigureParser.DistanceDeclarationContext ctx);

    void exitDistanceDeclaration(FigureParser.DistanceDeclarationContext ctx);

    void enterLineDeclaration(FigureParser.LineDeclarationContext ctx);

    void exitLineDeclaration(FigureParser.LineDeclarationContext ctx);

    void enterRectangleDeclaration(FigureParser.RectangleDeclarationContext ctx);

    void exitRectangleDeclaration(FigureParser.RectangleDeclarationContext ctx);

    void enterCircleDeclaration(FigureParser.CircleDeclarationContext ctx);

    void exitCircleDeclaration(FigureParser.CircleDeclarationContext ctx);

    void enterCircumferenceDeclaration(FigureParser.CircumferenceDeclarationContext ctx);

    void exitCircumferenceDeclaration(FigureParser.CircumferenceDeclarationContext ctx);

    void enterExpression(FigureParser.ExpressionContext ctx);

    void exitExpression(FigureParser.ExpressionContext ctx);

    void enterVector(FigureParser.VectorContext ctx);

    void exitVector(FigureParser.VectorContext ctx);

    void enterVectorParam(FigureParser.VectorParamContext ctx);

    void exitVectorParam(FigureParser.VectorParamContext ctx);

    void enterBeforeBlock(FigureParser.BeforeBlockContext ctx);

    void exitBeforeBlock(FigureParser.BeforeBlockContext ctx);

    void enterGroupBlock(FigureParser.GroupBlockContext ctx);

    void exitGroupBlock(FigureParser.GroupBlockContext ctx);

    void enterAfterBlock(FigureParser.AfterBlockContext ctx);

    void exitAfterBlock(FigureParser.AfterBlockContext ctx);

    void enterExecutionBlock(FigureParser.ExecutionBlockContext ctx);

    void exitExecutionBlock(FigureParser.ExecutionBlockContext ctx);

    void enterExecutionElement(FigureParser.ExecutionElementContext ctx);

    void exitExecutionElement(FigureParser.ExecutionElementContext ctx);

    void enterBeforeElement(FigureParser.BeforeElementContext ctx);

    void exitBeforeElement(FigureParser.BeforeElementContext ctx);

    void enterAfterElement(FigureParser.AfterElementContext ctx);

    void exitAfterElement(FigureParser.AfterElementContext ctx);

    void enterStatementBlock(FigureParser.StatementBlockContext ctx);

    void exitStatementBlock(FigureParser.StatementBlockContext ctx);

    void enterStatement(FigureParser.StatementContext ctx);

    void exitStatement(FigureParser.StatementContext ctx);

    void enterMethodCall(FigureParser.MethodCallContext ctx);

    void exitMethodCall(FigureParser.MethodCallContext ctx);

    void enterPause(FigureParser.PauseContext ctx);

    void exitPause(FigureParser.PauseContext ctx);

    void enterColor(FigureParser.ColorContext ctx);

    void exitColor(FigureParser.ColorContext ctx);

    void enterDivMulOperation(FigureParser.DivMulOperationContext ctx);

    void exitDivMulOperation(FigureParser.DivMulOperationContext ctx);

    void enterAddSubOperation(FigureParser.AddSubOperationContext ctx);

    void exitAddSubOperation(FigureParser.AddSubOperationContext ctx);

    void enterId(FigureParser.IdContext ctx);

    void exitId(FigureParser.IdContext ctx);

    void enterNumber(FigureParser.NumberContext ctx);

    void exitNumber(FigureParser.NumberContext ctx);

    void enterSpace(FigureParser.SpaceContext ctx);

    void exitSpace(FigureParser.SpaceContext ctx);
}