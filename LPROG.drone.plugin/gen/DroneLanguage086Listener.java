// Generated from DroneLanguage086.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link DroneLanguage086Parser}.
 */
public interface DroneLanguage086Listener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link DroneLanguage086Parser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(DroneLanguage086Parser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneLanguage086Parser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(DroneLanguage086Parser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link DroneLanguage086Parser#header}.
	 * @param ctx the parse tree
	 */
	void enterHeader(DroneLanguage086Parser.HeaderContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneLanguage086Parser#header}.
	 * @param ctx the parse tree
	 */
	void exitHeader(DroneLanguage086Parser.HeaderContext ctx);
	/**
	 * Enter a parse tree produced by {@link DroneLanguage086Parser#versionNumber}.
	 * @param ctx the parse tree
	 */
	void enterVersionNumber(DroneLanguage086Parser.VersionNumberContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneLanguage086Parser#versionNumber}.
	 * @param ctx the parse tree
	 */
	void exitVersionNumber(DroneLanguage086Parser.VersionNumberContext ctx);
	/**
	 * Enter a parse tree produced by {@link DroneLanguage086Parser#typeDefinition}.
	 * @param ctx the parse tree
	 */
	void enterTypeDefinition(DroneLanguage086Parser.TypeDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneLanguage086Parser#typeDefinition}.
	 * @param ctx the parse tree
	 */
	void exitTypeDefinition(DroneLanguage086Parser.TypeDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link DroneLanguage086Parser#simpleType}.
	 * @param ctx the parse tree
	 */
	void enterSimpleType(DroneLanguage086Parser.SimpleTypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneLanguage086Parser#simpleType}.
	 * @param ctx the parse tree
	 */
	void exitSimpleType(DroneLanguage086Parser.SimpleTypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link DroneLanguage086Parser#floatingPointType}.
	 * @param ctx the parse tree
	 */
	void enterFloatingPointType(DroneLanguage086Parser.FloatingPointTypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneLanguage086Parser#floatingPointType}.
	 * @param ctx the parse tree
	 */
	void exitFloatingPointType(DroneLanguage086Parser.FloatingPointTypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link DroneLanguage086Parser#integerType}.
	 * @param ctx the parse tree
	 */
	void enterIntegerType(DroneLanguage086Parser.IntegerTypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneLanguage086Parser#integerType}.
	 * @param ctx the parse tree
	 */
	void exitIntegerType(DroneLanguage086Parser.IntegerTypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link DroneLanguage086Parser#variablesSection}.
	 * @param ctx the parse tree
	 */
	void enterVariablesSection(DroneLanguage086Parser.VariablesSectionContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneLanguage086Parser#variablesSection}.
	 * @param ctx the parse tree
	 */
	void exitVariablesSection(DroneLanguage086Parser.VariablesSectionContext ctx);
	/**
	 * Enter a parse tree produced by {@link DroneLanguage086Parser#variableDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterVariableDeclaration(DroneLanguage086Parser.VariableDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneLanguage086Parser#variableDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitVariableDeclaration(DroneLanguage086Parser.VariableDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by the {@code vectorExpression}
	 * labeled alternative in {@link DroneLanguage086Parser#expression}.
	 * @param ctx the parse tree
	 */
	void enterVectorExpression(DroneLanguage086Parser.VectorExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code vectorExpression}
	 * labeled alternative in {@link DroneLanguage086Parser#expression}.
	 * @param ctx the parse tree
	 */
	void exitVectorExpression(DroneLanguage086Parser.VectorExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code vectorSubtraction}
	 * labeled alternative in {@link DroneLanguage086Parser#expression}.
	 * @param ctx the parse tree
	 */
	void enterVectorSubtraction(DroneLanguage086Parser.VectorSubtractionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code vectorSubtraction}
	 * labeled alternative in {@link DroneLanguage086Parser#expression}.
	 * @param ctx the parse tree
	 */
	void exitVectorSubtraction(DroneLanguage086Parser.VectorSubtractionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code floatExpression}
	 * labeled alternative in {@link DroneLanguage086Parser#expression}.
	 * @param ctx the parse tree
	 */
	void enterFloatExpression(DroneLanguage086Parser.FloatExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code floatExpression}
	 * labeled alternative in {@link DroneLanguage086Parser#expression}.
	 * @param ctx the parse tree
	 */
	void exitFloatExpression(DroneLanguage086Parser.FloatExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code arrayExpression}
	 * labeled alternative in {@link DroneLanguage086Parser#expression}.
	 * @param ctx the parse tree
	 */
	void enterArrayExpression(DroneLanguage086Parser.ArrayExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code arrayExpression}
	 * labeled alternative in {@link DroneLanguage086Parser#expression}.
	 * @param ctx the parse tree
	 */
	void exitArrayExpression(DroneLanguage086Parser.ArrayExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link DroneLanguage086Parser#vectorExpr}.
	 * @param ctx the parse tree
	 */
	void enterVectorExpr(DroneLanguage086Parser.VectorExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneLanguage086Parser#vectorExpr}.
	 * @param ctx the parse tree
	 */
	void exitVectorExpr(DroneLanguage086Parser.VectorExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link DroneLanguage086Parser#arrayExpr}.
	 * @param ctx the parse tree
	 */
	void enterArrayExpr(DroneLanguage086Parser.ArrayExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneLanguage086Parser#arrayExpr}.
	 * @param ctx the parse tree
	 */
	void exitArrayExpr(DroneLanguage086Parser.ArrayExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link DroneLanguage086Parser#floatExpr}.
	 * @param ctx the parse tree
	 */
	void enterFloatExpr(DroneLanguage086Parser.FloatExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneLanguage086Parser#floatExpr}.
	 * @param ctx the parse tree
	 */
	void exitFloatExpr(DroneLanguage086Parser.FloatExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link DroneLanguage086Parser#instructionsSection}.
	 * @param ctx the parse tree
	 */
	void enterInstructionsSection(DroneLanguage086Parser.InstructionsSectionContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneLanguage086Parser#instructionsSection}.
	 * @param ctx the parse tree
	 */
	void exitInstructionsSection(DroneLanguage086Parser.InstructionsSectionContext ctx);
	/**
	 * Enter a parse tree produced by {@link DroneLanguage086Parser#instruction}.
	 * @param ctx the parse tree
	 */
	void enterInstruction(DroneLanguage086Parser.InstructionContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneLanguage086Parser#instruction}.
	 * @param ctx the parse tree
	 */
	void exitInstruction(DroneLanguage086Parser.InstructionContext ctx);
}