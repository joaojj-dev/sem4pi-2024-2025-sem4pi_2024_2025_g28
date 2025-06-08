// Generated from C:/Users/joaop/Desktop/sem4pi-2024-2025-sem4pi_2024_2025_g28/LPROG.proposal.plugin/src/main/java/lprog/ProposalTemplate.g4 by ANTLR 4.13.2
package lprog;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class GrammarParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		TEXT_LINE=1, EMPTY_LINE=2, LIST_ELLIPSIS=3, DEAR_LINE=4, REFERENCE_LINE=5, 
		SHOW_PROPOSAL_LINE=6, PROPOSTA_SHOW_LINE=7, BEST_REGARDS_LINE=8, SUBSCREVO_LINE=9, 
		ATTACHMENT_LINE=10, ANEXO_LINE=11, LIST_HEADER_LINE=12, LIST_ITEM_LINE=13, 
		WS=14;
	public static final int
		RULE_program = 0, RULE_section = 1, RULE_dearSection = 2, RULE_referenceSection = 3, 
		RULE_proposalSection = 4, RULE_bestRegardsSection = 5, RULE_attachmentSection = 6, 
		RULE_listSection = 7;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "section", "dearSection", "referenceSection", "proposalSection", 
			"bestRegardsSection", "attachmentSection", "listSection"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "TEXT_LINE", "EMPTY_LINE", "LIST_ELLIPSIS", "DEAR_LINE", "REFERENCE_LINE", 
			"SHOW_PROPOSAL_LINE", "PROPOSTA_SHOW_LINE", "BEST_REGARDS_LINE", "SUBSCREVO_LINE", 
			"ATTACHMENT_LINE", "ANEXO_LINE", "LIST_HEADER_LINE", "LIST_ITEM_LINE", 
			"WS"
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

	public GrammarParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramContext extends ParserRuleContext {
		public TerminalNode EOF() { return getToken(GrammarParser.EOF, 0); }
		public List<SectionContext> section() {
			return getRuleContexts(SectionContext.class);
		}
		public SectionContext section(int i) {
			return getRuleContext(SectionContext.class,i);
		}
		public List<TerminalNode> TEXT_LINE() { return getTokens(GrammarParser.TEXT_LINE); }
		public TerminalNode TEXT_LINE(int i) {
			return getToken(GrammarParser.TEXT_LINE, i);
		}
		public List<TerminalNode> EMPTY_LINE() { return getTokens(GrammarParser.EMPTY_LINE); }
		public TerminalNode EMPTY_LINE(int i) {
			return getToken(GrammarParser.EMPTY_LINE, i);
		}
		public ProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_program; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).enterProgram(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).exitProgram(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof GrammarVisitor ) return ((GrammarVisitor<? extends T>)visitor).visitProgram(this);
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
			setState(21);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 4086L) != 0)) {
				{
				setState(19);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case DEAR_LINE:
				case REFERENCE_LINE:
				case SHOW_PROPOSAL_LINE:
				case PROPOSTA_SHOW_LINE:
				case BEST_REGARDS_LINE:
				case SUBSCREVO_LINE:
				case ATTACHMENT_LINE:
				case ANEXO_LINE:
					{
					setState(16);
					section();
					}
					break;
				case TEXT_LINE:
					{
					setState(17);
					match(TEXT_LINE);
					}
					break;
				case EMPTY_LINE:
					{
					setState(18);
					match(EMPTY_LINE);
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				setState(23);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(24);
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
	public static class SectionContext extends ParserRuleContext {
		public DearSectionContext dearSection() {
			return getRuleContext(DearSectionContext.class,0);
		}
		public ReferenceSectionContext referenceSection() {
			return getRuleContext(ReferenceSectionContext.class,0);
		}
		public ProposalSectionContext proposalSection() {
			return getRuleContext(ProposalSectionContext.class,0);
		}
		public BestRegardsSectionContext bestRegardsSection() {
			return getRuleContext(BestRegardsSectionContext.class,0);
		}
		public AttachmentSectionContext attachmentSection() {
			return getRuleContext(AttachmentSectionContext.class,0);
		}
		public SectionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_section; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).enterSection(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).exitSection(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof GrammarVisitor ) return ((GrammarVisitor<? extends T>)visitor).visitSection(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SectionContext section() throws RecognitionException {
		SectionContext _localctx = new SectionContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_section);
		try {
			setState(31);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case DEAR_LINE:
				enterOuterAlt(_localctx, 1);
				{
				setState(26);
				dearSection();
				}
				break;
			case REFERENCE_LINE:
				enterOuterAlt(_localctx, 2);
				{
				setState(27);
				referenceSection();
				}
				break;
			case SHOW_PROPOSAL_LINE:
			case PROPOSTA_SHOW_LINE:
				enterOuterAlt(_localctx, 3);
				{
				setState(28);
				proposalSection();
				}
				break;
			case BEST_REGARDS_LINE:
			case SUBSCREVO_LINE:
				enterOuterAlt(_localctx, 4);
				{
				setState(29);
				bestRegardsSection();
				}
				break;
			case ATTACHMENT_LINE:
			case ANEXO_LINE:
				enterOuterAlt(_localctx, 5);
				{
				setState(30);
				attachmentSection();
				}
				break;
			default:
				throw new NoViableAltException(this);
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
	public static class DearSectionContext extends ParserRuleContext {
		public TerminalNode DEAR_LINE() { return getToken(GrammarParser.DEAR_LINE, 0); }
		public DearSectionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_dearSection; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).enterDearSection(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).exitDearSection(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof GrammarVisitor ) return ((GrammarVisitor<? extends T>)visitor).visitDearSection(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DearSectionContext dearSection() throws RecognitionException {
		DearSectionContext _localctx = new DearSectionContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_dearSection);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(33);
			match(DEAR_LINE);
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
	public static class ReferenceSectionContext extends ParserRuleContext {
		public TerminalNode REFERENCE_LINE() { return getToken(GrammarParser.REFERENCE_LINE, 0); }
		public ReferenceSectionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_referenceSection; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).enterReferenceSection(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).exitReferenceSection(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof GrammarVisitor ) return ((GrammarVisitor<? extends T>)visitor).visitReferenceSection(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ReferenceSectionContext referenceSection() throws RecognitionException {
		ReferenceSectionContext _localctx = new ReferenceSectionContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_referenceSection);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(35);
			match(REFERENCE_LINE);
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
	public static class ProposalSectionContext extends ParserRuleContext {
		public TerminalNode SHOW_PROPOSAL_LINE() { return getToken(GrammarParser.SHOW_PROPOSAL_LINE, 0); }
		public TerminalNode PROPOSTA_SHOW_LINE() { return getToken(GrammarParser.PROPOSTA_SHOW_LINE, 0); }
		public ProposalSectionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_proposalSection; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).enterProposalSection(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).exitProposalSection(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof GrammarVisitor ) return ((GrammarVisitor<? extends T>)visitor).visitProposalSection(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProposalSectionContext proposalSection() throws RecognitionException {
		ProposalSectionContext _localctx = new ProposalSectionContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_proposalSection);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(37);
			_la = _input.LA(1);
			if ( !(_la==SHOW_PROPOSAL_LINE || _la==PROPOSTA_SHOW_LINE) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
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
	public static class BestRegardsSectionContext extends ParserRuleContext {
		public TerminalNode BEST_REGARDS_LINE() { return getToken(GrammarParser.BEST_REGARDS_LINE, 0); }
		public TerminalNode SUBSCREVO_LINE() { return getToken(GrammarParser.SUBSCREVO_LINE, 0); }
		public BestRegardsSectionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_bestRegardsSection; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).enterBestRegardsSection(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).exitBestRegardsSection(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof GrammarVisitor ) return ((GrammarVisitor<? extends T>)visitor).visitBestRegardsSection(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BestRegardsSectionContext bestRegardsSection() throws RecognitionException {
		BestRegardsSectionContext _localctx = new BestRegardsSectionContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_bestRegardsSection);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(39);
			_la = _input.LA(1);
			if ( !(_la==BEST_REGARDS_LINE || _la==SUBSCREVO_LINE) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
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
	public static class AttachmentSectionContext extends ParserRuleContext {
		public TerminalNode ATTACHMENT_LINE() { return getToken(GrammarParser.ATTACHMENT_LINE, 0); }
		public TerminalNode ANEXO_LINE() { return getToken(GrammarParser.ANEXO_LINE, 0); }
		public List<TerminalNode> TEXT_LINE() { return getTokens(GrammarParser.TEXT_LINE); }
		public TerminalNode TEXT_LINE(int i) {
			return getToken(GrammarParser.TEXT_LINE, i);
		}
		public List<ListSectionContext> listSection() {
			return getRuleContexts(ListSectionContext.class);
		}
		public ListSectionContext listSection(int i) {
			return getRuleContext(ListSectionContext.class,i);
		}
		public List<TerminalNode> EMPTY_LINE() { return getTokens(GrammarParser.EMPTY_LINE); }
		public TerminalNode EMPTY_LINE(int i) {
			return getToken(GrammarParser.EMPTY_LINE, i);
		}
		public AttachmentSectionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_attachmentSection; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).enterAttachmentSection(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).exitAttachmentSection(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof GrammarVisitor ) return ((GrammarVisitor<? extends T>)visitor).visitAttachmentSection(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AttachmentSectionContext attachmentSection() throws RecognitionException {
		AttachmentSectionContext _localctx = new AttachmentSectionContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_attachmentSection);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(41);
			_la = _input.LA(1);
			if ( !(_la==ATTACHMENT_LINE || _la==ANEXO_LINE) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(47);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,4,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					setState(45);
					_errHandler.sync(this);
					switch (_input.LA(1)) {
					case TEXT_LINE:
						{
						setState(42);
						match(TEXT_LINE);
						}
						break;
					case LIST_HEADER_LINE:
						{
						setState(43);
						listSection();
						}
						break;
					case EMPTY_LINE:
						{
						setState(44);
						match(EMPTY_LINE);
						}
						break;
					default:
						throw new NoViableAltException(this);
					}
					} 
				}
				setState(49);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,4,_ctx);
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
	public static class ListSectionContext extends ParserRuleContext {
		public TerminalNode LIST_HEADER_LINE() { return getToken(GrammarParser.LIST_HEADER_LINE, 0); }
		public List<TerminalNode> LIST_ITEM_LINE() { return getTokens(GrammarParser.LIST_ITEM_LINE); }
		public TerminalNode LIST_ITEM_LINE(int i) {
			return getToken(GrammarParser.LIST_ITEM_LINE, i);
		}
		public List<TerminalNode> LIST_ELLIPSIS() { return getTokens(GrammarParser.LIST_ELLIPSIS); }
		public TerminalNode LIST_ELLIPSIS(int i) {
			return getToken(GrammarParser.LIST_ELLIPSIS, i);
		}
		public List<TerminalNode> EMPTY_LINE() { return getTokens(GrammarParser.EMPTY_LINE); }
		public TerminalNode EMPTY_LINE(int i) {
			return getToken(GrammarParser.EMPTY_LINE, i);
		}
		public ListSectionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_listSection; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).enterListSection(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).exitListSection(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof GrammarVisitor ) return ((GrammarVisitor<? extends T>)visitor).visitListSection(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ListSectionContext listSection() throws RecognitionException {
		ListSectionContext _localctx = new ListSectionContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_listSection);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(50);
			match(LIST_HEADER_LINE);
			setState(52); 
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					{
					setState(51);
					_la = _input.LA(1);
					if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 8204L) != 0)) ) {
					_errHandler.recoverInline(this);
					}
					else {
						if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
						_errHandler.reportMatch(this);
						consume();
					}
					}
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(54); 
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,5,_ctx);
			} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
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
		"\u0004\u0001\u000e9\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0001"+
		"\u0000\u0001\u0000\u0001\u0000\u0005\u0000\u0014\b\u0000\n\u0000\f\u0000"+
		"\u0017\t\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0003\u0001 \b\u0001\u0001\u0002\u0001\u0002"+
		"\u0001\u0003\u0001\u0003\u0001\u0004\u0001\u0004\u0001\u0005\u0001\u0005"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0005\u0006.\b\u0006"+
		"\n\u0006\f\u00061\t\u0006\u0001\u0007\u0001\u0007\u0004\u00075\b\u0007"+
		"\u000b\u0007\f\u00076\u0001\u0007\u0000\u0000\b\u0000\u0002\u0004\u0006"+
		"\b\n\f\u000e\u0000\u0004\u0001\u0000\u0006\u0007\u0001\u0000\b\t\u0001"+
		"\u0000\n\u000b\u0002\u0000\u0002\u0003\r\r;\u0000\u0015\u0001\u0000\u0000"+
		"\u0000\u0002\u001f\u0001\u0000\u0000\u0000\u0004!\u0001\u0000\u0000\u0000"+
		"\u0006#\u0001\u0000\u0000\u0000\b%\u0001\u0000\u0000\u0000\n\'\u0001\u0000"+
		"\u0000\u0000\f)\u0001\u0000\u0000\u0000\u000e2\u0001\u0000\u0000\u0000"+
		"\u0010\u0014\u0003\u0002\u0001\u0000\u0011\u0014\u0005\u0001\u0000\u0000"+
		"\u0012\u0014\u0005\u0002\u0000\u0000\u0013\u0010\u0001\u0000\u0000\u0000"+
		"\u0013\u0011\u0001\u0000\u0000\u0000\u0013\u0012\u0001\u0000\u0000\u0000"+
		"\u0014\u0017\u0001\u0000\u0000\u0000\u0015\u0013\u0001\u0000\u0000\u0000"+
		"\u0015\u0016\u0001\u0000\u0000\u0000\u0016\u0018\u0001\u0000\u0000\u0000"+
		"\u0017\u0015\u0001\u0000\u0000\u0000\u0018\u0019\u0005\u0000\u0000\u0001"+
		"\u0019\u0001\u0001\u0000\u0000\u0000\u001a \u0003\u0004\u0002\u0000\u001b"+
		" \u0003\u0006\u0003\u0000\u001c \u0003\b\u0004\u0000\u001d \u0003\n\u0005"+
		"\u0000\u001e \u0003\f\u0006\u0000\u001f\u001a\u0001\u0000\u0000\u0000"+
		"\u001f\u001b\u0001\u0000\u0000\u0000\u001f\u001c\u0001\u0000\u0000\u0000"+
		"\u001f\u001d\u0001\u0000\u0000\u0000\u001f\u001e\u0001\u0000\u0000\u0000"+
		" \u0003\u0001\u0000\u0000\u0000!\"\u0005\u0004\u0000\u0000\"\u0005\u0001"+
		"\u0000\u0000\u0000#$\u0005\u0005\u0000\u0000$\u0007\u0001\u0000\u0000"+
		"\u0000%&\u0007\u0000\u0000\u0000&\t\u0001\u0000\u0000\u0000\'(\u0007\u0001"+
		"\u0000\u0000(\u000b\u0001\u0000\u0000\u0000)/\u0007\u0002\u0000\u0000"+
		"*.\u0005\u0001\u0000\u0000+.\u0003\u000e\u0007\u0000,.\u0005\u0002\u0000"+
		"\u0000-*\u0001\u0000\u0000\u0000-+\u0001\u0000\u0000\u0000-,\u0001\u0000"+
		"\u0000\u0000.1\u0001\u0000\u0000\u0000/-\u0001\u0000\u0000\u0000/0\u0001"+
		"\u0000\u0000\u00000\r\u0001\u0000\u0000\u00001/\u0001\u0000\u0000\u0000"+
		"24\u0005\f\u0000\u000035\u0007\u0003\u0000\u000043\u0001\u0000\u0000\u0000"+
		"56\u0001\u0000\u0000\u000064\u0001\u0000\u0000\u000067\u0001\u0000\u0000"+
		"\u00007\u000f\u0001\u0000\u0000\u0000\u0006\u0013\u0015\u001f-/6";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}