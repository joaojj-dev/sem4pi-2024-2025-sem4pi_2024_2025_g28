// Generated from C:/Users/dinis/IdeaProjects/sem4pi-2024-2025-sem4pi_2024_2025_g28/LPROG.proposal.plugin/src/main/antlr4/lprog/ProposalTemplate.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link ProposalTemplateParser}.
 */
public interface ProposalTemplateListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link ProposalTemplateParser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(ProposalTemplateParser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link ProposalTemplateParser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(ProposalTemplateParser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link ProposalTemplateParser#proposalPT}.
	 * @param ctx the parse tree
	 */
	void enterProposalPT(ProposalTemplateParser.ProposalPTContext ctx);
	/**
	 * Exit a parse tree produced by {@link ProposalTemplateParser#proposalPT}.
	 * @param ctx the parse tree
	 */
	void exitProposalPT(ProposalTemplateParser.ProposalPTContext ctx);
	/**
	 * Enter a parse tree produced by {@link ProposalTemplateParser#proposalEN}.
	 * @param ctx the parse tree
	 */
	void enterProposalEN(ProposalTemplateParser.ProposalENContext ctx);
	/**
	 * Exit a parse tree produced by {@link ProposalTemplateParser#proposalEN}.
	 * @param ctx the parse tree
	 */
	void exitProposalEN(ProposalTemplateParser.ProposalENContext ctx);
	/**
	 * Enter a parse tree produced by {@link ProposalTemplateParser#commonBlock}.
	 * @param ctx the parse tree
	 */
	void enterCommonBlock(ProposalTemplateParser.CommonBlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link ProposalTemplateParser#commonBlock}.
	 * @param ctx the parse tree
	 */
	void exitCommonBlock(ProposalTemplateParser.CommonBlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link ProposalTemplateParser#companyInfo}.
	 * @param ctx the parse tree
	 */
	void enterCompanyInfo(ProposalTemplateParser.CompanyInfoContext ctx);
	/**
	 * Exit a parse tree produced by {@link ProposalTemplateParser#companyInfo}.
	 * @param ctx the parse tree
	 */
	void exitCompanyInfo(ProposalTemplateParser.CompanyInfoContext ctx);
	/**
	 * Enter a parse tree produced by {@link ProposalTemplateParser#reference}.
	 * @param ctx the parse tree
	 */
	void enterReference(ProposalTemplateParser.ReferenceContext ctx);
	/**
	 * Exit a parse tree produced by {@link ProposalTemplateParser#reference}.
	 * @param ctx the parse tree
	 */
	void exitReference(ProposalTemplateParser.ReferenceContext ctx);
	/**
	 * Enter a parse tree produced by {@link ProposalTemplateParser#body}.
	 * @param ctx the parse tree
	 */
	void enterBody(ProposalTemplateParser.BodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link ProposalTemplateParser#body}.
	 * @param ctx the parse tree
	 */
	void exitBody(ProposalTemplateParser.BodyContext ctx);
	/**
	 * Enter a parse tree produced by {@link ProposalTemplateParser#insurance}.
	 * @param ctx the parse tree
	 */
	void enterInsurance(ProposalTemplateParser.InsuranceContext ctx);
	/**
	 * Exit a parse tree produced by {@link ProposalTemplateParser#insurance}.
	 * @param ctx the parse tree
	 */
	void exitInsurance(ProposalTemplateParser.InsuranceContext ctx);
	/**
	 * Enter a parse tree produced by {@link ProposalTemplateParser#closing}.
	 * @param ctx the parse tree
	 */
	void enterClosing(ProposalTemplateParser.ClosingContext ctx);
	/**
	 * Exit a parse tree produced by {@link ProposalTemplateParser#closing}.
	 * @param ctx the parse tree
	 */
	void exitClosing(ProposalTemplateParser.ClosingContext ctx);
	/**
	 * Enter a parse tree produced by {@link ProposalTemplateParser#signature}.
	 * @param ctx the parse tree
	 */
	void enterSignature(ProposalTemplateParser.SignatureContext ctx);
	/**
	 * Exit a parse tree produced by {@link ProposalTemplateParser#signature}.
	 * @param ctx the parse tree
	 */
	void exitSignature(ProposalTemplateParser.SignatureContext ctx);
	/**
	 * Enter a parse tree produced by {@link ProposalTemplateParser#pageBreak}.
	 * @param ctx the parse tree
	 */
	void enterPageBreak(ProposalTemplateParser.PageBreakContext ctx);
	/**
	 * Exit a parse tree produced by {@link ProposalTemplateParser#pageBreak}.
	 * @param ctx the parse tree
	 */
	void exitPageBreak(ProposalTemplateParser.PageBreakContext ctx);
	/**
	 * Enter a parse tree produced by {@link ProposalTemplateParser#attachmentPT}.
	 * @param ctx the parse tree
	 */
	void enterAttachmentPT(ProposalTemplateParser.AttachmentPTContext ctx);
	/**
	 * Exit a parse tree produced by {@link ProposalTemplateParser#attachmentPT}.
	 * @param ctx the parse tree
	 */
	void exitAttachmentPT(ProposalTemplateParser.AttachmentPTContext ctx);
	/**
	 * Enter a parse tree produced by {@link ProposalTemplateParser#droneListPT}.
	 * @param ctx the parse tree
	 */
	void enterDroneListPT(ProposalTemplateParser.DroneListPTContext ctx);
	/**
	 * Exit a parse tree produced by {@link ProposalTemplateParser#droneListPT}.
	 * @param ctx the parse tree
	 */
	void exitDroneListPT(ProposalTemplateParser.DroneListPTContext ctx);
	/**
	 * Enter a parse tree produced by {@link ProposalTemplateParser#figureListPT}.
	 * @param ctx the parse tree
	 */
	void enterFigureListPT(ProposalTemplateParser.FigureListPTContext ctx);
	/**
	 * Exit a parse tree produced by {@link ProposalTemplateParser#figureListPT}.
	 * @param ctx the parse tree
	 */
	void exitFigureListPT(ProposalTemplateParser.FigureListPTContext ctx);
	/**
	 * Enter a parse tree produced by {@link ProposalTemplateParser#attachmentEN}.
	 * @param ctx the parse tree
	 */
	void enterAttachmentEN(ProposalTemplateParser.AttachmentENContext ctx);
	/**
	 * Exit a parse tree produced by {@link ProposalTemplateParser#attachmentEN}.
	 * @param ctx the parse tree
	 */
	void exitAttachmentEN(ProposalTemplateParser.AttachmentENContext ctx);
	/**
	 * Enter a parse tree produced by {@link ProposalTemplateParser#droneListEN}.
	 * @param ctx the parse tree
	 */
	void enterDroneListEN(ProposalTemplateParser.DroneListENContext ctx);
	/**
	 * Exit a parse tree produced by {@link ProposalTemplateParser#droneListEN}.
	 * @param ctx the parse tree
	 */
	void exitDroneListEN(ProposalTemplateParser.DroneListENContext ctx);
	/**
	 * Enter a parse tree produced by {@link ProposalTemplateParser#figureListEN}.
	 * @param ctx the parse tree
	 */
	void enterFigureListEN(ProposalTemplateParser.FigureListENContext ctx);
	/**
	 * Exit a parse tree produced by {@link ProposalTemplateParser#figureListEN}.
	 * @param ctx the parse tree
	 */
	void exitFigureListEN(ProposalTemplateParser.FigureListENContext ctx);
}