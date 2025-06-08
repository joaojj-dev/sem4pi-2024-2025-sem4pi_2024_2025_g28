// Generated from C:/Users/joaop/Desktop/sem4pi-2024-2025-sem4pi_2024_2025_g28/LPROG.proposal.plugin/src/main/java/lprog/ProposalTemplate.g4 by ANTLR 4.13.2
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
	 * Enter a parse tree produced by {@link GrammarParser#section}.
	 * @param ctx the parse tree
	 */
	void enterSection(GrammarParser.SectionContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#section}.
	 * @param ctx the parse tree
	 */
	void exitSection(GrammarParser.SectionContext ctx);
	/**
	 * Enter a parse tree produced by {@link GrammarParser#dearSection}.
	 * @param ctx the parse tree
	 */
	void enterDearSection(GrammarParser.DearSectionContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#dearSection}.
	 * @param ctx the parse tree
	 */
	void exitDearSection(GrammarParser.DearSectionContext ctx);
	/**
	 * Enter a parse tree produced by {@link GrammarParser#referenceSection}.
	 * @param ctx the parse tree
	 */
	void enterReferenceSection(GrammarParser.ReferenceSectionContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#referenceSection}.
	 * @param ctx the parse tree
	 */
	void exitReferenceSection(GrammarParser.ReferenceSectionContext ctx);
	/**
	 * Enter a parse tree produced by {@link GrammarParser#proposalSection}.
	 * @param ctx the parse tree
	 */
	void enterProposalSection(GrammarParser.ProposalSectionContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#proposalSection}.
	 * @param ctx the parse tree
	 */
	void exitProposalSection(GrammarParser.ProposalSectionContext ctx);
	/**
	 * Enter a parse tree produced by {@link GrammarParser#bestRegardsSection}.
	 * @param ctx the parse tree
	 */
	void enterBestRegardsSection(GrammarParser.BestRegardsSectionContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#bestRegardsSection}.
	 * @param ctx the parse tree
	 */
	void exitBestRegardsSection(GrammarParser.BestRegardsSectionContext ctx);
	/**
	 * Enter a parse tree produced by {@link GrammarParser#attachmentSection}.
	 * @param ctx the parse tree
	 */
	void enterAttachmentSection(GrammarParser.AttachmentSectionContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#attachmentSection}.
	 * @param ctx the parse tree
	 */
	void exitAttachmentSection(GrammarParser.AttachmentSectionContext ctx);
	/**
	 * Enter a parse tree produced by {@link GrammarParser#listSection}.
	 * @param ctx the parse tree
	 */
	void enterListSection(GrammarParser.ListSectionContext ctx);
	/**
	 * Exit a parse tree produced by {@link GrammarParser#listSection}.
	 * @param ctx the parse tree
	 */
	void exitListSection(GrammarParser.ListSectionContext ctx);
}