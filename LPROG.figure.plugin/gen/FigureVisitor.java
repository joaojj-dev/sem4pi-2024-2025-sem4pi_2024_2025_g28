// Generated from C:/Users/dinis/IdeaProjects/sem4pi-2024-2025-sem4pi_2024_2025_g28/LPROG.figure.plugin/src/main/antlr4/lprog/Figure.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link FigureParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface FigureVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link FigureParser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(FigureParser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link FigureParser#header}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHeader(FigureParser.HeaderContext ctx);
	/**
	 * Visit a parse tree produced by {@link FigureParser#versionNumber}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVersionNumber(FigureParser.VersionNumberContext ctx);
	/**
	 * Visit a parse tree produced by {@link FigureParser#declaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclaration(FigureParser.DeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link FigureParser#droneTypeDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDroneTypeDeclaration(FigureParser.DroneTypeDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link FigureParser#positionDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPositionDeclaration(FigureParser.PositionDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link FigureParser#velocityDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVelocityDeclaration(FigureParser.VelocityDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link FigureParser#distanceDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDistanceDeclaration(FigureParser.DistanceDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link FigureParser#lineDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLineDeclaration(FigureParser.LineDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link FigureParser#rectangleDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRectangleDeclaration(FigureParser.RectangleDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link FigureParser#circleDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCircleDeclaration(FigureParser.CircleDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link FigureParser#circumferenceDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCircumferenceDeclaration(FigureParser.CircumferenceDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link FigureParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpression(FigureParser.ExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link FigureParser#positiveExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPositiveExpression(FigureParser.PositiveExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link FigureParser#vector}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVector(FigureParser.VectorContext ctx);
	/**
	 * Visit a parse tree produced by {@link FigureParser#vectorParam}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVectorParam(FigureParser.VectorParamContext ctx);
	/**
	 * Visit a parse tree produced by {@link FigureParser#beforeBlock}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBeforeBlock(FigureParser.BeforeBlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link FigureParser#groupBlock}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGroupBlock(FigureParser.GroupBlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link FigureParser#afterBlock}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAfterBlock(FigureParser.AfterBlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link FigureParser#executionBlock}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExecutionBlock(FigureParser.ExecutionBlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link FigureParser#executionElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExecutionElement(FigureParser.ExecutionElementContext ctx);
	/**
	 * Visit a parse tree produced by {@link FigureParser#beforeElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBeforeElement(FigureParser.BeforeElementContext ctx);
	/**
	 * Visit a parse tree produced by {@link FigureParser#afterElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAfterElement(FigureParser.AfterElementContext ctx);
	/**
	 * Visit a parse tree produced by {@link FigureParser#statementBlock}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatementBlock(FigureParser.StatementBlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link FigureParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatement(FigureParser.StatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link FigureParser#methodCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMethodCall(FigureParser.MethodCallContext ctx);
	/**
	 * Visit a parse tree produced by {@link FigureParser#pause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPause(FigureParser.PauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link FigureParser#color}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitColor(FigureParser.ColorContext ctx);
	/**
	 * Visit a parse tree produced by {@link FigureParser#divMulOperation}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDivMulOperation(FigureParser.DivMulOperationContext ctx);
	/**
	 * Visit a parse tree produced by {@link FigureParser#addSubOperation}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAddSubOperation(FigureParser.AddSubOperationContext ctx);
	/**
	 * Visit a parse tree produced by {@link FigureParser#id}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitId(FigureParser.IdContext ctx);
	/**
	 * Visit a parse tree produced by {@link FigureParser#number}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNumber(FigureParser.NumberContext ctx);
	/**
	 * Visit a parse tree produced by {@link FigureParser#space}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSpace(FigureParser.SpaceContext ctx);
}