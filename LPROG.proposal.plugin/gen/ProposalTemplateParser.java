// Generated from C:/Users/dinis/IdeaProjects/sem4pi-2024-2025-sem4pi_2024_2025_g28/LPROG.proposal.plugin/src/main/antlr4/lprog/ProposalTemplate.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class ProposalTemplateParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		T__0=1, T__1=2, T__2=3, T__3=4, T__4=5, T__5=6, T__6=7, T__7=8, T__8=9, 
		T__9=10, T__10=11, T__11=12, T__12=13, T__13=14, T__14=15, T__15=16, T__16=17, 
		T__17=18, T__18=19, T__19=20, T__20=21, REPRESENTATIVE_PLACEHOLDER=22, 
		CUSTOMER_PLACEHOLDER=23, ADDRESS_PLACEHOLDER=24, VAT_NUMBER_PLACEHOLDER=25, 
		PROPOSAL_NUMBER_PLACEHOLDER=26, DATE_PLACEHOLDER=27, LINK_PLACEHOLDER=28, 
		INSURANCE_PLACEHOLDER=29, CRM_MANAGER_PLACEHOLDER=30, PAGE_BREAK_PLACEHOLDER=31, 
		GPS_LOCATION_PLACEHOLDER=32, EVENT_DATE_PLACEHOLDER=33, EVENT_TIME_PLACEHOLDER=34, 
		DURATION_PLACEHOLDER=35, MODEL_PLACEHOLDER=36, QUANTITY_PLACEHOLDER=37, 
		POSITION_IN_SHOW_PLACEHOLDER=38, FIGURE_NAME_PLACEHOLDER=39, NEWLINE=40, 
		DOTS=41, TEXT=42, COMMENT=43;
	public static final int
		RULE_program = 0, RULE_proposalPT = 1, RULE_proposalEN = 2, RULE_commonBlock = 3, 
		RULE_companyInfo = 4, RULE_reference = 5, RULE_body = 6, RULE_insurance = 7, 
		RULE_closing = 8, RULE_signature = 9, RULE_pageBreak = 10, RULE_attachmentPT = 11, 
		RULE_droneListPT = 12, RULE_figureListPT = 13, RULE_attachmentEN = 14, 
		RULE_droneListEN = 15, RULE_figureListEN = 16;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "proposalPT", "proposalEN", "commonBlock", "companyInfo", 
			"reference", "body", "insurance", "closing", "signature", "pageBreak", 
			"attachmentPT", "droneListPT", "figureListPT", "attachmentEN", "droneListEN", 
			"figureListEN"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'CRM Manager'", "'Anexo \\u2013 Detalhes do Show '", "'Local de realiza\\u00E7\\u00E3o \\u2013 '", 
			"'Data \\u2013 '", "'Hora \\u2013 '", "'Dura\\u00E7\\u00E3o \\u2013 '", 
			"' minutos'", "' mins'", "'#Lista de drones utilizados'", "' \\u2013 '", 
			"' unidades.'", "'#Lista de figuras'", "'Attachment \\u2013 Show Details '", 
			"'Location \\u2013 '", "'Date \\u2013 '", "'Time \\u2013 '", "'Duration \\u2013 '", 
			"' minutes'", "'#List of used drones'", "' units.'", "'#List of figures'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, "REPRESENTATIVE_PLACEHOLDER", 
			"CUSTOMER_PLACEHOLDER", "ADDRESS_PLACEHOLDER", "VAT_NUMBER_PLACEHOLDER", 
			"PROPOSAL_NUMBER_PLACEHOLDER", "DATE_PLACEHOLDER", "LINK_PLACEHOLDER", 
			"INSURANCE_PLACEHOLDER", "CRM_MANAGER_PLACEHOLDER", "PAGE_BREAK_PLACEHOLDER", 
			"GPS_LOCATION_PLACEHOLDER", "EVENT_DATE_PLACEHOLDER", "EVENT_TIME_PLACEHOLDER", 
			"DURATION_PLACEHOLDER", "MODEL_PLACEHOLDER", "QUANTITY_PLACEHOLDER", 
			"POSITION_IN_SHOW_PLACEHOLDER", "FIGURE_NAME_PLACEHOLDER", "NEWLINE", 
			"DOTS", "TEXT", "COMMENT"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "ProposalTemplate.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public ProposalTemplateParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramContext extends ParserRuleContext {
		public TerminalNode EOF() { return getToken(ProposalTemplateParser.EOF, 0); }
		public ProposalPTContext proposalPT() {
			return getRuleContext(ProposalPTContext.class,0);
		}
		public ProposalENContext proposalEN() {
			return getRuleContext(ProposalENContext.class,0);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(ProposalTemplateParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ProposalTemplateParser.NEWLINE, i);
		}
		public ProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_program; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener ) ((ProposalTemplateListener)listener).enterProgram(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener ) ((ProposalTemplateListener)listener).exitProgram(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ProposalTemplateVisitor ) return ((ProposalTemplateVisitor<? extends T>)visitor).visitProgram(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProgramContext program() throws RecognitionException {
		ProgramContext _localctx = new ProgramContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_program);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(36);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,0,_ctx) ) {
			case 1:
				{
				setState(34);
				proposalPT();
				}
				break;
			case 2:
				{
				setState(35);
				proposalEN();
				}
				break;
			}
			setState(41);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==NEWLINE) {
				{
				{
				setState(38);
				match(NEWLINE);
				}
				}
				setState(43);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(44);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProposalPTContext extends ParserRuleContext {
		public CommonBlockContext commonBlock() {
			return getRuleContext(CommonBlockContext.class,0);
		}
		public AttachmentPTContext attachmentPT() {
			return getRuleContext(AttachmentPTContext.class,0);
		}
		public ProposalPTContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_proposalPT; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener ) ((ProposalTemplateListener)listener).enterProposalPT(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener ) ((ProposalTemplateListener)listener).exitProposalPT(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ProposalTemplateVisitor ) return ((ProposalTemplateVisitor<? extends T>)visitor).visitProposalPT(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProposalPTContext proposalPT() throws RecognitionException {
		ProposalPTContext _localctx = new ProposalPTContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_proposalPT);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(46);
			commonBlock();
			setState(47);
			attachmentPT();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProposalENContext extends ParserRuleContext {
		public CommonBlockContext commonBlock() {
			return getRuleContext(CommonBlockContext.class,0);
		}
		public AttachmentENContext attachmentEN() {
			return getRuleContext(AttachmentENContext.class,0);
		}
		public ProposalENContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_proposalEN; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener ) ((ProposalTemplateListener)listener).enterProposalEN(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener ) ((ProposalTemplateListener)listener).exitProposalEN(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ProposalTemplateVisitor ) return ((ProposalTemplateVisitor<? extends T>)visitor).visitProposalEN(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProposalENContext proposalEN() throws RecognitionException {
		ProposalENContext _localctx = new ProposalENContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_proposalEN);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(49);
			commonBlock();
			setState(50);
			attachmentEN();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CommonBlockContext extends ParserRuleContext {
		public CompanyInfoContext companyInfo() {
			return getRuleContext(CompanyInfoContext.class,0);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(ProposalTemplateParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ProposalTemplateParser.NEWLINE, i);
		}
		public ReferenceContext reference() {
			return getRuleContext(ReferenceContext.class,0);
		}
		public BodyContext body() {
			return getRuleContext(BodyContext.class,0);
		}
		public InsuranceContext insurance() {
			return getRuleContext(InsuranceContext.class,0);
		}
		public ClosingContext closing() {
			return getRuleContext(ClosingContext.class,0);
		}
		public SignatureContext signature() {
			return getRuleContext(SignatureContext.class,0);
		}
		public PageBreakContext pageBreak() {
			return getRuleContext(PageBreakContext.class,0);
		}
		public CommonBlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_commonBlock; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener ) ((ProposalTemplateListener)listener).enterCommonBlock(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener ) ((ProposalTemplateListener)listener).exitCommonBlock(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ProposalTemplateVisitor ) return ((ProposalTemplateVisitor<? extends T>)visitor).visitCommonBlock(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CommonBlockContext commonBlock() throws RecognitionException {
		CommonBlockContext _localctx = new CommonBlockContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_commonBlock);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(52);
			companyInfo();
			setState(53);
			match(NEWLINE);
			setState(54);
			reference();
			setState(55);
			match(NEWLINE);
			setState(56);
			body();
			setState(57);
			match(NEWLINE);
			setState(58);
			insurance();
			setState(59);
			match(NEWLINE);
			setState(60);
			closing();
			setState(61);
			match(NEWLINE);
			setState(62);
			signature();
			setState(63);
			match(NEWLINE);
			setState(64);
			pageBreak();
			setState(65);
			match(NEWLINE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CompanyInfoContext extends ParserRuleContext {
		public List<TerminalNode> TEXT() { return getTokens(ProposalTemplateParser.TEXT); }
		public TerminalNode TEXT(int i) {
			return getToken(ProposalTemplateParser.TEXT, i);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(ProposalTemplateParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ProposalTemplateParser.NEWLINE, i);
		}
		public TerminalNode CUSTOMER_PLACEHOLDER() { return getToken(ProposalTemplateParser.CUSTOMER_PLACEHOLDER, 0); }
		public TerminalNode ADDRESS_PLACEHOLDER() { return getToken(ProposalTemplateParser.ADDRESS_PLACEHOLDER, 0); }
		public TerminalNode VAT_NUMBER_PLACEHOLDER() { return getToken(ProposalTemplateParser.VAT_NUMBER_PLACEHOLDER, 0); }
		public TerminalNode REPRESENTATIVE_PLACEHOLDER() { return getToken(ProposalTemplateParser.REPRESENTATIVE_PLACEHOLDER, 0); }
		public CompanyInfoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_companyInfo; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener ) ((ProposalTemplateListener)listener).enterCompanyInfo(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener ) ((ProposalTemplateListener)listener).exitCompanyInfo(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ProposalTemplateVisitor ) return ((ProposalTemplateVisitor<? extends T>)visitor).visitCompanyInfo(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CompanyInfoContext companyInfo() throws RecognitionException {
		CompanyInfoContext _localctx = new CompanyInfoContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_companyInfo);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(67);
			match(TEXT);
			setState(68);
			match(NEWLINE);
			setState(79);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,5,_ctx) ) {
			case 1:
				{
				setState(70);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,2,_ctx) ) {
				case 1:
					{
					setState(69);
					match(TEXT);
					}
					break;
				}
				setState(73);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==REPRESENTATIVE_PLACEHOLDER) {
					{
					setState(72);
					match(REPRESENTATIVE_PLACEHOLDER);
					}
				}

				setState(76);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==TEXT) {
					{
					setState(75);
					match(TEXT);
					}
				}

				setState(78);
				match(NEWLINE);
				}
				break;
			}
			setState(82);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==TEXT) {
				{
				setState(81);
				match(TEXT);
				}
			}

			setState(84);
			match(CUSTOMER_PLACEHOLDER);
			setState(86);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,7,_ctx) ) {
			case 1:
				{
				setState(85);
				match(TEXT);
				}
				break;
			}
			setState(89);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==TEXT) {
				{
				setState(88);
				match(TEXT);
				}
			}

			setState(91);
			match(NEWLINE);
			setState(93);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==TEXT) {
				{
				setState(92);
				match(TEXT);
				}
			}

			setState(95);
			match(ADDRESS_PLACEHOLDER);
			setState(97);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==TEXT) {
				{
				setState(96);
				match(TEXT);
				}
			}

			setState(99);
			match(NEWLINE);
			setState(101);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==TEXT) {
				{
				setState(100);
				match(TEXT);
				}
			}

			setState(103);
			match(VAT_NUMBER_PLACEHOLDER);
			setState(105);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==TEXT) {
				{
				setState(104);
				match(TEXT);
				}
			}

			setState(107);
			match(NEWLINE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ReferenceContext extends ParserRuleContext {
		public TerminalNode PROPOSAL_NUMBER_PLACEHOLDER() { return getToken(ProposalTemplateParser.PROPOSAL_NUMBER_PLACEHOLDER, 0); }
		public TerminalNode DATE_PLACEHOLDER() { return getToken(ProposalTemplateParser.DATE_PLACEHOLDER, 0); }
		public List<TerminalNode> NEWLINE() { return getTokens(ProposalTemplateParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ProposalTemplateParser.NEWLINE, i);
		}
		public List<TerminalNode> TEXT() { return getTokens(ProposalTemplateParser.TEXT); }
		public TerminalNode TEXT(int i) {
			return getToken(ProposalTemplateParser.TEXT, i);
		}
		public ReferenceContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_reference; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener ) ((ProposalTemplateListener)listener).enterReference(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener ) ((ProposalTemplateListener)listener).exitReference(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ProposalTemplateVisitor ) return ((ProposalTemplateVisitor<? extends T>)visitor).visitReference(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ReferenceContext reference() throws RecognitionException {
		ReferenceContext _localctx = new ReferenceContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_reference);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(110);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==TEXT) {
				{
				setState(109);
				match(TEXT);
				}
			}

			setState(112);
			match(PROPOSAL_NUMBER_PLACEHOLDER);
			setState(114);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==TEXT) {
				{
				setState(113);
				match(TEXT);
				}
			}

			setState(116);
			match(DATE_PLACEHOLDER);
			setState(118);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==TEXT) {
				{
				setState(117);
				match(TEXT);
				}
			}

			setState(120);
			match(NEWLINE);
			setState(122);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==TEXT) {
				{
				setState(121);
				match(TEXT);
				}
			}

			setState(124);
			match(NEWLINE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BodyContext extends ParserRuleContext {
		public TerminalNode LINK_PLACEHOLDER() { return getToken(ProposalTemplateParser.LINK_PLACEHOLDER, 0); }
		public List<TerminalNode> NEWLINE() { return getTokens(ProposalTemplateParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ProposalTemplateParser.NEWLINE, i);
		}
		public TerminalNode CUSTOMER_PLACEHOLDER() { return getToken(ProposalTemplateParser.CUSTOMER_PLACEHOLDER, 0); }
		public List<TerminalNode> TEXT() { return getTokens(ProposalTemplateParser.TEXT); }
		public TerminalNode TEXT(int i) {
			return getToken(ProposalTemplateParser.TEXT, i);
		}
		public BodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_body; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener ) ((ProposalTemplateListener)listener).enterBody(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener ) ((ProposalTemplateListener)listener).exitBody(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ProposalTemplateVisitor ) return ((ProposalTemplateVisitor<? extends T>)visitor).visitBody(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BodyContext body() throws RecognitionException {
		BodyContext _localctx = new BodyContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_body);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(134);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,19,_ctx) ) {
			case 1:
				{
				setState(127);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==TEXT) {
					{
					setState(126);
					match(TEXT);
					}
				}

				setState(129);
				match(CUSTOMER_PLACEHOLDER);
				setState(131);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==TEXT) {
					{
					setState(130);
					match(TEXT);
					}
				}

				setState(133);
				match(NEWLINE);
				}
				break;
			}
			setState(140);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,20,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(136);
					match(TEXT);
					setState(137);
					match(NEWLINE);
					}
					} 
				}
				setState(142);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,20,_ctx);
			}
			setState(144);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==TEXT) {
				{
				setState(143);
				match(TEXT);
				}
			}

			setState(146);
			match(LINK_PLACEHOLDER);
			setState(148);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==TEXT) {
				{
				setState(147);
				match(TEXT);
				}
			}

			setState(150);
			match(NEWLINE);
			setState(155);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==TEXT) {
				{
				{
				setState(151);
				match(TEXT);
				setState(152);
				match(NEWLINE);
				}
				}
				setState(157);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class InsuranceContext extends ParserRuleContext {
		public TerminalNode INSURANCE_PLACEHOLDER() { return getToken(ProposalTemplateParser.INSURANCE_PLACEHOLDER, 0); }
		public List<TerminalNode> NEWLINE() { return getTokens(ProposalTemplateParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ProposalTemplateParser.NEWLINE, i);
		}
		public List<TerminalNode> TEXT() { return getTokens(ProposalTemplateParser.TEXT); }
		public TerminalNode TEXT(int i) {
			return getToken(ProposalTemplateParser.TEXT, i);
		}
		public InsuranceContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_insurance; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener ) ((ProposalTemplateListener)listener).enterInsurance(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener ) ((ProposalTemplateListener)listener).exitInsurance(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ProposalTemplateVisitor ) return ((ProposalTemplateVisitor<? extends T>)visitor).visitInsurance(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InsuranceContext insurance() throws RecognitionException {
		InsuranceContext _localctx = new InsuranceContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_insurance);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(162);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,24,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(158);
					match(TEXT);
					setState(159);
					match(NEWLINE);
					}
					} 
				}
				setState(164);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,24,_ctx);
			}
			setState(166);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==TEXT) {
				{
				setState(165);
				match(TEXT);
				}
			}

			setState(168);
			match(INSURANCE_PLACEHOLDER);
			setState(170);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==TEXT) {
				{
				setState(169);
				match(TEXT);
				}
			}

			setState(172);
			match(NEWLINE);
			setState(177);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==TEXT) {
				{
				{
				setState(173);
				match(TEXT);
				setState(174);
				match(NEWLINE);
				}
				}
				setState(179);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ClosingContext extends ParserRuleContext {
		public List<TerminalNode> TEXT() { return getTokens(ProposalTemplateParser.TEXT); }
		public TerminalNode TEXT(int i) {
			return getToken(ProposalTemplateParser.TEXT, i);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(ProposalTemplateParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ProposalTemplateParser.NEWLINE, i);
		}
		public ClosingContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_closing; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener ) ((ProposalTemplateListener)listener).enterClosing(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener ) ((ProposalTemplateListener)listener).exitClosing(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ProposalTemplateVisitor ) return ((ProposalTemplateVisitor<? extends T>)visitor).visitClosing(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ClosingContext closing() throws RecognitionException {
		ClosingContext _localctx = new ClosingContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_closing);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(186); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(180);
				match(TEXT);
				setState(182); 
				_errHandler.sync(this);
				_alt = 1;
				do {
					switch (_alt) {
					case 1:
						{
						{
						setState(181);
						match(NEWLINE);
						}
						}
						break;
					default:
						throw new NoViableAltException(this);
					}
					setState(184); 
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,28,_ctx);
				} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
				}
				}
				setState(188); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==TEXT );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SignatureContext extends ParserRuleContext {
		public TerminalNode CRM_MANAGER_PLACEHOLDER() { return getToken(ProposalTemplateParser.CRM_MANAGER_PLACEHOLDER, 0); }
		public List<TerminalNode> NEWLINE() { return getTokens(ProposalTemplateParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ProposalTemplateParser.NEWLINE, i);
		}
		public SignatureContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_signature; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener ) ((ProposalTemplateListener)listener).enterSignature(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener ) ((ProposalTemplateListener)listener).exitSignature(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ProposalTemplateVisitor ) return ((ProposalTemplateVisitor<? extends T>)visitor).visitSignature(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SignatureContext signature() throws RecognitionException {
		SignatureContext _localctx = new SignatureContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_signature);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(190);
			match(CRM_MANAGER_PLACEHOLDER);
			setState(191);
			match(NEWLINE);
			setState(192);
			match(T__0);
			setState(193);
			match(NEWLINE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PageBreakContext extends ParserRuleContext {
		public TerminalNode PAGE_BREAK_PLACEHOLDER() { return getToken(ProposalTemplateParser.PAGE_BREAK_PLACEHOLDER, 0); }
		public TerminalNode NEWLINE() { return getToken(ProposalTemplateParser.NEWLINE, 0); }
		public PageBreakContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_pageBreak; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener ) ((ProposalTemplateListener)listener).enterPageBreak(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener ) ((ProposalTemplateListener)listener).exitPageBreak(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ProposalTemplateVisitor ) return ((ProposalTemplateVisitor<? extends T>)visitor).visitPageBreak(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PageBreakContext pageBreak() throws RecognitionException {
		PageBreakContext _localctx = new PageBreakContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_pageBreak);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(195);
			match(PAGE_BREAK_PLACEHOLDER);
			setState(196);
			match(NEWLINE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AttachmentPTContext extends ParserRuleContext {
		public TerminalNode PROPOSAL_NUMBER_PLACEHOLDER() { return getToken(ProposalTemplateParser.PROPOSAL_NUMBER_PLACEHOLDER, 0); }
		public List<TerminalNode> NEWLINE() { return getTokens(ProposalTemplateParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ProposalTemplateParser.NEWLINE, i);
		}
		public TerminalNode GPS_LOCATION_PLACEHOLDER() { return getToken(ProposalTemplateParser.GPS_LOCATION_PLACEHOLDER, 0); }
		public TerminalNode EVENT_DATE_PLACEHOLDER() { return getToken(ProposalTemplateParser.EVENT_DATE_PLACEHOLDER, 0); }
		public TerminalNode EVENT_TIME_PLACEHOLDER() { return getToken(ProposalTemplateParser.EVENT_TIME_PLACEHOLDER, 0); }
		public TerminalNode DURATION_PLACEHOLDER() { return getToken(ProposalTemplateParser.DURATION_PLACEHOLDER, 0); }
		public DroneListPTContext droneListPT() {
			return getRuleContext(DroneListPTContext.class,0);
		}
		public FigureListPTContext figureListPT() {
			return getRuleContext(FigureListPTContext.class,0);
		}
		public AttachmentPTContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_attachmentPT; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener ) ((ProposalTemplateListener)listener).enterAttachmentPT(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener ) ((ProposalTemplateListener)listener).exitAttachmentPT(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ProposalTemplateVisitor ) return ((ProposalTemplateVisitor<? extends T>)visitor).visitAttachmentPT(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AttachmentPTContext attachmentPT() throws RecognitionException {
		AttachmentPTContext _localctx = new AttachmentPTContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_attachmentPT);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(198);
			match(T__1);
			setState(199);
			match(PROPOSAL_NUMBER_PLACEHOLDER);
			setState(200);
			match(NEWLINE);
			setState(201);
			match(NEWLINE);
			setState(202);
			match(T__2);
			setState(203);
			match(GPS_LOCATION_PLACEHOLDER);
			setState(204);
			match(NEWLINE);
			setState(205);
			match(T__3);
			setState(206);
			match(EVENT_DATE_PLACEHOLDER);
			setState(207);
			match(NEWLINE);
			setState(208);
			match(T__4);
			setState(209);
			match(EVENT_TIME_PLACEHOLDER);
			setState(210);
			match(NEWLINE);
			setState(211);
			match(T__5);
			setState(212);
			match(DURATION_PLACEHOLDER);
			setState(213);
			_la = _input.LA(1);
			if ( !(_la==T__6 || _la==T__7) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(214);
			match(NEWLINE);
			setState(215);
			match(NEWLINE);
			setState(216);
			droneListPT();
			setState(217);
			figureListPT();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DroneListPTContext extends ParserRuleContext {
		public List<TerminalNode> NEWLINE() { return getTokens(ProposalTemplateParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ProposalTemplateParser.NEWLINE, i);
		}
		public TerminalNode MODEL_PLACEHOLDER() { return getToken(ProposalTemplateParser.MODEL_PLACEHOLDER, 0); }
		public TerminalNode QUANTITY_PLACEHOLDER() { return getToken(ProposalTemplateParser.QUANTITY_PLACEHOLDER, 0); }
		public TerminalNode DOTS() { return getToken(ProposalTemplateParser.DOTS, 0); }
		public DroneListPTContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_droneListPT; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener ) ((ProposalTemplateListener)listener).enterDroneListPT(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener ) ((ProposalTemplateListener)listener).exitDroneListPT(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ProposalTemplateVisitor ) return ((ProposalTemplateVisitor<? extends T>)visitor).visitDroneListPT(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DroneListPTContext droneListPT() throws RecognitionException {
		DroneListPTContext _localctx = new DroneListPTContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_droneListPT);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(219);
			match(T__8);
			setState(220);
			match(NEWLINE);
			setState(221);
			match(MODEL_PLACEHOLDER);
			setState(222);
			match(T__9);
			setState(223);
			match(QUANTITY_PLACEHOLDER);
			setState(224);
			match(T__10);
			setState(225);
			match(NEWLINE);
			setState(226);
			match(DOTS);
			setState(227);
			match(NEWLINE);
			setState(228);
			match(NEWLINE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FigureListPTContext extends ParserRuleContext {
		public List<TerminalNode> NEWLINE() { return getTokens(ProposalTemplateParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ProposalTemplateParser.NEWLINE, i);
		}
		public TerminalNode POSITION_IN_SHOW_PLACEHOLDER() { return getToken(ProposalTemplateParser.POSITION_IN_SHOW_PLACEHOLDER, 0); }
		public TerminalNode FIGURE_NAME_PLACEHOLDER() { return getToken(ProposalTemplateParser.FIGURE_NAME_PLACEHOLDER, 0); }
		public TerminalNode DOTS() { return getToken(ProposalTemplateParser.DOTS, 0); }
		public FigureListPTContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_figureListPT; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener ) ((ProposalTemplateListener)listener).enterFigureListPT(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener ) ((ProposalTemplateListener)listener).exitFigureListPT(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ProposalTemplateVisitor ) return ((ProposalTemplateVisitor<? extends T>)visitor).visitFigureListPT(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FigureListPTContext figureListPT() throws RecognitionException {
		FigureListPTContext _localctx = new FigureListPTContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_figureListPT);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(230);
			match(T__11);
			setState(231);
			match(NEWLINE);
			setState(232);
			match(POSITION_IN_SHOW_PLACEHOLDER);
			setState(233);
			match(T__9);
			setState(234);
			match(FIGURE_NAME_PLACEHOLDER);
			setState(235);
			match(NEWLINE);
			setState(236);
			match(DOTS);
			setState(240);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,30,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(237);
					match(NEWLINE);
					}
					} 
				}
				setState(242);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,30,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AttachmentENContext extends ParserRuleContext {
		public TerminalNode PROPOSAL_NUMBER_PLACEHOLDER() { return getToken(ProposalTemplateParser.PROPOSAL_NUMBER_PLACEHOLDER, 0); }
		public List<TerminalNode> NEWLINE() { return getTokens(ProposalTemplateParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ProposalTemplateParser.NEWLINE, i);
		}
		public TerminalNode GPS_LOCATION_PLACEHOLDER() { return getToken(ProposalTemplateParser.GPS_LOCATION_PLACEHOLDER, 0); }
		public TerminalNode EVENT_DATE_PLACEHOLDER() { return getToken(ProposalTemplateParser.EVENT_DATE_PLACEHOLDER, 0); }
		public TerminalNode EVENT_TIME_PLACEHOLDER() { return getToken(ProposalTemplateParser.EVENT_TIME_PLACEHOLDER, 0); }
		public TerminalNode DURATION_PLACEHOLDER() { return getToken(ProposalTemplateParser.DURATION_PLACEHOLDER, 0); }
		public DroneListENContext droneListEN() {
			return getRuleContext(DroneListENContext.class,0);
		}
		public FigureListENContext figureListEN() {
			return getRuleContext(FigureListENContext.class,0);
		}
		public AttachmentENContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_attachmentEN; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener ) ((ProposalTemplateListener)listener).enterAttachmentEN(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener ) ((ProposalTemplateListener)listener).exitAttachmentEN(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ProposalTemplateVisitor ) return ((ProposalTemplateVisitor<? extends T>)visitor).visitAttachmentEN(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AttachmentENContext attachmentEN() throws RecognitionException {
		AttachmentENContext _localctx = new AttachmentENContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_attachmentEN);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(243);
			match(T__12);
			setState(244);
			match(PROPOSAL_NUMBER_PLACEHOLDER);
			setState(245);
			match(NEWLINE);
			setState(246);
			match(NEWLINE);
			setState(247);
			match(T__13);
			setState(248);
			match(GPS_LOCATION_PLACEHOLDER);
			setState(249);
			match(NEWLINE);
			setState(250);
			match(T__14);
			setState(251);
			match(EVENT_DATE_PLACEHOLDER);
			setState(252);
			match(NEWLINE);
			setState(253);
			match(T__15);
			setState(254);
			match(EVENT_TIME_PLACEHOLDER);
			setState(255);
			match(NEWLINE);
			setState(256);
			match(T__16);
			setState(257);
			match(DURATION_PLACEHOLDER);
			setState(258);
			_la = _input.LA(1);
			if ( !(_la==T__7 || _la==T__17) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(259);
			match(NEWLINE);
			setState(260);
			match(NEWLINE);
			setState(261);
			droneListEN();
			setState(262);
			figureListEN();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DroneListENContext extends ParserRuleContext {
		public List<TerminalNode> NEWLINE() { return getTokens(ProposalTemplateParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ProposalTemplateParser.NEWLINE, i);
		}
		public TerminalNode MODEL_PLACEHOLDER() { return getToken(ProposalTemplateParser.MODEL_PLACEHOLDER, 0); }
		public TerminalNode QUANTITY_PLACEHOLDER() { return getToken(ProposalTemplateParser.QUANTITY_PLACEHOLDER, 0); }
		public TerminalNode DOTS() { return getToken(ProposalTemplateParser.DOTS, 0); }
		public DroneListENContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_droneListEN; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener ) ((ProposalTemplateListener)listener).enterDroneListEN(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener ) ((ProposalTemplateListener)listener).exitDroneListEN(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ProposalTemplateVisitor ) return ((ProposalTemplateVisitor<? extends T>)visitor).visitDroneListEN(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DroneListENContext droneListEN() throws RecognitionException {
		DroneListENContext _localctx = new DroneListENContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_droneListEN);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(264);
			match(T__18);
			setState(265);
			match(NEWLINE);
			setState(266);
			match(MODEL_PLACEHOLDER);
			setState(267);
			match(T__9);
			setState(268);
			match(QUANTITY_PLACEHOLDER);
			setState(269);
			match(T__19);
			setState(270);
			match(NEWLINE);
			setState(271);
			match(DOTS);
			setState(272);
			match(NEWLINE);
			setState(273);
			match(NEWLINE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FigureListENContext extends ParserRuleContext {
		public List<TerminalNode> NEWLINE() { return getTokens(ProposalTemplateParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ProposalTemplateParser.NEWLINE, i);
		}
		public TerminalNode POSITION_IN_SHOW_PLACEHOLDER() { return getToken(ProposalTemplateParser.POSITION_IN_SHOW_PLACEHOLDER, 0); }
		public TerminalNode FIGURE_NAME_PLACEHOLDER() { return getToken(ProposalTemplateParser.FIGURE_NAME_PLACEHOLDER, 0); }
		public TerminalNode DOTS() { return getToken(ProposalTemplateParser.DOTS, 0); }
		public FigureListENContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_figureListEN; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener ) ((ProposalTemplateListener)listener).enterFigureListEN(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener ) ((ProposalTemplateListener)listener).exitFigureListEN(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ProposalTemplateVisitor ) return ((ProposalTemplateVisitor<? extends T>)visitor).visitFigureListEN(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FigureListENContext figureListEN() throws RecognitionException {
		FigureListENContext _localctx = new FigureListENContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_figureListEN);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(275);
			match(T__20);
			setState(276);
			match(NEWLINE);
			setState(277);
			match(POSITION_IN_SHOW_PLACEHOLDER);
			setState(278);
			match(T__9);
			setState(279);
			match(FIGURE_NAME_PLACEHOLDER);
			setState(280);
			match(NEWLINE);
			setState(281);
			match(DOTS);
			setState(285);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,31,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(282);
					match(NEWLINE);
					}
					} 
				}
				setState(287);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,31,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static final String _serializedATN =
		"\u0004\u0001+\u0121\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f"+
		"\u0002\u0010\u0007\u0010\u0001\u0000\u0001\u0000\u0003\u0000%\b\u0000"+
		"\u0001\u0000\u0005\u0000(\b\u0000\n\u0000\f\u0000+\t\u0000\u0001\u0000"+
		"\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0002\u0001\u0002"+
		"\u0001\u0002\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0003\u0004G\b\u0004\u0001\u0004\u0003\u0004J\b\u0004\u0001"+
		"\u0004\u0003\u0004M\b\u0004\u0001\u0004\u0003\u0004P\b\u0004\u0001\u0004"+
		"\u0003\u0004S\b\u0004\u0001\u0004\u0001\u0004\u0003\u0004W\b\u0004\u0001"+
		"\u0004\u0003\u0004Z\b\u0004\u0001\u0004\u0001\u0004\u0003\u0004^\b\u0004"+
		"\u0001\u0004\u0001\u0004\u0003\u0004b\b\u0004\u0001\u0004\u0001\u0004"+
		"\u0003\u0004f\b\u0004\u0001\u0004\u0001\u0004\u0003\u0004j\b\u0004\u0001"+
		"\u0004\u0001\u0004\u0001\u0005\u0003\u0005o\b\u0005\u0001\u0005\u0001"+
		"\u0005\u0003\u0005s\b\u0005\u0001\u0005\u0001\u0005\u0003\u0005w\b\u0005"+
		"\u0001\u0005\u0001\u0005\u0003\u0005{\b\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0006\u0003\u0006\u0080\b\u0006\u0001\u0006\u0001\u0006\u0003\u0006"+
		"\u0084\b\u0006\u0001\u0006\u0003\u0006\u0087\b\u0006\u0001\u0006\u0001"+
		"\u0006\u0005\u0006\u008b\b\u0006\n\u0006\f\u0006\u008e\t\u0006\u0001\u0006"+
		"\u0003\u0006\u0091\b\u0006\u0001\u0006\u0001\u0006\u0003\u0006\u0095\b"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0005\u0006\u009a\b\u0006\n"+
		"\u0006\f\u0006\u009d\t\u0006\u0001\u0007\u0001\u0007\u0005\u0007\u00a1"+
		"\b\u0007\n\u0007\f\u0007\u00a4\t\u0007\u0001\u0007\u0003\u0007\u00a7\b"+
		"\u0007\u0001\u0007\u0001\u0007\u0003\u0007\u00ab\b\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0005\u0007\u00b0\b\u0007\n\u0007\f\u0007\u00b3\t\u0007"+
		"\u0001\b\u0001\b\u0004\b\u00b7\b\b\u000b\b\f\b\u00b8\u0004\b\u00bb\b\b"+
		"\u000b\b\f\b\u00bc\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\n\u0001"+
		"\n\u0001\n\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b"+
		"\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b"+
		"\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b"+
		"\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\f\u0001\f\u0001"+
		"\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001"+
		"\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0005\r\u00ef"+
		"\b\r\n\r\f\r\u00f2\t\r\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e"+
		"\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e"+
		"\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e"+
		"\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000f"+
		"\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f"+
		"\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u0010\u0001\u0010"+
		"\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010"+
		"\u0005\u0010\u011c\b\u0010\n\u0010\f\u0010\u011f\t\u0010\u0001\u0010\u0000"+
		"\u0000\u0011\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016"+
		"\u0018\u001a\u001c\u001e \u0000\u0002\u0001\u0000\u0007\b\u0002\u0000"+
		"\b\b\u0012\u0012\u012f\u0000$\u0001\u0000\u0000\u0000\u0002.\u0001\u0000"+
		"\u0000\u0000\u00041\u0001\u0000\u0000\u0000\u00064\u0001\u0000\u0000\u0000"+
		"\bC\u0001\u0000\u0000\u0000\nn\u0001\u0000\u0000\u0000\f\u0086\u0001\u0000"+
		"\u0000\u0000\u000e\u00a2\u0001\u0000\u0000\u0000\u0010\u00ba\u0001\u0000"+
		"\u0000\u0000\u0012\u00be\u0001\u0000\u0000\u0000\u0014\u00c3\u0001\u0000"+
		"\u0000\u0000\u0016\u00c6\u0001\u0000\u0000\u0000\u0018\u00db\u0001\u0000"+
		"\u0000\u0000\u001a\u00e6\u0001\u0000\u0000\u0000\u001c\u00f3\u0001\u0000"+
		"\u0000\u0000\u001e\u0108\u0001\u0000\u0000\u0000 \u0113\u0001\u0000\u0000"+
		"\u0000\"%\u0003\u0002\u0001\u0000#%\u0003\u0004\u0002\u0000$\"\u0001\u0000"+
		"\u0000\u0000$#\u0001\u0000\u0000\u0000%)\u0001\u0000\u0000\u0000&(\u0005"+
		"(\u0000\u0000\'&\u0001\u0000\u0000\u0000(+\u0001\u0000\u0000\u0000)\'"+
		"\u0001\u0000\u0000\u0000)*\u0001\u0000\u0000\u0000*,\u0001\u0000\u0000"+
		"\u0000+)\u0001\u0000\u0000\u0000,-\u0005\u0000\u0000\u0001-\u0001\u0001"+
		"\u0000\u0000\u0000./\u0003\u0006\u0003\u0000/0\u0003\u0016\u000b\u0000"+
		"0\u0003\u0001\u0000\u0000\u000012\u0003\u0006\u0003\u000023\u0003\u001c"+
		"\u000e\u00003\u0005\u0001\u0000\u0000\u000045\u0003\b\u0004\u000056\u0005"+
		"(\u0000\u000067\u0003\n\u0005\u000078\u0005(\u0000\u000089\u0003\f\u0006"+
		"\u00009:\u0005(\u0000\u0000:;\u0003\u000e\u0007\u0000;<\u0005(\u0000\u0000"+
		"<=\u0003\u0010\b\u0000=>\u0005(\u0000\u0000>?\u0003\u0012\t\u0000?@\u0005"+
		"(\u0000\u0000@A\u0003\u0014\n\u0000AB\u0005(\u0000\u0000B\u0007\u0001"+
		"\u0000\u0000\u0000CD\u0005*\u0000\u0000DO\u0005(\u0000\u0000EG\u0005*"+
		"\u0000\u0000FE\u0001\u0000\u0000\u0000FG\u0001\u0000\u0000\u0000GI\u0001"+
		"\u0000\u0000\u0000HJ\u0005\u0016\u0000\u0000IH\u0001\u0000\u0000\u0000"+
		"IJ\u0001\u0000\u0000\u0000JL\u0001\u0000\u0000\u0000KM\u0005*\u0000\u0000"+
		"LK\u0001\u0000\u0000\u0000LM\u0001\u0000\u0000\u0000MN\u0001\u0000\u0000"+
		"\u0000NP\u0005(\u0000\u0000OF\u0001\u0000\u0000\u0000OP\u0001\u0000\u0000"+
		"\u0000PR\u0001\u0000\u0000\u0000QS\u0005*\u0000\u0000RQ\u0001\u0000\u0000"+
		"\u0000RS\u0001\u0000\u0000\u0000ST\u0001\u0000\u0000\u0000TV\u0005\u0017"+
		"\u0000\u0000UW\u0005*\u0000\u0000VU\u0001\u0000\u0000\u0000VW\u0001\u0000"+
		"\u0000\u0000WY\u0001\u0000\u0000\u0000XZ\u0005*\u0000\u0000YX\u0001\u0000"+
		"\u0000\u0000YZ\u0001\u0000\u0000\u0000Z[\u0001\u0000\u0000\u0000[]\u0005"+
		"(\u0000\u0000\\^\u0005*\u0000\u0000]\\\u0001\u0000\u0000\u0000]^\u0001"+
		"\u0000\u0000\u0000^_\u0001\u0000\u0000\u0000_a\u0005\u0018\u0000\u0000"+
		"`b\u0005*\u0000\u0000a`\u0001\u0000\u0000\u0000ab\u0001\u0000\u0000\u0000"+
		"bc\u0001\u0000\u0000\u0000ce\u0005(\u0000\u0000df\u0005*\u0000\u0000e"+
		"d\u0001\u0000\u0000\u0000ef\u0001\u0000\u0000\u0000fg\u0001\u0000\u0000"+
		"\u0000gi\u0005\u0019\u0000\u0000hj\u0005*\u0000\u0000ih\u0001\u0000\u0000"+
		"\u0000ij\u0001\u0000\u0000\u0000jk\u0001\u0000\u0000\u0000kl\u0005(\u0000"+
		"\u0000l\t\u0001\u0000\u0000\u0000mo\u0005*\u0000\u0000nm\u0001\u0000\u0000"+
		"\u0000no\u0001\u0000\u0000\u0000op\u0001\u0000\u0000\u0000pr\u0005\u001a"+
		"\u0000\u0000qs\u0005*\u0000\u0000rq\u0001\u0000\u0000\u0000rs\u0001\u0000"+
		"\u0000\u0000st\u0001\u0000\u0000\u0000tv\u0005\u001b\u0000\u0000uw\u0005"+
		"*\u0000\u0000vu\u0001\u0000\u0000\u0000vw\u0001\u0000\u0000\u0000wx\u0001"+
		"\u0000\u0000\u0000xz\u0005(\u0000\u0000y{\u0005*\u0000\u0000zy\u0001\u0000"+
		"\u0000\u0000z{\u0001\u0000\u0000\u0000{|\u0001\u0000\u0000\u0000|}\u0005"+
		"(\u0000\u0000}\u000b\u0001\u0000\u0000\u0000~\u0080\u0005*\u0000\u0000"+
		"\u007f~\u0001\u0000\u0000\u0000\u007f\u0080\u0001\u0000\u0000\u0000\u0080"+
		"\u0081\u0001\u0000\u0000\u0000\u0081\u0083\u0005\u0017\u0000\u0000\u0082"+
		"\u0084\u0005*\u0000\u0000\u0083\u0082\u0001\u0000\u0000\u0000\u0083\u0084"+
		"\u0001\u0000\u0000\u0000\u0084\u0085\u0001\u0000\u0000\u0000\u0085\u0087"+
		"\u0005(\u0000\u0000\u0086\u007f\u0001\u0000\u0000\u0000\u0086\u0087\u0001"+
		"\u0000\u0000\u0000\u0087\u008c\u0001\u0000\u0000\u0000\u0088\u0089\u0005"+
		"*\u0000\u0000\u0089\u008b\u0005(\u0000\u0000\u008a\u0088\u0001\u0000\u0000"+
		"\u0000\u008b\u008e\u0001\u0000\u0000\u0000\u008c\u008a\u0001\u0000\u0000"+
		"\u0000\u008c\u008d\u0001\u0000\u0000\u0000\u008d\u0090\u0001\u0000\u0000"+
		"\u0000\u008e\u008c\u0001\u0000\u0000\u0000\u008f\u0091\u0005*\u0000\u0000"+
		"\u0090\u008f\u0001\u0000\u0000\u0000\u0090\u0091\u0001\u0000\u0000\u0000"+
		"\u0091\u0092\u0001\u0000\u0000\u0000\u0092\u0094\u0005\u001c\u0000\u0000"+
		"\u0093\u0095\u0005*\u0000\u0000\u0094\u0093\u0001\u0000\u0000\u0000\u0094"+
		"\u0095\u0001\u0000\u0000\u0000\u0095\u0096\u0001\u0000\u0000\u0000\u0096"+
		"\u009b\u0005(\u0000\u0000\u0097\u0098\u0005*\u0000\u0000\u0098\u009a\u0005"+
		"(\u0000\u0000\u0099\u0097\u0001\u0000\u0000\u0000\u009a\u009d\u0001\u0000"+
		"\u0000\u0000\u009b\u0099\u0001\u0000\u0000\u0000\u009b\u009c\u0001\u0000"+
		"\u0000\u0000\u009c\r\u0001\u0000\u0000\u0000\u009d\u009b\u0001\u0000\u0000"+
		"\u0000\u009e\u009f\u0005*\u0000\u0000\u009f\u00a1\u0005(\u0000\u0000\u00a0"+
		"\u009e\u0001\u0000\u0000\u0000\u00a1\u00a4\u0001\u0000\u0000\u0000\u00a2"+
		"\u00a0\u0001\u0000\u0000\u0000\u00a2\u00a3\u0001\u0000\u0000\u0000\u00a3"+
		"\u00a6\u0001\u0000\u0000\u0000\u00a4\u00a2\u0001\u0000\u0000\u0000\u00a5"+
		"\u00a7\u0005*\u0000\u0000\u00a6\u00a5\u0001\u0000\u0000\u0000\u00a6\u00a7"+
		"\u0001\u0000\u0000\u0000\u00a7\u00a8\u0001\u0000\u0000\u0000\u00a8\u00aa"+
		"\u0005\u001d\u0000\u0000\u00a9\u00ab\u0005*\u0000\u0000\u00aa\u00a9\u0001"+
		"\u0000\u0000\u0000\u00aa\u00ab\u0001\u0000\u0000\u0000\u00ab\u00ac\u0001"+
		"\u0000\u0000\u0000\u00ac\u00b1\u0005(\u0000\u0000\u00ad\u00ae\u0005*\u0000"+
		"\u0000\u00ae\u00b0\u0005(\u0000\u0000\u00af\u00ad\u0001\u0000\u0000\u0000"+
		"\u00b0\u00b3\u0001\u0000\u0000\u0000\u00b1\u00af\u0001\u0000\u0000\u0000"+
		"\u00b1\u00b2\u0001\u0000\u0000\u0000\u00b2\u000f\u0001\u0000\u0000\u0000"+
		"\u00b3\u00b1\u0001\u0000\u0000\u0000\u00b4\u00b6\u0005*\u0000\u0000\u00b5"+
		"\u00b7\u0005(\u0000\u0000\u00b6\u00b5\u0001\u0000\u0000\u0000\u00b7\u00b8"+
		"\u0001\u0000\u0000\u0000\u00b8\u00b6\u0001\u0000\u0000\u0000\u00b8\u00b9"+
		"\u0001\u0000\u0000\u0000\u00b9\u00bb\u0001\u0000\u0000\u0000\u00ba\u00b4"+
		"\u0001\u0000\u0000\u0000\u00bb\u00bc\u0001\u0000\u0000\u0000\u00bc\u00ba"+
		"\u0001\u0000\u0000\u0000\u00bc\u00bd\u0001\u0000\u0000\u0000\u00bd\u0011"+
		"\u0001\u0000\u0000\u0000\u00be\u00bf\u0005\u001e\u0000\u0000\u00bf\u00c0"+
		"\u0005(\u0000\u0000\u00c0\u00c1\u0005\u0001\u0000\u0000\u00c1\u00c2\u0005"+
		"(\u0000\u0000\u00c2\u0013\u0001\u0000\u0000\u0000\u00c3\u00c4\u0005\u001f"+
		"\u0000\u0000\u00c4\u00c5\u0005(\u0000\u0000\u00c5\u0015\u0001\u0000\u0000"+
		"\u0000\u00c6\u00c7\u0005\u0002\u0000\u0000\u00c7\u00c8\u0005\u001a\u0000"+
		"\u0000\u00c8\u00c9\u0005(\u0000\u0000\u00c9\u00ca\u0005(\u0000\u0000\u00ca"+
		"\u00cb\u0005\u0003\u0000\u0000\u00cb\u00cc\u0005 \u0000\u0000\u00cc\u00cd"+
		"\u0005(\u0000\u0000\u00cd\u00ce\u0005\u0004\u0000\u0000\u00ce\u00cf\u0005"+
		"!\u0000\u0000\u00cf\u00d0\u0005(\u0000\u0000\u00d0\u00d1\u0005\u0005\u0000"+
		"\u0000\u00d1\u00d2\u0005\"\u0000\u0000\u00d2\u00d3\u0005(\u0000\u0000"+
		"\u00d3\u00d4\u0005\u0006\u0000\u0000\u00d4\u00d5\u0005#\u0000\u0000\u00d5"+
		"\u00d6\u0007\u0000\u0000\u0000\u00d6\u00d7\u0005(\u0000\u0000\u00d7\u00d8"+
		"\u0005(\u0000\u0000\u00d8\u00d9\u0003\u0018\f\u0000\u00d9\u00da\u0003"+
		"\u001a\r\u0000\u00da\u0017\u0001\u0000\u0000\u0000\u00db\u00dc\u0005\t"+
		"\u0000\u0000\u00dc\u00dd\u0005(\u0000\u0000\u00dd\u00de\u0005$\u0000\u0000"+
		"\u00de\u00df\u0005\n\u0000\u0000\u00df\u00e0\u0005%\u0000\u0000\u00e0"+
		"\u00e1\u0005\u000b\u0000\u0000\u00e1\u00e2\u0005(\u0000\u0000\u00e2\u00e3"+
		"\u0005)\u0000\u0000\u00e3\u00e4\u0005(\u0000\u0000\u00e4\u00e5\u0005("+
		"\u0000\u0000\u00e5\u0019\u0001\u0000\u0000\u0000\u00e6\u00e7\u0005\f\u0000"+
		"\u0000\u00e7\u00e8\u0005(\u0000\u0000\u00e8\u00e9\u0005&\u0000\u0000\u00e9"+
		"\u00ea\u0005\n\u0000\u0000\u00ea\u00eb\u0005\'\u0000\u0000\u00eb\u00ec"+
		"\u0005(\u0000\u0000\u00ec\u00f0\u0005)\u0000\u0000\u00ed\u00ef\u0005("+
		"\u0000\u0000\u00ee\u00ed\u0001\u0000\u0000\u0000\u00ef\u00f2\u0001\u0000"+
		"\u0000\u0000\u00f0\u00ee\u0001\u0000\u0000\u0000\u00f0\u00f1\u0001\u0000"+
		"\u0000\u0000\u00f1\u001b\u0001\u0000\u0000\u0000\u00f2\u00f0\u0001\u0000"+
		"\u0000\u0000\u00f3\u00f4\u0005\r\u0000\u0000\u00f4\u00f5\u0005\u001a\u0000"+
		"\u0000\u00f5\u00f6\u0005(\u0000\u0000\u00f6\u00f7\u0005(\u0000\u0000\u00f7"+
		"\u00f8\u0005\u000e\u0000\u0000\u00f8\u00f9\u0005 \u0000\u0000\u00f9\u00fa"+
		"\u0005(\u0000\u0000\u00fa\u00fb\u0005\u000f\u0000\u0000\u00fb\u00fc\u0005"+
		"!\u0000\u0000\u00fc\u00fd\u0005(\u0000\u0000\u00fd\u00fe\u0005\u0010\u0000"+
		"\u0000\u00fe\u00ff\u0005\"\u0000\u0000\u00ff\u0100\u0005(\u0000\u0000"+
		"\u0100\u0101\u0005\u0011\u0000\u0000\u0101\u0102\u0005#\u0000\u0000\u0102"+
		"\u0103\u0007\u0001\u0000\u0000\u0103\u0104\u0005(\u0000\u0000\u0104\u0105"+
		"\u0005(\u0000\u0000\u0105\u0106\u0003\u001e\u000f\u0000\u0106\u0107\u0003"+
		" \u0010\u0000\u0107\u001d\u0001\u0000\u0000\u0000\u0108\u0109\u0005\u0013"+
		"\u0000\u0000\u0109\u010a\u0005(\u0000\u0000\u010a\u010b\u0005$\u0000\u0000"+
		"\u010b\u010c\u0005\n\u0000\u0000\u010c\u010d\u0005%\u0000\u0000\u010d"+
		"\u010e\u0005\u0014\u0000\u0000\u010e\u010f\u0005(\u0000\u0000\u010f\u0110"+
		"\u0005)\u0000\u0000\u0110\u0111\u0005(\u0000\u0000\u0111\u0112\u0005("+
		"\u0000\u0000\u0112\u001f\u0001\u0000\u0000\u0000\u0113\u0114\u0005\u0015"+
		"\u0000\u0000\u0114\u0115\u0005(\u0000\u0000\u0115\u0116\u0005&\u0000\u0000"+
		"\u0116\u0117\u0005\n\u0000\u0000\u0117\u0118\u0005\'\u0000\u0000\u0118"+
		"\u0119\u0005(\u0000\u0000\u0119\u011d\u0005)\u0000\u0000\u011a\u011c\u0005"+
		"(\u0000\u0000\u011b\u011a\u0001\u0000\u0000\u0000\u011c\u011f\u0001\u0000"+
		"\u0000\u0000\u011d\u011b\u0001\u0000\u0000\u0000\u011d\u011e\u0001\u0000"+
		"\u0000\u0000\u011e!\u0001\u0000\u0000\u0000\u011f\u011d\u0001\u0000\u0000"+
		"\u0000 $)FILORVY]aeinrvz\u007f\u0083\u0086\u008c\u0090\u0094\u009b\u00a2"+
		"\u00a6\u00aa\u00b1\u00b8\u00bc\u00f0\u011d";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}