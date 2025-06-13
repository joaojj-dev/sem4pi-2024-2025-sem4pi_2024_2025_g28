// Generated from C:/Users/dinis/IdeaProjects/sem4pi-2024-2025-sem4pi_2024_2025_g28/LPROG.figure.plugin/src/main/antlr4/lprog/Figure.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link FigureParser}.
 */
public interface FigureListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link FigureParser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(FigureParser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link FigureParser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(FigureParser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link FigureParser#header}.
	 * @param ctx the parse tree
	 */
	void enterHeader(FigureParser.HeaderContext ctx);
	/**
	 * Exit a parse tree produced by {@link FigureParser#header}.
	 * @param ctx the parse tree
	 */
	void exitHeader(FigureParser.HeaderContext ctx);
	/**
	 * Enter a parse tree produced by {@link FigureParser#versionNumber}.
	 * @param ctx the parse tree
	 */
	void enterVersionNumber(FigureParser.VersionNumberContext ctx);
	/**
	 * Exit a parse tree produced by {@link FigureParser#versionNumber}.
	 * @param ctx the parse tree
	 */
	void exitVersionNumber(FigureParser.VersionNumberContext ctx);
	/**
	 * Enter a parse tree produced by {@link FigureParser#declaration}.
	 * @param ctx the parse tree
	 */
	void enterDeclaration(FigureParser.DeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link FigureParser#declaration}.
	 * @param ctx the parse tree
	 */
	void exitDeclaration(FigureParser.DeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link FigureParser#droneTypeDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterDroneTypeDeclaration(FigureParser.DroneTypeDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link FigureParser#droneTypeDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitDroneTypeDeclaration(FigureParser.DroneTypeDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link FigureParser#positionDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterPositionDeclaration(FigureParser.PositionDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link FigureParser#positionDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitPositionDeclaration(FigureParser.PositionDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link FigureParser#velocityDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterVelocityDeclaration(FigureParser.VelocityDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link FigureParser#velocityDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitVelocityDeclaration(FigureParser.VelocityDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link FigureParser#distanceDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterDistanceDeclaration(FigureParser.DistanceDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link FigureParser#distanceDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitDistanceDeclaration(FigureParser.DistanceDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link FigureParser#lineDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterLineDeclaration(FigureParser.LineDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link FigureParser#lineDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitLineDeclaration(FigureParser.LineDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link FigureParser#rectangleDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterRectangleDeclaration(FigureParser.RectangleDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link FigureParser#rectangleDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitRectangleDeclaration(FigureParser.RectangleDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link FigureParser#circleDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterCircleDeclaration(FigureParser.CircleDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link FigureParser#circleDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitCircleDeclaration(FigureParser.CircleDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link FigureParser#circumferenceDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterCircumferenceDeclaration(FigureParser.CircumferenceDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link FigureParser#circumferenceDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitCircumferenceDeclaration(FigureParser.CircumferenceDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link FigureParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpression(FigureParser.ExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link FigureParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpression(FigureParser.ExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link FigureParser#positiveExpression}.
	 * @param ctx the parse tree
	 */
	void enterPositiveExpression(FigureParser.PositiveExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link FigureParser#positiveExpression}.
	 * @param ctx the parse tree
	 */
	void exitPositiveExpression(FigureParser.PositiveExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link FigureParser#vector}.
	 * @param ctx the parse tree
	 */
	void enterVector(FigureParser.VectorContext ctx);
	/**
	 * Exit a parse tree produced by {@link FigureParser#vector}.
	 * @param ctx the parse tree
	 */
	void exitVector(FigureParser.VectorContext ctx);
	/**
	 * Enter a parse tree produced by {@link FigureParser#vectorParam}.
	 * @param ctx the parse tree
	 */
	void enterVectorParam(FigureParser.VectorParamContext ctx);
	/**
	 * Exit a parse tree produced by {@link FigureParser#vectorParam}.
	 * @param ctx the parse tree
	 */
	void exitVectorParam(FigureParser.VectorParamContext ctx);
	/**
	 * Enter a parse tree produced by {@link FigureParser#beforeBlock}.
	 * @param ctx the parse tree
	 */
	void enterBeforeBlock(FigureParser.BeforeBlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link FigureParser#beforeBlock}.
	 * @param ctx the parse tree
	 */
	void exitBeforeBlock(FigureParser.BeforeBlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link FigureParser#groupBlock}.
	 * @param ctx the parse tree
	 */
	void enterGroupBlock(FigureParser.GroupBlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link FigureParser#groupBlock}.
	 * @param ctx the parse tree
	 */
	void exitGroupBlock(FigureParser.GroupBlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link FigureParser#afterBlock}.
	 * @param ctx the parse tree
	 */
	void enterAfterBlock(FigureParser.AfterBlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link FigureParser#afterBlock}.
	 * @param ctx the parse tree
	 */
	void exitAfterBlock(FigureParser.AfterBlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link FigureParser#executionBlock}.
	 * @param ctx the parse tree
	 */
	void enterExecutionBlock(FigureParser.ExecutionBlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link FigureParser#executionBlock}.
	 * @param ctx the parse tree
	 */
	void exitExecutionBlock(FigureParser.ExecutionBlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link FigureParser#executionElement}.
	 * @param ctx the parse tree
	 */
	void enterExecutionElement(FigureParser.ExecutionElementContext ctx);
	/**
	 * Exit a parse tree produced by {@link FigureParser#executionElement}.
	 * @param ctx the parse tree
	 */
	void exitExecutionElement(FigureParser.ExecutionElementContext ctx);
	/**
	 * Enter a parse tree produced by {@link FigureParser#beforeElement}.
	 * @param ctx the parse tree
	 */
	void enterBeforeElement(FigureParser.BeforeElementContext ctx);
	/**
	 * Exit a parse tree produced by {@link FigureParser#beforeElement}.
	 * @param ctx the parse tree
	 */
	void exitBeforeElement(FigureParser.BeforeElementContext ctx);
	/**
	 * Enter a parse tree produced by {@link FigureParser#afterElement}.
	 * @param ctx the parse tree
	 */
	void enterAfterElement(FigureParser.AfterElementContext ctx);
	/**
	 * Exit a parse tree produced by {@link FigureParser#afterElement}.
	 * @param ctx the parse tree
	 */
	void exitAfterElement(FigureParser.AfterElementContext ctx);
	/**
	 * Enter a parse tree produced by {@link FigureParser#statementBlock}.
	 * @param ctx the parse tree
	 */
	void enterStatementBlock(FigureParser.StatementBlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link FigureParser#statementBlock}.
	 * @param ctx the parse tree
	 */
	void exitStatementBlock(FigureParser.StatementBlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link FigureParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatement(FigureParser.StatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link FigureParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatement(FigureParser.StatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link FigureParser#methodCall}.
	 * @param ctx the parse tree
	 */
	void enterMethodCall(FigureParser.MethodCallContext ctx);
	/**
	 * Exit a parse tree produced by {@link FigureParser#methodCall}.
	 * @param ctx the parse tree
	 */
	void exitMethodCall(FigureParser.MethodCallContext ctx);
	/**
	 * Enter a parse tree produced by {@link FigureParser#pause}.
	 * @param ctx the parse tree
	 */
	void enterPause(FigureParser.PauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link FigureParser#pause}.
	 * @param ctx the parse tree
	 */
	void exitPause(FigureParser.PauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link FigureParser#color}.
	 * @param ctx the parse tree
	 */
	void enterColor(FigureParser.ColorContext ctx);
	/**
	 * Exit a parse tree produced by {@link FigureParser#color}.
	 * @param ctx the parse tree
	 */
	void exitColor(FigureParser.ColorContext ctx);
	/**
	 * Enter a parse tree produced by {@link FigureParser#divMulOperation}.
	 * @param ctx the parse tree
	 */
	void enterDivMulOperation(FigureParser.DivMulOperationContext ctx);
	/**
	 * Exit a parse tree produced by {@link FigureParser#divMulOperation}.
	 * @param ctx the parse tree
	 */
	void exitDivMulOperation(FigureParser.DivMulOperationContext ctx);
	/**
	 * Enter a parse tree produced by {@link FigureParser#addSubOperation}.
	 * @param ctx the parse tree
	 */
	void enterAddSubOperation(FigureParser.AddSubOperationContext ctx);
	/**
	 * Exit a parse tree produced by {@link FigureParser#addSubOperation}.
	 * @param ctx the parse tree
	 */
	void exitAddSubOperation(FigureParser.AddSubOperationContext ctx);
	/**
	 * Enter a parse tree produced by {@link FigureParser#id}.
	 * @param ctx the parse tree
	 */
	void enterId(FigureParser.IdContext ctx);
	/**
	 * Exit a parse tree produced by {@link FigureParser#id}.
	 * @param ctx the parse tree
	 */
	void exitId(FigureParser.IdContext ctx);
	/**
	 * Enter a parse tree produced by {@link FigureParser#number}.
	 * @param ctx the parse tree
	 */
	void enterNumber(FigureParser.NumberContext ctx);
	/**
	 * Exit a parse tree produced by {@link FigureParser#number}.
	 * @param ctx the parse tree
	 */
	void exitNumber(FigureParser.NumberContext ctx);
	/**
	 * Enter a parse tree produced by {@link FigureParser#space}.
	 * @param ctx the parse tree
	 */
	void enterSpace(FigureParser.SpaceContext ctx);
	/**
	 * Exit a parse tree produced by {@link FigureParser#space}.
	 * @param ctx the parse tree
	 */
	void exitSpace(FigureParser.SpaceContext ctx);
}