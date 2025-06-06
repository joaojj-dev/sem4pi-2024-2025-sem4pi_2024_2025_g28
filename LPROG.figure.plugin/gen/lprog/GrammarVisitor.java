// Generated from C:/Users/dinis/IdeaProjects/sem4pi-2024-2025-sem4pi_2024_2025_g28/LPROG.figure.plugin/src/main/java/lprog/Grammar.g4 by ANTLR 4.13.2
package lprog;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link GrammarParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface GrammarVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link GrammarParser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(GrammarParser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link GrammarParser#header}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHeader(GrammarParser.HeaderContext ctx);
	/**
	 * Visit a parse tree produced by {@link GrammarParser#versionNumber}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVersionNumber(GrammarParser.VersionNumberContext ctx);
	/**
	 * Visit a parse tree produced by {@link GrammarParser#declaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclaration(GrammarParser.DeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link GrammarParser#droneTypeDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDroneTypeDeclaration(GrammarParser.DroneTypeDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link GrammarParser#positionDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPositionDeclaration(GrammarParser.PositionDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link GrammarParser#velocityDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVelocityDeclaration(GrammarParser.VelocityDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link GrammarParser#distanceDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDistanceDeclaration(GrammarParser.DistanceDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link GrammarParser#lineDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLineDeclaration(GrammarParser.LineDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link GrammarParser#rectangleDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRectangleDeclaration(GrammarParser.RectangleDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link GrammarParser#circleDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCircleDeclaration(GrammarParser.CircleDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link GrammarParser#circumferenceDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCircumferenceDeclaration(GrammarParser.CircumferenceDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link GrammarParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpression(GrammarParser.ExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link GrammarParser#vector}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVector(GrammarParser.VectorContext ctx);
	/**
	 * Visit a parse tree produced by {@link GrammarParser#vectorParameter}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVectorParameter(GrammarParser.VectorParameterContext ctx);
	/**
	 * Visit a parse tree produced by {@link GrammarParser#beforeBlock}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBeforeBlock(GrammarParser.BeforeBlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link GrammarParser#groupBlock}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGroupBlock(GrammarParser.GroupBlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link GrammarParser#afterBlock}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAfterBlock(GrammarParser.AfterBlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link GrammarParser#executionBlock}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExecutionBlock(GrammarParser.ExecutionBlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link GrammarParser#executionElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExecutionElement(GrammarParser.ExecutionElementContext ctx);
	/**
	 * Visit a parse tree produced by {@link GrammarParser#beforeElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBeforeElement(GrammarParser.BeforeElementContext ctx);
	/**
	 * Visit a parse tree produced by {@link GrammarParser#afterElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAfterElement(GrammarParser.AfterElementContext ctx);
	/**
	 * Visit a parse tree produced by {@link GrammarParser#statementBlock}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatementBlock(GrammarParser.StatementBlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link GrammarParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatement(GrammarParser.StatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link GrammarParser#methodCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMethodCall(GrammarParser.MethodCallContext ctx);
	/**
	 * Visit a parse tree produced by {@link GrammarParser#pause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPause(GrammarParser.PauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link GrammarParser#color}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitColor(GrammarParser.ColorContext ctx);
}