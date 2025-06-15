// Generated from DroneLanguage0666.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link DroneLanguage0666Parser}.
 */
public interface DroneLanguage0666Listener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link DroneLanguage0666Parser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(DroneLanguage0666Parser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneLanguage0666Parser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(DroneLanguage0666Parser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link DroneLanguage0666Parser#header}.
	 * @param ctx the parse tree
	 */
	void enterHeader(DroneLanguage0666Parser.HeaderContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneLanguage0666Parser#header}.
	 * @param ctx the parse tree
	 */
	void exitHeader(DroneLanguage0666Parser.HeaderContext ctx);
	/**
	 * Enter a parse tree produced by {@link DroneLanguage0666Parser#versionNumber}.
	 * @param ctx the parse tree
	 */
	void enterVersionNumber(DroneLanguage0666Parser.VersionNumberContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneLanguage0666Parser#versionNumber}.
	 * @param ctx the parse tree
	 */
	void exitVersionNumber(DroneLanguage0666Parser.VersionNumberContext ctx);
	/**
	 * Enter a parse tree produced by {@link DroneLanguage0666Parser#variable}.
	 * @param ctx the parse tree
	 */
	void enterVariable(DroneLanguage0666Parser.VariableContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneLanguage0666Parser#variable}.
	 * @param ctx the parse tree
	 */
	void exitVariable(DroneLanguage0666Parser.VariableContext ctx);
	/**
	 * Enter a parse tree produced by {@link DroneLanguage0666Parser#value}.
	 * @param ctx the parse tree
	 */
	void enterValue(DroneLanguage0666Parser.ValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneLanguage0666Parser#value}.
	 * @param ctx the parse tree
	 */
	void exitValue(DroneLanguage0666Parser.ValueContext ctx);
	/**
	 * Enter a parse tree produced by {@link DroneLanguage0666Parser#typeDefinition}.
	 * @param ctx the parse tree
	 */
	void enterTypeDefinition(DroneLanguage0666Parser.TypeDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneLanguage0666Parser#typeDefinition}.
	 * @param ctx the parse tree
	 */
	void exitTypeDefinition(DroneLanguage0666Parser.TypeDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link DroneLanguage0666Parser#simpleType}.
	 * @param ctx the parse tree
	 */
	void enterSimpleType(DroneLanguage0666Parser.SimpleTypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneLanguage0666Parser#simpleType}.
	 * @param ctx the parse tree
	 */
	void exitSimpleType(DroneLanguage0666Parser.SimpleTypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link DroneLanguage0666Parser#floatingPointType}.
	 * @param ctx the parse tree
	 */
	void enterFloatingPointType(DroneLanguage0666Parser.FloatingPointTypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneLanguage0666Parser#floatingPointType}.
	 * @param ctx the parse tree
	 */
	void exitFloatingPointType(DroneLanguage0666Parser.FloatingPointTypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link DroneLanguage0666Parser#integerType}.
	 * @param ctx the parse tree
	 */
	void enterIntegerType(DroneLanguage0666Parser.IntegerTypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneLanguage0666Parser#integerType}.
	 * @param ctx the parse tree
	 */
	void exitIntegerType(DroneLanguage0666Parser.IntegerTypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link DroneLanguage0666Parser#variablesSection}.
	 * @param ctx the parse tree
	 */
	void enterVariablesSection(DroneLanguage0666Parser.VariablesSectionContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneLanguage0666Parser#variablesSection}.
	 * @param ctx the parse tree
	 */
	void exitVariablesSection(DroneLanguage0666Parser.VariablesSectionContext ctx);
	/**
	 * Enter a parse tree produced by {@link DroneLanguage0666Parser#variableDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterVariableDeclaration(DroneLanguage0666Parser.VariableDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneLanguage0666Parser#variableDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitVariableDeclaration(DroneLanguage0666Parser.VariableDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by the {@code vectorExpression}
	 * labeled alternative in {@link DroneLanguage0666Parser#expression}.
	 * @param ctx the parse tree
	 */
	void enterVectorExpression(DroneLanguage0666Parser.VectorExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code vectorExpression}
	 * labeled alternative in {@link DroneLanguage0666Parser#expression}.
	 * @param ctx the parse tree
	 */
	void exitVectorExpression(DroneLanguage0666Parser.VectorExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code vectorSubtraction}
	 * labeled alternative in {@link DroneLanguage0666Parser#expression}.
	 * @param ctx the parse tree
	 */
	void enterVectorSubtraction(DroneLanguage0666Parser.VectorSubtractionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code vectorSubtraction}
	 * labeled alternative in {@link DroneLanguage0666Parser#expression}.
	 * @param ctx the parse tree
	 */
	void exitVectorSubtraction(DroneLanguage0666Parser.VectorSubtractionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code floatExpression}
	 * labeled alternative in {@link DroneLanguage0666Parser#expression}.
	 * @param ctx the parse tree
	 */
	void enterFloatExpression(DroneLanguage0666Parser.FloatExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code floatExpression}
	 * labeled alternative in {@link DroneLanguage0666Parser#expression}.
	 * @param ctx the parse tree
	 */
	void exitFloatExpression(DroneLanguage0666Parser.FloatExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code arrayExpression}
	 * labeled alternative in {@link DroneLanguage0666Parser#expression}.
	 * @param ctx the parse tree
	 */
	void enterArrayExpression(DroneLanguage0666Parser.ArrayExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code arrayExpression}
	 * labeled alternative in {@link DroneLanguage0666Parser#expression}.
	 * @param ctx the parse tree
	 */
	void exitArrayExpression(DroneLanguage0666Parser.ArrayExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link DroneLanguage0666Parser#vectorExpr}.
	 * @param ctx the parse tree
	 */
	void enterVectorExpr(DroneLanguage0666Parser.VectorExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneLanguage0666Parser#vectorExpr}.
	 * @param ctx the parse tree
	 */
	void exitVectorExpr(DroneLanguage0666Parser.VectorExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link DroneLanguage0666Parser#arrayExpr}.
	 * @param ctx the parse tree
	 */
	void enterArrayExpr(DroneLanguage0666Parser.ArrayExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneLanguage0666Parser#arrayExpr}.
	 * @param ctx the parse tree
	 */
	void exitArrayExpr(DroneLanguage0666Parser.ArrayExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link DroneLanguage0666Parser#floatExpr}.
	 * @param ctx the parse tree
	 */
	void enterFloatExpr(DroneLanguage0666Parser.FloatExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneLanguage0666Parser#floatExpr}.
	 * @param ctx the parse tree
	 */
	void exitFloatExpr(DroneLanguage0666Parser.FloatExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link DroneLanguage0666Parser#instructionsSection}.
	 * @param ctx the parse tree
	 */
	void enterInstructionsSection(DroneLanguage0666Parser.InstructionsSectionContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneLanguage0666Parser#instructionsSection}.
	 * @param ctx the parse tree
	 */
	void exitInstructionsSection(DroneLanguage0666Parser.InstructionsSectionContext ctx);
	/**
	 * Enter a parse tree produced by {@link DroneLanguage0666Parser#instruction}.
	 * @param ctx the parse tree
	 */
	void enterInstruction(DroneLanguage0666Parser.InstructionContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneLanguage0666Parser#instruction}.
	 * @param ctx the parse tree
	 */
	void exitInstruction(DroneLanguage0666Parser.InstructionContext ctx);
}