// Generated from C:/Users/dinis/IdeaProjects/sem4pi-2024-2025-sem4pi_2024_2025_g28/LPROG.figure.plugin/src/main/java/lprog/Grammar.g4 by ANTLR 4.13.2
package lprog;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link GrammarParser}.
 */
public interface GrammarListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link GrammarParser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(GrammarParser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(GrammarParser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link GrammarParser#header}.
	 * @param ctx the parse tree
	 */
	void enterHeader(GrammarParser.HeaderContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#header}.
	 * @param ctx the parse tree
	 */
	void exitHeader(GrammarParser.HeaderContext ctx);
	/**
	 * Enter a parse tree produced by {@link GrammarParser#versionNumber}.
	 * @param ctx the parse tree
	 */
	void enterVersionNumber(GrammarParser.VersionNumberContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#versionNumber}.
	 * @param ctx the parse tree
	 */
	void exitVersionNumber(GrammarParser.VersionNumberContext ctx);
	/**
	 * Enter a parse tree produced by {@link GrammarParser#declaration}.
	 * @param ctx the parse tree
	 */
	void enterDeclaration(GrammarParser.DeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#declaration}.
	 * @param ctx the parse tree
	 */
	void exitDeclaration(GrammarParser.DeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link GrammarParser#droneTypeDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterDroneTypeDeclaration(GrammarParser.DroneTypeDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#droneTypeDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitDroneTypeDeclaration(GrammarParser.DroneTypeDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link GrammarParser#positionDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterPositionDeclaration(GrammarParser.PositionDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#positionDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitPositionDeclaration(GrammarParser.PositionDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link GrammarParser#velocityDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterVelocityDeclaration(GrammarParser.VelocityDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#velocityDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitVelocityDeclaration(GrammarParser.VelocityDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link GrammarParser#distanceDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterDistanceDeclaration(GrammarParser.DistanceDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#distanceDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitDistanceDeclaration(GrammarParser.DistanceDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link GrammarParser#lineDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterLineDeclaration(GrammarParser.LineDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#lineDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitLineDeclaration(GrammarParser.LineDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link GrammarParser#rectangleDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterRectangleDeclaration(GrammarParser.RectangleDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#rectangleDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitRectangleDeclaration(GrammarParser.RectangleDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link GrammarParser#circleDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterCircleDeclaration(GrammarParser.CircleDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#circleDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitCircleDeclaration(GrammarParser.CircleDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link GrammarParser#circumferenceDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterCircumferenceDeclaration(GrammarParser.CircumferenceDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#circumferenceDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitCircumferenceDeclaration(GrammarParser.CircumferenceDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link GrammarParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpression(GrammarParser.ExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpression(GrammarParser.ExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link GrammarParser#vector}.
	 * @param ctx the parse tree
	 */
	void enterVector(GrammarParser.VectorContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#vector}.
	 * @param ctx the parse tree
	 */
	void exitVector(GrammarParser.VectorContext ctx);
	/**
	 * Enter a parse tree produced by {@link GrammarParser#vectorParameter}.
	 * @param ctx the parse tree
	 */
	void enterVectorParameter(GrammarParser.VectorParameterContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#vectorParameter}.
	 * @param ctx the parse tree
	 */
	void exitVectorParameter(GrammarParser.VectorParameterContext ctx);
	/**
	 * Enter a parse tree produced by {@link GrammarParser#beforeBlock}.
	 * @param ctx the parse tree
	 */
	void enterBeforeBlock(GrammarParser.BeforeBlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#beforeBlock}.
	 * @param ctx the parse tree
	 */
	void exitBeforeBlock(GrammarParser.BeforeBlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link GrammarParser#groupBlock}.
	 * @param ctx the parse tree
	 */
	void enterGroupBlock(GrammarParser.GroupBlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#groupBlock}.
	 * @param ctx the parse tree
	 */
	void exitGroupBlock(GrammarParser.GroupBlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link GrammarParser#afterBlock}.
	 * @param ctx the parse tree
	 */
	void enterAfterBlock(GrammarParser.AfterBlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#afterBlock}.
	 * @param ctx the parse tree
	 */
	void exitAfterBlock(GrammarParser.AfterBlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link GrammarParser#executionBlock}.
	 * @param ctx the parse tree
	 */
	void enterExecutionBlock(GrammarParser.ExecutionBlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#executionBlock}.
	 * @param ctx the parse tree
	 */
	void exitExecutionBlock(GrammarParser.ExecutionBlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link GrammarParser#executionElement}.
	 * @param ctx the parse tree
	 */
	void enterExecutionElement(GrammarParser.ExecutionElementContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#executionElement}.
	 * @param ctx the parse tree
	 */
	void exitExecutionElement(GrammarParser.ExecutionElementContext ctx);
	/**
	 * Enter a parse tree produced by {@link GrammarParser#beforeElement}.
	 * @param ctx the parse tree
	 */
	void enterBeforeElement(GrammarParser.BeforeElementContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#beforeElement}.
	 * @param ctx the parse tree
	 */
	void exitBeforeElement(GrammarParser.BeforeElementContext ctx);
	/**
	 * Enter a parse tree produced by {@link GrammarParser#afterElement}.
	 * @param ctx the parse tree
	 */
	void enterAfterElement(GrammarParser.AfterElementContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#afterElement}.
	 * @param ctx the parse tree
	 */
	void exitAfterElement(GrammarParser.AfterElementContext ctx);
	/**
	 * Enter a parse tree produced by {@link GrammarParser#statementBlock}.
	 * @param ctx the parse tree
	 */
	void enterStatementBlock(GrammarParser.StatementBlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#statementBlock}.
	 * @param ctx the parse tree
	 */
	void exitStatementBlock(GrammarParser.StatementBlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link GrammarParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatement(GrammarParser.StatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatement(GrammarParser.StatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link GrammarParser#methodCall}.
	 * @param ctx the parse tree
	 */
	void enterMethodCall(GrammarParser.MethodCallContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#methodCall}.
	 * @param ctx the parse tree
	 */
	void exitMethodCall(GrammarParser.MethodCallContext ctx);
	/**
	 * Enter a parse tree produced by {@link GrammarParser#pause}.
	 * @param ctx the parse tree
	 */
	void enterPause(GrammarParser.PauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#pause}.
	 * @param ctx the parse tree
	 */
	void exitPause(GrammarParser.PauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link GrammarParser#color}.
	 * @param ctx the parse tree
	 */
	void enterColor(GrammarParser.ColorContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#color}.
	 * @param ctx the parse tree
	 */
	void exitColor(GrammarParser.ColorContext ctx);
}