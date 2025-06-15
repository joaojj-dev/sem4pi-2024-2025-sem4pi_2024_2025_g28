// Generated from DroneLanguage0666.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link DroneLanguage0666Parser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface DroneLanguage0666Visitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link DroneLanguage0666Parser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(DroneLanguage0666Parser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneLanguage0666Parser#header}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHeader(DroneLanguage0666Parser.HeaderContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneLanguage0666Parser#versionNumber}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVersionNumber(DroneLanguage0666Parser.VersionNumberContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneLanguage0666Parser#variable}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariable(DroneLanguage0666Parser.VariableContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneLanguage0666Parser#value}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValue(DroneLanguage0666Parser.ValueContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneLanguage0666Parser#typeDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTypeDefinition(DroneLanguage0666Parser.TypeDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneLanguage0666Parser#simpleType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSimpleType(DroneLanguage0666Parser.SimpleTypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneLanguage0666Parser#floatingPointType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFloatingPointType(DroneLanguage0666Parser.FloatingPointTypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneLanguage0666Parser#integerType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIntegerType(DroneLanguage0666Parser.IntegerTypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneLanguage0666Parser#variablesSection}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariablesSection(DroneLanguage0666Parser.VariablesSectionContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneLanguage0666Parser#variableDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariableDeclaration(DroneLanguage0666Parser.VariableDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by the {@code vectorExpression}
	 * labeled alternative in {@link DroneLanguage0666Parser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVectorExpression(DroneLanguage0666Parser.VectorExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code vectorSubtraction}
	 * labeled alternative in {@link DroneLanguage0666Parser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVectorSubtraction(DroneLanguage0666Parser.VectorSubtractionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code floatExpression}
	 * labeled alternative in {@link DroneLanguage0666Parser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFloatExpression(DroneLanguage0666Parser.FloatExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code arrayExpression}
	 * labeled alternative in {@link DroneLanguage0666Parser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrayExpression(DroneLanguage0666Parser.ArrayExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneLanguage0666Parser#vectorExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVectorExpr(DroneLanguage0666Parser.VectorExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneLanguage0666Parser#arrayExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrayExpr(DroneLanguage0666Parser.ArrayExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneLanguage0666Parser#floatExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFloatExpr(DroneLanguage0666Parser.FloatExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneLanguage0666Parser#instructionsSection}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInstructionsSection(DroneLanguage0666Parser.InstructionsSectionContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneLanguage0666Parser#instruction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInstruction(DroneLanguage0666Parser.InstructionContext ctx);
}