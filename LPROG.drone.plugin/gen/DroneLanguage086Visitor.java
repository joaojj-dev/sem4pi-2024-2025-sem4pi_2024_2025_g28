// Generated from DroneLanguage086.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link DroneLanguage086Parser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface DroneLanguage086Visitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link DroneLanguage086Parser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(DroneLanguage086Parser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneLanguage086Parser#header}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHeader(DroneLanguage086Parser.HeaderContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneLanguage086Parser#versionNumber}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVersionNumber(DroneLanguage086Parser.VersionNumberContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneLanguage086Parser#typeDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTypeDefinition(DroneLanguage086Parser.TypeDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneLanguage086Parser#simpleType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSimpleType(DroneLanguage086Parser.SimpleTypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneLanguage086Parser#floatingPointType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFloatingPointType(DroneLanguage086Parser.FloatingPointTypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneLanguage086Parser#integerType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIntegerType(DroneLanguage086Parser.IntegerTypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneLanguage086Parser#variablesSection}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariablesSection(DroneLanguage086Parser.VariablesSectionContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneLanguage086Parser#variableDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariableDeclaration(DroneLanguage086Parser.VariableDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by the {@code vectorExpression}
	 * labeled alternative in {@link DroneLanguage086Parser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVectorExpression(DroneLanguage086Parser.VectorExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code vectorSubtraction}
	 * labeled alternative in {@link DroneLanguage086Parser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVectorSubtraction(DroneLanguage086Parser.VectorSubtractionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code floatExpression}
	 * labeled alternative in {@link DroneLanguage086Parser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFloatExpression(DroneLanguage086Parser.FloatExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code arrayExpression}
	 * labeled alternative in {@link DroneLanguage086Parser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrayExpression(DroneLanguage086Parser.ArrayExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneLanguage086Parser#vectorExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVectorExpr(DroneLanguage086Parser.VectorExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneLanguage086Parser#arrayExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrayExpr(DroneLanguage086Parser.ArrayExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneLanguage086Parser#floatExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFloatExpr(DroneLanguage086Parser.FloatExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneLanguage086Parser#instructionsSection}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInstructionsSection(DroneLanguage086Parser.InstructionsSectionContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneLanguage086Parser#instruction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInstruction(DroneLanguage086Parser.InstructionContext ctx);
}