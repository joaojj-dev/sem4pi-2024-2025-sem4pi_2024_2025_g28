// Generated from C:/Users/joaop/Desktop/sem4pi-2024-2025-sem4pi_2024_2025_g28/LPROG.proposal.plugin/src/main/java/lprog/ProposalTemplate.g4 by ANTLR 4.13.2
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
	 * Visit a parse tree produced by {@link GrammarParser#section}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSection(GrammarParser.SectionContext ctx);
	/**
	 * Visit a parse tree produced by {@link GrammarParser#dearSection}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDearSection(GrammarParser.DearSectionContext ctx);
	/**
	 * Visit a parse tree produced by {@link GrammarParser#referenceSection}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReferenceSection(GrammarParser.ReferenceSectionContext ctx);
	/**
	 * Visit a parse tree produced by {@link GrammarParser#proposalSection}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProposalSection(GrammarParser.ProposalSectionContext ctx);
	/**
	 * Visit a parse tree produced by {@link GrammarParser#bestRegardsSection}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBestRegardsSection(GrammarParser.BestRegardsSectionContext ctx);
	/**
	 * Visit a parse tree produced by {@link GrammarParser#attachmentSection}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAttachmentSection(GrammarParser.AttachmentSectionContext ctx);
	/**
	 * Visit a parse tree produced by {@link GrammarParser#listSection}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitListSection(GrammarParser.ListSectionContext ctx);
}