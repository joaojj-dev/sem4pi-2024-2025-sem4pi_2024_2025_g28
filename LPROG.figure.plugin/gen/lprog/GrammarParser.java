// Generated from C:/Users/dinis/IdeaProjects/sem4pi-2024-2025-sem4pi_2024_2025_g28/LPROG.figure.plugin/src/main/java/lprog/Grammar.g4 by ANTLR 4.13.2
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
		T__0=1, T__1=2, T__2=3, T__3=4, T__4=5, T__5=6, T__6=7, T__7=8, T__8=9, 
		MUL=10, DIV=11, ADD=12, SUB=13, PI=14, LIGHTSON=15, LIGHTSOFF=16, MOVE=17, 
		MOVEPOSITION=18, ROTATE=19, PAUSE=20, RED=21, GREEN=22, YELLOW=23, CIRCUMFERENCE=24, 
		LINE=25, RECTANGLE=26, CIRCLE=27, DISTANCE=28, VELOCITY=29, DRONETYPE=30, 
		POSITION=31, GROUP=32, ENDGROUP=33, BEFORE=34, ENDBEFORE=35, AFTER=36, 
		ENDAFTER=37, ID=38, NUMBER=39, WS=40, COMMENT=41;
	public static final int
		RULE_program = 0, RULE_header = 1, RULE_versionNumber = 2, RULE_declaration = 3, 
		RULE_droneTypeDeclaration = 4, RULE_positionDeclaration = 5, RULE_velocityDeclaration = 6, 
		RULE_distanceDeclaration = 7, RULE_lineDeclaration = 8, RULE_rectangleDeclaration = 9, 
		RULE_circleDeclaration = 10, RULE_circumferenceDeclaration = 11, RULE_expression = 12, 
		RULE_vector = 13, RULE_vectorParameter = 14, RULE_beforeBlock = 15, RULE_groupBlock = 16, 
		RULE_afterBlock = 17, RULE_executionBlock = 18, RULE_executionElement = 19, 
		RULE_beforeElement = 20, RULE_afterElement = 21, RULE_statementBlock = 22, 
		RULE_statement = 23, RULE_methodCall = 24, RULE_pause = 25, RULE_color = 26;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "header", "versionNumber", "declaration", "droneTypeDeclaration", 
			"positionDeclaration", "velocityDeclaration", "distanceDeclaration", 
			"lineDeclaration", "rectangleDeclaration", "circleDeclaration", "circumferenceDeclaration", 
			"expression", "vector", "vectorParameter", "beforeBlock", "groupBlock", 
			"afterBlock", "executionBlock", "executionElement", "beforeElement", 
			"afterElement", "statementBlock", "statement", "methodCall", "pause", 
			"color"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'DSL'", "'version'", "';'", "'.'", "'='", "'('", "','", "')'", 
			"'()'", "'*'", "'/'", "'+'", "'-'", "'PI'", "'lightsOn'", "'lightsOff'", 
			"'move'", "'movePosition'", "'rotate'", "'pause'", "'RED'", "'GREEN'", 
			"'YELLOW'", "'Circumference'", "'Line'", "'Rectangle'", "'Circle'", "'Distance'", 
			"'Velocity'", "'DroneType'", "'Position'", "'group'", "'endGroup'", "'before'", 
			"'endBefore'", "'after'", "'endAfter'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, null, null, null, null, null, null, null, null, "MUL", "DIV", 
			"ADD", "SUB", "PI", "LIGHTSON", "LIGHTSOFF", "MOVE", "MOVEPOSITION", 
			"ROTATE", "PAUSE", "RED", "GREEN", "YELLOW", "CIRCUMFERENCE", "LINE", 
			"RECTANGLE", "CIRCLE", "DISTANCE", "VELOCITY", "DRONETYPE", "POSITION", 
			"GROUP", "ENDGROUP", "BEFORE", "ENDBEFORE", "AFTER", "ENDAFTER", "ID", 
			"NUMBER", "WS", "COMMENT"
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
	public String getGrammarFileName() { return "Grammar.g4"; }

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
			setState(54);
			header();
			setState(56); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(55);
				declaration();
				}
				}
				setState(58); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & 4278190080L) != 0) );
			setState(61);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==BEFORE) {
				{
				setState(60);
				beforeBlock();
				}
			}

			setState(63);
			executionBlock();
			setState(65);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==AFTER) {
				{
				setState(64);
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
		public HeaderContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_header; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).enterHeader(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).exitHeader(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof GrammarVisitor ) return ((GrammarVisitor<? extends T>)visitor).visitHeader(this);
			else return visitor.visitChildren(this);
		}
	}

	public final HeaderContext header() throws RecognitionException {
		HeaderContext _localctx = new HeaderContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_header);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(67);
			match(T__0);
			setState(68);
			match(T__1);
			setState(69);
			versionNumber();
			setState(70);
			match(T__2);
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
		public List<TerminalNode> NUMBER() { return getTokens(GrammarParser.NUMBER); }
		public TerminalNode NUMBER(int i) {
			return getToken(GrammarParser.NUMBER, i);
		}
		public VersionNumberContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_versionNumber; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).enterVersionNumber(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).exitVersionNumber(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof GrammarVisitor ) return ((GrammarVisitor<? extends T>)visitor).visitVersionNumber(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VersionNumberContext versionNumber() throws RecognitionException {
		VersionNumberContext _localctx = new VersionNumberContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_versionNumber);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(72);
			match(NUMBER);
			setState(75); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(73);
				match(T__3);
				setState(74);
				match(NUMBER);
				}
				}
				setState(77); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==T__3 );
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
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).enterDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).exitDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof GrammarVisitor ) return ((GrammarVisitor<? extends T>)visitor).visitDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeclarationContext declaration() throws RecognitionException {
		DeclarationContext _localctx = new DeclarationContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_declaration);
		try {
			setState(87);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case DRONETYPE:
				enterOuterAlt(_localctx, 1);
				{
				setState(79);
				droneTypeDeclaration();
				}
				break;
			case POSITION:
				enterOuterAlt(_localctx, 2);
				{
				setState(80);
				positionDeclaration();
				}
				break;
			case VELOCITY:
				enterOuterAlt(_localctx, 3);
				{
				setState(81);
				velocityDeclaration();
				}
				break;
			case DISTANCE:
				enterOuterAlt(_localctx, 4);
				{
				setState(82);
				distanceDeclaration();
				}
				break;
			case LINE:
				enterOuterAlt(_localctx, 5);
				{
				setState(83);
				lineDeclaration();
				}
				break;
			case RECTANGLE:
				enterOuterAlt(_localctx, 6);
				{
				setState(84);
				rectangleDeclaration();
				}
				break;
			case CIRCLE:
				enterOuterAlt(_localctx, 7);
				{
				setState(85);
				circleDeclaration();
				}
				break;
			case CIRCUMFERENCE:
				enterOuterAlt(_localctx, 8);
				{
				setState(86);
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
		public TerminalNode DRONETYPE() { return getToken(GrammarParser.DRONETYPE, 0); }
		public TerminalNode ID() { return getToken(GrammarParser.ID, 0); }
		public DroneTypeDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_droneTypeDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).enterDroneTypeDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).exitDroneTypeDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof GrammarVisitor ) return ((GrammarVisitor<? extends T>)visitor).visitDroneTypeDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DroneTypeDeclarationContext droneTypeDeclaration() throws RecognitionException {
		DroneTypeDeclarationContext _localctx = new DroneTypeDeclarationContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_droneTypeDeclaration);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(89);
			match(DRONETYPE);
			setState(90);
			match(ID);
			setState(91);
			match(T__2);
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
		public TerminalNode POSITION() { return getToken(GrammarParser.POSITION, 0); }
		public TerminalNode ID() { return getToken(GrammarParser.ID, 0); }
		public VectorContext vector() {
			return getRuleContext(VectorContext.class,0);
		}
		public PositionDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_positionDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).enterPositionDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).exitPositionDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof GrammarVisitor ) return ((GrammarVisitor<? extends T>)visitor).visitPositionDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PositionDeclarationContext positionDeclaration() throws RecognitionException {
		PositionDeclarationContext _localctx = new PositionDeclarationContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_positionDeclaration);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(93);
			match(POSITION);
			setState(94);
			match(ID);
			setState(95);
			match(T__4);
			setState(96);
			vector();
			setState(97);
			match(T__2);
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
		public TerminalNode VELOCITY() { return getToken(GrammarParser.VELOCITY, 0); }
		public TerminalNode ID() { return getToken(GrammarParser.ID, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public VelocityDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_velocityDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).enterVelocityDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).exitVelocityDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof GrammarVisitor ) return ((GrammarVisitor<? extends T>)visitor).visitVelocityDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VelocityDeclarationContext velocityDeclaration() throws RecognitionException {
		VelocityDeclarationContext _localctx = new VelocityDeclarationContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_velocityDeclaration);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(99);
			match(VELOCITY);
			setState(100);
			match(ID);
			setState(101);
			match(T__4);
			setState(102);
			expression(0);
			setState(103);
			match(T__2);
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
		public TerminalNode DISTANCE() { return getToken(GrammarParser.DISTANCE, 0); }
		public TerminalNode ID() { return getToken(GrammarParser.ID, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public DistanceDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_distanceDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).enterDistanceDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).exitDistanceDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof GrammarVisitor ) return ((GrammarVisitor<? extends T>)visitor).visitDistanceDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DistanceDeclarationContext distanceDeclaration() throws RecognitionException {
		DistanceDeclarationContext _localctx = new DistanceDeclarationContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_distanceDeclaration);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(105);
			match(DISTANCE);
			setState(106);
			match(ID);
			setState(107);
			match(T__4);
			setState(108);
			expression(0);
			setState(109);
			match(T__2);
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
		public TerminalNode LINE() { return getToken(GrammarParser.LINE, 0); }
		public List<TerminalNode> ID() { return getTokens(GrammarParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(GrammarParser.ID, i);
		}
		public VectorParameterContext vectorParameter() {
			return getRuleContext(VectorParameterContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public LineDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_lineDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).enterLineDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).exitLineDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof GrammarVisitor ) return ((GrammarVisitor<? extends T>)visitor).visitLineDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final LineDeclarationContext lineDeclaration() throws RecognitionException {
		LineDeclarationContext _localctx = new LineDeclarationContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_lineDeclaration);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(111);
			match(LINE);
			setState(112);
			match(ID);
			setState(113);
			match(T__5);
			setState(114);
			vectorParameter();
			setState(115);
			match(T__6);
			setState(116);
			expression(0);
			setState(117);
			match(T__6);
			setState(118);
			match(ID);
			setState(119);
			match(T__7);
			setState(120);
			match(T__2);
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
		public TerminalNode RECTANGLE() { return getToken(GrammarParser.RECTANGLE, 0); }
		public List<TerminalNode> ID() { return getTokens(GrammarParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(GrammarParser.ID, i);
		}
		public VectorParameterContext vectorParameter() {
			return getRuleContext(VectorParameterContext.class,0);
		}
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public RectangleDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_rectangleDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).enterRectangleDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).exitRectangleDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof GrammarVisitor ) return ((GrammarVisitor<? extends T>)visitor).visitRectangleDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final RectangleDeclarationContext rectangleDeclaration() throws RecognitionException {
		RectangleDeclarationContext _localctx = new RectangleDeclarationContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_rectangleDeclaration);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(122);
			match(RECTANGLE);
			setState(123);
			match(ID);
			setState(124);
			match(T__5);
			setState(125);
			vectorParameter();
			setState(126);
			match(T__6);
			setState(127);
			expression(0);
			setState(128);
			match(T__6);
			setState(129);
			expression(0);
			setState(130);
			match(T__6);
			setState(131);
			match(ID);
			setState(132);
			match(T__7);
			setState(133);
			match(T__2);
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
		public TerminalNode CIRCLE() { return getToken(GrammarParser.CIRCLE, 0); }
		public List<TerminalNode> ID() { return getTokens(GrammarParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(GrammarParser.ID, i);
		}
		public VectorParameterContext vectorParameter() {
			return getRuleContext(VectorParameterContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public CircleDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_circleDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).enterCircleDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).exitCircleDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof GrammarVisitor ) return ((GrammarVisitor<? extends T>)visitor).visitCircleDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CircleDeclarationContext circleDeclaration() throws RecognitionException {
		CircleDeclarationContext _localctx = new CircleDeclarationContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_circleDeclaration);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(135);
			match(CIRCLE);
			setState(136);
			match(ID);
			setState(137);
			match(T__5);
			setState(138);
			vectorParameter();
			setState(139);
			match(T__6);
			setState(140);
			expression(0);
			setState(141);
			match(T__6);
			setState(142);
			match(ID);
			setState(143);
			match(T__7);
			setState(144);
			match(T__2);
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
		public TerminalNode CIRCUMFERENCE() { return getToken(GrammarParser.CIRCUMFERENCE, 0); }
		public List<TerminalNode> ID() { return getTokens(GrammarParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(GrammarParser.ID, i);
		}
		public VectorParameterContext vectorParameter() {
			return getRuleContext(VectorParameterContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public CircumferenceDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_circumferenceDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).enterCircumferenceDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).exitCircumferenceDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof GrammarVisitor ) return ((GrammarVisitor<? extends T>)visitor).visitCircumferenceDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CircumferenceDeclarationContext circumferenceDeclaration() throws RecognitionException {
		CircumferenceDeclarationContext _localctx = new CircumferenceDeclarationContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_circumferenceDeclaration);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(146);
			match(CIRCUMFERENCE);
			setState(147);
			match(ID);
			setState(148);
			match(T__5);
			setState(149);
			vectorParameter();
			setState(150);
			match(T__6);
			setState(151);
			expression(0);
			setState(152);
			match(T__6);
			setState(153);
			match(ID);
			setState(154);
			match(T__7);
			setState(155);
			match(T__2);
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
		public Token operation;
		public TerminalNode NUMBER() { return getToken(GrammarParser.NUMBER, 0); }
		public TerminalNode PI() { return getToken(GrammarParser.PI, 0); }
		public TerminalNode ID() { return getToken(GrammarParser.ID, 0); }
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode MUL() { return getToken(GrammarParser.MUL, 0); }
		public TerminalNode DIV() { return getToken(GrammarParser.DIV, 0); }
		public TerminalNode ADD() { return getToken(GrammarParser.ADD, 0); }
		public TerminalNode SUB() { return getToken(GrammarParser.SUB, 0); }
		public ExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).enterExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).exitExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof GrammarVisitor ) return ((GrammarVisitor<? extends T>)visitor).visitExpression(this);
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
		int _startState = 24;
		enterRecursionRule(_localctx, 24, RULE_expression, _p);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(161);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case NUMBER:
				{
				setState(158);
				match(NUMBER);
				}
				break;
			case PI:
				{
				setState(159);
				match(PI);
				}
				break;
			case ID:
				{
				setState(160);
				match(ID);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			_ctx.stop = _input.LT(-1);
			setState(171);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,7,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(169);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,6,_ctx) ) {
					case 1:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(163);
						if (!(precpred(_ctx, 3))) throw new FailedPredicateException(this, "precpred(_ctx, 3)");
						setState(164);
						((ExpressionContext)_localctx).operation = _input.LT(1);
						_la = _input.LA(1);
						if ( !(_la==MUL || _la==DIV) ) {
							((ExpressionContext)_localctx).operation = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(165);
						expression(4);
						}
						break;
					case 2:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(166);
						if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
						setState(167);
						((ExpressionContext)_localctx).operation = _input.LT(1);
						_la = _input.LA(1);
						if ( !(_la==ADD || _la==SUB) ) {
							((ExpressionContext)_localctx).operation = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(168);
						expression(3);
						}
						break;
					}
					} 
				}
				setState(173);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,7,_ctx);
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
		public List<TerminalNode> NUMBER() { return getTokens(GrammarParser.NUMBER); }
		public TerminalNode NUMBER(int i) {
			return getToken(GrammarParser.NUMBER, i);
		}
		public VectorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_vector; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).enterVector(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).exitVector(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof GrammarVisitor ) return ((GrammarVisitor<? extends T>)visitor).visitVector(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VectorContext vector() throws RecognitionException {
		VectorContext _localctx = new VectorContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_vector);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(174);
			match(T__5);
			setState(175);
			match(NUMBER);
			setState(176);
			match(T__6);
			setState(177);
			match(NUMBER);
			setState(178);
			match(T__6);
			setState(179);
			match(NUMBER);
			setState(180);
			match(T__7);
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
	public static class VectorParameterContext extends ParserRuleContext {
		public VectorContext vector() {
			return getRuleContext(VectorContext.class,0);
		}
		public TerminalNode ID() { return getToken(GrammarParser.ID, 0); }
		public VectorParameterContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_vectorParameter; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).enterVectorParameter(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).exitVectorParameter(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof GrammarVisitor ) return ((GrammarVisitor<? extends T>)visitor).visitVectorParameter(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VectorParameterContext vectorParameter() throws RecognitionException {
		VectorParameterContext _localctx = new VectorParameterContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_vectorParameter);
		try {
			setState(184);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__5:
				enterOuterAlt(_localctx, 1);
				{
				setState(182);
				vector();
				}
				break;
			case ID:
				enterOuterAlt(_localctx, 2);
				{
				setState(183);
				match(ID);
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
		public TerminalNode BEFORE() { return getToken(GrammarParser.BEFORE, 0); }
		public TerminalNode ENDBEFORE() { return getToken(GrammarParser.ENDBEFORE, 0); }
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
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).enterBeforeBlock(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).exitBeforeBlock(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof GrammarVisitor ) return ((GrammarVisitor<? extends T>)visitor).visitBeforeBlock(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BeforeBlockContext beforeBlock() throws RecognitionException {
		BeforeBlockContext _localctx = new BeforeBlockContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_beforeBlock);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(186);
			match(BEFORE);
			setState(188); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(187);
				beforeElement();
				}
				}
				setState(190); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==GROUP || _la==ID );
			setState(192);
			match(ENDBEFORE);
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
		public TerminalNode GROUP() { return getToken(GrammarParser.GROUP, 0); }
		public StatementBlockContext statementBlock() {
			return getRuleContext(StatementBlockContext.class,0);
		}
		public TerminalNode ENDGROUP() { return getToken(GrammarParser.ENDGROUP, 0); }
		public GroupBlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_groupBlock; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).enterGroupBlock(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).exitGroupBlock(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof GrammarVisitor ) return ((GrammarVisitor<? extends T>)visitor).visitGroupBlock(this);
			else return visitor.visitChildren(this);
		}
	}

	public final GroupBlockContext groupBlock() throws RecognitionException {
		GroupBlockContext _localctx = new GroupBlockContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_groupBlock);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(194);
			match(GROUP);
			setState(195);
			statementBlock();
			setState(196);
			match(ENDGROUP);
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
		public TerminalNode AFTER() { return getToken(GrammarParser.AFTER, 0); }
		public TerminalNode ENDAFTER() { return getToken(GrammarParser.ENDAFTER, 0); }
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
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).enterAfterBlock(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).exitAfterBlock(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof GrammarVisitor ) return ((GrammarVisitor<? extends T>)visitor).visitAfterBlock(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AfterBlockContext afterBlock() throws RecognitionException {
		AfterBlockContext _localctx = new AfterBlockContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_afterBlock);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(198);
			match(AFTER);
			setState(200); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(199);
				afterElement();
				}
				}
				setState(202); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==GROUP || _la==ID );
			setState(204);
			match(ENDAFTER);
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
		public ExecutionBlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_executionBlock; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).enterExecutionBlock(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).exitExecutionBlock(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof GrammarVisitor ) return ((GrammarVisitor<? extends T>)visitor).visitExecutionBlock(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExecutionBlockContext executionBlock() throws RecognitionException {
		ExecutionBlockContext _localctx = new ExecutionBlockContext(_ctx, getState());
		enterRule(_localctx, 36, RULE_executionBlock);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(207); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(206);
				executionElement();
				}
				}
				setState(209); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & 279173922816L) != 0) );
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
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).enterExecutionElement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).exitExecutionElement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof GrammarVisitor ) return ((GrammarVisitor<? extends T>)visitor).visitExecutionElement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExecutionElementContext executionElement() throws RecognitionException {
		ExecutionElementContext _localctx = new ExecutionElementContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_executionElement);
		try {
			setState(214);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ID:
				enterOuterAlt(_localctx, 1);
				{
				setState(211);
				statement();
				}
				break;
			case PAUSE:
				enterOuterAlt(_localctx, 2);
				{
				setState(212);
				pause();
				}
				break;
			case GROUP:
				enterOuterAlt(_localctx, 3);
				{
				setState(213);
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
		public BeforeElementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_beforeElement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).enterBeforeElement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).exitBeforeElement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof GrammarVisitor ) return ((GrammarVisitor<? extends T>)visitor).visitBeforeElement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BeforeElementContext beforeElement() throws RecognitionException {
		BeforeElementContext _localctx = new BeforeElementContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_beforeElement);
		try {
			setState(218);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ID:
				enterOuterAlt(_localctx, 1);
				{
				setState(216);
				statement();
				}
				break;
			case GROUP:
				enterOuterAlt(_localctx, 2);
				{
				setState(217);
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
	public static class AfterElementContext extends ParserRuleContext {
		public StatementContext statement() {
			return getRuleContext(StatementContext.class,0);
		}
		public GroupBlockContext groupBlock() {
			return getRuleContext(GroupBlockContext.class,0);
		}
		public AfterElementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_afterElement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).enterAfterElement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).exitAfterElement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof GrammarVisitor ) return ((GrammarVisitor<? extends T>)visitor).visitAfterElement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AfterElementContext afterElement() throws RecognitionException {
		AfterElementContext _localctx = new AfterElementContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_afterElement);
		try {
			setState(222);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ID:
				enterOuterAlt(_localctx, 1);
				{
				setState(220);
				statement();
				}
				break;
			case GROUP:
				enterOuterAlt(_localctx, 2);
				{
				setState(221);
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
	public static class StatementBlockContext extends ParserRuleContext {
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public StatementBlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statementBlock; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).enterStatementBlock(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).exitStatementBlock(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof GrammarVisitor ) return ((GrammarVisitor<? extends T>)visitor).visitStatementBlock(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StatementBlockContext statementBlock() throws RecognitionException {
		StatementBlockContext _localctx = new StatementBlockContext(_ctx, getState());
		enterRule(_localctx, 44, RULE_statementBlock);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(225); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(224);
				statement();
				}
				}
				setState(227); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==ID );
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
		public TerminalNode ID() { return getToken(GrammarParser.ID, 0); }
		public MethodCallContext methodCall() {
			return getRuleContext(MethodCallContext.class,0);
		}
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public VectorParameterContext vectorParameter() {
			return getRuleContext(VectorParameterContext.class,0);
		}
		public StatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).enterStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).exitStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof GrammarVisitor ) return ((GrammarVisitor<? extends T>)visitor).visitStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StatementContext statement() throws RecognitionException {
		StatementContext _localctx = new StatementContext(_ctx, getState());
		enterRule(_localctx, 46, RULE_statement);
		try {
			setState(257);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,16,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(229);
				match(ID);
				setState(230);
				match(T__3);
				setState(231);
				methodCall();
				setState(232);
				match(T__2);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(234);
				match(ID);
				setState(235);
				match(T__4);
				setState(236);
				expression(0);
				setState(237);
				match(T__2);
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(239);
				match(ID);
				setState(240);
				match(T__5);
				setState(241);
				vectorParameter();
				setState(242);
				match(T__6);
				setState(243);
				expression(0);
				setState(244);
				match(T__6);
				setState(245);
				expression(0);
				setState(246);
				match(T__7);
				setState(247);
				match(T__2);
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(249);
				match(ID);
				setState(250);
				match(T__5);
				setState(251);
				vectorParameter();
				setState(252);
				match(T__6);
				setState(253);
				expression(0);
				setState(254);
				match(T__7);
				setState(255);
				match(T__2);
				}
				break;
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
		public TerminalNode LIGHTSON() { return getToken(GrammarParser.LIGHTSON, 0); }
		public ColorContext color() {
			return getRuleContext(ColorContext.class,0);
		}
		public TerminalNode LIGHTSOFF() { return getToken(GrammarParser.LIGHTSOFF, 0); }
		public TerminalNode MOVE() { return getToken(GrammarParser.MOVE, 0); }
		public List<VectorParameterContext> vectorParameter() {
			return getRuleContexts(VectorParameterContext.class);
		}
		public VectorParameterContext vectorParameter(int i) {
			return getRuleContext(VectorParameterContext.class,i);
		}
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode MOVEPOSITION() { return getToken(GrammarParser.MOVEPOSITION, 0); }
		public TerminalNode ROTATE() { return getToken(GrammarParser.ROTATE, 0); }
		public MethodCallContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_methodCall; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).enterMethodCall(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).exitMethodCall(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof GrammarVisitor ) return ((GrammarVisitor<? extends T>)visitor).visitMethodCall(this);
			else return visitor.visitChildren(this);
		}
	}

	public final MethodCallContext methodCall() throws RecognitionException {
		MethodCallContext _localctx = new MethodCallContext(_ctx, getState());
		enterRule(_localctx, 48, RULE_methodCall);
		int _la;
		try {
			setState(295);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case LIGHTSON:
				enterOuterAlt(_localctx, 1);
				{
				setState(259);
				match(LIGHTSON);
				setState(260);
				match(T__5);
				setState(261);
				color();
				setState(262);
				match(T__7);
				}
				break;
			case LIGHTSOFF:
				enterOuterAlt(_localctx, 2);
				{
				setState(264);
				match(LIGHTSOFF);
				setState(266);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==T__8) {
					{
					setState(265);
					match(T__8);
					}
				}

				}
				break;
			case MOVE:
				enterOuterAlt(_localctx, 3);
				{
				setState(268);
				match(MOVE);
				setState(269);
				match(T__5);
				setState(270);
				vectorParameter();
				setState(271);
				match(T__6);
				setState(272);
				expression(0);
				setState(273);
				match(T__6);
				setState(274);
				expression(0);
				setState(275);
				match(T__7);
				}
				break;
			case MOVEPOSITION:
				enterOuterAlt(_localctx, 4);
				{
				setState(277);
				match(MOVEPOSITION);
				setState(278);
				match(T__5);
				setState(279);
				vectorParameter();
				setState(280);
				match(T__6);
				setState(281);
				expression(0);
				setState(282);
				match(T__7);
				}
				break;
			case ROTATE:
				enterOuterAlt(_localctx, 5);
				{
				setState(284);
				match(ROTATE);
				setState(285);
				match(T__5);
				setState(286);
				vectorParameter();
				setState(287);
				match(T__6);
				setState(288);
				vectorParameter();
				setState(289);
				match(T__6);
				setState(290);
				expression(0);
				setState(291);
				match(T__6);
				setState(292);
				expression(0);
				setState(293);
				match(T__7);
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
		public TerminalNode PAUSE() { return getToken(GrammarParser.PAUSE, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public PauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_pause; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).enterPause(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).exitPause(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof GrammarVisitor ) return ((GrammarVisitor<? extends T>)visitor).visitPause(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PauseContext pause() throws RecognitionException {
		PauseContext _localctx = new PauseContext(_ctx, getState());
		enterRule(_localctx, 50, RULE_pause);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(297);
			match(PAUSE);
			setState(298);
			match(T__5);
			setState(299);
			expression(0);
			setState(300);
			match(T__7);
			setState(301);
			match(T__2);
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
		public TerminalNode RED() { return getToken(GrammarParser.RED, 0); }
		public TerminalNode GREEN() { return getToken(GrammarParser.GREEN, 0); }
		public TerminalNode YELLOW() { return getToken(GrammarParser.YELLOW, 0); }
		public ColorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_color; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).enterColor(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof GrammarListener ) ((GrammarListener)listener).exitColor(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof GrammarVisitor ) return ((GrammarVisitor<? extends T>)visitor).visitColor(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ColorContext color() throws RecognitionException {
		ColorContext _localctx = new ColorContext(_ctx, getState());
		enterRule(_localctx, 52, RULE_color);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(303);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 14680064L) != 0)) ) {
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

	public boolean sempred(RuleContext _localctx, int ruleIndex, int predIndex) {
		switch (ruleIndex) {
		case 12:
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
		"\u0004\u0001)\u0132\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f"+
		"\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007\u0012"+
		"\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0002\u0015\u0007\u0015"+
		"\u0002\u0016\u0007\u0016\u0002\u0017\u0007\u0017\u0002\u0018\u0007\u0018"+
		"\u0002\u0019\u0007\u0019\u0002\u001a\u0007\u001a\u0001\u0000\u0001\u0000"+
		"\u0004\u00009\b\u0000\u000b\u0000\f\u0000:\u0001\u0000\u0003\u0000>\b"+
		"\u0000\u0001\u0000\u0001\u0000\u0003\u0000B\b\u0000\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0004\u0002L\b\u0002\u000b\u0002\f\u0002M\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0003\u0003X\b\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001"+
		"\b\u0001\b\u0001\b\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001"+
		"\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001"+
		"\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001"+
		"\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\f\u0001\f"+
		"\u0001\f\u0001\f\u0003\f\u00a2\b\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001"+
		"\f\u0001\f\u0005\f\u00aa\b\f\n\f\f\f\u00ad\t\f\u0001\r\u0001\r\u0001\r"+
		"\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\u000e\u0001\u000e\u0003"+
		"\u000e\u00b9\b\u000e\u0001\u000f\u0001\u000f\u0004\u000f\u00bd\b\u000f"+
		"\u000b\u000f\f\u000f\u00be\u0001\u000f\u0001\u000f\u0001\u0010\u0001\u0010"+
		"\u0001\u0010\u0001\u0010\u0001\u0011\u0001\u0011\u0004\u0011\u00c9\b\u0011"+
		"\u000b\u0011\f\u0011\u00ca\u0001\u0011\u0001\u0011\u0001\u0012\u0004\u0012"+
		"\u00d0\b\u0012\u000b\u0012\f\u0012\u00d1\u0001\u0013\u0001\u0013\u0001"+
		"\u0013\u0003\u0013\u00d7\b\u0013\u0001\u0014\u0001\u0014\u0003\u0014\u00db"+
		"\b\u0014\u0001\u0015\u0001\u0015\u0003\u0015\u00df\b\u0015\u0001\u0016"+
		"\u0004\u0016\u00e2\b\u0016\u000b\u0016\f\u0016\u00e3\u0001\u0017\u0001"+
		"\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001"+
		"\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001"+
		"\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001"+
		"\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001"+
		"\u0017\u0001\u0017\u0001\u0017\u0003\u0017\u0102\b\u0017\u0001\u0018\u0001"+
		"\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0003"+
		"\u0018\u010b\b\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001"+
		"\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001"+
		"\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001"+
		"\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001"+
		"\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0003\u0018\u0128"+
		"\b\u0018\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001"+
		"\u0019\u0001\u001a\u0001\u001a\u0001\u001a\u0000\u0001\u0018\u001b\u0000"+
		"\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018\u001a\u001c"+
		"\u001e \"$&(*,.024\u0000\u0003\u0001\u0000\n\u000b\u0001\u0000\f\r\u0001"+
		"\u0000\u0015\u0017\u0136\u00006\u0001\u0000\u0000\u0000\u0002C\u0001\u0000"+
		"\u0000\u0000\u0004H\u0001\u0000\u0000\u0000\u0006W\u0001\u0000\u0000\u0000"+
		"\bY\u0001\u0000\u0000\u0000\n]\u0001\u0000\u0000\u0000\fc\u0001\u0000"+
		"\u0000\u0000\u000ei\u0001\u0000\u0000\u0000\u0010o\u0001\u0000\u0000\u0000"+
		"\u0012z\u0001\u0000\u0000\u0000\u0014\u0087\u0001\u0000\u0000\u0000\u0016"+
		"\u0092\u0001\u0000\u0000\u0000\u0018\u00a1\u0001\u0000\u0000\u0000\u001a"+
		"\u00ae\u0001\u0000\u0000\u0000\u001c\u00b8\u0001\u0000\u0000\u0000\u001e"+
		"\u00ba\u0001\u0000\u0000\u0000 \u00c2\u0001\u0000\u0000\u0000\"\u00c6"+
		"\u0001\u0000\u0000\u0000$\u00cf\u0001\u0000\u0000\u0000&\u00d6\u0001\u0000"+
		"\u0000\u0000(\u00da\u0001\u0000\u0000\u0000*\u00de\u0001\u0000\u0000\u0000"+
		",\u00e1\u0001\u0000\u0000\u0000.\u0101\u0001\u0000\u0000\u00000\u0127"+
		"\u0001\u0000\u0000\u00002\u0129\u0001\u0000\u0000\u00004\u012f\u0001\u0000"+
		"\u0000\u000068\u0003\u0002\u0001\u000079\u0003\u0006\u0003\u000087\u0001"+
		"\u0000\u0000\u00009:\u0001\u0000\u0000\u0000:8\u0001\u0000\u0000\u0000"+
		":;\u0001\u0000\u0000\u0000;=\u0001\u0000\u0000\u0000<>\u0003\u001e\u000f"+
		"\u0000=<\u0001\u0000\u0000\u0000=>\u0001\u0000\u0000\u0000>?\u0001\u0000"+
		"\u0000\u0000?A\u0003$\u0012\u0000@B\u0003\"\u0011\u0000A@\u0001\u0000"+
		"\u0000\u0000AB\u0001\u0000\u0000\u0000B\u0001\u0001\u0000\u0000\u0000"+
		"CD\u0005\u0001\u0000\u0000DE\u0005\u0002\u0000\u0000EF\u0003\u0004\u0002"+
		"\u0000FG\u0005\u0003\u0000\u0000G\u0003\u0001\u0000\u0000\u0000HK\u0005"+
		"\'\u0000\u0000IJ\u0005\u0004\u0000\u0000JL\u0005\'\u0000\u0000KI\u0001"+
		"\u0000\u0000\u0000LM\u0001\u0000\u0000\u0000MK\u0001\u0000\u0000\u0000"+
		"MN\u0001\u0000\u0000\u0000N\u0005\u0001\u0000\u0000\u0000OX\u0003\b\u0004"+
		"\u0000PX\u0003\n\u0005\u0000QX\u0003\f\u0006\u0000RX\u0003\u000e\u0007"+
		"\u0000SX\u0003\u0010\b\u0000TX\u0003\u0012\t\u0000UX\u0003\u0014\n\u0000"+
		"VX\u0003\u0016\u000b\u0000WO\u0001\u0000\u0000\u0000WP\u0001\u0000\u0000"+
		"\u0000WQ\u0001\u0000\u0000\u0000WR\u0001\u0000\u0000\u0000WS\u0001\u0000"+
		"\u0000\u0000WT\u0001\u0000\u0000\u0000WU\u0001\u0000\u0000\u0000WV\u0001"+
		"\u0000\u0000\u0000X\u0007\u0001\u0000\u0000\u0000YZ\u0005\u001e\u0000"+
		"\u0000Z[\u0005&\u0000\u0000[\\\u0005\u0003\u0000\u0000\\\t\u0001\u0000"+
		"\u0000\u0000]^\u0005\u001f\u0000\u0000^_\u0005&\u0000\u0000_`\u0005\u0005"+
		"\u0000\u0000`a\u0003\u001a\r\u0000ab\u0005\u0003\u0000\u0000b\u000b\u0001"+
		"\u0000\u0000\u0000cd\u0005\u001d\u0000\u0000de\u0005&\u0000\u0000ef\u0005"+
		"\u0005\u0000\u0000fg\u0003\u0018\f\u0000gh\u0005\u0003\u0000\u0000h\r"+
		"\u0001\u0000\u0000\u0000ij\u0005\u001c\u0000\u0000jk\u0005&\u0000\u0000"+
		"kl\u0005\u0005\u0000\u0000lm\u0003\u0018\f\u0000mn\u0005\u0003\u0000\u0000"+
		"n\u000f\u0001\u0000\u0000\u0000op\u0005\u0019\u0000\u0000pq\u0005&\u0000"+
		"\u0000qr\u0005\u0006\u0000\u0000rs\u0003\u001c\u000e\u0000st\u0005\u0007"+
		"\u0000\u0000tu\u0003\u0018\f\u0000uv\u0005\u0007\u0000\u0000vw\u0005&"+
		"\u0000\u0000wx\u0005\b\u0000\u0000xy\u0005\u0003\u0000\u0000y\u0011\u0001"+
		"\u0000\u0000\u0000z{\u0005\u001a\u0000\u0000{|\u0005&\u0000\u0000|}\u0005"+
		"\u0006\u0000\u0000}~\u0003\u001c\u000e\u0000~\u007f\u0005\u0007\u0000"+
		"\u0000\u007f\u0080\u0003\u0018\f\u0000\u0080\u0081\u0005\u0007\u0000\u0000"+
		"\u0081\u0082\u0003\u0018\f\u0000\u0082\u0083\u0005\u0007\u0000\u0000\u0083"+
		"\u0084\u0005&\u0000\u0000\u0084\u0085\u0005\b\u0000\u0000\u0085\u0086"+
		"\u0005\u0003\u0000\u0000\u0086\u0013\u0001\u0000\u0000\u0000\u0087\u0088"+
		"\u0005\u001b\u0000\u0000\u0088\u0089\u0005&\u0000\u0000\u0089\u008a\u0005"+
		"\u0006\u0000\u0000\u008a\u008b\u0003\u001c\u000e\u0000\u008b\u008c\u0005"+
		"\u0007\u0000\u0000\u008c\u008d\u0003\u0018\f\u0000\u008d\u008e\u0005\u0007"+
		"\u0000\u0000\u008e\u008f\u0005&\u0000\u0000\u008f\u0090\u0005\b\u0000"+
		"\u0000\u0090\u0091\u0005\u0003\u0000\u0000\u0091\u0015\u0001\u0000\u0000"+
		"\u0000\u0092\u0093\u0005\u0018\u0000\u0000\u0093\u0094\u0005&\u0000\u0000"+
		"\u0094\u0095\u0005\u0006\u0000\u0000\u0095\u0096\u0003\u001c\u000e\u0000"+
		"\u0096\u0097\u0005\u0007\u0000\u0000\u0097\u0098\u0003\u0018\f\u0000\u0098"+
		"\u0099\u0005\u0007\u0000\u0000\u0099\u009a\u0005&\u0000\u0000\u009a\u009b"+
		"\u0005\b\u0000\u0000\u009b\u009c\u0005\u0003\u0000\u0000\u009c\u0017\u0001"+
		"\u0000\u0000\u0000\u009d\u009e\u0006\f\uffff\uffff\u0000\u009e\u00a2\u0005"+
		"\'\u0000\u0000\u009f\u00a2\u0005\u000e\u0000\u0000\u00a0\u00a2\u0005&"+
		"\u0000\u0000\u00a1\u009d\u0001\u0000\u0000\u0000\u00a1\u009f\u0001\u0000"+
		"\u0000\u0000\u00a1\u00a0\u0001\u0000\u0000\u0000\u00a2\u00ab\u0001\u0000"+
		"\u0000\u0000\u00a3\u00a4\n\u0003\u0000\u0000\u00a4\u00a5\u0007\u0000\u0000"+
		"\u0000\u00a5\u00aa\u0003\u0018\f\u0004\u00a6\u00a7\n\u0002\u0000\u0000"+
		"\u00a7\u00a8\u0007\u0001\u0000\u0000\u00a8\u00aa\u0003\u0018\f\u0003\u00a9"+
		"\u00a3\u0001\u0000\u0000\u0000\u00a9\u00a6\u0001\u0000\u0000\u0000\u00aa"+
		"\u00ad\u0001\u0000\u0000\u0000\u00ab\u00a9\u0001\u0000\u0000\u0000\u00ab"+
		"\u00ac\u0001\u0000\u0000\u0000\u00ac\u0019\u0001\u0000\u0000\u0000\u00ad"+
		"\u00ab\u0001\u0000\u0000\u0000\u00ae\u00af\u0005\u0006\u0000\u0000\u00af"+
		"\u00b0\u0005\'\u0000\u0000\u00b0\u00b1\u0005\u0007\u0000\u0000\u00b1\u00b2"+
		"\u0005\'\u0000\u0000\u00b2\u00b3\u0005\u0007\u0000\u0000\u00b3\u00b4\u0005"+
		"\'\u0000\u0000\u00b4\u00b5\u0005\b\u0000\u0000\u00b5\u001b\u0001\u0000"+
		"\u0000\u0000\u00b6\u00b9\u0003\u001a\r\u0000\u00b7\u00b9\u0005&\u0000"+
		"\u0000\u00b8\u00b6\u0001\u0000\u0000\u0000\u00b8\u00b7\u0001\u0000\u0000"+
		"\u0000\u00b9\u001d\u0001\u0000\u0000\u0000\u00ba\u00bc\u0005\"\u0000\u0000"+
		"\u00bb\u00bd\u0003(\u0014\u0000\u00bc\u00bb\u0001\u0000\u0000\u0000\u00bd"+
		"\u00be\u0001\u0000\u0000\u0000\u00be\u00bc\u0001\u0000\u0000\u0000\u00be"+
		"\u00bf\u0001\u0000\u0000\u0000\u00bf\u00c0\u0001\u0000\u0000\u0000\u00c0"+
		"\u00c1\u0005#\u0000\u0000\u00c1\u001f\u0001\u0000\u0000\u0000\u00c2\u00c3"+
		"\u0005 \u0000\u0000\u00c3\u00c4\u0003,\u0016\u0000\u00c4\u00c5\u0005!"+
		"\u0000\u0000\u00c5!\u0001\u0000\u0000\u0000\u00c6\u00c8\u0005$\u0000\u0000"+
		"\u00c7\u00c9\u0003*\u0015\u0000\u00c8\u00c7\u0001\u0000\u0000\u0000\u00c9"+
		"\u00ca\u0001\u0000\u0000\u0000\u00ca\u00c8\u0001\u0000\u0000\u0000\u00ca"+
		"\u00cb\u0001\u0000\u0000\u0000\u00cb\u00cc\u0001\u0000\u0000\u0000\u00cc"+
		"\u00cd\u0005%\u0000\u0000\u00cd#\u0001\u0000\u0000\u0000\u00ce\u00d0\u0003"+
		"&\u0013\u0000\u00cf\u00ce\u0001\u0000\u0000\u0000\u00d0\u00d1\u0001\u0000"+
		"\u0000\u0000\u00d1\u00cf\u0001\u0000\u0000\u0000\u00d1\u00d2\u0001\u0000"+
		"\u0000\u0000\u00d2%\u0001\u0000\u0000\u0000\u00d3\u00d7\u0003.\u0017\u0000"+
		"\u00d4\u00d7\u00032\u0019\u0000\u00d5\u00d7\u0003 \u0010\u0000\u00d6\u00d3"+
		"\u0001\u0000\u0000\u0000\u00d6\u00d4\u0001\u0000\u0000\u0000\u00d6\u00d5"+
		"\u0001\u0000\u0000\u0000\u00d7\'\u0001\u0000\u0000\u0000\u00d8\u00db\u0003"+
		".\u0017\u0000\u00d9\u00db\u0003 \u0010\u0000\u00da\u00d8\u0001\u0000\u0000"+
		"\u0000\u00da\u00d9\u0001\u0000\u0000\u0000\u00db)\u0001\u0000\u0000\u0000"+
		"\u00dc\u00df\u0003.\u0017\u0000\u00dd\u00df\u0003 \u0010\u0000\u00de\u00dc"+
		"\u0001\u0000\u0000\u0000\u00de\u00dd\u0001\u0000\u0000\u0000\u00df+\u0001"+
		"\u0000\u0000\u0000\u00e0\u00e2\u0003.\u0017\u0000\u00e1\u00e0\u0001\u0000"+
		"\u0000\u0000\u00e2\u00e3\u0001\u0000\u0000\u0000\u00e3\u00e1\u0001\u0000"+
		"\u0000\u0000\u00e3\u00e4\u0001\u0000\u0000\u0000\u00e4-\u0001\u0000\u0000"+
		"\u0000\u00e5\u00e6\u0005&\u0000\u0000\u00e6\u00e7\u0005\u0004\u0000\u0000"+
		"\u00e7\u00e8\u00030\u0018\u0000\u00e8\u00e9\u0005\u0003\u0000\u0000\u00e9"+
		"\u0102\u0001\u0000\u0000\u0000\u00ea\u00eb\u0005&\u0000\u0000\u00eb\u00ec"+
		"\u0005\u0005\u0000\u0000\u00ec\u00ed\u0003\u0018\f\u0000\u00ed\u00ee\u0005"+
		"\u0003\u0000\u0000\u00ee\u0102\u0001\u0000\u0000\u0000\u00ef\u00f0\u0005"+
		"&\u0000\u0000\u00f0\u00f1\u0005\u0006\u0000\u0000\u00f1\u00f2\u0003\u001c"+
		"\u000e\u0000\u00f2\u00f3\u0005\u0007\u0000\u0000\u00f3\u00f4\u0003\u0018"+
		"\f\u0000\u00f4\u00f5\u0005\u0007\u0000\u0000\u00f5\u00f6\u0003\u0018\f"+
		"\u0000\u00f6\u00f7\u0005\b\u0000\u0000\u00f7\u00f8\u0005\u0003\u0000\u0000"+
		"\u00f8\u0102\u0001\u0000\u0000\u0000\u00f9\u00fa\u0005&\u0000\u0000\u00fa"+
		"\u00fb\u0005\u0006\u0000\u0000\u00fb\u00fc\u0003\u001c\u000e\u0000\u00fc"+
		"\u00fd\u0005\u0007\u0000\u0000\u00fd\u00fe\u0003\u0018\f\u0000\u00fe\u00ff"+
		"\u0005\b\u0000\u0000\u00ff\u0100\u0005\u0003\u0000\u0000\u0100\u0102\u0001"+
		"\u0000\u0000\u0000\u0101\u00e5\u0001\u0000\u0000\u0000\u0101\u00ea\u0001"+
		"\u0000\u0000\u0000\u0101\u00ef\u0001\u0000\u0000\u0000\u0101\u00f9\u0001"+
		"\u0000\u0000\u0000\u0102/\u0001\u0000\u0000\u0000\u0103\u0104\u0005\u000f"+
		"\u0000\u0000\u0104\u0105\u0005\u0006\u0000\u0000\u0105\u0106\u00034\u001a"+
		"\u0000\u0106\u0107\u0005\b\u0000\u0000\u0107\u0128\u0001\u0000\u0000\u0000"+
		"\u0108\u010a\u0005\u0010\u0000\u0000\u0109\u010b\u0005\t\u0000\u0000\u010a"+
		"\u0109\u0001\u0000\u0000\u0000\u010a\u010b\u0001\u0000\u0000\u0000\u010b"+
		"\u0128\u0001\u0000\u0000\u0000\u010c\u010d\u0005\u0011\u0000\u0000\u010d"+
		"\u010e\u0005\u0006\u0000\u0000\u010e\u010f\u0003\u001c\u000e\u0000\u010f"+
		"\u0110\u0005\u0007\u0000\u0000\u0110\u0111\u0003\u0018\f\u0000\u0111\u0112"+
		"\u0005\u0007\u0000\u0000\u0112\u0113\u0003\u0018\f\u0000\u0113\u0114\u0005"+
		"\b\u0000\u0000\u0114\u0128\u0001\u0000\u0000\u0000\u0115\u0116\u0005\u0012"+
		"\u0000\u0000\u0116\u0117\u0005\u0006\u0000\u0000\u0117\u0118\u0003\u001c"+
		"\u000e\u0000\u0118\u0119\u0005\u0007\u0000\u0000\u0119\u011a\u0003\u0018"+
		"\f\u0000\u011a\u011b\u0005\b\u0000\u0000\u011b\u0128\u0001\u0000\u0000"+
		"\u0000\u011c\u011d\u0005\u0013\u0000\u0000\u011d\u011e\u0005\u0006\u0000"+
		"\u0000\u011e\u011f\u0003\u001c\u000e\u0000\u011f\u0120\u0005\u0007\u0000"+
		"\u0000\u0120\u0121\u0003\u001c\u000e\u0000\u0121\u0122\u0005\u0007\u0000"+
		"\u0000\u0122\u0123\u0003\u0018\f\u0000\u0123\u0124\u0005\u0007\u0000\u0000"+
		"\u0124\u0125\u0003\u0018\f\u0000\u0125\u0126\u0005\b\u0000\u0000\u0126"+
		"\u0128\u0001\u0000\u0000\u0000\u0127\u0103\u0001\u0000\u0000\u0000\u0127"+
		"\u0108\u0001\u0000\u0000\u0000\u0127\u010c\u0001\u0000\u0000\u0000\u0127"+
		"\u0115\u0001\u0000\u0000\u0000\u0127\u011c\u0001\u0000\u0000\u0000\u0128"+
		"1\u0001\u0000\u0000\u0000\u0129\u012a\u0005\u0014\u0000\u0000\u012a\u012b"+
		"\u0005\u0006\u0000\u0000\u012b\u012c\u0003\u0018\f\u0000\u012c\u012d\u0005"+
		"\b\u0000\u0000\u012d\u012e\u0005\u0003\u0000\u0000\u012e3\u0001\u0000"+
		"\u0000\u0000\u012f\u0130\u0007\u0002\u0000\u0000\u01305\u0001\u0000\u0000"+
		"\u0000\u0013:=AMW\u00a1\u00a9\u00ab\u00b8\u00be\u00ca\u00d1\u00d6\u00da"+
		"\u00de\u00e3\u0101\u010a\u0127";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}