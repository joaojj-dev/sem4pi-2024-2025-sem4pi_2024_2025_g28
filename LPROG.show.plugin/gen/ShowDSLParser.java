// Generated from C:/Users/JoaoPauloOliveiraTav/IdeaProjects/sem4pi-2024-2025-sem4pi_2024_2025_g28/LPROGE.show.plugin/src/main/antlr4/lprog/ShowDSL.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class ShowDSLParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		T__0=1, T__1=2, T__2=3, T__3=4, T__4=5, T__5=6, T__6=7, T__7=8, T__8=9, 
		T__9=10, T__10=11, T__11=12, T__12=13, T__13=14, MUL=15, DIV=16, ADD=17, 
		SUB=18, PI=19, LIGHTSON=20, LIGHTSOFF=21, MOVE=22, MOVEPOS=23, ROTATE=24, 
		PAUSE=25, RED=26, GREEN=27, YELLOW=28, CIRCUMFERENCE=29, LINE=30, RECTANGLE=31, 
		CIRCLE=32, DISTANCE=33, VELOCITY=34, DRONETYPE=35, POSITION=36, GROUP=37, 
		ENDGROUP=38, BEFORE=39, ENDBEFORE=40, AFTER=41, ENDAFTER=42, SHOW_ID=43, 
		INT=44, LETTERS=45, TAB=46, NEWLINE=47, COMMENT=48;
	public static final int
		RULE_show = 0, RULE_showIdentification = 1, RULE_figureBlock = 2, RULE_figureIdentification = 3, 
		RULE_figureContent = 4, RULE_program = 5, RULE_header = 6, RULE_versionNumber = 7, 
		RULE_declaration = 8, RULE_droneTypeDeclaration = 9, RULE_positionDeclaration = 10, 
		RULE_velocityDeclaration = 11, RULE_distanceDeclaration = 12, RULE_lineDeclaration = 13, 
		RULE_rectangleDeclaration = 14, RULE_circleDeclaration = 15, RULE_circumferenceDeclaration = 16, 
		RULE_expression = 17, RULE_vector = 18, RULE_vectorParam = 19, RULE_beforeBlock = 20, 
		RULE_groupBlock = 21, RULE_afterBlock = 22, RULE_executionBlock = 23, 
		RULE_executionElement = 24, RULE_beforeElement = 25, RULE_afterElement = 26, 
		RULE_statementBlock = 27, RULE_statement = 28, RULE_methodCall = 29, RULE_pause = 30, 
		RULE_color = 31, RULE_divMulOperation = 32, RULE_addSubOperation = 33, 
		RULE_id = 34, RULE_number = 35, RULE_space = 36;
	private static String[] makeRuleNames() {
		return new String[] {
			"show", "showIdentification", "figureBlock", "figureIdentification", 
			"figureContent", "program", "header", "versionNumber", "declaration", 
			"droneTypeDeclaration", "positionDeclaration", "velocityDeclaration", 
			"distanceDeclaration", "lineDeclaration", "rectangleDeclaration", "circleDeclaration", 
			"circumferenceDeclaration", "expression", "vector", "vectorParam", "beforeBlock", 
			"groupBlock", "afterBlock", "executionBlock", "executionElement", "beforeElement", 
			"afterElement", "statementBlock", "statement", "methodCall", "pause", 
			"color", "divMulOperation", "addSubOperation", "id", "number", "space"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "': '", "':'", "';'", "'Figure '", "' - '", "'DSL version '", "'.'", 
			"'='", "'('", "','", "')'", "'_'", "'0'", "' '", "'*'", "'/'", "'+'", 
			"'-'", "'PI'", "'lightsOn'", "'lightsOff'", "'move'", "'movePos'", "'rotate'", 
			"'pause'", "'RED'", "'GREEN'", "'YELLOW'", "'Circumference'", "'Line'", 
			"'Rectangle'", "'Circle'", "'Distance'", "'Velocity'", "'DroneType'", 
			"'Position'", "'group'", "'endgroup'", "'before'", "'endbefore'", "'after'", 
			"'endafter'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, "MUL", "DIV", "ADD", "SUB", "PI", "LIGHTSON", "LIGHTSOFF", 
			"MOVE", "MOVEPOS", "ROTATE", "PAUSE", "RED", "GREEN", "YELLOW", "CIRCUMFERENCE", 
			"LINE", "RECTANGLE", "CIRCLE", "DISTANCE", "VELOCITY", "DRONETYPE", "POSITION", 
			"GROUP", "ENDGROUP", "BEFORE", "ENDBEFORE", "AFTER", "ENDAFTER", "SHOW_ID", 
			"INT", "LETTERS", "TAB", "NEWLINE", "COMMENT"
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
	public String getGrammarFileName() { return "ShowDSL.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public ShowDSLParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ShowContext extends ParserRuleContext {
		public ShowIdentificationContext showIdentification() {
			return getRuleContext(ShowIdentificationContext.class,0);
		}
		public TerminalNode EOF() { return getToken(ShowDSLParser.EOF, 0); }
		public List<TerminalNode> NEWLINE() { return getTokens(ShowDSLParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ShowDSLParser.NEWLINE, i);
		}
		public List<FigureBlockContext> figureBlock() {
			return getRuleContexts(FigureBlockContext.class);
		}
		public FigureBlockContext figureBlock(int i) {
			return getRuleContext(FigureBlockContext.class,i);
		}
		public ShowContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_show; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).enterShow(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).exitShow(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowDSLVisitor ) return ((ShowDSLVisitor<? extends T>)visitor).visitShow(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ShowContext show() throws RecognitionException {
		ShowContext _localctx = new ShowContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_show);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(74);
			showIdentification();
			setState(76); 
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					{
					setState(75);
					match(NEWLINE);
					}
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(78); 
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,0,_ctx);
			} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
			setState(81); 
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					{
					setState(80);
					figureBlock();
					}
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(83); 
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,1,_ctx);
			} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
			setState(88);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==NEWLINE) {
				{
				{
				setState(85);
				match(NEWLINE);
				}
				}
				setState(90);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(91);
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
	public static class ShowIdentificationContext extends ParserRuleContext {
		public TerminalNode SHOW_ID() { return getToken(ShowDSLParser.SHOW_ID, 0); }
		public IdContext id() {
			return getRuleContext(IdContext.class,0);
		}
		public ShowIdentificationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_showIdentification; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).enterShowIdentification(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).exitShowIdentification(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowDSLVisitor ) return ((ShowDSLVisitor<? extends T>)visitor).visitShowIdentification(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ShowIdentificationContext showIdentification() throws RecognitionException {
		ShowIdentificationContext _localctx = new ShowIdentificationContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_showIdentification);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(93);
			match(SHOW_ID);
			setState(94);
			match(T__0);
			setState(95);
			id();
			setState(97);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==T__1 || _la==T__2) {
				{
				setState(96);
				_la = _input.LA(1);
				if ( !(_la==T__1 || _la==T__2) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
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
	public static class FigureBlockContext extends ParserRuleContext {
		public FigureIdentificationContext figureIdentification() {
			return getRuleContext(FigureIdentificationContext.class,0);
		}
		public FigureContentContext figureContent() {
			return getRuleContext(FigureContentContext.class,0);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(ShowDSLParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ShowDSLParser.NEWLINE, i);
		}
		public FigureBlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_figureBlock; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).enterFigureBlock(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).exitFigureBlock(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowDSLVisitor ) return ((ShowDSLVisitor<? extends T>)visitor).visitFigureBlock(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FigureBlockContext figureBlock() throws RecognitionException {
		FigureBlockContext _localctx = new FigureBlockContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_figureBlock);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(100); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(99);
				match(NEWLINE);
				}
				}
				setState(102); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==NEWLINE );
			setState(104);
			figureIdentification();
			setState(106); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(105);
				match(NEWLINE);
				}
				}
				setState(108); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==NEWLINE );
			setState(110);
			figureContent();
			setState(114);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,6,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(111);
					match(NEWLINE);
					}
					} 
				}
				setState(116);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,6,_ctx);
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
	public static class FigureIdentificationContext extends ParserRuleContext {
		public TerminalNode INT() { return getToken(ShowDSLParser.INT, 0); }
		public IdContext id() {
			return getRuleContext(IdContext.class,0);
		}
		public FigureIdentificationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_figureIdentification; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).enterFigureIdentification(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).exitFigureIdentification(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowDSLVisitor ) return ((ShowDSLVisitor<? extends T>)visitor).visitFigureIdentification(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FigureIdentificationContext figureIdentification() throws RecognitionException {
		FigureIdentificationContext _localctx = new FigureIdentificationContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_figureIdentification);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(117);
			match(T__3);
			setState(118);
			match(INT);
			setState(119);
			match(T__4);
			setState(120);
			id();
			setState(122);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==T__1 || _la==T__2) {
				{
				setState(121);
				_la = _input.LA(1);
				if ( !(_la==T__1 || _la==T__2) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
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
	public static class FigureContentContext extends ParserRuleContext {
		public ProgramContext program() {
			return getRuleContext(ProgramContext.class,0);
		}
		public FigureContentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_figureContent; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).enterFigureContent(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).exitFigureContent(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowDSLVisitor ) return ((ShowDSLVisitor<? extends T>)visitor).visitFigureContent(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FigureContentContext figureContent() throws RecognitionException {
		FigureContentContext _localctx = new FigureContentContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_figureContent);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(124);
			program();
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
	public static class ProgramContext extends ParserRuleContext {
		public HeaderContext header() {
			return getRuleContext(HeaderContext.class,0);
		}
		public ExecutionBlockContext executionBlock() {
			return getRuleContext(ExecutionBlockContext.class,0);
		}
		public List<DeclarationContext> declaration() {
			return getRuleContexts(DeclarationContext.class);
		}
		public DeclarationContext declaration(int i) {
			return getRuleContext(DeclarationContext.class,i);
		}
		public BeforeBlockContext beforeBlock() {
			return getRuleContext(BeforeBlockContext.class,0);
		}
		public AfterBlockContext afterBlock() {
			return getRuleContext(AfterBlockContext.class,0);
		}
		public ProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_program; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).enterProgram(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).exitProgram(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowDSLVisitor ) return ((ShowDSLVisitor<? extends T>)visitor).visitProgram(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProgramContext program() throws RecognitionException {
		ProgramContext _localctx = new ProgramContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_program);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(126);
			header();
			setState(128); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(127);
				declaration();
				}
				}
				setState(130); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & 136902082560L) != 0) );
			setState(133);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==BEFORE) {
				{
				setState(132);
				beforeBlock();
				}
			}

			setState(135);
			executionBlock();
			setState(137);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==AFTER) {
				{
				setState(136);
				afterBlock();
				}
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
	public static class HeaderContext extends ParserRuleContext {
		public VersionNumberContext versionNumber() {
			return getRuleContext(VersionNumberContext.class,0);
		}
		public List<SpaceContext> space() {
			return getRuleContexts(SpaceContext.class);
		}
		public SpaceContext space(int i) {
			return getRuleContext(SpaceContext.class,i);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(ShowDSLParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ShowDSLParser.NEWLINE, i);
		}
		public HeaderContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_header; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).enterHeader(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).exitHeader(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowDSLVisitor ) return ((ShowDSLVisitor<? extends T>)visitor).visitHeader(this);
			else return visitor.visitChildren(this);
		}
	}

	public final HeaderContext header() throws RecognitionException {
		HeaderContext _localctx = new HeaderContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_header);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(139);
			match(T__5);
			setState(140);
			versionNumber();
			setState(144);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__13 || _la==TAB) {
				{
				{
				setState(141);
				space();
				}
				}
				setState(146);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(147);
			match(T__2);
			setState(151);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==NEWLINE) {
				{
				{
				setState(148);
				match(NEWLINE);
				}
				}
				setState(153);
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
	public static class VersionNumberContext extends ParserRuleContext {
		public NumberContext number() {
			return getRuleContext(NumberContext.class,0);
		}
		public List<TerminalNode> INT() { return getTokens(ShowDSLParser.INT); }
		public TerminalNode INT(int i) {
			return getToken(ShowDSLParser.INT, i);
		}
		public VersionNumberContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_versionNumber; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).enterVersionNumber(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).exitVersionNumber(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowDSLVisitor ) return ((ShowDSLVisitor<? extends T>)visitor).visitVersionNumber(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VersionNumberContext versionNumber() throws RecognitionException {
		VersionNumberContext _localctx = new VersionNumberContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_versionNumber);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(154);
			number();
			setState(159);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__6) {
				{
				{
				setState(155);
				match(T__6);
				setState(156);
				match(INT);
				}
				}
				setState(161);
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
	public static class DeclarationContext extends ParserRuleContext {
		public DroneTypeDeclarationContext droneTypeDeclaration() {
			return getRuleContext(DroneTypeDeclarationContext.class,0);
		}
		public PositionDeclarationContext positionDeclaration() {
			return getRuleContext(PositionDeclarationContext.class,0);
		}
		public VelocityDeclarationContext velocityDeclaration() {
			return getRuleContext(VelocityDeclarationContext.class,0);
		}
		public DistanceDeclarationContext distanceDeclaration() {
			return getRuleContext(DistanceDeclarationContext.class,0);
		}
		public LineDeclarationContext lineDeclaration() {
			return getRuleContext(LineDeclarationContext.class,0);
		}
		public RectangleDeclarationContext rectangleDeclaration() {
			return getRuleContext(RectangleDeclarationContext.class,0);
		}
		public CircleDeclarationContext circleDeclaration() {
			return getRuleContext(CircleDeclarationContext.class,0);
		}
		public CircumferenceDeclarationContext circumferenceDeclaration() {
			return getRuleContext(CircumferenceDeclarationContext.class,0);
		}
		public DeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_declaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).enterDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).exitDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowDSLVisitor ) return ((ShowDSLVisitor<? extends T>)visitor).visitDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeclarationContext declaration() throws RecognitionException {
		DeclarationContext _localctx = new DeclarationContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_declaration);
		try {
			setState(170);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case DRONETYPE:
				enterOuterAlt(_localctx, 1);
				{
				setState(162);
				droneTypeDeclaration();
				}
				break;
			case POSITION:
				enterOuterAlt(_localctx, 2);
				{
				setState(163);
				positionDeclaration();
				}
				break;
			case VELOCITY:
				enterOuterAlt(_localctx, 3);
				{
				setState(164);
				velocityDeclaration();
				}
				break;
			case DISTANCE:
				enterOuterAlt(_localctx, 4);
				{
				setState(165);
				distanceDeclaration();
				}
				break;
			case LINE:
				enterOuterAlt(_localctx, 5);
				{
				setState(166);
				lineDeclaration();
				}
				break;
			case RECTANGLE:
				enterOuterAlt(_localctx, 6);
				{
				setState(167);
				rectangleDeclaration();
				}
				break;
			case CIRCLE:
				enterOuterAlt(_localctx, 7);
				{
				setState(168);
				circleDeclaration();
				}
				break;
			case CIRCUMFERENCE:
				enterOuterAlt(_localctx, 8);
				{
				setState(169);
				circumferenceDeclaration();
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
	public static class DroneTypeDeclarationContext extends ParserRuleContext {
		public TerminalNode DRONETYPE() { return getToken(ShowDSLParser.DRONETYPE, 0); }
		public List<SpaceContext> space() {
			return getRuleContexts(SpaceContext.class);
		}
		public SpaceContext space(int i) {
			return getRuleContext(SpaceContext.class,i);
		}
		public IdContext id() {
			return getRuleContext(IdContext.class,0);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(ShowDSLParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ShowDSLParser.NEWLINE, i);
		}
		public DroneTypeDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_droneTypeDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).enterDroneTypeDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).exitDroneTypeDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowDSLVisitor ) return ((ShowDSLVisitor<? extends T>)visitor).visitDroneTypeDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DroneTypeDeclarationContext droneTypeDeclaration() throws RecognitionException {
		DroneTypeDeclarationContext _localctx = new DroneTypeDeclarationContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_droneTypeDeclaration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(172);
			match(DRONETYPE);
			setState(173);
			space();
			setState(174);
			id();
			setState(178);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__13 || _la==TAB) {
				{
				{
				setState(175);
				space();
				}
				}
				setState(180);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(181);
			match(T__2);
			setState(185);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==NEWLINE) {
				{
				{
				setState(182);
				match(NEWLINE);
				}
				}
				setState(187);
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
	public static class PositionDeclarationContext extends ParserRuleContext {
		public TerminalNode POSITION() { return getToken(ShowDSLParser.POSITION, 0); }
		public List<SpaceContext> space() {
			return getRuleContexts(SpaceContext.class);
		}
		public SpaceContext space(int i) {
			return getRuleContext(SpaceContext.class,i);
		}
		public IdContext id() {
			return getRuleContext(IdContext.class,0);
		}
		public VectorContext vector() {
			return getRuleContext(VectorContext.class,0);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(ShowDSLParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ShowDSLParser.NEWLINE, i);
		}
		public PositionDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_positionDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).enterPositionDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).exitPositionDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowDSLVisitor ) return ((ShowDSLVisitor<? extends T>)visitor).visitPositionDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PositionDeclarationContext positionDeclaration() throws RecognitionException {
		PositionDeclarationContext _localctx = new PositionDeclarationContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_positionDeclaration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(188);
			match(POSITION);
			setState(189);
			space();
			setState(190);
			id();
			setState(194);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__13 || _la==TAB) {
				{
				{
				setState(191);
				space();
				}
				}
				setState(196);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(197);
			match(T__7);
			setState(201);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__13 || _la==TAB) {
				{
				{
				setState(198);
				space();
				}
				}
				setState(203);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(204);
			vector();
			setState(208);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__13 || _la==TAB) {
				{
				{
				setState(205);
				space();
				}
				}
				setState(210);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(211);
			match(T__2);
			setState(215);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==NEWLINE) {
				{
				{
				setState(212);
				match(NEWLINE);
				}
				}
				setState(217);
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
	public static class VelocityDeclarationContext extends ParserRuleContext {
		public TerminalNode VELOCITY() { return getToken(ShowDSLParser.VELOCITY, 0); }
		public List<SpaceContext> space() {
			return getRuleContexts(SpaceContext.class);
		}
		public SpaceContext space(int i) {
			return getRuleContext(SpaceContext.class,i);
		}
		public IdContext id() {
			return getRuleContext(IdContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(ShowDSLParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ShowDSLParser.NEWLINE, i);
		}
		public VelocityDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_velocityDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).enterVelocityDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).exitVelocityDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowDSLVisitor ) return ((ShowDSLVisitor<? extends T>)visitor).visitVelocityDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VelocityDeclarationContext velocityDeclaration() throws RecognitionException {
		VelocityDeclarationContext _localctx = new VelocityDeclarationContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_velocityDeclaration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(218);
			match(VELOCITY);
			setState(219);
			space();
			setState(220);
			id();
			setState(224);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__13 || _la==TAB) {
				{
				{
				setState(221);
				space();
				}
				}
				setState(226);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(227);
			match(T__7);
			setState(231);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__13 || _la==TAB) {
				{
				{
				setState(228);
				space();
				}
				}
				setState(233);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(234);
			expression(0);
			setState(238);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__13 || _la==TAB) {
				{
				{
				setState(235);
				space();
				}
				}
				setState(240);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(241);
			match(T__2);
			setState(245);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==NEWLINE) {
				{
				{
				setState(242);
				match(NEWLINE);
				}
				}
				setState(247);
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
	public static class DistanceDeclarationContext extends ParserRuleContext {
		public TerminalNode DISTANCE() { return getToken(ShowDSLParser.DISTANCE, 0); }
		public List<SpaceContext> space() {
			return getRuleContexts(SpaceContext.class);
		}
		public SpaceContext space(int i) {
			return getRuleContext(SpaceContext.class,i);
		}
		public IdContext id() {
			return getRuleContext(IdContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(ShowDSLParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ShowDSLParser.NEWLINE, i);
		}
		public DistanceDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_distanceDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).enterDistanceDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).exitDistanceDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowDSLVisitor ) return ((ShowDSLVisitor<? extends T>)visitor).visitDistanceDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DistanceDeclarationContext distanceDeclaration() throws RecognitionException {
		DistanceDeclarationContext _localctx = new DistanceDeclarationContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_distanceDeclaration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(248);
			match(DISTANCE);
			setState(249);
			space();
			setState(250);
			id();
			setState(254);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__13 || _la==TAB) {
				{
				{
				setState(251);
				space();
				}
				}
				setState(256);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(257);
			match(T__7);
			setState(261);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__13 || _la==TAB) {
				{
				{
				setState(258);
				space();
				}
				}
				setState(263);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(264);
			expression(0);
			setState(268);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__13 || _la==TAB) {
				{
				{
				setState(265);
				space();
				}
				}
				setState(270);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(271);
			match(T__2);
			setState(275);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==NEWLINE) {
				{
				{
				setState(272);
				match(NEWLINE);
				}
				}
				setState(277);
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
	public static class LineDeclarationContext extends ParserRuleContext {
		public TerminalNode LINE() { return getToken(ShowDSLParser.LINE, 0); }
		public List<SpaceContext> space() {
			return getRuleContexts(SpaceContext.class);
		}
		public SpaceContext space(int i) {
			return getRuleContext(SpaceContext.class,i);
		}
		public List<IdContext> id() {
			return getRuleContexts(IdContext.class);
		}
		public IdContext id(int i) {
			return getRuleContext(IdContext.class,i);
		}
		public VectorParamContext vectorParam() {
			return getRuleContext(VectorParamContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(ShowDSLParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ShowDSLParser.NEWLINE, i);
		}
		public LineDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_lineDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).enterLineDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).exitLineDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowDSLVisitor ) return ((ShowDSLVisitor<? extends T>)visitor).visitLineDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final LineDeclarationContext lineDeclaration() throws RecognitionException {
		LineDeclarationContext _localctx = new LineDeclarationContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_lineDeclaration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(278);
			match(LINE);
			setState(279);
			space();
			setState(280);
			id();
			setState(281);
			match(T__8);
			setState(285);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__13 || _la==TAB) {
				{
				{
				setState(282);
				space();
				}
				}
				setState(287);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(288);
			vectorParam();
			setState(292);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__13 || _la==TAB) {
				{
				{
				setState(289);
				space();
				}
				}
				setState(294);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(295);
			match(T__9);
			setState(299);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__13 || _la==TAB) {
				{
				{
				setState(296);
				space();
				}
				}
				setState(301);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(302);
			expression(0);
			setState(306);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__13 || _la==TAB) {
				{
				{
				setState(303);
				space();
				}
				}
				setState(308);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(309);
			match(T__9);
			setState(313);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__13 || _la==TAB) {
				{
				{
				setState(310);
				space();
				}
				}
				setState(315);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(316);
			id();
			setState(320);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__13 || _la==TAB) {
				{
				{
				setState(317);
				space();
				}
				}
				setState(322);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(323);
			match(T__10);
			setState(327);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__13 || _la==TAB) {
				{
				{
				setState(324);
				space();
				}
				}
				setState(329);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(330);
			match(T__2);
			setState(334);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==NEWLINE) {
				{
				{
				setState(331);
				match(NEWLINE);
				}
				}
				setState(336);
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
	public static class RectangleDeclarationContext extends ParserRuleContext {
		public TerminalNode RECTANGLE() { return getToken(ShowDSLParser.RECTANGLE, 0); }
		public List<SpaceContext> space() {
			return getRuleContexts(SpaceContext.class);
		}
		public SpaceContext space(int i) {
			return getRuleContext(SpaceContext.class,i);
		}
		public List<IdContext> id() {
			return getRuleContexts(IdContext.class);
		}
		public IdContext id(int i) {
			return getRuleContext(IdContext.class,i);
		}
		public VectorParamContext vectorParam() {
			return getRuleContext(VectorParamContext.class,0);
		}
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(ShowDSLParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ShowDSLParser.NEWLINE, i);
		}
		public RectangleDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_rectangleDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).enterRectangleDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).exitRectangleDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowDSLVisitor ) return ((ShowDSLVisitor<? extends T>)visitor).visitRectangleDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final RectangleDeclarationContext rectangleDeclaration() throws RecognitionException {
		RectangleDeclarationContext _localctx = new RectangleDeclarationContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_rectangleDeclaration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(337);
			match(RECTANGLE);
			setState(338);
			space();
			setState(339);
			id();
			setState(340);
			match(T__8);
			setState(344);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__13 || _la==TAB) {
				{
				{
				setState(341);
				space();
				}
				}
				setState(346);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(347);
			vectorParam();
			setState(351);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__13 || _la==TAB) {
				{
				{
				setState(348);
				space();
				}
				}
				setState(353);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(354);
			match(T__9);
			setState(358);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__13 || _la==TAB) {
				{
				{
				setState(355);
				space();
				}
				}
				setState(360);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(361);
			expression(0);
			setState(365);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__13 || _la==TAB) {
				{
				{
				setState(362);
				space();
				}
				}
				setState(367);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(368);
			match(T__9);
			setState(372);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__13 || _la==TAB) {
				{
				{
				setState(369);
				space();
				}
				}
				setState(374);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(375);
			expression(0);
			setState(379);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__13 || _la==TAB) {
				{
				{
				setState(376);
				space();
				}
				}
				setState(381);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(382);
			match(T__9);
			setState(386);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__13 || _la==TAB) {
				{
				{
				setState(383);
				space();
				}
				}
				setState(388);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(389);
			id();
			setState(393);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__13 || _la==TAB) {
				{
				{
				setState(390);
				space();
				}
				}
				setState(395);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(396);
			match(T__10);
			setState(400);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__13 || _la==TAB) {
				{
				{
				setState(397);
				space();
				}
				}
				setState(402);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(403);
			match(T__2);
			setState(407);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==NEWLINE) {
				{
				{
				setState(404);
				match(NEWLINE);
				}
				}
				setState(409);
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
	public static class CircleDeclarationContext extends ParserRuleContext {
		public TerminalNode CIRCLE() { return getToken(ShowDSLParser.CIRCLE, 0); }
		public List<SpaceContext> space() {
			return getRuleContexts(SpaceContext.class);
		}
		public SpaceContext space(int i) {
			return getRuleContext(SpaceContext.class,i);
		}
		public List<IdContext> id() {
			return getRuleContexts(IdContext.class);
		}
		public IdContext id(int i) {
			return getRuleContext(IdContext.class,i);
		}
		public VectorParamContext vectorParam() {
			return getRuleContext(VectorParamContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(ShowDSLParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ShowDSLParser.NEWLINE, i);
		}
		public CircleDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_circleDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).enterCircleDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).exitCircleDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowDSLVisitor ) return ((ShowDSLVisitor<? extends T>)visitor).visitCircleDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CircleDeclarationContext circleDeclaration() throws RecognitionException {
		CircleDeclarationContext _localctx = new CircleDeclarationContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_circleDeclaration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(410);
			match(CIRCLE);
			setState(411);
			space();
			setState(412);
			id();
			setState(413);
			match(T__8);
			setState(417);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__13 || _la==TAB) {
				{
				{
				setState(414);
				space();
				}
				}
				setState(419);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(420);
			vectorParam();
			setState(424);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__13 || _la==TAB) {
				{
				{
				setState(421);
				space();
				}
				}
				setState(426);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(427);
			match(T__9);
			setState(431);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__13 || _la==TAB) {
				{
				{
				setState(428);
				space();
				}
				}
				setState(433);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(434);
			expression(0);
			setState(438);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__13 || _la==TAB) {
				{
				{
				setState(435);
				space();
				}
				}
				setState(440);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(441);
			match(T__9);
			setState(445);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__13 || _la==TAB) {
				{
				{
				setState(442);
				space();
				}
				}
				setState(447);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(448);
			id();
			setState(452);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__13 || _la==TAB) {
				{
				{
				setState(449);
				space();
				}
				}
				setState(454);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(455);
			match(T__10);
			setState(459);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__13 || _la==TAB) {
				{
				{
				setState(456);
				space();
				}
				}
				setState(461);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(462);
			match(T__2);
			setState(466);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==NEWLINE) {
				{
				{
				setState(463);
				match(NEWLINE);
				}
				}
				setState(468);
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
	public static class CircumferenceDeclarationContext extends ParserRuleContext {
		public TerminalNode CIRCUMFERENCE() { return getToken(ShowDSLParser.CIRCUMFERENCE, 0); }
		public List<SpaceContext> space() {
			return getRuleContexts(SpaceContext.class);
		}
		public SpaceContext space(int i) {
			return getRuleContext(SpaceContext.class,i);
		}
		public List<IdContext> id() {
			return getRuleContexts(IdContext.class);
		}
		public IdContext id(int i) {
			return getRuleContext(IdContext.class,i);
		}
		public VectorParamContext vectorParam() {
			return getRuleContext(VectorParamContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(ShowDSLParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ShowDSLParser.NEWLINE, i);
		}
		public CircumferenceDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_circumferenceDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).enterCircumferenceDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).exitCircumferenceDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowDSLVisitor ) return ((ShowDSLVisitor<? extends T>)visitor).visitCircumferenceDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CircumferenceDeclarationContext circumferenceDeclaration() throws RecognitionException {
		CircumferenceDeclarationContext _localctx = new CircumferenceDeclarationContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_circumferenceDeclaration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(469);
			match(CIRCUMFERENCE);
			setState(470);
			space();
			setState(471);
			id();
			setState(472);
			match(T__8);
			setState(476);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__13 || _la==TAB) {
				{
				{
				setState(473);
				space();
				}
				}
				setState(478);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(479);
			vectorParam();
			setState(483);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__13 || _la==TAB) {
				{
				{
				setState(480);
				space();
				}
				}
				setState(485);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(486);
			match(T__9);
			setState(490);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__13 || _la==TAB) {
				{
				{
				setState(487);
				space();
				}
				}
				setState(492);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(493);
			expression(0);
			setState(497);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__13 || _la==TAB) {
				{
				{
				setState(494);
				space();
				}
				}
				setState(499);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(500);
			match(T__9);
			setState(504);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__13 || _la==TAB) {
				{
				{
				setState(501);
				space();
				}
				}
				setState(506);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(507);
			id();
			setState(511);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__13 || _la==TAB) {
				{
				{
				setState(508);
				space();
				}
				}
				setState(513);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(514);
			match(T__10);
			setState(518);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__13 || _la==TAB) {
				{
				{
				setState(515);
				space();
				}
				}
				setState(520);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(521);
			match(T__2);
			setState(525);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==NEWLINE) {
				{
				{
				setState(522);
				match(NEWLINE);
				}
				}
				setState(527);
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
	public static class ExpressionContext extends ParserRuleContext {
		public NumberContext number() {
			return getRuleContext(NumberContext.class,0);
		}
		public TerminalNode PI() { return getToken(ShowDSLParser.PI, 0); }
		public IdContext id() {
			return getRuleContext(IdContext.class,0);
		}
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public DivMulOperationContext divMulOperation() {
			return getRuleContext(DivMulOperationContext.class,0);
		}
		public List<SpaceContext> space() {
			return getRuleContexts(SpaceContext.class);
		}
		public SpaceContext space(int i) {
			return getRuleContext(SpaceContext.class,i);
		}
		public AddSubOperationContext addSubOperation() {
			return getRuleContext(AddSubOperationContext.class,0);
		}
		public ExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).enterExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).exitExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowDSLVisitor ) return ((ShowDSLVisitor<? extends T>)visitor).visitExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExpressionContext expression() throws RecognitionException {
		return expression(0);
	}

	private ExpressionContext expression(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		ExpressionContext _localctx = new ExpressionContext(_ctx, _parentState);
		ExpressionContext _prevctx = _localctx;
		int _startState = 34;
		enterRecursionRule(_localctx, 34, RULE_expression, _p);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(532);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,63,_ctx) ) {
			case 1:
				{
				setState(529);
				number();
				}
				break;
			case 2:
				{
				setState(530);
				match(PI);
				}
				break;
			case 3:
				{
				setState(531);
				id();
				}
				break;
			}
			_ctx.stop = _input.LT(-1);
			setState(568);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,69,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(566);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,68,_ctx) ) {
					case 1:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(534);
						if (!(precpred(_ctx, 3))) throw new FailedPredicateException(this, "precpred(_ctx, 3)");
						setState(538);
						_errHandler.sync(this);
						_la = _input.LA(1);
						while (_la==T__13 || _la==TAB) {
							{
							{
							setState(535);
							space();
							}
							}
							setState(540);
							_errHandler.sync(this);
							_la = _input.LA(1);
						}
						setState(541);
						divMulOperation();
						setState(545);
						_errHandler.sync(this);
						_la = _input.LA(1);
						while (_la==T__13 || _la==TAB) {
							{
							{
							setState(542);
							space();
							}
							}
							setState(547);
							_errHandler.sync(this);
							_la = _input.LA(1);
						}
						setState(548);
						expression(4);
						}
						break;
					case 2:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(550);
						if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
						setState(554);
						_errHandler.sync(this);
						_la = _input.LA(1);
						while (_la==T__13 || _la==TAB) {
							{
							{
							setState(551);
							space();
							}
							}
							setState(556);
							_errHandler.sync(this);
							_la = _input.LA(1);
						}
						setState(557);
						addSubOperation();
						setState(561);
						_errHandler.sync(this);
						_la = _input.LA(1);
						while (_la==T__13 || _la==TAB) {
							{
							{
							setState(558);
							space();
							}
							}
							setState(563);
							_errHandler.sync(this);
							_la = _input.LA(1);
						}
						setState(564);
						expression(3);
						}
						break;
					}
					} 
				}
				setState(570);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,69,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class VectorContext extends ParserRuleContext {
		public List<NumberContext> number() {
			return getRuleContexts(NumberContext.class);
		}
		public NumberContext number(int i) {
			return getRuleContext(NumberContext.class,i);
		}
		public List<SpaceContext> space() {
			return getRuleContexts(SpaceContext.class);
		}
		public SpaceContext space(int i) {
			return getRuleContext(SpaceContext.class,i);
		}
		public VectorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_vector; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).enterVector(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).exitVector(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowDSLVisitor ) return ((ShowDSLVisitor<? extends T>)visitor).visitVector(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VectorContext vector() throws RecognitionException {
		VectorContext _localctx = new VectorContext(_ctx, getState());
		enterRule(_localctx, 36, RULE_vector);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(571);
			match(T__8);
			setState(575);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__13 || _la==TAB) {
				{
				{
				setState(572);
				space();
				}
				}
				setState(577);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(578);
			number();
			setState(582);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__13 || _la==TAB) {
				{
				{
				setState(579);
				space();
				}
				}
				setState(584);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(585);
			match(T__9);
			setState(589);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__13 || _la==TAB) {
				{
				{
				setState(586);
				space();
				}
				}
				setState(591);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(592);
			number();
			setState(596);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__13 || _la==TAB) {
				{
				{
				setState(593);
				space();
				}
				}
				setState(598);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(599);
			match(T__9);
			setState(603);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__13 || _la==TAB) {
				{
				{
				setState(600);
				space();
				}
				}
				setState(605);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(606);
			number();
			setState(610);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__13 || _la==TAB) {
				{
				{
				setState(607);
				space();
				}
				}
				setState(612);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(613);
			match(T__10);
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
	public static class VectorParamContext extends ParserRuleContext {
		public VectorContext vector() {
			return getRuleContext(VectorContext.class,0);
		}
		public IdContext id() {
			return getRuleContext(IdContext.class,0);
		}
		public VectorParamContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_vectorParam; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).enterVectorParam(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).exitVectorParam(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowDSLVisitor ) return ((ShowDSLVisitor<? extends T>)visitor).visitVectorParam(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VectorParamContext vectorParam() throws RecognitionException {
		VectorParamContext _localctx = new VectorParamContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_vectorParam);
		try {
			setState(617);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__8:
				enterOuterAlt(_localctx, 1);
				{
				setState(615);
				vector();
				}
				break;
			case T__11:
			case SUB:
			case INT:
			case LETTERS:
				enterOuterAlt(_localctx, 2);
				{
				setState(616);
				id();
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
	public static class BeforeBlockContext extends ParserRuleContext {
		public TerminalNode BEFORE() { return getToken(ShowDSLParser.BEFORE, 0); }
		public TerminalNode ENDBEFORE() { return getToken(ShowDSLParser.ENDBEFORE, 0); }
		public List<TerminalNode> NEWLINE() { return getTokens(ShowDSLParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ShowDSLParser.NEWLINE, i);
		}
		public List<BeforeElementContext> beforeElement() {
			return getRuleContexts(BeforeElementContext.class);
		}
		public BeforeElementContext beforeElement(int i) {
			return getRuleContext(BeforeElementContext.class,i);
		}
		public BeforeBlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_beforeBlock; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).enterBeforeBlock(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).exitBeforeBlock(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowDSLVisitor ) return ((ShowDSLVisitor<? extends T>)visitor).visitBeforeBlock(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BeforeBlockContext beforeBlock() throws RecognitionException {
		BeforeBlockContext _localctx = new BeforeBlockContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_beforeBlock);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(619);
			match(BEFORE);
			setState(623);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==NEWLINE) {
				{
				{
				setState(620);
				match(NEWLINE);
				}
				}
				setState(625);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(627); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(626);
				beforeElement();
				}
				}
				setState(629); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & 123282741547008L) != 0) );
			setState(634);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==NEWLINE) {
				{
				{
				setState(631);
				match(NEWLINE);
				}
				}
				setState(636);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(637);
			match(ENDBEFORE);
			setState(641);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==NEWLINE) {
				{
				{
				setState(638);
				match(NEWLINE);
				}
				}
				setState(643);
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
	public static class GroupBlockContext extends ParserRuleContext {
		public TerminalNode GROUP() { return getToken(ShowDSLParser.GROUP, 0); }
		public StatementBlockContext statementBlock() {
			return getRuleContext(StatementBlockContext.class,0);
		}
		public TerminalNode ENDGROUP() { return getToken(ShowDSLParser.ENDGROUP, 0); }
		public List<SpaceContext> space() {
			return getRuleContexts(SpaceContext.class);
		}
		public SpaceContext space(int i) {
			return getRuleContext(SpaceContext.class,i);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(ShowDSLParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ShowDSLParser.NEWLINE, i);
		}
		public GroupBlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_groupBlock; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).enterGroupBlock(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).exitGroupBlock(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowDSLVisitor ) return ((ShowDSLVisitor<? extends T>)visitor).visitGroupBlock(this);
			else return visitor.visitChildren(this);
		}
	}

	public final GroupBlockContext groupBlock() throws RecognitionException {
		GroupBlockContext _localctx = new GroupBlockContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_groupBlock);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(647);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__13 || _la==TAB) {
				{
				{
				setState(644);
				space();
				}
				}
				setState(649);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(650);
			match(GROUP);
			setState(654);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==NEWLINE) {
				{
				{
				setState(651);
				match(NEWLINE);
				}
				}
				setState(656);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(657);
			statementBlock();
			setState(661);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==NEWLINE) {
				{
				{
				setState(658);
				match(NEWLINE);
				}
				}
				setState(663);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(667);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__13 || _la==TAB) {
				{
				{
				setState(664);
				space();
				}
				}
				setState(669);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(670);
			match(ENDGROUP);
			setState(674);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,85,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(671);
					match(NEWLINE);
					}
					} 
				}
				setState(676);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,85,_ctx);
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
	public static class AfterBlockContext extends ParserRuleContext {
		public TerminalNode AFTER() { return getToken(ShowDSLParser.AFTER, 0); }
		public TerminalNode ENDAFTER() { return getToken(ShowDSLParser.ENDAFTER, 0); }
		public List<TerminalNode> NEWLINE() { return getTokens(ShowDSLParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ShowDSLParser.NEWLINE, i);
		}
		public List<AfterElementContext> afterElement() {
			return getRuleContexts(AfterElementContext.class);
		}
		public AfterElementContext afterElement(int i) {
			return getRuleContext(AfterElementContext.class,i);
		}
		public AfterBlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_afterBlock; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).enterAfterBlock(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).exitAfterBlock(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowDSLVisitor ) return ((ShowDSLVisitor<? extends T>)visitor).visitAfterBlock(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AfterBlockContext afterBlock() throws RecognitionException {
		AfterBlockContext _localctx = new AfterBlockContext(_ctx, getState());
		enterRule(_localctx, 44, RULE_afterBlock);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(677);
			match(AFTER);
			setState(681);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==NEWLINE) {
				{
				{
				setState(678);
				match(NEWLINE);
				}
				}
				setState(683);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(685); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(684);
				afterElement();
				}
				}
				setState(687); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & 123282741547008L) != 0) );
			setState(692);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==NEWLINE) {
				{
				{
				setState(689);
				match(NEWLINE);
				}
				}
				setState(694);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(695);
			match(ENDAFTER);
			setState(699);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,89,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(696);
					match(NEWLINE);
					}
					} 
				}
				setState(701);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,89,_ctx);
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
	public static class ExecutionBlockContext extends ParserRuleContext {
		public List<ExecutionElementContext> executionElement() {
			return getRuleContexts(ExecutionElementContext.class);
		}
		public ExecutionElementContext executionElement(int i) {
			return getRuleContext(ExecutionElementContext.class,i);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(ShowDSLParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ShowDSLParser.NEWLINE, i);
		}
		public ExecutionBlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_executionBlock; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).enterExecutionBlock(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).exitExecutionBlock(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowDSLVisitor ) return ((ShowDSLVisitor<? extends T>)visitor).visitExecutionBlock(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExecutionBlockContext executionBlock() throws RecognitionException {
		ExecutionBlockContext _localctx = new ExecutionBlockContext(_ctx, getState());
		enterRule(_localctx, 46, RULE_executionBlock);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(703); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(702);
				executionElement();
				}
				}
				setState(705); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & 123282775101440L) != 0) );
			setState(710);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,91,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(707);
					match(NEWLINE);
					}
					} 
				}
				setState(712);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,91,_ctx);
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
	public static class ExecutionElementContext extends ParserRuleContext {
		public StatementContext statement() {
			return getRuleContext(StatementContext.class,0);
		}
		public PauseContext pause() {
			return getRuleContext(PauseContext.class,0);
		}
		public GroupBlockContext groupBlock() {
			return getRuleContext(GroupBlockContext.class,0);
		}
		public ExecutionElementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_executionElement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).enterExecutionElement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).exitExecutionElement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowDSLVisitor ) return ((ShowDSLVisitor<? extends T>)visitor).visitExecutionElement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExecutionElementContext executionElement() throws RecognitionException {
		ExecutionElementContext _localctx = new ExecutionElementContext(_ctx, getState());
		enterRule(_localctx, 48, RULE_executionElement);
		try {
			setState(716);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__11:
			case SUB:
			case INT:
			case LETTERS:
				enterOuterAlt(_localctx, 1);
				{
				setState(713);
				statement();
				}
				break;
			case PAUSE:
				enterOuterAlt(_localctx, 2);
				{
				setState(714);
				pause();
				}
				break;
			case T__13:
			case GROUP:
			case TAB:
				enterOuterAlt(_localctx, 3);
				{
				setState(715);
				groupBlock();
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
	public static class BeforeElementContext extends ParserRuleContext {
		public StatementContext statement() {
			return getRuleContext(StatementContext.class,0);
		}
		public GroupBlockContext groupBlock() {
			return getRuleContext(GroupBlockContext.class,0);
		}
		public List<SpaceContext> space() {
			return getRuleContexts(SpaceContext.class);
		}
		public SpaceContext space(int i) {
			return getRuleContext(SpaceContext.class,i);
		}
		public BeforeElementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_beforeElement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).enterBeforeElement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).exitBeforeElement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowDSLVisitor ) return ((ShowDSLVisitor<? extends T>)visitor).visitBeforeElement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BeforeElementContext beforeElement() throws RecognitionException {
		BeforeElementContext _localctx = new BeforeElementContext(_ctx, getState());
		enterRule(_localctx, 50, RULE_beforeElement);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(721);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,93,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(718);
					space();
					}
					} 
				}
				setState(723);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,93,_ctx);
			}
			setState(726);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__11:
			case SUB:
			case INT:
			case LETTERS:
				{
				setState(724);
				statement();
				}
				break;
			case T__13:
			case GROUP:
			case TAB:
				{
				setState(725);
				groupBlock();
				}
				break;
			default:
				throw new NoViableAltException(this);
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
	public static class AfterElementContext extends ParserRuleContext {
		public StatementContext statement() {
			return getRuleContext(StatementContext.class,0);
		}
		public GroupBlockContext groupBlock() {
			return getRuleContext(GroupBlockContext.class,0);
		}
		public List<SpaceContext> space() {
			return getRuleContexts(SpaceContext.class);
		}
		public SpaceContext space(int i) {
			return getRuleContext(SpaceContext.class,i);
		}
		public AfterElementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_afterElement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).enterAfterElement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).exitAfterElement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowDSLVisitor ) return ((ShowDSLVisitor<? extends T>)visitor).visitAfterElement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AfterElementContext afterElement() throws RecognitionException {
		AfterElementContext _localctx = new AfterElementContext(_ctx, getState());
		enterRule(_localctx, 52, RULE_afterElement);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(731);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,95,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(728);
					space();
					}
					} 
				}
				setState(733);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,95,_ctx);
			}
			setState(736);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__11:
			case SUB:
			case INT:
			case LETTERS:
				{
				setState(734);
				statement();
				}
				break;
			case T__13:
			case GROUP:
			case TAB:
				{
				setState(735);
				groupBlock();
				}
				break;
			default:
				throw new NoViableAltException(this);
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
	public static class StatementBlockContext extends ParserRuleContext {
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(ShowDSLParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ShowDSLParser.NEWLINE, i);
		}
		public List<SpaceContext> space() {
			return getRuleContexts(SpaceContext.class);
		}
		public SpaceContext space(int i) {
			return getRuleContext(SpaceContext.class,i);
		}
		public StatementBlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statementBlock; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).enterStatementBlock(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).exitStatementBlock(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowDSLVisitor ) return ((ShowDSLVisitor<? extends T>)visitor).visitStatementBlock(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StatementBlockContext statementBlock() throws RecognitionException {
		StatementBlockContext _localctx = new StatementBlockContext(_ctx, getState());
		enterRule(_localctx, 54, RULE_statementBlock);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(745); 
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					{
					setState(741);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while (_la==T__13 || _la==TAB) {
						{
						{
						setState(738);
						space();
						}
						}
						setState(743);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					setState(744);
					statement();
					}
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(747); 
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,98,_ctx);
			} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
			setState(752);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,99,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(749);
					match(NEWLINE);
					}
					} 
				}
				setState(754);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,99,_ctx);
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
	public static class StatementContext extends ParserRuleContext {
		public IdContext id() {
			return getRuleContext(IdContext.class,0);
		}
		public MethodCallContext methodCall() {
			return getRuleContext(MethodCallContext.class,0);
		}
		public List<SpaceContext> space() {
			return getRuleContexts(SpaceContext.class);
		}
		public SpaceContext space(int i) {
			return getRuleContext(SpaceContext.class,i);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(ShowDSLParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ShowDSLParser.NEWLINE, i);
		}
		public StatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).enterStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).exitStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowDSLVisitor ) return ((ShowDSLVisitor<? extends T>)visitor).visitStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StatementContext statement() throws RecognitionException {
		StatementContext _localctx = new StatementContext(_ctx, getState());
		enterRule(_localctx, 56, RULE_statement);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(755);
			id();
			setState(756);
			match(T__6);
			setState(757);
			methodCall();
			setState(761);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__13 || _la==TAB) {
				{
				{
				setState(758);
				space();
				}
				}
				setState(763);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(764);
			match(T__2);
			setState(768);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,101,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(765);
					match(NEWLINE);
					}
					} 
				}
				setState(770);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,101,_ctx);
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
	public static class MethodCallContext extends ParserRuleContext {
		public TerminalNode LIGHTSON() { return getToken(ShowDSLParser.LIGHTSON, 0); }
		public ColorContext color() {
			return getRuleContext(ColorContext.class,0);
		}
		public List<SpaceContext> space() {
			return getRuleContexts(SpaceContext.class);
		}
		public SpaceContext space(int i) {
			return getRuleContext(SpaceContext.class,i);
		}
		public TerminalNode LIGHTSOFF() { return getToken(ShowDSLParser.LIGHTSOFF, 0); }
		public TerminalNode MOVE() { return getToken(ShowDSLParser.MOVE, 0); }
		public List<VectorParamContext> vectorParam() {
			return getRuleContexts(VectorParamContext.class);
		}
		public VectorParamContext vectorParam(int i) {
			return getRuleContext(VectorParamContext.class,i);
		}
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode MOVEPOS() { return getToken(ShowDSLParser.MOVEPOS, 0); }
		public TerminalNode ROTATE() { return getToken(ShowDSLParser.ROTATE, 0); }
		public MethodCallContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_methodCall; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).enterMethodCall(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).exitMethodCall(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowDSLVisitor ) return ((ShowDSLVisitor<? extends T>)visitor).visitMethodCall(this);
			else return visitor.visitChildren(this);
		}
	}

	public final MethodCallContext methodCall() throws RecognitionException {
		MethodCallContext _localctx = new MethodCallContext(_ctx, getState());
		enterRule(_localctx, 58, RULE_methodCall);
		int _la;
		try {
			setState(934);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case LIGHTSON:
				enterOuterAlt(_localctx, 1);
				{
				setState(771);
				match(LIGHTSON);
				setState(772);
				match(T__8);
				setState(776);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__13 || _la==TAB) {
					{
					{
					setState(773);
					space();
					}
					}
					setState(778);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(779);
				color();
				setState(783);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__13 || _la==TAB) {
					{
					{
					setState(780);
					space();
					}
					}
					setState(785);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(786);
				match(T__10);
				}
				break;
			case LIGHTSOFF:
				enterOuterAlt(_localctx, 2);
				{
				setState(788);
				match(LIGHTSOFF);
				setState(797);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==T__8) {
					{
					setState(789);
					match(T__8);
					setState(793);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while (_la==T__13 || _la==TAB) {
						{
						{
						setState(790);
						space();
						}
						}
						setState(795);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					setState(796);
					match(T__10);
					}
				}

				}
				break;
			case MOVE:
				enterOuterAlt(_localctx, 3);
				{
				setState(799);
				match(MOVE);
				setState(800);
				match(T__8);
				setState(804);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__13 || _la==TAB) {
					{
					{
					setState(801);
					space();
					}
					}
					setState(806);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(807);
				vectorParam();
				setState(811);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__13 || _la==TAB) {
					{
					{
					setState(808);
					space();
					}
					}
					setState(813);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(814);
				match(T__9);
				setState(818);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__13 || _la==TAB) {
					{
					{
					setState(815);
					space();
					}
					}
					setState(820);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(821);
				expression(0);
				setState(825);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__13 || _la==TAB) {
					{
					{
					setState(822);
					space();
					}
					}
					setState(827);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(828);
				match(T__9);
				setState(832);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__13 || _la==TAB) {
					{
					{
					setState(829);
					space();
					}
					}
					setState(834);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(835);
				expression(0);
				setState(839);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__13 || _la==TAB) {
					{
					{
					setState(836);
					space();
					}
					}
					setState(841);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(842);
				match(T__10);
				}
				break;
			case MOVEPOS:
				enterOuterAlt(_localctx, 4);
				{
				setState(844);
				match(MOVEPOS);
				setState(845);
				match(T__8);
				setState(849);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__13 || _la==TAB) {
					{
					{
					setState(846);
					space();
					}
					}
					setState(851);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(852);
				vectorParam();
				setState(856);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__13 || _la==TAB) {
					{
					{
					setState(853);
					space();
					}
					}
					setState(858);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(859);
				match(T__9);
				setState(863);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__13 || _la==TAB) {
					{
					{
					setState(860);
					space();
					}
					}
					setState(865);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(866);
				expression(0);
				setState(870);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__13 || _la==TAB) {
					{
					{
					setState(867);
					space();
					}
					}
					setState(872);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(873);
				match(T__10);
				}
				break;
			case ROTATE:
				enterOuterAlt(_localctx, 5);
				{
				setState(875);
				match(ROTATE);
				setState(876);
				match(T__8);
				setState(880);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__13 || _la==TAB) {
					{
					{
					setState(877);
					space();
					}
					}
					setState(882);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(883);
				vectorParam();
				setState(887);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__13 || _la==TAB) {
					{
					{
					setState(884);
					space();
					}
					}
					setState(889);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(890);
				match(T__9);
				setState(894);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__13 || _la==TAB) {
					{
					{
					setState(891);
					space();
					}
					}
					setState(896);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(897);
				vectorParam();
				setState(901);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__13 || _la==TAB) {
					{
					{
					setState(898);
					space();
					}
					}
					setState(903);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(904);
				match(T__9);
				setState(908);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__13 || _la==TAB) {
					{
					{
					setState(905);
					space();
					}
					}
					setState(910);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(911);
				expression(0);
				setState(915);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__13 || _la==TAB) {
					{
					{
					setState(912);
					space();
					}
					}
					setState(917);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(918);
				match(T__9);
				setState(922);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__13 || _la==TAB) {
					{
					{
					setState(919);
					space();
					}
					}
					setState(924);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(925);
				expression(0);
				setState(929);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__13 || _la==TAB) {
					{
					{
					setState(926);
					space();
					}
					}
					setState(931);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(932);
				match(T__10);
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
	public static class PauseContext extends ParserRuleContext {
		public TerminalNode PAUSE() { return getToken(ShowDSLParser.PAUSE, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public List<SpaceContext> space() {
			return getRuleContexts(SpaceContext.class);
		}
		public SpaceContext space(int i) {
			return getRuleContext(SpaceContext.class,i);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(ShowDSLParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ShowDSLParser.NEWLINE, i);
		}
		public PauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_pause; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).enterPause(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).exitPause(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowDSLVisitor ) return ((ShowDSLVisitor<? extends T>)visitor).visitPause(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PauseContext pause() throws RecognitionException {
		PauseContext _localctx = new PauseContext(_ctx, getState());
		enterRule(_localctx, 60, RULE_pause);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(936);
			match(PAUSE);
			setState(937);
			match(T__8);
			setState(941);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__13 || _la==TAB) {
				{
				{
				setState(938);
				space();
				}
				}
				setState(943);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(944);
			expression(0);
			setState(948);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__13 || _la==TAB) {
				{
				{
				setState(945);
				space();
				}
				}
				setState(950);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(951);
			match(T__10);
			setState(955);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__13 || _la==TAB) {
				{
				{
				setState(952);
				space();
				}
				}
				setState(957);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(958);
			match(T__2);
			setState(962);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,128,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(959);
					match(NEWLINE);
					}
					} 
				}
				setState(964);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,128,_ctx);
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
	public static class ColorContext extends ParserRuleContext {
		public TerminalNode RED() { return getToken(ShowDSLParser.RED, 0); }
		public TerminalNode GREEN() { return getToken(ShowDSLParser.GREEN, 0); }
		public TerminalNode YELLOW() { return getToken(ShowDSLParser.YELLOW, 0); }
		public ColorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_color; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).enterColor(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).exitColor(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowDSLVisitor ) return ((ShowDSLVisitor<? extends T>)visitor).visitColor(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ColorContext color() throws RecognitionException {
		ColorContext _localctx = new ColorContext(_ctx, getState());
		enterRule(_localctx, 62, RULE_color);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(965);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 469762048L) != 0)) ) {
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
	public static class DivMulOperationContext extends ParserRuleContext {
		public TerminalNode DIV() { return getToken(ShowDSLParser.DIV, 0); }
		public TerminalNode MUL() { return getToken(ShowDSLParser.MUL, 0); }
		public DivMulOperationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_divMulOperation; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).enterDivMulOperation(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).exitDivMulOperation(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowDSLVisitor ) return ((ShowDSLVisitor<? extends T>)visitor).visitDivMulOperation(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DivMulOperationContext divMulOperation() throws RecognitionException {
		DivMulOperationContext _localctx = new DivMulOperationContext(_ctx, getState());
		enterRule(_localctx, 64, RULE_divMulOperation);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(967);
			_la = _input.LA(1);
			if ( !(_la==MUL || _la==DIV) ) {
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
	public static class AddSubOperationContext extends ParserRuleContext {
		public TerminalNode ADD() { return getToken(ShowDSLParser.ADD, 0); }
		public TerminalNode SUB() { return getToken(ShowDSLParser.SUB, 0); }
		public AddSubOperationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_addSubOperation; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).enterAddSubOperation(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).exitAddSubOperation(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowDSLVisitor ) return ((ShowDSLVisitor<? extends T>)visitor).visitAddSubOperation(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AddSubOperationContext addSubOperation() throws RecognitionException {
		AddSubOperationContext _localctx = new AddSubOperationContext(_ctx, getState());
		enterRule(_localctx, 66, RULE_addSubOperation);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(969);
			_la = _input.LA(1);
			if ( !(_la==ADD || _la==SUB) ) {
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
	public static class IdContext extends ParserRuleContext {
		public List<TerminalNode> INT() { return getTokens(ShowDSLParser.INT); }
		public TerminalNode INT(int i) {
			return getToken(ShowDSLParser.INT, i);
		}
		public List<TerminalNode> SUB() { return getTokens(ShowDSLParser.SUB); }
		public TerminalNode SUB(int i) {
			return getToken(ShowDSLParser.SUB, i);
		}
		public List<TerminalNode> LETTERS() { return getTokens(ShowDSLParser.LETTERS); }
		public TerminalNode LETTERS(int i) {
			return getToken(ShowDSLParser.LETTERS, i);
		}
		public IdContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_id; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).enterId(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).exitId(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowDSLVisitor ) return ((ShowDSLVisitor<? extends T>)visitor).visitId(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IdContext id() throws RecognitionException {
		IdContext _localctx = new IdContext(_ctx, getState());
		enterRule(_localctx, 68, RULE_id);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(972); 
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					{
					setState(971);
					_la = _input.LA(1);
					if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 52776558399488L) != 0)) ) {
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
				setState(974); 
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,129,_ctx);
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

	@SuppressWarnings("CheckReturnValue")
	public static class NumberContext extends ParserRuleContext {
		public List<TerminalNode> INT() { return getTokens(ShowDSLParser.INT); }
		public TerminalNode INT(int i) {
			return getToken(ShowDSLParser.INT, i);
		}
		public TerminalNode SUB() { return getToken(ShowDSLParser.SUB, 0); }
		public NumberContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_number; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).enterNumber(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).exitNumber(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowDSLVisitor ) return ((ShowDSLVisitor<? extends T>)visitor).visitNumber(this);
			else return visitor.visitChildren(this);
		}
	}

	public final NumberContext number() throws RecognitionException {
		NumberContext _localctx = new NumberContext(_ctx, getState());
		enterRule(_localctx, 70, RULE_number);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(985);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case SUB:
			case INT:
				{
				{
				setState(977);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==SUB) {
					{
					setState(976);
					match(SUB);
					}
				}

				setState(979);
				match(INT);
				setState(982);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,131,_ctx) ) {
				case 1:
					{
					setState(980);
					match(T__6);
					setState(981);
					match(INT);
					}
					break;
				}
				}
				}
				break;
			case T__12:
				{
				setState(984);
				match(T__12);
				}
				break;
			default:
				throw new NoViableAltException(this);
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
	public static class SpaceContext extends ParserRuleContext {
		public TerminalNode TAB() { return getToken(ShowDSLParser.TAB, 0); }
		public SpaceContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_space; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).enterSpace(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowDSLListener ) ((ShowDSLListener)listener).exitSpace(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowDSLVisitor ) return ((ShowDSLVisitor<? extends T>)visitor).visitSpace(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SpaceContext space() throws RecognitionException {
		SpaceContext _localctx = new SpaceContext(_ctx, getState());
		enterRule(_localctx, 72, RULE_space);
		try {
			setState(989);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__13:
				enterOuterAlt(_localctx, 1);
				{
				{
				setState(987);
				match(T__13);
				}
				}
				break;
			case TAB:
				enterOuterAlt(_localctx, 2);
				{
				setState(988);
				match(TAB);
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

	public boolean sempred(RuleContext _localctx, int ruleIndex, int predIndex) {
		switch (ruleIndex) {
		case 17:
			return expression_sempred((ExpressionContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean expression_sempred(ExpressionContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return precpred(_ctx, 3);
		case 1:
			return precpred(_ctx, 2);
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u00010\u03e0\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f"+
		"\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007\u0012"+
		"\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0002\u0015\u0007\u0015"+
		"\u0002\u0016\u0007\u0016\u0002\u0017\u0007\u0017\u0002\u0018\u0007\u0018"+
		"\u0002\u0019\u0007\u0019\u0002\u001a\u0007\u001a\u0002\u001b\u0007\u001b"+
		"\u0002\u001c\u0007\u001c\u0002\u001d\u0007\u001d\u0002\u001e\u0007\u001e"+
		"\u0002\u001f\u0007\u001f\u0002 \u0007 \u0002!\u0007!\u0002\"\u0007\"\u0002"+
		"#\u0007#\u0002$\u0007$\u0001\u0000\u0001\u0000\u0004\u0000M\b\u0000\u000b"+
		"\u0000\f\u0000N\u0001\u0000\u0004\u0000R\b\u0000\u000b\u0000\f\u0000S"+
		"\u0001\u0000\u0005\u0000W\b\u0000\n\u0000\f\u0000Z\t\u0000\u0001\u0000"+
		"\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0003\u0001"+
		"b\b\u0001\u0001\u0002\u0004\u0002e\b\u0002\u000b\u0002\f\u0002f\u0001"+
		"\u0002\u0001\u0002\u0004\u0002k\b\u0002\u000b\u0002\f\u0002l\u0001\u0002"+
		"\u0001\u0002\u0005\u0002q\b\u0002\n\u0002\f\u0002t\t\u0002\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0003\u0003{\b\u0003"+
		"\u0001\u0004\u0001\u0004\u0001\u0005\u0001\u0005\u0004\u0005\u0081\b\u0005"+
		"\u000b\u0005\f\u0005\u0082\u0001\u0005\u0003\u0005\u0086\b\u0005\u0001"+
		"\u0005\u0001\u0005\u0003\u0005\u008a\b\u0005\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0005\u0006\u008f\b\u0006\n\u0006\f\u0006\u0092\t\u0006\u0001\u0006"+
		"\u0001\u0006\u0005\u0006\u0096\b\u0006\n\u0006\f\u0006\u0099\t\u0006\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0005\u0007\u009e\b\u0007\n\u0007\f\u0007"+
		"\u00a1\t\u0007\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b"+
		"\u0001\b\u0003\b\u00ab\b\b\u0001\t\u0001\t\u0001\t\u0001\t\u0005\t\u00b1"+
		"\b\t\n\t\f\t\u00b4\t\t\u0001\t\u0001\t\u0005\t\u00b8\b\t\n\t\f\t\u00bb"+
		"\t\t\u0001\n\u0001\n\u0001\n\u0001\n\u0005\n\u00c1\b\n\n\n\f\n\u00c4\t"+
		"\n\u0001\n\u0001\n\u0005\n\u00c8\b\n\n\n\f\n\u00cb\t\n\u0001\n\u0001\n"+
		"\u0005\n\u00cf\b\n\n\n\f\n\u00d2\t\n\u0001\n\u0001\n\u0005\n\u00d6\b\n"+
		"\n\n\f\n\u00d9\t\n\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0005"+
		"\u000b\u00df\b\u000b\n\u000b\f\u000b\u00e2\t\u000b\u0001\u000b\u0001\u000b"+
		"\u0005\u000b\u00e6\b\u000b\n\u000b\f\u000b\u00e9\t\u000b\u0001\u000b\u0001"+
		"\u000b\u0005\u000b\u00ed\b\u000b\n\u000b\f\u000b\u00f0\t\u000b\u0001\u000b"+
		"\u0001\u000b\u0005\u000b\u00f4\b\u000b\n\u000b\f\u000b\u00f7\t\u000b\u0001"+
		"\f\u0001\f\u0001\f\u0001\f\u0005\f\u00fd\b\f\n\f\f\f\u0100\t\f\u0001\f"+
		"\u0001\f\u0005\f\u0104\b\f\n\f\f\f\u0107\t\f\u0001\f\u0001\f\u0005\f\u010b"+
		"\b\f\n\f\f\f\u010e\t\f\u0001\f\u0001\f\u0005\f\u0112\b\f\n\f\f\f\u0115"+
		"\t\f\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0005\r\u011c\b\r\n\r\f\r"+
		"\u011f\t\r\u0001\r\u0001\r\u0005\r\u0123\b\r\n\r\f\r\u0126\t\r\u0001\r"+
		"\u0001\r\u0005\r\u012a\b\r\n\r\f\r\u012d\t\r\u0001\r\u0001\r\u0005\r\u0131"+
		"\b\r\n\r\f\r\u0134\t\r\u0001\r\u0001\r\u0005\r\u0138\b\r\n\r\f\r\u013b"+
		"\t\r\u0001\r\u0001\r\u0005\r\u013f\b\r\n\r\f\r\u0142\t\r\u0001\r\u0001"+
		"\r\u0005\r\u0146\b\r\n\r\f\r\u0149\t\r\u0001\r\u0001\r\u0005\r\u014d\b"+
		"\r\n\r\f\r\u0150\t\r\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001"+
		"\u000e\u0005\u000e\u0157\b\u000e\n\u000e\f\u000e\u015a\t\u000e\u0001\u000e"+
		"\u0001\u000e\u0005\u000e\u015e\b\u000e\n\u000e\f\u000e\u0161\t\u000e\u0001"+
		"\u000e\u0001\u000e\u0005\u000e\u0165\b\u000e\n\u000e\f\u000e\u0168\t\u000e"+
		"\u0001\u000e\u0001\u000e\u0005\u000e\u016c\b\u000e\n\u000e\f\u000e\u016f"+
		"\t\u000e\u0001\u000e\u0001\u000e\u0005\u000e\u0173\b\u000e\n\u000e\f\u000e"+
		"\u0176\t\u000e\u0001\u000e\u0001\u000e\u0005\u000e\u017a\b\u000e\n\u000e"+
		"\f\u000e\u017d\t\u000e\u0001\u000e\u0001\u000e\u0005\u000e\u0181\b\u000e"+
		"\n\u000e\f\u000e\u0184\t\u000e\u0001\u000e\u0001\u000e\u0005\u000e\u0188"+
		"\b\u000e\n\u000e\f\u000e\u018b\t\u000e\u0001\u000e\u0001\u000e\u0005\u000e"+
		"\u018f\b\u000e\n\u000e\f\u000e\u0192\t\u000e\u0001\u000e\u0001\u000e\u0005"+
		"\u000e\u0196\b\u000e\n\u000e\f\u000e\u0199\t\u000e\u0001\u000f\u0001\u000f"+
		"\u0001\u000f\u0001\u000f\u0001\u000f\u0005\u000f\u01a0\b\u000f\n\u000f"+
		"\f\u000f\u01a3\t\u000f\u0001\u000f\u0001\u000f\u0005\u000f\u01a7\b\u000f"+
		"\n\u000f\f\u000f\u01aa\t\u000f\u0001\u000f\u0001\u000f\u0005\u000f\u01ae"+
		"\b\u000f\n\u000f\f\u000f\u01b1\t\u000f\u0001\u000f\u0001\u000f\u0005\u000f"+
		"\u01b5\b\u000f\n\u000f\f\u000f\u01b8\t\u000f\u0001\u000f\u0001\u000f\u0005"+
		"\u000f\u01bc\b\u000f\n\u000f\f\u000f\u01bf\t\u000f\u0001\u000f\u0001\u000f"+
		"\u0005\u000f\u01c3\b\u000f\n\u000f\f\u000f\u01c6\t\u000f\u0001\u000f\u0001"+
		"\u000f\u0005\u000f\u01ca\b\u000f\n\u000f\f\u000f\u01cd\t\u000f\u0001\u000f"+
		"\u0001\u000f\u0005\u000f\u01d1\b\u000f\n\u000f\f\u000f\u01d4\t\u000f\u0001"+
		"\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0005\u0010\u01db"+
		"\b\u0010\n\u0010\f\u0010\u01de\t\u0010\u0001\u0010\u0001\u0010\u0005\u0010"+
		"\u01e2\b\u0010\n\u0010\f\u0010\u01e5\t\u0010\u0001\u0010\u0001\u0010\u0005"+
		"\u0010\u01e9\b\u0010\n\u0010\f\u0010\u01ec\t\u0010\u0001\u0010\u0001\u0010"+
		"\u0005\u0010\u01f0\b\u0010\n\u0010\f\u0010\u01f3\t\u0010\u0001\u0010\u0001"+
		"\u0010\u0005\u0010\u01f7\b\u0010\n\u0010\f\u0010\u01fa\t\u0010\u0001\u0010"+
		"\u0001\u0010\u0005\u0010\u01fe\b\u0010\n\u0010\f\u0010\u0201\t\u0010\u0001"+
		"\u0010\u0001\u0010\u0005\u0010\u0205\b\u0010\n\u0010\f\u0010\u0208\t\u0010"+
		"\u0001\u0010\u0001\u0010\u0005\u0010\u020c\b\u0010\n\u0010\f\u0010\u020f"+
		"\t\u0010\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0003\u0011\u0215"+
		"\b\u0011\u0001\u0011\u0001\u0011\u0005\u0011\u0219\b\u0011\n\u0011\f\u0011"+
		"\u021c\t\u0011\u0001\u0011\u0001\u0011\u0005\u0011\u0220\b\u0011\n\u0011"+
		"\f\u0011\u0223\t\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011"+
		"\u0005\u0011\u0229\b\u0011\n\u0011\f\u0011\u022c\t\u0011\u0001\u0011\u0001"+
		"\u0011\u0005\u0011\u0230\b\u0011\n\u0011\f\u0011\u0233\t\u0011\u0001\u0011"+
		"\u0001\u0011\u0005\u0011\u0237\b\u0011\n\u0011\f\u0011\u023a\t\u0011\u0001"+
		"\u0012\u0001\u0012\u0005\u0012\u023e\b\u0012\n\u0012\f\u0012\u0241\t\u0012"+
		"\u0001\u0012\u0001\u0012\u0005\u0012\u0245\b\u0012\n\u0012\f\u0012\u0248"+
		"\t\u0012\u0001\u0012\u0001\u0012\u0005\u0012\u024c\b\u0012\n\u0012\f\u0012"+
		"\u024f\t\u0012\u0001\u0012\u0001\u0012\u0005\u0012\u0253\b\u0012\n\u0012"+
		"\f\u0012\u0256\t\u0012\u0001\u0012\u0001\u0012\u0005\u0012\u025a\b\u0012"+
		"\n\u0012\f\u0012\u025d\t\u0012\u0001\u0012\u0001\u0012\u0005\u0012\u0261"+
		"\b\u0012\n\u0012\f\u0012\u0264\t\u0012\u0001\u0012\u0001\u0012\u0001\u0013"+
		"\u0001\u0013\u0003\u0013\u026a\b\u0013\u0001\u0014\u0001\u0014\u0005\u0014"+
		"\u026e\b\u0014\n\u0014\f\u0014\u0271\t\u0014\u0001\u0014\u0004\u0014\u0274"+
		"\b\u0014\u000b\u0014\f\u0014\u0275\u0001\u0014\u0005\u0014\u0279\b\u0014"+
		"\n\u0014\f\u0014\u027c\t\u0014\u0001\u0014\u0001\u0014\u0005\u0014\u0280"+
		"\b\u0014\n\u0014\f\u0014\u0283\t\u0014\u0001\u0015\u0005\u0015\u0286\b"+
		"\u0015\n\u0015\f\u0015\u0289\t\u0015\u0001\u0015\u0001\u0015\u0005\u0015"+
		"\u028d\b\u0015\n\u0015\f\u0015\u0290\t\u0015\u0001\u0015\u0001\u0015\u0005"+
		"\u0015\u0294\b\u0015\n\u0015\f\u0015\u0297\t\u0015\u0001\u0015\u0005\u0015"+
		"\u029a\b\u0015\n\u0015\f\u0015\u029d\t\u0015\u0001\u0015\u0001\u0015\u0005"+
		"\u0015\u02a1\b\u0015\n\u0015\f\u0015\u02a4\t\u0015\u0001\u0016\u0001\u0016"+
		"\u0005\u0016\u02a8\b\u0016\n\u0016\f\u0016\u02ab\t\u0016\u0001\u0016\u0004"+
		"\u0016\u02ae\b\u0016\u000b\u0016\f\u0016\u02af\u0001\u0016\u0005\u0016"+
		"\u02b3\b\u0016\n\u0016\f\u0016\u02b6\t\u0016\u0001\u0016\u0001\u0016\u0005"+
		"\u0016\u02ba\b\u0016\n\u0016\f\u0016\u02bd\t\u0016\u0001\u0017\u0004\u0017"+
		"\u02c0\b\u0017\u000b\u0017\f\u0017\u02c1\u0001\u0017\u0005\u0017\u02c5"+
		"\b\u0017\n\u0017\f\u0017\u02c8\t\u0017\u0001\u0018\u0001\u0018\u0001\u0018"+
		"\u0003\u0018\u02cd\b\u0018\u0001\u0019\u0005\u0019\u02d0\b\u0019\n\u0019"+
		"\f\u0019\u02d3\t\u0019\u0001\u0019\u0001\u0019\u0003\u0019\u02d7\b\u0019"+
		"\u0001\u001a\u0005\u001a\u02da\b\u001a\n\u001a\f\u001a\u02dd\t\u001a\u0001"+
		"\u001a\u0001\u001a\u0003\u001a\u02e1\b\u001a\u0001\u001b\u0005\u001b\u02e4"+
		"\b\u001b\n\u001b\f\u001b\u02e7\t\u001b\u0001\u001b\u0004\u001b\u02ea\b"+
		"\u001b\u000b\u001b\f\u001b\u02eb\u0001\u001b\u0005\u001b\u02ef\b\u001b"+
		"\n\u001b\f\u001b\u02f2\t\u001b\u0001\u001c\u0001\u001c\u0001\u001c\u0001"+
		"\u001c\u0005\u001c\u02f8\b\u001c\n\u001c\f\u001c\u02fb\t\u001c\u0001\u001c"+
		"\u0001\u001c\u0005\u001c\u02ff\b\u001c\n\u001c\f\u001c\u0302\t\u001c\u0001"+
		"\u001d\u0001\u001d\u0001\u001d\u0005\u001d\u0307\b\u001d\n\u001d\f\u001d"+
		"\u030a\t\u001d\u0001\u001d\u0001\u001d\u0005\u001d\u030e\b\u001d\n\u001d"+
		"\f\u001d\u0311\t\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001d"+
		"\u0001\u001d\u0005\u001d\u0318\b\u001d\n\u001d\f\u001d\u031b\t\u001d\u0001"+
		"\u001d\u0003\u001d\u031e\b\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0005"+
		"\u001d\u0323\b\u001d\n\u001d\f\u001d\u0326\t\u001d\u0001\u001d\u0001\u001d"+
		"\u0005\u001d\u032a\b\u001d\n\u001d\f\u001d\u032d\t\u001d\u0001\u001d\u0001"+
		"\u001d\u0005\u001d\u0331\b\u001d\n\u001d\f\u001d\u0334\t\u001d\u0001\u001d"+
		"\u0001\u001d\u0005\u001d\u0338\b\u001d\n\u001d\f\u001d\u033b\t\u001d\u0001"+
		"\u001d\u0001\u001d\u0005\u001d\u033f\b\u001d\n\u001d\f\u001d\u0342\t\u001d"+
		"\u0001\u001d\u0001\u001d\u0005\u001d\u0346\b\u001d\n\u001d\f\u001d\u0349"+
		"\t\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0005"+
		"\u001d\u0350\b\u001d\n\u001d\f\u001d\u0353\t\u001d\u0001\u001d\u0001\u001d"+
		"\u0005\u001d\u0357\b\u001d\n\u001d\f\u001d\u035a\t\u001d\u0001\u001d\u0001"+
		"\u001d\u0005\u001d\u035e\b\u001d\n\u001d\f\u001d\u0361\t\u001d\u0001\u001d"+
		"\u0001\u001d\u0005\u001d\u0365\b\u001d\n\u001d\f\u001d\u0368\t\u001d\u0001"+
		"\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0005\u001d\u036f"+
		"\b\u001d\n\u001d\f\u001d\u0372\t\u001d\u0001\u001d\u0001\u001d\u0005\u001d"+
		"\u0376\b\u001d\n\u001d\f\u001d\u0379\t\u001d\u0001\u001d\u0001\u001d\u0005"+
		"\u001d\u037d\b\u001d\n\u001d\f\u001d\u0380\t\u001d\u0001\u001d\u0001\u001d"+
		"\u0005\u001d\u0384\b\u001d\n\u001d\f\u001d\u0387\t\u001d\u0001\u001d\u0001"+
		"\u001d\u0005\u001d\u038b\b\u001d\n\u001d\f\u001d\u038e\t\u001d\u0001\u001d"+
		"\u0001\u001d\u0005\u001d\u0392\b\u001d\n\u001d\f\u001d\u0395\t\u001d\u0001"+
		"\u001d\u0001\u001d\u0005\u001d\u0399\b\u001d\n\u001d\f\u001d\u039c\t\u001d"+
		"\u0001\u001d\u0001\u001d\u0005\u001d\u03a0\b\u001d\n\u001d\f\u001d\u03a3"+
		"\t\u001d\u0001\u001d\u0001\u001d\u0003\u001d\u03a7\b\u001d\u0001\u001e"+
		"\u0001\u001e\u0001\u001e\u0005\u001e\u03ac\b\u001e\n\u001e\f\u001e\u03af"+
		"\t\u001e\u0001\u001e\u0001\u001e\u0005\u001e\u03b3\b\u001e\n\u001e\f\u001e"+
		"\u03b6\t\u001e\u0001\u001e\u0001\u001e\u0005\u001e\u03ba\b\u001e\n\u001e"+
		"\f\u001e\u03bd\t\u001e\u0001\u001e\u0001\u001e\u0005\u001e\u03c1\b\u001e"+
		"\n\u001e\f\u001e\u03c4\t\u001e\u0001\u001f\u0001\u001f\u0001 \u0001 \u0001"+
		"!\u0001!\u0001\"\u0004\"\u03cd\b\"\u000b\"\f\"\u03ce\u0001#\u0003#\u03d2"+
		"\b#\u0001#\u0001#\u0001#\u0003#\u03d7\b#\u0001#\u0003#\u03da\b#\u0001"+
		"$\u0001$\u0003$\u03de\b$\u0001$\u0000\u0001\"%\u0000\u0002\u0004\u0006"+
		"\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018\u001a\u001c\u001e \"$&(*,."+
		"02468:<>@BDFH\u0000\u0005\u0001\u0000\u0002\u0003\u0001\u0000\u001a\u001c"+
		"\u0001\u0000\u000f\u0010\u0001\u0000\u0011\u0012\u0003\u0000\f\f\u0012"+
		"\u0012,-\u044b\u0000J\u0001\u0000\u0000\u0000\u0002]\u0001\u0000\u0000"+
		"\u0000\u0004d\u0001\u0000\u0000\u0000\u0006u\u0001\u0000\u0000\u0000\b"+
		"|\u0001\u0000\u0000\u0000\n~\u0001\u0000\u0000\u0000\f\u008b\u0001\u0000"+
		"\u0000\u0000\u000e\u009a\u0001\u0000\u0000\u0000\u0010\u00aa\u0001\u0000"+
		"\u0000\u0000\u0012\u00ac\u0001\u0000\u0000\u0000\u0014\u00bc\u0001\u0000"+
		"\u0000\u0000\u0016\u00da\u0001\u0000\u0000\u0000\u0018\u00f8\u0001\u0000"+
		"\u0000\u0000\u001a\u0116\u0001\u0000\u0000\u0000\u001c\u0151\u0001\u0000"+
		"\u0000\u0000\u001e\u019a\u0001\u0000\u0000\u0000 \u01d5\u0001\u0000\u0000"+
		"\u0000\"\u0214\u0001\u0000\u0000\u0000$\u023b\u0001\u0000\u0000\u0000"+
		"&\u0269\u0001\u0000\u0000\u0000(\u026b\u0001\u0000\u0000\u0000*\u0287"+
		"\u0001\u0000\u0000\u0000,\u02a5\u0001\u0000\u0000\u0000.\u02bf\u0001\u0000"+
		"\u0000\u00000\u02cc\u0001\u0000\u0000\u00002\u02d1\u0001\u0000\u0000\u0000"+
		"4\u02db\u0001\u0000\u0000\u00006\u02e9\u0001\u0000\u0000\u00008\u02f3"+
		"\u0001\u0000\u0000\u0000:\u03a6\u0001\u0000\u0000\u0000<\u03a8\u0001\u0000"+
		"\u0000\u0000>\u03c5\u0001\u0000\u0000\u0000@\u03c7\u0001\u0000\u0000\u0000"+
		"B\u03c9\u0001\u0000\u0000\u0000D\u03cc\u0001\u0000\u0000\u0000F\u03d9"+
		"\u0001\u0000\u0000\u0000H\u03dd\u0001\u0000\u0000\u0000JL\u0003\u0002"+
		"\u0001\u0000KM\u0005/\u0000\u0000LK\u0001\u0000\u0000\u0000MN\u0001\u0000"+
		"\u0000\u0000NL\u0001\u0000\u0000\u0000NO\u0001\u0000\u0000\u0000OQ\u0001"+
		"\u0000\u0000\u0000PR\u0003\u0004\u0002\u0000QP\u0001\u0000\u0000\u0000"+
		"RS\u0001\u0000\u0000\u0000SQ\u0001\u0000\u0000\u0000ST\u0001\u0000\u0000"+
		"\u0000TX\u0001\u0000\u0000\u0000UW\u0005/\u0000\u0000VU\u0001\u0000\u0000"+
		"\u0000WZ\u0001\u0000\u0000\u0000XV\u0001\u0000\u0000\u0000XY\u0001\u0000"+
		"\u0000\u0000Y[\u0001\u0000\u0000\u0000ZX\u0001\u0000\u0000\u0000[\\\u0005"+
		"\u0000\u0000\u0001\\\u0001\u0001\u0000\u0000\u0000]^\u0005+\u0000\u0000"+
		"^_\u0005\u0001\u0000\u0000_a\u0003D\"\u0000`b\u0007\u0000\u0000\u0000"+
		"a`\u0001\u0000\u0000\u0000ab\u0001\u0000\u0000\u0000b\u0003\u0001\u0000"+
		"\u0000\u0000ce\u0005/\u0000\u0000dc\u0001\u0000\u0000\u0000ef\u0001\u0000"+
		"\u0000\u0000fd\u0001\u0000\u0000\u0000fg\u0001\u0000\u0000\u0000gh\u0001"+
		"\u0000\u0000\u0000hj\u0003\u0006\u0003\u0000ik\u0005/\u0000\u0000ji\u0001"+
		"\u0000\u0000\u0000kl\u0001\u0000\u0000\u0000lj\u0001\u0000\u0000\u0000"+
		"lm\u0001\u0000\u0000\u0000mn\u0001\u0000\u0000\u0000nr\u0003\b\u0004\u0000"+
		"oq\u0005/\u0000\u0000po\u0001\u0000\u0000\u0000qt\u0001\u0000\u0000\u0000"+
		"rp\u0001\u0000\u0000\u0000rs\u0001\u0000\u0000\u0000s\u0005\u0001\u0000"+
		"\u0000\u0000tr\u0001\u0000\u0000\u0000uv\u0005\u0004\u0000\u0000vw\u0005"+
		",\u0000\u0000wx\u0005\u0005\u0000\u0000xz\u0003D\"\u0000y{\u0007\u0000"+
		"\u0000\u0000zy\u0001\u0000\u0000\u0000z{\u0001\u0000\u0000\u0000{\u0007"+
		"\u0001\u0000\u0000\u0000|}\u0003\n\u0005\u0000}\t\u0001\u0000\u0000\u0000"+
		"~\u0080\u0003\f\u0006\u0000\u007f\u0081\u0003\u0010\b\u0000\u0080\u007f"+
		"\u0001\u0000\u0000\u0000\u0081\u0082\u0001\u0000\u0000\u0000\u0082\u0080"+
		"\u0001\u0000\u0000\u0000\u0082\u0083\u0001\u0000\u0000\u0000\u0083\u0085"+
		"\u0001\u0000\u0000\u0000\u0084\u0086\u0003(\u0014\u0000\u0085\u0084\u0001"+
		"\u0000\u0000\u0000\u0085\u0086\u0001\u0000\u0000\u0000\u0086\u0087\u0001"+
		"\u0000\u0000\u0000\u0087\u0089\u0003.\u0017\u0000\u0088\u008a\u0003,\u0016"+
		"\u0000\u0089\u0088\u0001\u0000\u0000\u0000\u0089\u008a\u0001\u0000\u0000"+
		"\u0000\u008a\u000b\u0001\u0000\u0000\u0000\u008b\u008c\u0005\u0006\u0000"+
		"\u0000\u008c\u0090\u0003\u000e\u0007\u0000\u008d\u008f\u0003H$\u0000\u008e"+
		"\u008d\u0001\u0000\u0000\u0000\u008f\u0092\u0001\u0000\u0000\u0000\u0090"+
		"\u008e\u0001\u0000\u0000\u0000\u0090\u0091\u0001\u0000\u0000\u0000\u0091"+
		"\u0093\u0001\u0000\u0000\u0000\u0092\u0090\u0001\u0000\u0000\u0000\u0093"+
		"\u0097\u0005\u0003\u0000\u0000\u0094\u0096\u0005/\u0000\u0000\u0095\u0094"+
		"\u0001\u0000\u0000\u0000\u0096\u0099\u0001\u0000\u0000\u0000\u0097\u0095"+
		"\u0001\u0000\u0000\u0000\u0097\u0098\u0001\u0000\u0000\u0000\u0098\r\u0001"+
		"\u0000\u0000\u0000\u0099\u0097\u0001\u0000\u0000\u0000\u009a\u009f\u0003"+
		"F#\u0000\u009b\u009c\u0005\u0007\u0000\u0000\u009c\u009e\u0005,\u0000"+
		"\u0000\u009d\u009b\u0001\u0000\u0000\u0000\u009e\u00a1\u0001\u0000\u0000"+
		"\u0000\u009f\u009d\u0001\u0000\u0000\u0000\u009f\u00a0\u0001\u0000\u0000"+
		"\u0000\u00a0\u000f\u0001\u0000\u0000\u0000\u00a1\u009f\u0001\u0000\u0000"+
		"\u0000\u00a2\u00ab\u0003\u0012\t\u0000\u00a3\u00ab\u0003\u0014\n\u0000"+
		"\u00a4\u00ab\u0003\u0016\u000b\u0000\u00a5\u00ab\u0003\u0018\f\u0000\u00a6"+
		"\u00ab\u0003\u001a\r\u0000\u00a7\u00ab\u0003\u001c\u000e\u0000\u00a8\u00ab"+
		"\u0003\u001e\u000f\u0000\u00a9\u00ab\u0003 \u0010\u0000\u00aa\u00a2\u0001"+
		"\u0000\u0000\u0000\u00aa\u00a3\u0001\u0000\u0000\u0000\u00aa\u00a4\u0001"+
		"\u0000\u0000\u0000\u00aa\u00a5\u0001\u0000\u0000\u0000\u00aa\u00a6\u0001"+
		"\u0000\u0000\u0000\u00aa\u00a7\u0001\u0000\u0000\u0000\u00aa\u00a8\u0001"+
		"\u0000\u0000\u0000\u00aa\u00a9\u0001\u0000\u0000\u0000\u00ab\u0011\u0001"+
		"\u0000\u0000\u0000\u00ac\u00ad\u0005#\u0000\u0000\u00ad\u00ae\u0003H$"+
		"\u0000\u00ae\u00b2\u0003D\"\u0000\u00af\u00b1\u0003H$\u0000\u00b0\u00af"+
		"\u0001\u0000\u0000\u0000\u00b1\u00b4\u0001\u0000\u0000\u0000\u00b2\u00b0"+
		"\u0001\u0000\u0000\u0000\u00b2\u00b3\u0001\u0000\u0000\u0000\u00b3\u00b5"+
		"\u0001\u0000\u0000\u0000\u00b4\u00b2\u0001\u0000\u0000\u0000\u00b5\u00b9"+
		"\u0005\u0003\u0000\u0000\u00b6\u00b8\u0005/\u0000\u0000\u00b7\u00b6\u0001"+
		"\u0000\u0000\u0000\u00b8\u00bb\u0001\u0000\u0000\u0000\u00b9\u00b7\u0001"+
		"\u0000\u0000\u0000\u00b9\u00ba\u0001\u0000\u0000\u0000\u00ba\u0013\u0001"+
		"\u0000\u0000\u0000\u00bb\u00b9\u0001\u0000\u0000\u0000\u00bc\u00bd\u0005"+
		"$\u0000\u0000\u00bd\u00be\u0003H$\u0000\u00be\u00c2\u0003D\"\u0000\u00bf"+
		"\u00c1\u0003H$\u0000\u00c0\u00bf\u0001\u0000\u0000\u0000\u00c1\u00c4\u0001"+
		"\u0000\u0000\u0000\u00c2\u00c0\u0001\u0000\u0000\u0000\u00c2\u00c3\u0001"+
		"\u0000\u0000\u0000\u00c3\u00c5\u0001\u0000\u0000\u0000\u00c4\u00c2\u0001"+
		"\u0000\u0000\u0000\u00c5\u00c9\u0005\b\u0000\u0000\u00c6\u00c8\u0003H"+
		"$\u0000\u00c7\u00c6\u0001\u0000\u0000\u0000\u00c8\u00cb\u0001\u0000\u0000"+
		"\u0000\u00c9\u00c7\u0001\u0000\u0000\u0000\u00c9\u00ca\u0001\u0000\u0000"+
		"\u0000\u00ca\u00cc\u0001\u0000\u0000\u0000\u00cb\u00c9\u0001\u0000\u0000"+
		"\u0000\u00cc\u00d0\u0003$\u0012\u0000\u00cd\u00cf\u0003H$\u0000\u00ce"+
		"\u00cd\u0001\u0000\u0000\u0000\u00cf\u00d2\u0001\u0000\u0000\u0000\u00d0"+
		"\u00ce\u0001\u0000\u0000\u0000\u00d0\u00d1\u0001\u0000\u0000\u0000\u00d1"+
		"\u00d3\u0001\u0000\u0000\u0000\u00d2\u00d0\u0001\u0000\u0000\u0000\u00d3"+
		"\u00d7\u0005\u0003\u0000\u0000\u00d4\u00d6\u0005/\u0000\u0000\u00d5\u00d4"+
		"\u0001\u0000\u0000\u0000\u00d6\u00d9\u0001\u0000\u0000\u0000\u00d7\u00d5"+
		"\u0001\u0000\u0000\u0000\u00d7\u00d8\u0001\u0000\u0000\u0000\u00d8\u0015"+
		"\u0001\u0000\u0000\u0000\u00d9\u00d7\u0001\u0000\u0000\u0000\u00da\u00db"+
		"\u0005\"\u0000\u0000\u00db\u00dc\u0003H$\u0000\u00dc\u00e0\u0003D\"\u0000"+
		"\u00dd\u00df\u0003H$\u0000\u00de\u00dd\u0001\u0000\u0000\u0000\u00df\u00e2"+
		"\u0001\u0000\u0000\u0000\u00e0\u00de\u0001\u0000\u0000\u0000\u00e0\u00e1"+
		"\u0001\u0000\u0000\u0000\u00e1\u00e3\u0001\u0000\u0000\u0000\u00e2\u00e0"+
		"\u0001\u0000\u0000\u0000\u00e3\u00e7\u0005\b\u0000\u0000\u00e4\u00e6\u0003"+
		"H$\u0000\u00e5\u00e4\u0001\u0000\u0000\u0000\u00e6\u00e9\u0001\u0000\u0000"+
		"\u0000\u00e7\u00e5\u0001\u0000\u0000\u0000\u00e7\u00e8\u0001\u0000\u0000"+
		"\u0000\u00e8\u00ea\u0001\u0000\u0000\u0000\u00e9\u00e7\u0001\u0000\u0000"+
		"\u0000\u00ea\u00ee\u0003\"\u0011\u0000\u00eb\u00ed\u0003H$\u0000\u00ec"+
		"\u00eb\u0001\u0000\u0000\u0000\u00ed\u00f0\u0001\u0000\u0000\u0000\u00ee"+
		"\u00ec\u0001\u0000\u0000\u0000\u00ee\u00ef\u0001\u0000\u0000\u0000\u00ef"+
		"\u00f1\u0001\u0000\u0000\u0000\u00f0\u00ee\u0001\u0000\u0000\u0000\u00f1"+
		"\u00f5\u0005\u0003\u0000\u0000\u00f2\u00f4\u0005/\u0000\u0000\u00f3\u00f2"+
		"\u0001\u0000\u0000\u0000\u00f4\u00f7\u0001\u0000\u0000\u0000\u00f5\u00f3"+
		"\u0001\u0000\u0000\u0000\u00f5\u00f6\u0001\u0000\u0000\u0000\u00f6\u0017"+
		"\u0001\u0000\u0000\u0000\u00f7\u00f5\u0001\u0000\u0000\u0000\u00f8\u00f9"+
		"\u0005!\u0000\u0000\u00f9\u00fa\u0003H$\u0000\u00fa\u00fe\u0003D\"\u0000"+
		"\u00fb\u00fd\u0003H$\u0000\u00fc\u00fb\u0001\u0000\u0000\u0000\u00fd\u0100"+
		"\u0001\u0000\u0000\u0000\u00fe\u00fc\u0001\u0000\u0000\u0000\u00fe\u00ff"+
		"\u0001\u0000\u0000\u0000\u00ff\u0101\u0001\u0000\u0000\u0000\u0100\u00fe"+
		"\u0001\u0000\u0000\u0000\u0101\u0105\u0005\b\u0000\u0000\u0102\u0104\u0003"+
		"H$\u0000\u0103\u0102\u0001\u0000\u0000\u0000\u0104\u0107\u0001\u0000\u0000"+
		"\u0000\u0105\u0103\u0001\u0000\u0000\u0000\u0105\u0106\u0001\u0000\u0000"+
		"\u0000\u0106\u0108\u0001\u0000\u0000\u0000\u0107\u0105\u0001\u0000\u0000"+
		"\u0000\u0108\u010c\u0003\"\u0011\u0000\u0109\u010b\u0003H$\u0000\u010a"+
		"\u0109\u0001\u0000\u0000\u0000\u010b\u010e\u0001\u0000\u0000\u0000\u010c"+
		"\u010a\u0001\u0000\u0000\u0000\u010c\u010d\u0001\u0000\u0000\u0000\u010d"+
		"\u010f\u0001\u0000\u0000\u0000\u010e\u010c\u0001\u0000\u0000\u0000\u010f"+
		"\u0113\u0005\u0003\u0000\u0000\u0110\u0112\u0005/\u0000\u0000\u0111\u0110"+
		"\u0001\u0000\u0000\u0000\u0112\u0115\u0001\u0000\u0000\u0000\u0113\u0111"+
		"\u0001\u0000\u0000\u0000\u0113\u0114\u0001\u0000\u0000\u0000\u0114\u0019"+
		"\u0001\u0000\u0000\u0000\u0115\u0113\u0001\u0000\u0000\u0000\u0116\u0117"+
		"\u0005\u001e\u0000\u0000\u0117\u0118\u0003H$\u0000\u0118\u0119\u0003D"+
		"\"\u0000\u0119\u011d\u0005\t\u0000\u0000\u011a\u011c\u0003H$\u0000\u011b"+
		"\u011a\u0001\u0000\u0000\u0000\u011c\u011f\u0001\u0000\u0000\u0000\u011d"+
		"\u011b\u0001\u0000\u0000\u0000\u011d\u011e\u0001\u0000\u0000\u0000\u011e"+
		"\u0120\u0001\u0000\u0000\u0000\u011f\u011d\u0001\u0000\u0000\u0000\u0120"+
		"\u0124\u0003&\u0013\u0000\u0121\u0123\u0003H$\u0000\u0122\u0121\u0001"+
		"\u0000\u0000\u0000\u0123\u0126\u0001\u0000\u0000\u0000\u0124\u0122\u0001"+
		"\u0000\u0000\u0000\u0124\u0125\u0001\u0000\u0000\u0000\u0125\u0127\u0001"+
		"\u0000\u0000\u0000\u0126\u0124\u0001\u0000\u0000\u0000\u0127\u012b\u0005"+
		"\n\u0000\u0000\u0128\u012a\u0003H$\u0000\u0129\u0128\u0001\u0000\u0000"+
		"\u0000\u012a\u012d\u0001\u0000\u0000\u0000\u012b\u0129\u0001\u0000\u0000"+
		"\u0000\u012b\u012c\u0001\u0000\u0000\u0000\u012c\u012e\u0001\u0000\u0000"+
		"\u0000\u012d\u012b\u0001\u0000\u0000\u0000\u012e\u0132\u0003\"\u0011\u0000"+
		"\u012f\u0131\u0003H$\u0000\u0130\u012f\u0001\u0000\u0000\u0000\u0131\u0134"+
		"\u0001\u0000\u0000\u0000\u0132\u0130\u0001\u0000\u0000\u0000\u0132\u0133"+
		"\u0001\u0000\u0000\u0000\u0133\u0135\u0001\u0000\u0000\u0000\u0134\u0132"+
		"\u0001\u0000\u0000\u0000\u0135\u0139\u0005\n\u0000\u0000\u0136\u0138\u0003"+
		"H$\u0000\u0137\u0136\u0001\u0000\u0000\u0000\u0138\u013b\u0001\u0000\u0000"+
		"\u0000\u0139\u0137\u0001\u0000\u0000\u0000\u0139\u013a\u0001\u0000\u0000"+
		"\u0000\u013a\u013c\u0001\u0000\u0000\u0000\u013b\u0139\u0001\u0000\u0000"+
		"\u0000\u013c\u0140\u0003D\"\u0000\u013d\u013f\u0003H$\u0000\u013e\u013d"+
		"\u0001\u0000\u0000\u0000\u013f\u0142\u0001\u0000\u0000\u0000\u0140\u013e"+
		"\u0001\u0000\u0000\u0000\u0140\u0141\u0001\u0000\u0000\u0000\u0141\u0143"+
		"\u0001\u0000\u0000\u0000\u0142\u0140\u0001\u0000\u0000\u0000\u0143\u0147"+
		"\u0005\u000b\u0000\u0000\u0144\u0146\u0003H$\u0000\u0145\u0144\u0001\u0000"+
		"\u0000\u0000\u0146\u0149\u0001\u0000\u0000\u0000\u0147\u0145\u0001\u0000"+
		"\u0000\u0000\u0147\u0148\u0001\u0000\u0000\u0000\u0148\u014a\u0001\u0000"+
		"\u0000\u0000\u0149\u0147\u0001\u0000\u0000\u0000\u014a\u014e\u0005\u0003"+
		"\u0000\u0000\u014b\u014d\u0005/\u0000\u0000\u014c\u014b\u0001\u0000\u0000"+
		"\u0000\u014d\u0150\u0001\u0000\u0000\u0000\u014e\u014c\u0001\u0000\u0000"+
		"\u0000\u014e\u014f\u0001\u0000\u0000\u0000\u014f\u001b\u0001\u0000\u0000"+
		"\u0000\u0150\u014e\u0001\u0000\u0000\u0000\u0151\u0152\u0005\u001f\u0000"+
		"\u0000\u0152\u0153\u0003H$\u0000\u0153\u0154\u0003D\"\u0000\u0154\u0158"+
		"\u0005\t\u0000\u0000\u0155\u0157\u0003H$\u0000\u0156\u0155\u0001\u0000"+
		"\u0000\u0000\u0157\u015a\u0001\u0000\u0000\u0000\u0158\u0156\u0001\u0000"+
		"\u0000\u0000\u0158\u0159\u0001\u0000\u0000\u0000\u0159\u015b\u0001\u0000"+
		"\u0000\u0000\u015a\u0158\u0001\u0000\u0000\u0000\u015b\u015f\u0003&\u0013"+
		"\u0000\u015c\u015e\u0003H$\u0000\u015d\u015c\u0001\u0000\u0000\u0000\u015e"+
		"\u0161\u0001\u0000\u0000\u0000\u015f\u015d\u0001\u0000\u0000\u0000\u015f"+
		"\u0160\u0001\u0000\u0000\u0000\u0160\u0162\u0001\u0000\u0000\u0000\u0161"+
		"\u015f\u0001\u0000\u0000\u0000\u0162\u0166\u0005\n\u0000\u0000\u0163\u0165"+
		"\u0003H$\u0000\u0164\u0163\u0001\u0000\u0000\u0000\u0165\u0168\u0001\u0000"+
		"\u0000\u0000\u0166\u0164\u0001\u0000\u0000\u0000\u0166\u0167\u0001\u0000"+
		"\u0000\u0000\u0167\u0169\u0001\u0000\u0000\u0000\u0168\u0166\u0001\u0000"+
		"\u0000\u0000\u0169\u016d\u0003\"\u0011\u0000\u016a\u016c\u0003H$\u0000"+
		"\u016b\u016a\u0001\u0000\u0000\u0000\u016c\u016f\u0001\u0000\u0000\u0000"+
		"\u016d\u016b\u0001\u0000\u0000\u0000\u016d\u016e\u0001\u0000\u0000\u0000"+
		"\u016e\u0170\u0001\u0000\u0000\u0000\u016f\u016d\u0001\u0000\u0000\u0000"+
		"\u0170\u0174\u0005\n\u0000\u0000\u0171\u0173\u0003H$\u0000\u0172\u0171"+
		"\u0001\u0000\u0000\u0000\u0173\u0176\u0001\u0000\u0000\u0000\u0174\u0172"+
		"\u0001\u0000\u0000\u0000\u0174\u0175\u0001\u0000\u0000\u0000\u0175\u0177"+
		"\u0001\u0000\u0000\u0000\u0176\u0174\u0001\u0000\u0000\u0000\u0177\u017b"+
		"\u0003\"\u0011\u0000\u0178\u017a\u0003H$\u0000\u0179\u0178\u0001\u0000"+
		"\u0000\u0000\u017a\u017d\u0001\u0000\u0000\u0000\u017b\u0179\u0001\u0000"+
		"\u0000\u0000\u017b\u017c\u0001\u0000\u0000\u0000\u017c\u017e\u0001\u0000"+
		"\u0000\u0000\u017d\u017b\u0001\u0000\u0000\u0000\u017e\u0182\u0005\n\u0000"+
		"\u0000\u017f\u0181\u0003H$\u0000\u0180\u017f\u0001\u0000\u0000\u0000\u0181"+
		"\u0184\u0001\u0000\u0000\u0000\u0182\u0180\u0001\u0000\u0000\u0000\u0182"+
		"\u0183\u0001\u0000\u0000\u0000\u0183\u0185\u0001\u0000\u0000\u0000\u0184"+
		"\u0182\u0001\u0000\u0000\u0000\u0185\u0189\u0003D\"\u0000\u0186\u0188"+
		"\u0003H$\u0000\u0187\u0186\u0001\u0000\u0000\u0000\u0188\u018b\u0001\u0000"+
		"\u0000\u0000\u0189\u0187\u0001\u0000\u0000\u0000\u0189\u018a\u0001\u0000"+
		"\u0000\u0000\u018a\u018c\u0001\u0000\u0000\u0000\u018b\u0189\u0001\u0000"+
		"\u0000\u0000\u018c\u0190\u0005\u000b\u0000\u0000\u018d\u018f\u0003H$\u0000"+
		"\u018e\u018d\u0001\u0000\u0000\u0000\u018f\u0192\u0001\u0000\u0000\u0000"+
		"\u0190\u018e\u0001\u0000\u0000\u0000\u0190\u0191\u0001\u0000\u0000\u0000"+
		"\u0191\u0193\u0001\u0000\u0000\u0000\u0192\u0190\u0001\u0000\u0000\u0000"+
		"\u0193\u0197\u0005\u0003\u0000\u0000\u0194\u0196\u0005/\u0000\u0000\u0195"+
		"\u0194\u0001\u0000\u0000\u0000\u0196\u0199\u0001\u0000\u0000\u0000\u0197"+
		"\u0195\u0001\u0000\u0000\u0000\u0197\u0198\u0001\u0000\u0000\u0000\u0198"+
		"\u001d\u0001\u0000\u0000\u0000\u0199\u0197\u0001\u0000\u0000\u0000\u019a"+
		"\u019b\u0005 \u0000\u0000\u019b\u019c\u0003H$\u0000\u019c\u019d\u0003"+
		"D\"\u0000\u019d\u01a1\u0005\t\u0000\u0000\u019e\u01a0\u0003H$\u0000\u019f"+
		"\u019e\u0001\u0000\u0000\u0000\u01a0\u01a3\u0001\u0000\u0000\u0000\u01a1"+
		"\u019f\u0001\u0000\u0000\u0000\u01a1\u01a2\u0001\u0000\u0000\u0000\u01a2"+
		"\u01a4\u0001\u0000\u0000\u0000\u01a3\u01a1\u0001\u0000\u0000\u0000\u01a4"+
		"\u01a8\u0003&\u0013\u0000\u01a5\u01a7\u0003H$\u0000\u01a6\u01a5\u0001"+
		"\u0000\u0000\u0000\u01a7\u01aa\u0001\u0000\u0000\u0000\u01a8\u01a6\u0001"+
		"\u0000\u0000\u0000\u01a8\u01a9\u0001\u0000\u0000\u0000\u01a9\u01ab\u0001"+
		"\u0000\u0000\u0000\u01aa\u01a8\u0001\u0000\u0000\u0000\u01ab\u01af\u0005"+
		"\n\u0000\u0000\u01ac\u01ae\u0003H$\u0000\u01ad\u01ac\u0001\u0000\u0000"+
		"\u0000\u01ae\u01b1\u0001\u0000\u0000\u0000\u01af\u01ad\u0001\u0000\u0000"+
		"\u0000\u01af\u01b0\u0001\u0000\u0000\u0000\u01b0\u01b2\u0001\u0000\u0000"+
		"\u0000\u01b1\u01af\u0001\u0000\u0000\u0000\u01b2\u01b6\u0003\"\u0011\u0000"+
		"\u01b3\u01b5\u0003H$\u0000\u01b4\u01b3\u0001\u0000\u0000\u0000\u01b5\u01b8"+
		"\u0001\u0000\u0000\u0000\u01b6\u01b4\u0001\u0000\u0000\u0000\u01b6\u01b7"+
		"\u0001\u0000\u0000\u0000\u01b7\u01b9\u0001\u0000\u0000\u0000\u01b8\u01b6"+
		"\u0001\u0000\u0000\u0000\u01b9\u01bd\u0005\n\u0000\u0000\u01ba\u01bc\u0003"+
		"H$\u0000\u01bb\u01ba\u0001\u0000\u0000\u0000\u01bc\u01bf\u0001\u0000\u0000"+
		"\u0000\u01bd\u01bb\u0001\u0000\u0000\u0000\u01bd\u01be\u0001\u0000\u0000"+
		"\u0000\u01be\u01c0\u0001\u0000\u0000\u0000\u01bf\u01bd\u0001\u0000\u0000"+
		"\u0000\u01c0\u01c4\u0003D\"\u0000\u01c1\u01c3\u0003H$\u0000\u01c2\u01c1"+
		"\u0001\u0000\u0000\u0000\u01c3\u01c6\u0001\u0000\u0000\u0000\u01c4\u01c2"+
		"\u0001\u0000\u0000\u0000\u01c4\u01c5\u0001\u0000\u0000\u0000\u01c5\u01c7"+
		"\u0001\u0000\u0000\u0000\u01c6\u01c4\u0001\u0000\u0000\u0000\u01c7\u01cb"+
		"\u0005\u000b\u0000\u0000\u01c8\u01ca\u0003H$\u0000\u01c9\u01c8\u0001\u0000"+
		"\u0000\u0000\u01ca\u01cd\u0001\u0000\u0000\u0000\u01cb\u01c9\u0001\u0000"+
		"\u0000\u0000\u01cb\u01cc\u0001\u0000\u0000\u0000\u01cc\u01ce\u0001\u0000"+
		"\u0000\u0000\u01cd\u01cb\u0001\u0000\u0000\u0000\u01ce\u01d2\u0005\u0003"+
		"\u0000\u0000\u01cf\u01d1\u0005/\u0000\u0000\u01d0\u01cf\u0001\u0000\u0000"+
		"\u0000\u01d1\u01d4\u0001\u0000\u0000\u0000\u01d2\u01d0\u0001\u0000\u0000"+
		"\u0000\u01d2\u01d3\u0001\u0000\u0000\u0000\u01d3\u001f\u0001\u0000\u0000"+
		"\u0000\u01d4\u01d2\u0001\u0000\u0000\u0000\u01d5\u01d6\u0005\u001d\u0000"+
		"\u0000\u01d6\u01d7\u0003H$\u0000\u01d7\u01d8\u0003D\"\u0000\u01d8\u01dc"+
		"\u0005\t\u0000\u0000\u01d9\u01db\u0003H$\u0000\u01da\u01d9\u0001\u0000"+
		"\u0000\u0000\u01db\u01de\u0001\u0000\u0000\u0000\u01dc\u01da\u0001\u0000"+
		"\u0000\u0000\u01dc\u01dd\u0001\u0000\u0000\u0000\u01dd\u01df\u0001\u0000"+
		"\u0000\u0000\u01de\u01dc\u0001\u0000\u0000\u0000\u01df\u01e3\u0003&\u0013"+
		"\u0000\u01e0\u01e2\u0003H$\u0000\u01e1\u01e0\u0001\u0000\u0000\u0000\u01e2"+
		"\u01e5\u0001\u0000\u0000\u0000\u01e3\u01e1\u0001\u0000\u0000\u0000\u01e3"+
		"\u01e4\u0001\u0000\u0000\u0000\u01e4\u01e6\u0001\u0000\u0000\u0000\u01e5"+
		"\u01e3\u0001\u0000\u0000\u0000\u01e6\u01ea\u0005\n\u0000\u0000\u01e7\u01e9"+
		"\u0003H$\u0000\u01e8\u01e7\u0001\u0000\u0000\u0000\u01e9\u01ec\u0001\u0000"+
		"\u0000\u0000\u01ea\u01e8\u0001\u0000\u0000\u0000\u01ea\u01eb\u0001\u0000"+
		"\u0000\u0000\u01eb\u01ed\u0001\u0000\u0000\u0000\u01ec\u01ea\u0001\u0000"+
		"\u0000\u0000\u01ed\u01f1\u0003\"\u0011\u0000\u01ee\u01f0\u0003H$\u0000"+
		"\u01ef\u01ee\u0001\u0000\u0000\u0000\u01f0\u01f3\u0001\u0000\u0000\u0000"+
		"\u01f1\u01ef\u0001\u0000\u0000\u0000\u01f1\u01f2\u0001\u0000\u0000\u0000"+
		"\u01f2\u01f4\u0001\u0000\u0000\u0000\u01f3\u01f1\u0001\u0000\u0000\u0000"+
		"\u01f4\u01f8\u0005\n\u0000\u0000\u01f5\u01f7\u0003H$\u0000\u01f6\u01f5"+
		"\u0001\u0000\u0000\u0000\u01f7\u01fa\u0001\u0000\u0000\u0000\u01f8\u01f6"+
		"\u0001\u0000\u0000\u0000\u01f8\u01f9\u0001\u0000\u0000\u0000\u01f9\u01fb"+
		"\u0001\u0000\u0000\u0000\u01fa\u01f8\u0001\u0000\u0000\u0000\u01fb\u01ff"+
		"\u0003D\"\u0000\u01fc\u01fe\u0003H$\u0000\u01fd\u01fc\u0001\u0000\u0000"+
		"\u0000\u01fe\u0201\u0001\u0000\u0000\u0000\u01ff\u01fd\u0001\u0000\u0000"+
		"\u0000\u01ff\u0200\u0001\u0000\u0000\u0000\u0200\u0202\u0001\u0000\u0000"+
		"\u0000\u0201\u01ff\u0001\u0000\u0000\u0000\u0202\u0206\u0005\u000b\u0000"+
		"\u0000\u0203\u0205\u0003H$\u0000\u0204\u0203\u0001\u0000\u0000\u0000\u0205"+
		"\u0208\u0001\u0000\u0000\u0000\u0206\u0204\u0001\u0000\u0000\u0000\u0206"+
		"\u0207\u0001\u0000\u0000\u0000\u0207\u0209\u0001\u0000\u0000\u0000\u0208"+
		"\u0206\u0001\u0000\u0000\u0000\u0209\u020d\u0005\u0003\u0000\u0000\u020a"+
		"\u020c\u0005/\u0000\u0000\u020b\u020a\u0001\u0000\u0000\u0000\u020c\u020f"+
		"\u0001\u0000\u0000\u0000\u020d\u020b\u0001\u0000\u0000\u0000\u020d\u020e"+
		"\u0001\u0000\u0000\u0000\u020e!\u0001\u0000\u0000\u0000\u020f\u020d\u0001"+
		"\u0000\u0000\u0000\u0210\u0211\u0006\u0011\uffff\uffff\u0000\u0211\u0215"+
		"\u0003F#\u0000\u0212\u0215\u0005\u0013\u0000\u0000\u0213\u0215\u0003D"+
		"\"\u0000\u0214\u0210\u0001\u0000\u0000\u0000\u0214\u0212\u0001\u0000\u0000"+
		"\u0000\u0214\u0213\u0001\u0000\u0000\u0000\u0215\u0238\u0001\u0000\u0000"+
		"\u0000\u0216\u021a\n\u0003\u0000\u0000\u0217\u0219\u0003H$\u0000\u0218"+
		"\u0217\u0001\u0000\u0000\u0000\u0219\u021c\u0001\u0000\u0000\u0000\u021a"+
		"\u0218\u0001\u0000\u0000\u0000\u021a\u021b\u0001\u0000\u0000\u0000\u021b"+
		"\u021d\u0001\u0000\u0000\u0000\u021c\u021a\u0001\u0000\u0000\u0000\u021d"+
		"\u0221\u0003@ \u0000\u021e\u0220\u0003H$\u0000\u021f\u021e\u0001\u0000"+
		"\u0000\u0000\u0220\u0223\u0001\u0000\u0000\u0000\u0221\u021f\u0001\u0000"+
		"\u0000\u0000\u0221\u0222\u0001\u0000\u0000\u0000\u0222\u0224\u0001\u0000"+
		"\u0000\u0000\u0223\u0221\u0001\u0000\u0000\u0000\u0224\u0225\u0003\"\u0011"+
		"\u0004\u0225\u0237\u0001\u0000\u0000\u0000\u0226\u022a\n\u0002\u0000\u0000"+
		"\u0227\u0229\u0003H$\u0000\u0228\u0227\u0001\u0000\u0000\u0000\u0229\u022c"+
		"\u0001\u0000\u0000\u0000\u022a\u0228\u0001\u0000\u0000\u0000\u022a\u022b"+
		"\u0001\u0000\u0000\u0000\u022b\u022d\u0001\u0000\u0000\u0000\u022c\u022a"+
		"\u0001\u0000\u0000\u0000\u022d\u0231\u0003B!\u0000\u022e\u0230\u0003H"+
		"$\u0000\u022f\u022e\u0001\u0000\u0000\u0000\u0230\u0233\u0001\u0000\u0000"+
		"\u0000\u0231\u022f\u0001\u0000\u0000\u0000\u0231\u0232\u0001\u0000\u0000"+
		"\u0000\u0232\u0234\u0001\u0000\u0000\u0000\u0233\u0231\u0001\u0000\u0000"+
		"\u0000\u0234\u0235\u0003\"\u0011\u0003\u0235\u0237\u0001\u0000\u0000\u0000"+
		"\u0236\u0216\u0001\u0000\u0000\u0000\u0236\u0226\u0001\u0000\u0000\u0000"+
		"\u0237\u023a\u0001\u0000\u0000\u0000\u0238\u0236\u0001\u0000\u0000\u0000"+
		"\u0238\u0239\u0001\u0000\u0000\u0000\u0239#\u0001\u0000\u0000\u0000\u023a"+
		"\u0238\u0001\u0000\u0000\u0000\u023b\u023f\u0005\t\u0000\u0000\u023c\u023e"+
		"\u0003H$\u0000\u023d\u023c\u0001\u0000\u0000\u0000\u023e\u0241\u0001\u0000"+
		"\u0000\u0000\u023f\u023d\u0001\u0000\u0000\u0000\u023f\u0240\u0001\u0000"+
		"\u0000\u0000\u0240\u0242\u0001\u0000\u0000\u0000\u0241\u023f\u0001\u0000"+
		"\u0000\u0000\u0242\u0246\u0003F#\u0000\u0243\u0245\u0003H$\u0000\u0244"+
		"\u0243\u0001\u0000\u0000\u0000\u0245\u0248\u0001\u0000\u0000\u0000\u0246"+
		"\u0244\u0001\u0000\u0000\u0000\u0246\u0247\u0001\u0000\u0000\u0000\u0247"+
		"\u0249\u0001\u0000\u0000\u0000\u0248\u0246\u0001\u0000\u0000\u0000\u0249"+
		"\u024d\u0005\n\u0000\u0000\u024a\u024c\u0003H$\u0000\u024b\u024a\u0001"+
		"\u0000\u0000\u0000\u024c\u024f\u0001\u0000\u0000\u0000\u024d\u024b\u0001"+
		"\u0000\u0000\u0000\u024d\u024e\u0001\u0000\u0000\u0000\u024e\u0250\u0001"+
		"\u0000\u0000\u0000\u024f\u024d\u0001\u0000\u0000\u0000\u0250\u0254\u0003"+
		"F#\u0000\u0251\u0253\u0003H$\u0000\u0252\u0251\u0001\u0000\u0000\u0000"+
		"\u0253\u0256\u0001\u0000\u0000\u0000\u0254\u0252\u0001\u0000\u0000\u0000"+
		"\u0254\u0255\u0001\u0000\u0000\u0000\u0255\u0257\u0001\u0000\u0000\u0000"+
		"\u0256\u0254\u0001\u0000\u0000\u0000\u0257\u025b\u0005\n\u0000\u0000\u0258"+
		"\u025a\u0003H$\u0000\u0259\u0258\u0001\u0000\u0000\u0000\u025a\u025d\u0001"+
		"\u0000\u0000\u0000\u025b\u0259\u0001\u0000\u0000\u0000\u025b\u025c\u0001"+
		"\u0000\u0000\u0000\u025c\u025e\u0001\u0000\u0000\u0000\u025d\u025b\u0001"+
		"\u0000\u0000\u0000\u025e\u0262\u0003F#\u0000\u025f\u0261\u0003H$\u0000"+
		"\u0260\u025f\u0001\u0000\u0000\u0000\u0261\u0264\u0001\u0000\u0000\u0000"+
		"\u0262\u0260\u0001\u0000\u0000\u0000\u0262\u0263\u0001\u0000\u0000\u0000"+
		"\u0263\u0265\u0001\u0000\u0000\u0000\u0264\u0262\u0001\u0000\u0000\u0000"+
		"\u0265\u0266\u0005\u000b\u0000\u0000\u0266%\u0001\u0000\u0000\u0000\u0267"+
		"\u026a\u0003$\u0012\u0000\u0268\u026a\u0003D\"\u0000\u0269\u0267\u0001"+
		"\u0000\u0000\u0000\u0269\u0268\u0001\u0000\u0000\u0000\u026a\'\u0001\u0000"+
		"\u0000\u0000\u026b\u026f\u0005\'\u0000\u0000\u026c\u026e\u0005/\u0000"+
		"\u0000\u026d\u026c\u0001\u0000\u0000\u0000\u026e\u0271\u0001\u0000\u0000"+
		"\u0000\u026f\u026d\u0001\u0000\u0000\u0000\u026f\u0270\u0001\u0000\u0000"+
		"\u0000\u0270\u0273\u0001\u0000\u0000\u0000\u0271\u026f\u0001\u0000\u0000"+
		"\u0000\u0272\u0274\u00032\u0019\u0000\u0273\u0272\u0001\u0000\u0000\u0000"+
		"\u0274\u0275\u0001\u0000\u0000\u0000\u0275\u0273\u0001\u0000\u0000\u0000"+
		"\u0275\u0276\u0001\u0000\u0000\u0000\u0276\u027a\u0001\u0000\u0000\u0000"+
		"\u0277\u0279\u0005/\u0000\u0000\u0278\u0277\u0001\u0000\u0000\u0000\u0279"+
		"\u027c\u0001\u0000\u0000\u0000\u027a\u0278\u0001\u0000\u0000\u0000\u027a"+
		"\u027b\u0001\u0000\u0000\u0000\u027b\u027d\u0001\u0000\u0000\u0000\u027c"+
		"\u027a\u0001\u0000\u0000\u0000\u027d\u0281\u0005(\u0000\u0000\u027e\u0280"+
		"\u0005/\u0000\u0000\u027f\u027e\u0001\u0000\u0000\u0000\u0280\u0283\u0001"+
		"\u0000\u0000\u0000\u0281\u027f\u0001\u0000\u0000\u0000\u0281\u0282\u0001"+
		"\u0000\u0000\u0000\u0282)\u0001\u0000\u0000\u0000\u0283\u0281\u0001\u0000"+
		"\u0000\u0000\u0284\u0286\u0003H$\u0000\u0285\u0284\u0001\u0000\u0000\u0000"+
		"\u0286\u0289\u0001\u0000\u0000\u0000\u0287\u0285\u0001\u0000\u0000\u0000"+
		"\u0287\u0288\u0001\u0000\u0000\u0000\u0288\u028a\u0001\u0000\u0000\u0000"+
		"\u0289\u0287\u0001\u0000\u0000\u0000\u028a\u028e\u0005%\u0000\u0000\u028b"+
		"\u028d\u0005/\u0000\u0000\u028c\u028b\u0001\u0000\u0000\u0000\u028d\u0290"+
		"\u0001\u0000\u0000\u0000\u028e\u028c\u0001\u0000\u0000\u0000\u028e\u028f"+
		"\u0001\u0000\u0000\u0000\u028f\u0291\u0001\u0000\u0000\u0000\u0290\u028e"+
		"\u0001\u0000\u0000\u0000\u0291\u0295\u00036\u001b\u0000\u0292\u0294\u0005"+
		"/\u0000\u0000\u0293\u0292\u0001\u0000\u0000\u0000\u0294\u0297\u0001\u0000"+
		"\u0000\u0000\u0295\u0293\u0001\u0000\u0000\u0000\u0295\u0296\u0001\u0000"+
		"\u0000\u0000\u0296\u029b\u0001\u0000\u0000\u0000\u0297\u0295\u0001\u0000"+
		"\u0000\u0000\u0298\u029a\u0003H$\u0000\u0299\u0298\u0001\u0000\u0000\u0000"+
		"\u029a\u029d\u0001\u0000\u0000\u0000\u029b\u0299\u0001\u0000\u0000\u0000"+
		"\u029b\u029c\u0001\u0000\u0000\u0000\u029c\u029e\u0001\u0000\u0000\u0000"+
		"\u029d\u029b\u0001\u0000\u0000\u0000\u029e\u02a2\u0005&\u0000\u0000\u029f"+
		"\u02a1\u0005/\u0000\u0000\u02a0\u029f\u0001\u0000\u0000\u0000\u02a1\u02a4"+
		"\u0001\u0000\u0000\u0000\u02a2\u02a0\u0001\u0000\u0000\u0000\u02a2\u02a3"+
		"\u0001\u0000\u0000\u0000\u02a3+\u0001\u0000\u0000\u0000\u02a4\u02a2\u0001"+
		"\u0000\u0000\u0000\u02a5\u02a9\u0005)\u0000\u0000\u02a6\u02a8\u0005/\u0000"+
		"\u0000\u02a7\u02a6\u0001\u0000\u0000\u0000\u02a8\u02ab\u0001\u0000\u0000"+
		"\u0000\u02a9\u02a7\u0001\u0000\u0000\u0000\u02a9\u02aa\u0001\u0000\u0000"+
		"\u0000\u02aa\u02ad\u0001\u0000\u0000\u0000\u02ab\u02a9\u0001\u0000\u0000"+
		"\u0000\u02ac\u02ae\u00034\u001a\u0000\u02ad\u02ac\u0001\u0000\u0000\u0000"+
		"\u02ae\u02af\u0001\u0000\u0000\u0000\u02af\u02ad\u0001\u0000\u0000\u0000"+
		"\u02af\u02b0\u0001\u0000\u0000\u0000\u02b0\u02b4\u0001\u0000\u0000\u0000"+
		"\u02b1\u02b3\u0005/\u0000\u0000\u02b2\u02b1\u0001\u0000\u0000\u0000\u02b3"+
		"\u02b6\u0001\u0000\u0000\u0000\u02b4\u02b2\u0001\u0000\u0000\u0000\u02b4"+
		"\u02b5\u0001\u0000\u0000\u0000\u02b5\u02b7\u0001\u0000\u0000\u0000\u02b6"+
		"\u02b4\u0001\u0000\u0000\u0000\u02b7\u02bb\u0005*\u0000\u0000\u02b8\u02ba"+
		"\u0005/\u0000\u0000\u02b9\u02b8\u0001\u0000\u0000\u0000\u02ba\u02bd\u0001"+
		"\u0000\u0000\u0000\u02bb\u02b9\u0001\u0000\u0000\u0000\u02bb\u02bc\u0001"+
		"\u0000\u0000\u0000\u02bc-\u0001\u0000\u0000\u0000\u02bd\u02bb\u0001\u0000"+
		"\u0000\u0000\u02be\u02c0\u00030\u0018\u0000\u02bf\u02be\u0001\u0000\u0000"+
		"\u0000\u02c0\u02c1\u0001\u0000\u0000\u0000\u02c1\u02bf\u0001\u0000\u0000"+
		"\u0000\u02c1\u02c2\u0001\u0000\u0000\u0000\u02c2\u02c6\u0001\u0000\u0000"+
		"\u0000\u02c3\u02c5\u0005/\u0000\u0000\u02c4\u02c3\u0001\u0000\u0000\u0000"+
		"\u02c5\u02c8\u0001\u0000\u0000\u0000\u02c6\u02c4\u0001\u0000\u0000\u0000"+
		"\u02c6\u02c7\u0001\u0000\u0000\u0000\u02c7/\u0001\u0000\u0000\u0000\u02c8"+
		"\u02c6\u0001\u0000\u0000\u0000\u02c9\u02cd\u00038\u001c\u0000\u02ca\u02cd"+
		"\u0003<\u001e\u0000\u02cb\u02cd\u0003*\u0015\u0000\u02cc\u02c9\u0001\u0000"+
		"\u0000\u0000\u02cc\u02ca\u0001\u0000\u0000\u0000\u02cc\u02cb\u0001\u0000"+
		"\u0000\u0000\u02cd1\u0001\u0000\u0000\u0000\u02ce\u02d0\u0003H$\u0000"+
		"\u02cf\u02ce\u0001\u0000\u0000\u0000\u02d0\u02d3\u0001\u0000\u0000\u0000"+
		"\u02d1\u02cf\u0001\u0000\u0000\u0000\u02d1\u02d2\u0001\u0000\u0000\u0000"+
		"\u02d2\u02d6\u0001\u0000\u0000\u0000\u02d3\u02d1\u0001\u0000\u0000\u0000"+
		"\u02d4\u02d7\u00038\u001c\u0000\u02d5\u02d7\u0003*\u0015\u0000\u02d6\u02d4"+
		"\u0001\u0000\u0000\u0000\u02d6\u02d5\u0001\u0000\u0000\u0000\u02d73\u0001"+
		"\u0000\u0000\u0000\u02d8\u02da\u0003H$\u0000\u02d9\u02d8\u0001\u0000\u0000"+
		"\u0000\u02da\u02dd\u0001\u0000\u0000\u0000\u02db\u02d9\u0001\u0000\u0000"+
		"\u0000\u02db\u02dc\u0001\u0000\u0000\u0000\u02dc\u02e0\u0001\u0000\u0000"+
		"\u0000\u02dd\u02db\u0001\u0000\u0000\u0000\u02de\u02e1\u00038\u001c\u0000"+
		"\u02df\u02e1\u0003*\u0015\u0000\u02e0\u02de\u0001\u0000\u0000\u0000\u02e0"+
		"\u02df\u0001\u0000\u0000\u0000\u02e15\u0001\u0000\u0000\u0000\u02e2\u02e4"+
		"\u0003H$\u0000\u02e3\u02e2\u0001\u0000\u0000\u0000\u02e4\u02e7\u0001\u0000"+
		"\u0000\u0000\u02e5\u02e3\u0001\u0000\u0000\u0000\u02e5\u02e6\u0001\u0000"+
		"\u0000\u0000\u02e6\u02e8\u0001\u0000\u0000\u0000\u02e7\u02e5\u0001\u0000"+
		"\u0000\u0000\u02e8\u02ea\u00038\u001c\u0000\u02e9\u02e5\u0001\u0000\u0000"+
		"\u0000\u02ea\u02eb\u0001\u0000\u0000\u0000\u02eb\u02e9\u0001\u0000\u0000"+
		"\u0000\u02eb\u02ec\u0001\u0000\u0000\u0000\u02ec\u02f0\u0001\u0000\u0000"+
		"\u0000\u02ed\u02ef\u0005/\u0000\u0000\u02ee\u02ed\u0001\u0000\u0000\u0000"+
		"\u02ef\u02f2\u0001\u0000\u0000\u0000\u02f0\u02ee\u0001\u0000\u0000\u0000"+
		"\u02f0\u02f1\u0001\u0000\u0000\u0000\u02f17\u0001\u0000\u0000\u0000\u02f2"+
		"\u02f0\u0001\u0000\u0000\u0000\u02f3\u02f4\u0003D\"\u0000\u02f4\u02f5"+
		"\u0005\u0007\u0000\u0000\u02f5\u02f9\u0003:\u001d\u0000\u02f6\u02f8\u0003"+
		"H$\u0000\u02f7\u02f6\u0001\u0000\u0000\u0000\u02f8\u02fb\u0001\u0000\u0000"+
		"\u0000\u02f9\u02f7\u0001\u0000\u0000\u0000\u02f9\u02fa\u0001\u0000\u0000"+
		"\u0000\u02fa\u02fc\u0001\u0000\u0000\u0000\u02fb\u02f9\u0001\u0000\u0000"+
		"\u0000\u02fc\u0300\u0005\u0003\u0000\u0000\u02fd\u02ff\u0005/\u0000\u0000"+
		"\u02fe\u02fd\u0001\u0000\u0000\u0000\u02ff\u0302\u0001\u0000\u0000\u0000"+
		"\u0300\u02fe\u0001\u0000\u0000\u0000\u0300\u0301\u0001\u0000\u0000\u0000"+
		"\u03019\u0001\u0000\u0000\u0000\u0302\u0300\u0001\u0000\u0000\u0000\u0303"+
		"\u0304\u0005\u0014\u0000\u0000\u0304\u0308\u0005\t\u0000\u0000\u0305\u0307"+
		"\u0003H$\u0000\u0306\u0305\u0001\u0000\u0000\u0000\u0307\u030a\u0001\u0000"+
		"\u0000\u0000\u0308\u0306\u0001\u0000\u0000\u0000\u0308\u0309\u0001\u0000"+
		"\u0000\u0000\u0309\u030b\u0001\u0000\u0000\u0000\u030a\u0308\u0001\u0000"+
		"\u0000\u0000\u030b\u030f\u0003>\u001f\u0000\u030c\u030e\u0003H$\u0000"+
		"\u030d\u030c\u0001\u0000\u0000\u0000\u030e\u0311\u0001\u0000\u0000\u0000"+
		"\u030f\u030d\u0001\u0000\u0000\u0000\u030f\u0310\u0001\u0000\u0000\u0000"+
		"\u0310\u0312\u0001\u0000\u0000\u0000\u0311\u030f\u0001\u0000\u0000\u0000"+
		"\u0312\u0313\u0005\u000b\u0000\u0000\u0313\u03a7\u0001\u0000\u0000\u0000"+
		"\u0314\u031d\u0005\u0015\u0000\u0000\u0315\u0319\u0005\t\u0000\u0000\u0316"+
		"\u0318\u0003H$\u0000\u0317\u0316\u0001\u0000\u0000\u0000\u0318\u031b\u0001"+
		"\u0000\u0000\u0000\u0319\u0317\u0001\u0000\u0000\u0000\u0319\u031a\u0001"+
		"\u0000\u0000\u0000\u031a\u031c\u0001\u0000\u0000\u0000\u031b\u0319\u0001"+
		"\u0000\u0000\u0000\u031c\u031e\u0005\u000b\u0000\u0000\u031d\u0315\u0001"+
		"\u0000\u0000\u0000\u031d\u031e\u0001\u0000\u0000\u0000\u031e\u03a7\u0001"+
		"\u0000\u0000\u0000\u031f\u0320\u0005\u0016\u0000\u0000\u0320\u0324\u0005"+
		"\t\u0000\u0000\u0321\u0323\u0003H$\u0000\u0322\u0321\u0001\u0000\u0000"+
		"\u0000\u0323\u0326\u0001\u0000\u0000\u0000\u0324\u0322\u0001\u0000\u0000"+
		"\u0000\u0324\u0325\u0001\u0000\u0000\u0000\u0325\u0327\u0001\u0000\u0000"+
		"\u0000\u0326\u0324\u0001\u0000\u0000\u0000\u0327\u032b\u0003&\u0013\u0000"+
		"\u0328\u032a\u0003H$\u0000\u0329\u0328\u0001\u0000\u0000\u0000\u032a\u032d"+
		"\u0001\u0000\u0000\u0000\u032b\u0329\u0001\u0000\u0000\u0000\u032b\u032c"+
		"\u0001\u0000\u0000\u0000\u032c\u032e\u0001\u0000\u0000\u0000\u032d\u032b"+
		"\u0001\u0000\u0000\u0000\u032e\u0332\u0005\n\u0000\u0000\u032f\u0331\u0003"+
		"H$\u0000\u0330\u032f\u0001\u0000\u0000\u0000\u0331\u0334\u0001\u0000\u0000"+
		"\u0000\u0332\u0330\u0001\u0000\u0000\u0000\u0332\u0333\u0001\u0000\u0000"+
		"\u0000\u0333\u0335\u0001\u0000\u0000\u0000\u0334\u0332\u0001\u0000\u0000"+
		"\u0000\u0335\u0339\u0003\"\u0011\u0000\u0336\u0338\u0003H$\u0000\u0337"+
		"\u0336\u0001\u0000\u0000\u0000\u0338\u033b\u0001\u0000\u0000\u0000\u0339"+
		"\u0337\u0001\u0000\u0000\u0000\u0339\u033a\u0001\u0000\u0000\u0000\u033a"+
		"\u033c\u0001\u0000\u0000\u0000\u033b\u0339\u0001\u0000\u0000\u0000\u033c"+
		"\u0340\u0005\n\u0000\u0000\u033d\u033f\u0003H$\u0000\u033e\u033d\u0001"+
		"\u0000\u0000\u0000\u033f\u0342\u0001\u0000\u0000\u0000\u0340\u033e\u0001"+
		"\u0000\u0000\u0000\u0340\u0341\u0001\u0000\u0000\u0000\u0341\u0343\u0001"+
		"\u0000\u0000\u0000\u0342\u0340\u0001\u0000\u0000\u0000\u0343\u0347\u0003"+
		"\"\u0011\u0000\u0344\u0346\u0003H$\u0000\u0345\u0344\u0001\u0000\u0000"+
		"\u0000\u0346\u0349\u0001\u0000\u0000\u0000\u0347\u0345\u0001\u0000\u0000"+
		"\u0000\u0347\u0348\u0001\u0000\u0000\u0000\u0348\u034a\u0001\u0000\u0000"+
		"\u0000\u0349\u0347\u0001\u0000\u0000\u0000\u034a\u034b\u0005\u000b\u0000"+
		"\u0000\u034b\u03a7\u0001\u0000\u0000\u0000\u034c\u034d\u0005\u0017\u0000"+
		"\u0000\u034d\u0351\u0005\t\u0000\u0000\u034e\u0350\u0003H$\u0000\u034f"+
		"\u034e\u0001\u0000\u0000\u0000\u0350\u0353\u0001\u0000\u0000\u0000\u0351"+
		"\u034f\u0001\u0000\u0000\u0000\u0351\u0352\u0001\u0000\u0000\u0000\u0352"+
		"\u0354\u0001\u0000\u0000\u0000\u0353\u0351\u0001\u0000\u0000\u0000\u0354"+
		"\u0358\u0003&\u0013\u0000\u0355\u0357\u0003H$\u0000\u0356\u0355\u0001"+
		"\u0000\u0000\u0000\u0357\u035a\u0001\u0000\u0000\u0000\u0358\u0356\u0001"+
		"\u0000\u0000\u0000\u0358\u0359\u0001\u0000\u0000\u0000\u0359\u035b\u0001"+
		"\u0000\u0000\u0000\u035a\u0358\u0001\u0000\u0000\u0000\u035b\u035f\u0005"+
		"\n\u0000\u0000\u035c\u035e\u0003H$\u0000\u035d\u035c\u0001\u0000\u0000"+
		"\u0000\u035e\u0361\u0001\u0000\u0000\u0000\u035f\u035d\u0001\u0000\u0000"+
		"\u0000\u035f\u0360\u0001\u0000\u0000\u0000\u0360\u0362\u0001\u0000\u0000"+
		"\u0000\u0361\u035f\u0001\u0000\u0000\u0000\u0362\u0366\u0003\"\u0011\u0000"+
		"\u0363\u0365\u0003H$\u0000\u0364\u0363\u0001\u0000\u0000\u0000\u0365\u0368"+
		"\u0001\u0000\u0000\u0000\u0366\u0364\u0001\u0000\u0000\u0000\u0366\u0367"+
		"\u0001\u0000\u0000\u0000\u0367\u0369\u0001\u0000\u0000\u0000\u0368\u0366"+
		"\u0001\u0000\u0000\u0000\u0369\u036a\u0005\u000b\u0000\u0000\u036a\u03a7"+
		"\u0001\u0000\u0000\u0000\u036b\u036c\u0005\u0018\u0000\u0000\u036c\u0370"+
		"\u0005\t\u0000\u0000\u036d\u036f\u0003H$\u0000\u036e\u036d\u0001\u0000"+
		"\u0000\u0000\u036f\u0372\u0001\u0000\u0000\u0000\u0370\u036e\u0001\u0000"+
		"\u0000\u0000\u0370\u0371\u0001\u0000\u0000\u0000\u0371\u0373\u0001\u0000"+
		"\u0000\u0000\u0372\u0370\u0001\u0000\u0000\u0000\u0373\u0377\u0003&\u0013"+
		"\u0000\u0374\u0376\u0003H$\u0000\u0375\u0374\u0001\u0000\u0000\u0000\u0376"+
		"\u0379\u0001\u0000\u0000\u0000\u0377\u0375\u0001\u0000\u0000\u0000\u0377"+
		"\u0378\u0001\u0000\u0000\u0000\u0378\u037a\u0001\u0000\u0000\u0000\u0379"+
		"\u0377\u0001\u0000\u0000\u0000\u037a\u037e\u0005\n\u0000\u0000\u037b\u037d"+
		"\u0003H$\u0000\u037c\u037b\u0001\u0000\u0000\u0000\u037d\u0380\u0001\u0000"+
		"\u0000\u0000\u037e\u037c\u0001\u0000\u0000\u0000\u037e\u037f\u0001\u0000"+
		"\u0000\u0000\u037f\u0381\u0001\u0000\u0000\u0000\u0380\u037e\u0001\u0000"+
		"\u0000\u0000\u0381\u0385\u0003&\u0013\u0000\u0382\u0384\u0003H$\u0000"+
		"\u0383\u0382\u0001\u0000\u0000\u0000\u0384\u0387\u0001\u0000\u0000\u0000"+
		"\u0385\u0383\u0001\u0000\u0000\u0000\u0385\u0386\u0001\u0000\u0000\u0000"+
		"\u0386\u0388\u0001\u0000\u0000\u0000\u0387\u0385\u0001\u0000\u0000\u0000"+
		"\u0388\u038c\u0005\n\u0000\u0000\u0389\u038b\u0003H$\u0000\u038a\u0389"+
		"\u0001\u0000\u0000\u0000\u038b\u038e\u0001\u0000\u0000\u0000\u038c\u038a"+
		"\u0001\u0000\u0000\u0000\u038c\u038d\u0001\u0000\u0000\u0000\u038d\u038f"+
		"\u0001\u0000\u0000\u0000\u038e\u038c\u0001\u0000\u0000\u0000\u038f\u0393"+
		"\u0003\"\u0011\u0000\u0390\u0392\u0003H$\u0000\u0391\u0390\u0001\u0000"+
		"\u0000\u0000\u0392\u0395\u0001\u0000\u0000\u0000\u0393\u0391\u0001\u0000"+
		"\u0000\u0000\u0393\u0394\u0001\u0000\u0000\u0000\u0394\u0396\u0001\u0000"+
		"\u0000\u0000\u0395\u0393\u0001\u0000\u0000\u0000\u0396\u039a\u0005\n\u0000"+
		"\u0000\u0397\u0399\u0003H$\u0000\u0398\u0397\u0001\u0000\u0000\u0000\u0399"+
		"\u039c\u0001\u0000\u0000\u0000\u039a\u0398\u0001\u0000\u0000\u0000\u039a"+
		"\u039b\u0001\u0000\u0000\u0000\u039b\u039d\u0001\u0000\u0000\u0000\u039c"+
		"\u039a\u0001\u0000\u0000\u0000\u039d\u03a1\u0003\"\u0011\u0000\u039e\u03a0"+
		"\u0003H$\u0000\u039f\u039e\u0001\u0000\u0000\u0000\u03a0\u03a3\u0001\u0000"+
		"\u0000\u0000\u03a1\u039f\u0001\u0000\u0000\u0000\u03a1\u03a2\u0001\u0000"+
		"\u0000\u0000\u03a2\u03a4\u0001\u0000\u0000\u0000\u03a3\u03a1\u0001\u0000"+
		"\u0000\u0000\u03a4\u03a5\u0005\u000b\u0000\u0000\u03a5\u03a7\u0001\u0000"+
		"\u0000\u0000\u03a6\u0303\u0001\u0000\u0000\u0000\u03a6\u0314\u0001\u0000"+
		"\u0000\u0000\u03a6\u031f\u0001\u0000\u0000\u0000\u03a6\u034c\u0001\u0000"+
		"\u0000\u0000\u03a6\u036b\u0001\u0000\u0000\u0000\u03a7;\u0001\u0000\u0000"+
		"\u0000\u03a8\u03a9\u0005\u0019\u0000\u0000\u03a9\u03ad\u0005\t\u0000\u0000"+
		"\u03aa\u03ac\u0003H$\u0000\u03ab\u03aa\u0001\u0000\u0000\u0000\u03ac\u03af"+
		"\u0001\u0000\u0000\u0000\u03ad\u03ab\u0001\u0000\u0000\u0000\u03ad\u03ae"+
		"\u0001\u0000\u0000\u0000\u03ae\u03b0\u0001\u0000\u0000\u0000\u03af\u03ad"+
		"\u0001\u0000\u0000\u0000\u03b0\u03b4\u0003\"\u0011\u0000\u03b1\u03b3\u0003"+
		"H$\u0000\u03b2\u03b1\u0001\u0000\u0000\u0000\u03b3\u03b6\u0001\u0000\u0000"+
		"\u0000\u03b4\u03b2\u0001\u0000\u0000\u0000\u03b4\u03b5\u0001\u0000\u0000"+
		"\u0000\u03b5\u03b7\u0001\u0000\u0000\u0000\u03b6\u03b4\u0001\u0000\u0000"+
		"\u0000\u03b7\u03bb\u0005\u000b\u0000\u0000\u03b8\u03ba\u0003H$\u0000\u03b9"+
		"\u03b8\u0001\u0000\u0000\u0000\u03ba\u03bd\u0001\u0000\u0000\u0000\u03bb"+
		"\u03b9\u0001\u0000\u0000\u0000\u03bb\u03bc\u0001\u0000\u0000\u0000\u03bc"+
		"\u03be\u0001\u0000\u0000\u0000\u03bd\u03bb\u0001\u0000\u0000\u0000\u03be"+
		"\u03c2\u0005\u0003\u0000\u0000\u03bf\u03c1\u0005/\u0000\u0000\u03c0\u03bf"+
		"\u0001\u0000\u0000\u0000\u03c1\u03c4\u0001\u0000\u0000\u0000\u03c2\u03c0"+
		"\u0001\u0000\u0000\u0000\u03c2\u03c3\u0001\u0000\u0000\u0000\u03c3=\u0001"+
		"\u0000\u0000\u0000\u03c4\u03c2\u0001\u0000\u0000\u0000\u03c5\u03c6\u0007"+
		"\u0001\u0000\u0000\u03c6?\u0001\u0000\u0000\u0000\u03c7\u03c8\u0007\u0002"+
		"\u0000\u0000\u03c8A\u0001\u0000\u0000\u0000\u03c9\u03ca\u0007\u0003\u0000"+
		"\u0000\u03caC\u0001\u0000\u0000\u0000\u03cb\u03cd\u0007\u0004\u0000\u0000"+
		"\u03cc\u03cb\u0001\u0000\u0000\u0000\u03cd\u03ce\u0001\u0000\u0000\u0000"+
		"\u03ce\u03cc\u0001\u0000\u0000\u0000\u03ce\u03cf\u0001\u0000\u0000\u0000"+
		"\u03cfE\u0001\u0000\u0000\u0000\u03d0\u03d2\u0005\u0012\u0000\u0000\u03d1"+
		"\u03d0\u0001\u0000\u0000\u0000\u03d1\u03d2\u0001\u0000\u0000\u0000\u03d2"+
		"\u03d3\u0001\u0000\u0000\u0000\u03d3\u03d6\u0005,\u0000\u0000\u03d4\u03d5"+
		"\u0005\u0007\u0000\u0000\u03d5\u03d7\u0005,\u0000\u0000\u03d6\u03d4\u0001"+
		"\u0000\u0000\u0000\u03d6\u03d7\u0001\u0000\u0000\u0000\u03d7\u03da\u0001"+
		"\u0000\u0000\u0000\u03d8\u03da\u0005\r\u0000\u0000\u03d9\u03d1\u0001\u0000"+
		"\u0000\u0000\u03d9\u03d8\u0001\u0000\u0000\u0000\u03daG\u0001\u0000\u0000"+
		"\u0000\u03db\u03de\u0005\u000e\u0000\u0000\u03dc\u03de\u0005.\u0000\u0000"+
		"\u03dd\u03db\u0001\u0000\u0000\u0000\u03dd\u03dc\u0001\u0000\u0000\u0000"+
		"\u03deI\u0001\u0000\u0000\u0000\u0086NSXaflrz\u0082\u0085\u0089\u0090"+
		"\u0097\u009f\u00aa\u00b2\u00b9\u00c2\u00c9\u00d0\u00d7\u00e0\u00e7\u00ee"+
		"\u00f5\u00fe\u0105\u010c\u0113\u011d\u0124\u012b\u0132\u0139\u0140\u0147"+
		"\u014e\u0158\u015f\u0166\u016d\u0174\u017b\u0182\u0189\u0190\u0197\u01a1"+
		"\u01a8\u01af\u01b6\u01bd\u01c4\u01cb\u01d2\u01dc\u01e3\u01ea\u01f1\u01f8"+
		"\u01ff\u0206\u020d\u0214\u021a\u0221\u022a\u0231\u0236\u0238\u023f\u0246"+
		"\u024d\u0254\u025b\u0262\u0269\u026f\u0275\u027a\u0281\u0287\u028e\u0295"+
		"\u029b\u02a2\u02a9\u02af\u02b4\u02bb\u02c1\u02c6\u02cc\u02d1\u02d6\u02db"+
		"\u02e0\u02e5\u02eb\u02f0\u02f9\u0300\u0308\u030f\u0319\u031d\u0324\u032b"+
		"\u0332\u0339\u0340\u0347\u0351\u0358\u035f\u0366\u0370\u0377\u037e\u0385"+
		"\u038c\u0393\u039a\u03a1\u03a6\u03ad\u03b4\u03bb\u03c2\u03ce\u03d1\u03d6"+
		"\u03d9\u03dd";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}