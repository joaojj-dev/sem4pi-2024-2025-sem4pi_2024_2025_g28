// Generated from C:/Users/dinis/IdeaProjects/sem4pi-2024-2025-sem4pi_2024_2025_g28/LPROG.proposal.plugin/src/main/antlr4/lprog/ProposalTemplate.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link ProposalTemplateParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface ProposalTemplateVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link ProposalTemplateParser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(ProposalTemplateParser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link ProposalTemplateParser#proposalPT}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProposalPT(ProposalTemplateParser.ProposalPTContext ctx);
	/**
	 * Visit a parse tree produced by {@link ProposalTemplateParser#proposalEN}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProposalEN(ProposalTemplateParser.ProposalENContext ctx);
	/**
	 * Visit a parse tree produced by {@link ProposalTemplateParser#commonBlock}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCommonBlock(ProposalTemplateParser.CommonBlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link ProposalTemplateParser#companyInfo}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCompanyInfo(ProposalTemplateParser.CompanyInfoContext ctx);
	/**
	 * Visit a parse tree produced by {@link ProposalTemplateParser#reference}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReference(ProposalTemplateParser.ReferenceContext ctx);
	/**
	 * Visit a parse tree produced by {@link ProposalTemplateParser#body}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBody(ProposalTemplateParser.BodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link ProposalTemplateParser#insurance}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInsurance(ProposalTemplateParser.InsuranceContext ctx);
	/**
	 * Visit a parse tree produced by {@link ProposalTemplateParser#closing}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClosing(ProposalTemplateParser.ClosingContext ctx);
	/**
	 * Visit a parse tree produced by {@link ProposalTemplateParser#signature}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSignature(ProposalTemplateParser.SignatureContext ctx);
	/**
	 * Visit a parse tree produced by {@link ProposalTemplateParser#pageBreak}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPageBreak(ProposalTemplateParser.PageBreakContext ctx);
	/**
	 * Visit a parse tree produced by {@link ProposalTemplateParser#attachmentPT}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAttachmentPT(ProposalTemplateParser.AttachmentPTContext ctx);
	/**
	 * Visit a parse tree produced by {@link ProposalTemplateParser#droneListPT}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDroneListPT(ProposalTemplateParser.DroneListPTContext ctx);
	/**
	 * Visit a parse tree produced by {@link ProposalTemplateParser#figureListPT}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFigureListPT(ProposalTemplateParser.FigureListPTContext ctx);
	/**
	 * Visit a parse tree produced by {@link ProposalTemplateParser#attachmentEN}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAttachmentEN(ProposalTemplateParser.AttachmentENContext ctx);
	/**
	 * Visit a parse tree produced by {@link ProposalTemplateParser#droneListEN}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDroneListEN(ProposalTemplateParser.DroneListENContext ctx);
	/**
	 * Visit a parse tree produced by {@link ProposalTemplateParser#figureListEN}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFigureListEN(ProposalTemplateParser.FigureListENContext ctx);
}