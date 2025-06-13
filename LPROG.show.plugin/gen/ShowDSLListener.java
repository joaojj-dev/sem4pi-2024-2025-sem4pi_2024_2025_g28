// Generated from C:/Users/JoaoPauloOliveiraTav/IdeaProjects/sem4pi-2024-2025-sem4pi_2024_2025_g28/LPROGE.show.plugin/src/main/antlr4/lprog/ShowDSL.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link ShowDSLParser}.
 */
public interface ShowDSLListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link ShowDSLParser#show}.
	 * @param ctx the parse tree
	 */
	void enterShow(ShowDSLParser.ShowContext ctx);
	/**
	 * Exit a parse tree produced by {@link ShowDSLParser#show}.
	 * @param ctx the parse tree
	 */
	void exitShow(ShowDSLParser.ShowContext ctx);
	/**
	 * Enter a parse tree produced by {@link ShowDSLParser#showIdentification}.
	 * @param ctx the parse tree
	 */
	void enterShowIdentification(ShowDSLParser.ShowIdentificationContext ctx);
	/**
	 * Exit a parse tree produced by {@link ShowDSLParser#showIdentification}.
	 * @param ctx the parse tree
	 */
	void exitShowIdentification(ShowDSLParser.ShowIdentificationContext ctx);
	/**
	 * Enter a parse tree produced by {@link ShowDSLParser#figureBlock}.
	 * @param ctx the parse tree
	 */
	void enterFigureBlock(ShowDSLParser.FigureBlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link ShowDSLParser#figureBlock}.
	 * @param ctx the parse tree
	 */
	void exitFigureBlock(ShowDSLParser.FigureBlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link ShowDSLParser#figureIdentification}.
	 * @param ctx the parse tree
	 */
	void enterFigureIdentification(ShowDSLParser.FigureIdentificationContext ctx);
	/**
	 * Exit a parse tree produced by {@link ShowDSLParser#figureIdentification}.
	 * @param ctx the parse tree
	 */
	void exitFigureIdentification(ShowDSLParser.FigureIdentificationContext ctx);
	/**
	 * Enter a parse tree produced by {@link ShowDSLParser#figureContent}.
	 * @param ctx the parse tree
	 */
	void enterFigureContent(ShowDSLParser.FigureContentContext ctx);
	/**
	 * Exit a parse tree produced by {@link ShowDSLParser#figureContent}.
	 * @param ctx the parse tree
	 */
	void exitFigureContent(ShowDSLParser.FigureContentContext ctx);
	/**
	 * Enter a parse tree produced by {@link ShowDSLParser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(ShowDSLParser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link ShowDSLParser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(ShowDSLParser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link ShowDSLParser#header}.
	 * @param ctx the parse tree
	 */
	void enterHeader(ShowDSLParser.HeaderContext ctx);
	/**
	 * Exit a parse tree produced by {@link ShowDSLParser#header}.
	 * @param ctx the parse tree
	 */
	void exitHeader(ShowDSLParser.HeaderContext ctx);
	/**
	 * Enter a parse tree produced by {@link ShowDSLParser#versionNumber}.
	 * @param ctx the parse tree
	 */
	void enterVersionNumber(ShowDSLParser.VersionNumberContext ctx);
	/**
	 * Exit a parse tree produced by {@link ShowDSLParser#versionNumber}.
	 * @param ctx the parse tree
	 */
	void exitVersionNumber(ShowDSLParser.VersionNumberContext ctx);
	/**
	 * Enter a parse tree produced by {@link ShowDSLParser#declaration}.
	 * @param ctx the parse tree
	 */
	void enterDeclaration(ShowDSLParser.DeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link ShowDSLParser#declaration}.
	 * @param ctx the parse tree
	 */
	void exitDeclaration(ShowDSLParser.DeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link ShowDSLParser#droneTypeDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterDroneTypeDeclaration(ShowDSLParser.DroneTypeDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link ShowDSLParser#droneTypeDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitDroneTypeDeclaration(ShowDSLParser.DroneTypeDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link ShowDSLParser#positionDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterPositionDeclaration(ShowDSLParser.PositionDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link ShowDSLParser#positionDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitPositionDeclaration(ShowDSLParser.PositionDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link ShowDSLParser#velocityDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterVelocityDeclaration(ShowDSLParser.VelocityDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link ShowDSLParser#velocityDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitVelocityDeclaration(ShowDSLParser.VelocityDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link ShowDSLParser#distanceDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterDistanceDeclaration(ShowDSLParser.DistanceDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link ShowDSLParser#distanceDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitDistanceDeclaration(ShowDSLParser.DistanceDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link ShowDSLParser#lineDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterLineDeclaration(ShowDSLParser.LineDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link ShowDSLParser#lineDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitLineDeclaration(ShowDSLParser.LineDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link ShowDSLParser#rectangleDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterRectangleDeclaration(ShowDSLParser.RectangleDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link ShowDSLParser#rectangleDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitRectangleDeclaration(ShowDSLParser.RectangleDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link ShowDSLParser#circleDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterCircleDeclaration(ShowDSLParser.CircleDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link ShowDSLParser#circleDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitCircleDeclaration(ShowDSLParser.CircleDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link ShowDSLParser#circumferenceDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterCircumferenceDeclaration(ShowDSLParser.CircumferenceDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link ShowDSLParser#circumferenceDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitCircumferenceDeclaration(ShowDSLParser.CircumferenceDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link ShowDSLParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpression(ShowDSLParser.ExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link ShowDSLParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpression(ShowDSLParser.ExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link ShowDSLParser#vector}.
	 * @param ctx the parse tree
	 */
	void enterVector(ShowDSLParser.VectorContext ctx);
	/**
	 * Exit a parse tree produced by {@link ShowDSLParser#vector}.
	 * @param ctx the parse tree
	 */
	void exitVector(ShowDSLParser.VectorContext ctx);
	/**
	 * Enter a parse tree produced by {@link ShowDSLParser#vectorParam}.
	 * @param ctx the parse tree
	 */
	void enterVectorParam(ShowDSLParser.VectorParamContext ctx);
	/**
	 * Exit a parse tree produced by {@link ShowDSLParser#vectorParam}.
	 * @param ctx the parse tree
	 */
	void exitVectorParam(ShowDSLParser.VectorParamContext ctx);
	/**
	 * Enter a parse tree produced by {@link ShowDSLParser#beforeBlock}.
	 * @param ctx the parse tree
	 */
	void enterBeforeBlock(ShowDSLParser.BeforeBlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link ShowDSLParser#beforeBlock}.
	 * @param ctx the parse tree
	 */
	void exitBeforeBlock(ShowDSLParser.BeforeBlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link ShowDSLParser#groupBlock}.
	 * @param ctx the parse tree
	 */
	void enterGroupBlock(ShowDSLParser.GroupBlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link ShowDSLParser#groupBlock}.
	 * @param ctx the parse tree
	 */
	void exitGroupBlock(ShowDSLParser.GroupBlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link ShowDSLParser#afterBlock}.
	 * @param ctx the parse tree
	 */
	void enterAfterBlock(ShowDSLParser.AfterBlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link ShowDSLParser#afterBlock}.
	 * @param ctx the parse tree
	 */
	void exitAfterBlock(ShowDSLParser.AfterBlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link ShowDSLParser#executionBlock}.
	 * @param ctx the parse tree
	 */
	void enterExecutionBlock(ShowDSLParser.ExecutionBlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link ShowDSLParser#executionBlock}.
	 * @param ctx the parse tree
	 */
	void exitExecutionBlock(ShowDSLParser.ExecutionBlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link ShowDSLParser#executionElement}.
	 * @param ctx the parse tree
	 */
	void enterExecutionElement(ShowDSLParser.ExecutionElementContext ctx);
	/**
	 * Exit a parse tree produced by {@link ShowDSLParser#executionElement}.
	 * @param ctx the parse tree
	 */
	void exitExecutionElement(ShowDSLParser.ExecutionElementContext ctx);
	/**
	 * Enter a parse tree produced by {@link ShowDSLParser#beforeElement}.
	 * @param ctx the parse tree
	 */
	void enterBeforeElement(ShowDSLParser.BeforeElementContext ctx);
	/**
	 * Exit a parse tree produced by {@link ShowDSLParser#beforeElement}.
	 * @param ctx the parse tree
	 */
	void exitBeforeElement(ShowDSLParser.BeforeElementContext ctx);
	/**
	 * Enter a parse tree produced by {@link ShowDSLParser#afterElement}.
	 * @param ctx the parse tree
	 */
	void enterAfterElement(ShowDSLParser.AfterElementContext ctx);
	/**
	 * Exit a parse tree produced by {@link ShowDSLParser#afterElement}.
	 * @param ctx the parse tree
	 */
	void exitAfterElement(ShowDSLParser.AfterElementContext ctx);
	/**
	 * Enter a parse tree produced by {@link ShowDSLParser#statementBlock}.
	 * @param ctx the parse tree
	 */
	void enterStatementBlock(ShowDSLParser.StatementBlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link ShowDSLParser#statementBlock}.
	 * @param ctx the parse tree
	 */
	void exitStatementBlock(ShowDSLParser.StatementBlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link ShowDSLParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatement(ShowDSLParser.StatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link ShowDSLParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatement(ShowDSLParser.StatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link ShowDSLParser#methodCall}.
	 * @param ctx the parse tree
	 */
	void enterMethodCall(ShowDSLParser.MethodCallContext ctx);
	/**
	 * Exit a parse tree produced by {@link ShowDSLParser#methodCall}.
	 * @param ctx the parse tree
	 */
	void exitMethodCall(ShowDSLParser.MethodCallContext ctx);
	/**
	 * Enter a parse tree produced by {@link ShowDSLParser#pause}.
	 * @param ctx the parse tree
	 */
	void enterPause(ShowDSLParser.PauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link ShowDSLParser#pause}.
	 * @param ctx the parse tree
	 */
	void exitPause(ShowDSLParser.PauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link ShowDSLParser#color}.
	 * @param ctx the parse tree
	 */
	void enterColor(ShowDSLParser.ColorContext ctx);
	/**
	 * Exit a parse tree produced by {@link ShowDSLParser#color}.
	 * @param ctx the parse tree
	 */
	void exitColor(ShowDSLParser.ColorContext ctx);
	/**
	 * Enter a parse tree produced by {@link ShowDSLParser#divMulOperation}.
	 * @param ctx the parse tree
	 */
	void enterDivMulOperation(ShowDSLParser.DivMulOperationContext ctx);
	/**
	 * Exit a parse tree produced by {@link ShowDSLParser#divMulOperation}.
	 * @param ctx the parse tree
	 */
	void exitDivMulOperation(ShowDSLParser.DivMulOperationContext ctx);
	/**
	 * Enter a parse tree produced by {@link ShowDSLParser#addSubOperation}.
	 * @param ctx the parse tree
	 */
	void enterAddSubOperation(ShowDSLParser.AddSubOperationContext ctx);
	/**
	 * Exit a parse tree produced by {@link ShowDSLParser#addSubOperation}.
	 * @param ctx the parse tree
	 */
	void exitAddSubOperation(ShowDSLParser.AddSubOperationContext ctx);
	/**
	 * Enter a parse tree produced by {@link ShowDSLParser#id}.
	 * @param ctx the parse tree
	 */
	void enterId(ShowDSLParser.IdContext ctx);
	/**
	 * Exit a parse tree produced by {@link ShowDSLParser#id}.
	 * @param ctx the parse tree
	 */
	void exitId(ShowDSLParser.IdContext ctx);
	/**
	 * Enter a parse tree produced by {@link ShowDSLParser#number}.
	 * @param ctx the parse tree
	 */
	void enterNumber(ShowDSLParser.NumberContext ctx);
	/**
	 * Exit a parse tree produced by {@link ShowDSLParser#number}.
	 * @param ctx the parse tree
	 */
	void exitNumber(ShowDSLParser.NumberContext ctx);
	/**
	 * Enter a parse tree produced by {@link ShowDSLParser#space}.
	 * @param ctx the parse tree
	 */
	void enterSpace(ShowDSLParser.SpaceContext ctx);
	/**
	 * Exit a parse tree produced by {@link ShowDSLParser#space}.
	 * @param ctx the parse tree
	 */
	void exitSpace(ShowDSLParser.SpaceContext ctx);
}