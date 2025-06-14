// Generated from C:/Users/joaop/Desktop/sem4pi-2024-2025-sem4pi_2024_2025_g28/LPROG.proposal.plugin/src/main/antlr4/lprog/ShowProposalDoc.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link ShowProposalDocParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface ShowProposalDocVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(ShowProposalDocParser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#portugueseProposal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPortugueseProposal(ShowProposalDocParser.PortugueseProposalContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#portugueseSingular}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPortugueseSingular(ShowProposalDocParser.PortugueseSingularContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#portuguesePlural}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPortuguesePlural(ShowProposalDocParser.PortuguesePluralContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#greetingsPT}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGreetingsPT(ShowProposalDocParser.GreetingsPTContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#singularGreetingsPT}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSingularGreetingsPT(ShowProposalDocParser.SingularGreetingsPTContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#representativename}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRepresentativename(ShowProposalDocParser.RepresentativenameContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#companyPT}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCompanyPT(ShowProposalDocParser.CompanyPTContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#referencePT}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReferencePT(ShowProposalDocParser.ReferencePTContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#titlePT}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTitlePT(ShowProposalDocParser.TitlePTContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#bodyPT}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBodyPT(ShowProposalDocParser.BodyPTContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#singularBodyPT}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSingularBodyPT(ShowProposalDocParser.SingularBodyPTContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#bodyIntroPT}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBodyIntroPT(ShowProposalDocParser.BodyIntroPTContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#singularBodyIntroPT}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSingularBodyIntroPT(ShowProposalDocParser.SingularBodyIntroPTContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#bodyDetailsPT}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBodyDetailsPT(ShowProposalDocParser.BodyDetailsPTContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#bodyInsurancePT}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBodyInsurancePT(ShowProposalDocParser.BodyInsurancePTContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#closingPT}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClosingPT(ShowProposalDocParser.ClosingPTContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#singularClosingPT}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSingularClosingPT(ShowProposalDocParser.SingularClosingPTContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#signaturePT}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSignaturePT(ShowProposalDocParser.SignaturePTContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#pageBreak}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPageBreak(ShowProposalDocParser.PageBreakContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#attachmentPT}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAttachmentPT(ShowProposalDocParser.AttachmentPTContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#droneListPT}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDroneListPT(ShowProposalDocParser.DroneListPTContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#figureListPT}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFigureListPT(ShowProposalDocParser.FigureListPTContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#englishProposal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnglishProposal(ShowProposalDocParser.EnglishProposalContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#englishSingular}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnglishSingular(ShowProposalDocParser.EnglishSingularContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#englishPlural}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnglishPlural(ShowProposalDocParser.EnglishPluralContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#greetingsEN}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGreetingsEN(ShowProposalDocParser.GreetingsENContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#singularGreetingsEN}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSingularGreetingsEN(ShowProposalDocParser.SingularGreetingsENContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#companyEN}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCompanyEN(ShowProposalDocParser.CompanyENContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#referenceEN}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReferenceEN(ShowProposalDocParser.ReferenceENContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#titleEN}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTitleEN(ShowProposalDocParser.TitleENContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#bodyEN}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBodyEN(ShowProposalDocParser.BodyENContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#singularBodyEN}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSingularBodyEN(ShowProposalDocParser.SingularBodyENContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#bodyIntroEN}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBodyIntroEN(ShowProposalDocParser.BodyIntroENContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#singularBodyIntroEN}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSingularBodyIntroEN(ShowProposalDocParser.SingularBodyIntroENContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#bodyDetailsEN}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBodyDetailsEN(ShowProposalDocParser.BodyDetailsENContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#bodyInsuranceEN}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBodyInsuranceEN(ShowProposalDocParser.BodyInsuranceENContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#closingEN}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClosingEN(ShowProposalDocParser.ClosingENContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#singularClosingEN}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSingularClosingEN(ShowProposalDocParser.SingularClosingENContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#signatureEN}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSignatureEN(ShowProposalDocParser.SignatureENContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#attachmentEN}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAttachmentEN(ShowProposalDocParser.AttachmentENContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#droneListEN}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDroneListEN(ShowProposalDocParser.DroneListENContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#figureListEN}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFigureListEN(ShowProposalDocParser.FigureListENContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#droneSetupPT}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDroneSetupPT(ShowProposalDocParser.DroneSetupPTContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#droneSetupEN}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDroneSetupEN(ShowProposalDocParser.DroneSetupENContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#description}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDescription(ShowProposalDocParser.DescriptionContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#name}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitName(ShowProposalDocParser.NameContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#coordinate}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCoordinate(ShowProposalDocParser.CoordinateContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#gps_location}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGps_location(ShowProposalDocParser.Gps_locationContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#code}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCode(ShowProposalDocParser.CodeContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#date}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDate(ShowProposalDocParser.DateContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#time}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTime(ShowProposalDocParser.TimeContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#insurance_amount}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInsurance_amount(ShowProposalDocParser.Insurance_amountContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalDocParser#number}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNumber(ShowProposalDocParser.NumberContext ctx);
}