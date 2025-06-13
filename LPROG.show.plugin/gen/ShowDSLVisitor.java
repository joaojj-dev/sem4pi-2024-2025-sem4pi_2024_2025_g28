// Generated from C:/Users/JoaoPauloOliveiraTav/IdeaProjects/sem4pi-2024-2025-sem4pi_2024_2025_g28/LPROGE.show.plugin/src/main/antlr4/lprog/ShowDSL.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link ShowDSLParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface ShowDSLVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link ShowDSLParser#show}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitShow(ShowDSLParser.ShowContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowDSLParser#showIdentification}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitShowIdentification(ShowDSLParser.ShowIdentificationContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowDSLParser#figureBlock}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFigureBlock(ShowDSLParser.FigureBlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowDSLParser#figureIdentification}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFigureIdentification(ShowDSLParser.FigureIdentificationContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowDSLParser#figureContent}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFigureContent(ShowDSLParser.FigureContentContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowDSLParser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(ShowDSLParser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowDSLParser#header}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHeader(ShowDSLParser.HeaderContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowDSLParser#versionNumber}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVersionNumber(ShowDSLParser.VersionNumberContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowDSLParser#declaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclaration(ShowDSLParser.DeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowDSLParser#droneTypeDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDroneTypeDeclaration(ShowDSLParser.DroneTypeDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowDSLParser#positionDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPositionDeclaration(ShowDSLParser.PositionDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowDSLParser#velocityDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVelocityDeclaration(ShowDSLParser.VelocityDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowDSLParser#distanceDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDistanceDeclaration(ShowDSLParser.DistanceDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowDSLParser#lineDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLineDeclaration(ShowDSLParser.LineDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowDSLParser#rectangleDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRectangleDeclaration(ShowDSLParser.RectangleDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowDSLParser#circleDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCircleDeclaration(ShowDSLParser.CircleDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowDSLParser#circumferenceDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCircumferenceDeclaration(ShowDSLParser.CircumferenceDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowDSLParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpression(ShowDSLParser.ExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowDSLParser#vector}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVector(ShowDSLParser.VectorContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowDSLParser#vectorParam}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVectorParam(ShowDSLParser.VectorParamContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowDSLParser#beforeBlock}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBeforeBlock(ShowDSLParser.BeforeBlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowDSLParser#groupBlock}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGroupBlock(ShowDSLParser.GroupBlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowDSLParser#afterBlock}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAfterBlock(ShowDSLParser.AfterBlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowDSLParser#executionBlock}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExecutionBlock(ShowDSLParser.ExecutionBlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowDSLParser#executionElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExecutionElement(ShowDSLParser.ExecutionElementContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowDSLParser#beforeElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBeforeElement(ShowDSLParser.BeforeElementContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowDSLParser#afterElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAfterElement(ShowDSLParser.AfterElementContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowDSLParser#statementBlock}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatementBlock(ShowDSLParser.StatementBlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowDSLParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatement(ShowDSLParser.StatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowDSLParser#methodCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMethodCall(ShowDSLParser.MethodCallContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowDSLParser#pause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPause(ShowDSLParser.PauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowDSLParser#color}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitColor(ShowDSLParser.ColorContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowDSLParser#divMulOperation}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDivMulOperation(ShowDSLParser.DivMulOperationContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowDSLParser#addSubOperation}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAddSubOperation(ShowDSLParser.AddSubOperationContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowDSLParser#id}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitId(ShowDSLParser.IdContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowDSLParser#number}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNumber(ShowDSLParser.NumberContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowDSLParser#space}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSpace(ShowDSLParser.SpaceContext ctx);
}