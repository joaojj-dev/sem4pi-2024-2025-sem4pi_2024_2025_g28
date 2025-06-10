package plugin;

import lprog.FigureParser;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.tree.ErrorNode;
import org.antlr.v4.runtime.tree.TerminalNode;

@SuppressWarnings("CheckReturnValue")
public class FigureMainListenerDSL implements FigureListenerDSL {

    @Override public void enterProgram(FigureParser.ProgramContext ctx) { }
    @Override public void exitProgram(FigureParser.ProgramContext ctx) { }
    @Override public void enterHeader(FigureParser.HeaderContext ctx) { }
    @Override public void exitHeader(FigureParser.HeaderContext ctx) { }
    @Override public void enterVersionNumber(FigureParser.VersionNumberContext ctx) { }
    @Override public void exitVersionNumber(FigureParser.VersionNumberContext ctx) { }
    @Override public void enterDeclaration(FigureParser.DeclarationContext ctx) { }
    @Override public void exitDeclaration(FigureParser.DeclarationContext ctx) { }
    @Override public void enterDroneTypeDeclaration(FigureParser.DroneTypeDeclarationContext ctx) { }
    @Override public void exitDroneTypeDeclaration(FigureParser.DroneTypeDeclarationContext ctx) { }
    @Override public void enterPositionDeclaration(FigureParser.PositionDeclarationContext ctx) { }
    @Override public void exitPositionDeclaration(FigureParser.PositionDeclarationContext ctx) { }
    @Override public void enterVelocityDeclaration(FigureParser.VelocityDeclarationContext ctx) { }
    @Override public void exitVelocityDeclaration(FigureParser.VelocityDeclarationContext ctx) { }
    @Override public void enterDistanceDeclaration(FigureParser.DistanceDeclarationContext ctx) { }
    @Override public void exitDistanceDeclaration(FigureParser.DistanceDeclarationContext ctx) { }
    @Override public void enterLineDeclaration(FigureParser.LineDeclarationContext ctx) { }
    @Override public void exitLineDeclaration(FigureParser.LineDeclarationContext ctx) { }
    @Override public void enterRectangleDeclaration(FigureParser.RectangleDeclarationContext ctx) { }
    @Override public void exitRectangleDeclaration(FigureParser.RectangleDeclarationContext ctx) { }
    @Override public void enterCircleDeclaration(FigureParser.CircleDeclarationContext ctx) { }
    @Override public void exitCircleDeclaration(FigureParser.CircleDeclarationContext ctx) { }
    @Override public void enterCircumferenceDeclaration(FigureParser.CircumferenceDeclarationContext ctx) { }
    @Override public void exitCircumferenceDeclaration(FigureParser.CircumferenceDeclarationContext ctx) { }
    @Override public void enterExpression(FigureParser.ExpressionContext ctx) { }
    @Override public void exitExpression(FigureParser.ExpressionContext ctx) { }
    @Override public void enterVector(FigureParser.VectorContext ctx) { }
    @Override public void exitVector(FigureParser.VectorContext ctx) { }
    @Override public void enterVectorParam(FigureParser.VectorParamContext ctx) { }
    @Override public void exitVectorParam(FigureParser.VectorParamContext ctx) { }
    @Override public void enterBeforeBlock(FigureParser.BeforeBlockContext ctx) { }
    @Override public void exitBeforeBlock(FigureParser.BeforeBlockContext ctx) { }
    @Override public void enterGroupBlock(FigureParser.GroupBlockContext ctx) { }
    @Override public void exitGroupBlock(FigureParser.GroupBlockContext ctx) { }
    @Override public void enterAfterBlock(FigureParser.AfterBlockContext ctx) { }
    @Override public void exitAfterBlock(FigureParser.AfterBlockContext ctx) { }
    @Override public void enterExecutionBlock(FigureParser.ExecutionBlockContext ctx) { }
    @Override public void exitExecutionBlock(FigureParser.ExecutionBlockContext ctx) { }
    @Override public void enterExecutionElement(FigureParser.ExecutionElementContext ctx) { }
    @Override public void exitExecutionElement(FigureParser.ExecutionElementContext ctx) { }
    @Override public void enterBeforeElement(FigureParser.BeforeElementContext ctx) { }
    @Override public void exitBeforeElement(FigureParser.BeforeElementContext ctx) { }
    @Override public void enterAfterElement(FigureParser.AfterElementContext ctx) { }
    @Override public void exitAfterElement(FigureParser.AfterElementContext ctx) { }
    @Override public void enterStatementBlock(FigureParser.StatementBlockContext ctx) { }
    @Override public void exitStatementBlock(FigureParser.StatementBlockContext ctx) { }
    @Override public void enterStatement(FigureParser.StatementContext ctx) { }
    @Override public void exitStatement(FigureParser.StatementContext ctx) { }
    @Override public void enterMethodCall(FigureParser.MethodCallContext ctx) { }
    @Override public void exitMethodCall(FigureParser.MethodCallContext ctx) { }
    @Override public void enterPause(FigureParser.PauseContext ctx) { }
    @Override public void exitPause(FigureParser.PauseContext ctx) { }
    @Override public void enterColor(FigureParser.ColorContext ctx) { }
    @Override public void exitColor(FigureParser.ColorContext ctx) { }
    @Override public void enterDivMulOperation(FigureParser.DivMulOperationContext ctx) { }
    @Override public void exitDivMulOperation(FigureParser.DivMulOperationContext ctx) { }
    @Override public void enterAddSubOperation(FigureParser.AddSubOperationContext ctx) { }
    @Override public void exitAddSubOperation(FigureParser.AddSubOperationContext ctx) { }
    @Override public void enterId(FigureParser.IdContext ctx) { }
    @Override public void exitId(FigureParser.IdContext ctx) { }
    @Override public void enterNumber(FigureParser.NumberContext ctx) { }
    @Override public void exitNumber(FigureParser.NumberContext ctx) { }
    @Override public void enterSpace(FigureParser.SpaceContext ctx) { }
    @Override public void exitSpace(FigureParser.SpaceContext ctx) { }
    @Override public void enterEveryRule(ParserRuleContext ctx) { }
    @Override public void exitEveryRule(ParserRuleContext ctx) { }
    @Override public void visitTerminal(TerminalNode node) { }
    @Override public void visitErrorNode(ErrorNode node) { }
}