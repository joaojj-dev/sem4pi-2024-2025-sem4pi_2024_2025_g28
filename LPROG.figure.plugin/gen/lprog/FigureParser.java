// Generated from C:/Users/dinis/IdeaProjects/sem4pi-2024-2025-sem4pi_2024_2025_g28/LPROG.figure.plugin/src/main/java/lprog/Figure.g4 by ANTLR 4.13.2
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
public class FigureParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		T__0=1, T__1=2, T__2=3, T__3=4, T__4=5, T__5=6, T__6=7, T__7=8, T__8=9, 
		MUL=10, DIV=11, ADD=12, SUB=13, PI=14, LIGHTSON=15, LIGHTSOFF=16, MOVE=17, 
		MOVEPOS=18, ROTATE=19, PAUSE=20, RED=21, GREEN=22, YELLOW=23, CIRCUMFERENCE=24, 
		LINE=25, RECTANGLE=26, CIRCLE=27, DISTANCE=28, VELOCITY=29, DRONETYPE=30, 
		POSITION=31, GROUP=32, ENDGROUP=33, BEFORE=34, ENDBEFORE=35, AFTER=36, 
		ENDAFTER=37, ID=38, NUMBER=39, WS=40, COMMENT=41;
	public static final int
		RULE_program = 0, RULE_header = 1, RULE_versionNumber = 2, RULE_declaration = 3, 
		RULE_droneTypeDeclaration = 4, RULE_positionDeclaration = 5, RULE_velocityDeclaration = 6, 
		RULE_distanceDeclaration = 7, RULE_lineDeclaration = 8, RULE_rectangleDeclaration = 9, 
		RULE_circleDeclaration = 10, RULE_circumferenceDeclaration = 11, RULE_expression = 12, 
		RULE_vector = 13, RULE_vectorParam = 14, RULE_beforeBlock = 15, RULE_groupBlock = 16, 
		RULE_afterBlock = 17, RULE_executionBlock = 18, RULE_executionElement = 19, 
		RULE_beforeElement = 20, RULE_afterElement = 21, RULE_statementBlock = 22, 
		RULE_statement = 23, RULE_methodCall = 24, RULE_pause = 25, RULE_color = 26, 
		RULE_divMulOperation = 27, RULE_addSubOperation = 28, RULE_id = 29, RULE_number = 30, 
		RULE_space = 31;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "header", "versionNumber", "declaration", "droneTypeDeclaration", 
			"positionDeclaration", "velocityDeclaration", "distanceDeclaration", 
			"lineDeclaration", "rectangleDeclaration", "circleDeclaration", "circumferenceDeclaration", 
			"expression", "vector", "vectorParam", "beforeBlock", "groupBlock", "afterBlock", 
			"executionBlock", "executionElement", "beforeElement", "afterElement", 
			"statementBlock", "statement", "methodCall", "pause", "color", "divMulOperation", 
			"addSubOperation", "id", "number", "space"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'DSL'", "'version'", "';'", "'.'", "'='", "'('", "','", "')'", 
			"'()'", "'*'", "'/'", "'+'", "'-'", "'PI'", "'lightsOn'", "'lightsOff'", 
			"'move'", "'movePos'", "'rotate'", "'pause'", "'RED'", "'GREEN'", "'YELLOW'", 
			"'Circumference'", "'Line'", "'Rectangle'", "'Circle'", "'Distance'", 
			"'Velocity'", "'DroneType'", "'Position'", "'group'", "'endgroup'", "'before'", 
			"'endbefore'", "'after'", "'endafter'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, null, null, null, null, null, null, null, null, "MUL", "DIV", 
			"ADD", "SUB", "PI", "LIGHTSON", "LIGHTSOFF", "MOVE", "MOVEPOS", "ROTATE", 
			"PAUSE", "RED", "GREEN", "YELLOW", "CIRCUMFERENCE", "LINE", "RECTANGLE", 
			"CIRCLE", "DISTANCE", "VELOCITY", "DRONETYPE", "POSITION", "GROUP", "ENDGROUP", 
			"BEFORE", "ENDBEFORE", "AFTER", "ENDAFTER", "ID", "NUMBER", "WS", "COMMENT"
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
	public String getGrammarFileName() { return "Figure.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public FigureParser(TokenStream input) {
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
			if ( listener instanceof FigureListener ) ((FigureListener)listener).enterProgram(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FigureListener ) ((FigureListener)listener).exitProgram(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FigureVisitor ) return ((FigureVisitor<? extends T>)visitor).visitProgram(this);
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
			setState(64);
			header();
			setState(66); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(65);
				declaration();
				}
				}
				setState(68); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & 4278190080L) != 0) );
			setState(71);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==BEFORE) {
				{
				setState(70);
				beforeBlock();
				}
			}

			setState(73);
			executionBlock();
			setState(75);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==AFTER) {
				{
				setState(74);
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
			if ( listener instanceof FigureListener ) ((FigureListener)listener).enterHeader(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FigureListener ) ((FigureListener)listener).exitHeader(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FigureVisitor ) return ((FigureVisitor<? extends T>)visitor).visitHeader(this);
			else return visitor.visitChildren(this);
		}
	}

	public final HeaderContext header() throws RecognitionException {
		HeaderContext _localctx = new HeaderContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_header);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(77);
			match(T__0);
			setState(78);
			match(T__1);
			setState(79);
			versionNumber();
			setState(80);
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
		public List<TerminalNode> NUMBER() { return getTokens(FigureParser.NUMBER); }
		public TerminalNode NUMBER(int i) {
			return getToken(FigureParser.NUMBER, i);
		}
		public VersionNumberContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_versionNumber; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FigureListener ) ((FigureListener)listener).enterVersionNumber(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FigureListener ) ((FigureListener)listener).exitVersionNumber(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FigureVisitor ) return ((FigureVisitor<? extends T>)visitor).visitVersionNumber(this);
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
			setState(82);
			match(NUMBER);
			setState(85); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(83);
				match(T__3);
				setState(84);
				match(NUMBER);
				}
				}
				setState(87); 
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
			if ( listener instanceof FigureListener ) ((FigureListener)listener).enterDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FigureListener ) ((FigureListener)listener).exitDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FigureVisitor ) return ((FigureVisitor<? extends T>)visitor).visitDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeclarationContext declaration() throws RecognitionException {
		DeclarationContext _localctx = new DeclarationContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_declaration);
		try {
			setState(97);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case DRONETYPE:
				enterOuterAlt(_localctx, 1);
				{
				setState(89);
				droneTypeDeclaration();
				}
				break;
			case POSITION:
				enterOuterAlt(_localctx, 2);
				{
				setState(90);
				positionDeclaration();
				}
				break;
			case VELOCITY:
				enterOuterAlt(_localctx, 3);
				{
				setState(91);
				velocityDeclaration();
				}
				break;
			case DISTANCE:
				enterOuterAlt(_localctx, 4);
				{
				setState(92);
				distanceDeclaration();
				}
				break;
			case LINE:
				enterOuterAlt(_localctx, 5);
				{
				setState(93);
				lineDeclaration();
				}
				break;
			case RECTANGLE:
				enterOuterAlt(_localctx, 6);
				{
				setState(94);
				rectangleDeclaration();
				}
				break;
			case CIRCLE:
				enterOuterAlt(_localctx, 7);
				{
				setState(95);
				circleDeclaration();
				}
				break;
			case CIRCUMFERENCE:
				enterOuterAlt(_localctx, 8);
				{
				setState(96);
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
		public TerminalNode DRONETYPE() { return getToken(FigureParser.DRONETYPE, 0); }
		public TerminalNode ID() { return getToken(FigureParser.ID, 0); }
		public DroneTypeDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_droneTypeDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FigureListener ) ((FigureListener)listener).enterDroneTypeDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FigureListener ) ((FigureListener)listener).exitDroneTypeDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FigureVisitor ) return ((FigureVisitor<? extends T>)visitor).visitDroneTypeDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DroneTypeDeclarationContext droneTypeDeclaration() throws RecognitionException {
		DroneTypeDeclarationContext _localctx = new DroneTypeDeclarationContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_droneTypeDeclaration);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(99);
			match(DRONETYPE);
			setState(100);
			match(ID);
			setState(101);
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
		public TerminalNode POSITION() { return getToken(FigureParser.POSITION, 0); }
		public TerminalNode ID() { return getToken(FigureParser.ID, 0); }
		public VectorContext vector() {
			return getRuleContext(VectorContext.class,0);
		}
		public PositionDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_positionDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FigureListener ) ((FigureListener)listener).enterPositionDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FigureListener ) ((FigureListener)listener).exitPositionDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FigureVisitor ) return ((FigureVisitor<? extends T>)visitor).visitPositionDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PositionDeclarationContext positionDeclaration() throws RecognitionException {
		PositionDeclarationContext _localctx = new PositionDeclarationContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_positionDeclaration);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(103);
			match(POSITION);
			setState(104);
			match(ID);
			setState(105);
			match(T__4);
			setState(106);
			vector();
			setState(107);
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
		public TerminalNode VELOCITY() { return getToken(FigureParser.VELOCITY, 0); }
		public TerminalNode ID() { return getToken(FigureParser.ID, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public VelocityDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_velocityDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FigureListener ) ((FigureListener)listener).enterVelocityDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FigureListener ) ((FigureListener)listener).exitVelocityDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FigureVisitor ) return ((FigureVisitor<? extends T>)visitor).visitVelocityDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VelocityDeclarationContext velocityDeclaration() throws RecognitionException {
		VelocityDeclarationContext _localctx = new VelocityDeclarationContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_velocityDeclaration);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(109);
			match(VELOCITY);
			setState(110);
			match(ID);
			setState(111);
			match(T__4);
			setState(112);
			expression(0);
			setState(113);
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
		public TerminalNode DISTANCE() { return getToken(FigureParser.DISTANCE, 0); }
		public TerminalNode ID() { return getToken(FigureParser.ID, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public DistanceDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_distanceDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FigureListener ) ((FigureListener)listener).enterDistanceDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FigureListener ) ((FigureListener)listener).exitDistanceDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FigureVisitor ) return ((FigureVisitor<? extends T>)visitor).visitDistanceDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DistanceDeclarationContext distanceDeclaration() throws RecognitionException {
		DistanceDeclarationContext _localctx = new DistanceDeclarationContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_distanceDeclaration);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(115);
			match(DISTANCE);
			setState(116);
			match(ID);
			setState(117);
			match(T__4);
			setState(118);
			expression(0);
			setState(119);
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
		public TerminalNode LINE() { return getToken(FigureParser.LINE, 0); }
		public List<TerminalNode> ID() { return getTokens(FigureParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(FigureParser.ID, i);
		}
		public VectorParamContext vectorParam() {
			return getRuleContext(VectorParamContext.class,0);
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
			if ( listener instanceof FigureListener ) ((FigureListener)listener).enterLineDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FigureListener ) ((FigureListener)listener).exitLineDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FigureVisitor ) return ((FigureVisitor<? extends T>)visitor).visitLineDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final LineDeclarationContext lineDeclaration() throws RecognitionException {
		LineDeclarationContext _localctx = new LineDeclarationContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_lineDeclaration);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(121);
			match(LINE);
			setState(122);
			match(ID);
			setState(123);
			match(T__5);
			setState(124);
			vectorParam();
			setState(125);
			match(T__6);
			setState(126);
			expression(0);
			setState(127);
			match(T__6);
			setState(128);
			match(ID);
			setState(129);
			match(T__7);
			setState(130);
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
		public TerminalNode RECTANGLE() { return getToken(FigureParser.RECTANGLE, 0); }
		public List<TerminalNode> ID() { return getTokens(FigureParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(FigureParser.ID, i);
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
		public RectangleDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_rectangleDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FigureListener ) ((FigureListener)listener).enterRectangleDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FigureListener ) ((FigureListener)listener).exitRectangleDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FigureVisitor ) return ((FigureVisitor<? extends T>)visitor).visitRectangleDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final RectangleDeclarationContext rectangleDeclaration() throws RecognitionException {
		RectangleDeclarationContext _localctx = new RectangleDeclarationContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_rectangleDeclaration);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(132);
			match(RECTANGLE);
			setState(133);
			match(ID);
			setState(134);
			match(T__5);
			setState(135);
			vectorParam();
			setState(136);
			match(T__6);
			setState(137);
			expression(0);
			setState(138);
			match(T__6);
			setState(139);
			expression(0);
			setState(140);
			match(T__6);
			setState(141);
			match(ID);
			setState(142);
			match(T__7);
			setState(143);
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
		public TerminalNode CIRCLE() { return getToken(FigureParser.CIRCLE, 0); }
		public List<TerminalNode> ID() { return getTokens(FigureParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(FigureParser.ID, i);
		}
		public VectorParamContext vectorParam() {
			return getRuleContext(VectorParamContext.class,0);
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
			if ( listener instanceof FigureListener ) ((FigureListener)listener).enterCircleDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FigureListener ) ((FigureListener)listener).exitCircleDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FigureVisitor ) return ((FigureVisitor<? extends T>)visitor).visitCircleDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CircleDeclarationContext circleDeclaration() throws RecognitionException {
		CircleDeclarationContext _localctx = new CircleDeclarationContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_circleDeclaration);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(145);
			match(CIRCLE);
			setState(146);
			match(ID);
			setState(147);
			match(T__5);
			setState(148);
			vectorParam();
			setState(149);
			match(T__6);
			setState(150);
			expression(0);
			setState(151);
			match(T__6);
			setState(152);
			match(ID);
			setState(153);
			match(T__7);
			setState(154);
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
		public TerminalNode CIRCUMFERENCE() { return getToken(FigureParser.CIRCUMFERENCE, 0); }
		public List<TerminalNode> ID() { return getTokens(FigureParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(FigureParser.ID, i);
		}
		public VectorParamContext vectorParam() {
			return getRuleContext(VectorParamContext.class,0);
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
			if ( listener instanceof FigureListener ) ((FigureListener)listener).enterCircumferenceDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FigureListener ) ((FigureListener)listener).exitCircumferenceDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FigureVisitor ) return ((FigureVisitor<? extends T>)visitor).visitCircumferenceDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CircumferenceDeclarationContext circumferenceDeclaration() throws RecognitionException {
		CircumferenceDeclarationContext _localctx = new CircumferenceDeclarationContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_circumferenceDeclaration);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(156);
			match(CIRCUMFERENCE);
			setState(157);
			match(ID);
			setState(158);
			match(T__5);
			setState(159);
			vectorParam();
			setState(160);
			match(T__6);
			setState(161);
			expression(0);
			setState(162);
			match(T__6);
			setState(163);
			match(ID);
			setState(164);
			match(T__7);
			setState(165);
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
		public TerminalNode NUMBER() { return getToken(FigureParser.NUMBER, 0); }
		public TerminalNode PI() { return getToken(FigureParser.PI, 0); }
		public TerminalNode ID() { return getToken(FigureParser.ID, 0); }
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode MUL() { return getToken(FigureParser.MUL, 0); }
		public TerminalNode DIV() { return getToken(FigureParser.DIV, 0); }
		public TerminalNode ADD() { return getToken(FigureParser.ADD, 0); }
		public TerminalNode SUB() { return getToken(FigureParser.SUB, 0); }
		public ExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FigureListener ) ((FigureListener)listener).enterExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FigureListener ) ((FigureListener)listener).exitExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FigureVisitor ) return ((FigureVisitor<? extends T>)visitor).visitExpression(this);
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
			setState(171);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case NUMBER:
				{
				setState(168);
				match(NUMBER);
				}
				break;
			case PI:
				{
				setState(169);
				match(PI);
				}
				break;
			case ID:
				{
				setState(170);
				match(ID);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			_ctx.stop = _input.LT(-1);
			setState(181);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,7,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(179);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,6,_ctx) ) {
					case 1:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(173);
						if (!(precpred(_ctx, 3))) throw new FailedPredicateException(this, "precpred(_ctx, 3)");
						setState(174);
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
						setState(175);
						expression(4);
						}
						break;
					case 2:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(176);
						if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
						setState(177);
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
						setState(178);
						expression(3);
						}
						break;
					}
					} 
				}
				setState(183);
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
		public List<TerminalNode> NUMBER() { return getTokens(FigureParser.NUMBER); }
		public TerminalNode NUMBER(int i) {
			return getToken(FigureParser.NUMBER, i);
		}
		public VectorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_vector; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FigureListener ) ((FigureListener)listener).enterVector(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FigureListener ) ((FigureListener)listener).exitVector(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FigureVisitor ) return ((FigureVisitor<? extends T>)visitor).visitVector(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VectorContext vector() throws RecognitionException {
		VectorContext _localctx = new VectorContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_vector);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(184);
			match(T__5);
			setState(185);
			match(NUMBER);
			setState(186);
			match(T__6);
			setState(187);
			match(NUMBER);
			setState(188);
			match(T__6);
			setState(189);
			match(NUMBER);
			setState(190);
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
	public static class VectorParamContext extends ParserRuleContext {
		public VectorContext vector() {
			return getRuleContext(VectorContext.class,0);
		}
		public TerminalNode ID() { return getToken(FigureParser.ID, 0); }
		public VectorParamContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_vectorParam; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FigureListener ) ((FigureListener)listener).enterVectorParam(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FigureListener ) ((FigureListener)listener).exitVectorParam(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FigureVisitor ) return ((FigureVisitor<? extends T>)visitor).visitVectorParam(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VectorParamContext vectorParam() throws RecognitionException {
		VectorParamContext _localctx = new VectorParamContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_vectorParam);
		try {
			setState(194);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__5:
				enterOuterAlt(_localctx, 1);
				{
				setState(192);
				vector();
				}
				break;
			case ID:
				enterOuterAlt(_localctx, 2);
				{
				setState(193);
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
		public TerminalNode BEFORE() { return getToken(FigureParser.BEFORE, 0); }
		public TerminalNode ENDBEFORE() { return getToken(FigureParser.ENDBEFORE, 0); }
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
			if ( listener instanceof FigureListener ) ((FigureListener)listener).enterBeforeBlock(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FigureListener ) ((FigureListener)listener).exitBeforeBlock(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FigureVisitor ) return ((FigureVisitor<? extends T>)visitor).visitBeforeBlock(this);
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
			setState(196);
			match(BEFORE);
			setState(198); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(197);
				beforeElement();
				}
				}
				setState(200); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==GROUP || _la==ID );
			setState(202);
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
		public TerminalNode GROUP() { return getToken(FigureParser.GROUP, 0); }
		public StatementBlockContext statementBlock() {
			return getRuleContext(StatementBlockContext.class,0);
		}
		public TerminalNode ENDGROUP() { return getToken(FigureParser.ENDGROUP, 0); }
		public GroupBlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_groupBlock; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FigureListener ) ((FigureListener)listener).enterGroupBlock(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FigureListener ) ((FigureListener)listener).exitGroupBlock(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FigureVisitor ) return ((FigureVisitor<? extends T>)visitor).visitGroupBlock(this);
			else return visitor.visitChildren(this);
		}
	}

	public final GroupBlockContext groupBlock() throws RecognitionException {
		GroupBlockContext _localctx = new GroupBlockContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_groupBlock);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(204);
			match(GROUP);
			setState(205);
			statementBlock();
			setState(206);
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
		public TerminalNode AFTER() { return getToken(FigureParser.AFTER, 0); }
		public TerminalNode ENDAFTER() { return getToken(FigureParser.ENDAFTER, 0); }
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
			if ( listener instanceof FigureListener ) ((FigureListener)listener).enterAfterBlock(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FigureListener ) ((FigureListener)listener).exitAfterBlock(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FigureVisitor ) return ((FigureVisitor<? extends T>)visitor).visitAfterBlock(this);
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
			setState(208);
			match(AFTER);
			setState(210); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(209);
				afterElement();
				}
				}
				setState(212); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==GROUP || _la==ID );
			setState(214);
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
			if ( listener instanceof FigureListener ) ((FigureListener)listener).enterExecutionBlock(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FigureListener ) ((FigureListener)listener).exitExecutionBlock(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FigureVisitor ) return ((FigureVisitor<? extends T>)visitor).visitExecutionBlock(this);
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
			setState(217); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(216);
				executionElement();
				}
				}
				setState(219); 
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
			if ( listener instanceof FigureListener ) ((FigureListener)listener).enterExecutionElement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FigureListener ) ((FigureListener)listener).exitExecutionElement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FigureVisitor ) return ((FigureVisitor<? extends T>)visitor).visitExecutionElement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExecutionElementContext executionElement() throws RecognitionException {
		ExecutionElementContext _localctx = new ExecutionElementContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_executionElement);
		try {
			setState(224);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ID:
				enterOuterAlt(_localctx, 1);
				{
				setState(221);
				statement();
				}
				break;
			case PAUSE:
				enterOuterAlt(_localctx, 2);
				{
				setState(222);
				pause();
				}
				break;
			case GROUP:
				enterOuterAlt(_localctx, 3);
				{
				setState(223);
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
			if ( listener instanceof FigureListener ) ((FigureListener)listener).enterBeforeElement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FigureListener ) ((FigureListener)listener).exitBeforeElement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FigureVisitor ) return ((FigureVisitor<? extends T>)visitor).visitBeforeElement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BeforeElementContext beforeElement() throws RecognitionException {
		BeforeElementContext _localctx = new BeforeElementContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_beforeElement);
		try {
			setState(228);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ID:
				enterOuterAlt(_localctx, 1);
				{
				setState(226);
				statement();
				}
				break;
			case GROUP:
				enterOuterAlt(_localctx, 2);
				{
				setState(227);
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
			if ( listener instanceof FigureListener ) ((FigureListener)listener).enterAfterElement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FigureListener ) ((FigureListener)listener).exitAfterElement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FigureVisitor ) return ((FigureVisitor<? extends T>)visitor).visitAfterElement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AfterElementContext afterElement() throws RecognitionException {
		AfterElementContext _localctx = new AfterElementContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_afterElement);
		try {
			setState(232);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ID:
				enterOuterAlt(_localctx, 1);
				{
				setState(230);
				statement();
				}
				break;
			case GROUP:
				enterOuterAlt(_localctx, 2);
				{
				setState(231);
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
			if ( listener instanceof FigureListener ) ((FigureListener)listener).enterStatementBlock(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FigureListener ) ((FigureListener)listener).exitStatementBlock(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FigureVisitor ) return ((FigureVisitor<? extends T>)visitor).visitStatementBlock(this);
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
			setState(235); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(234);
				statement();
				}
				}
				setState(237); 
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
		public TerminalNode ID() { return getToken(FigureParser.ID, 0); }
		public MethodCallContext methodCall() {
			return getRuleContext(MethodCallContext.class,0);
		}
		public StatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FigureListener ) ((FigureListener)listener).enterStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FigureListener ) ((FigureListener)listener).exitStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FigureVisitor ) return ((FigureVisitor<? extends T>)visitor).visitStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StatementContext statement() throws RecognitionException {
		StatementContext _localctx = new StatementContext(_ctx, getState());
		enterRule(_localctx, 46, RULE_statement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(239);
			match(ID);
			setState(240);
			match(T__3);
			setState(241);
			methodCall();
			setState(242);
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
	public static class MethodCallContext extends ParserRuleContext {
		public TerminalNode LIGHTSON() { return getToken(FigureParser.LIGHTSON, 0); }
		public ColorContext color() {
			return getRuleContext(ColorContext.class,0);
		}
		public TerminalNode LIGHTSOFF() { return getToken(FigureParser.LIGHTSOFF, 0); }
		public TerminalNode MOVE() { return getToken(FigureParser.MOVE, 0); }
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
		public TerminalNode MOVEPOS() { return getToken(FigureParser.MOVEPOS, 0); }
		public TerminalNode ROTATE() { return getToken(FigureParser.ROTATE, 0); }
		public MethodCallContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_methodCall; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FigureListener ) ((FigureListener)listener).enterMethodCall(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FigureListener ) ((FigureListener)listener).exitMethodCall(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FigureVisitor ) return ((FigureVisitor<? extends T>)visitor).visitMethodCall(this);
			else return visitor.visitChildren(this);
		}
	}

	public final MethodCallContext methodCall() throws RecognitionException {
		MethodCallContext _localctx = new MethodCallContext(_ctx, getState());
		enterRule(_localctx, 48, RULE_methodCall);
		int _la;
		try {
			setState(280);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case LIGHTSON:
				enterOuterAlt(_localctx, 1);
				{
				setState(244);
				match(LIGHTSON);
				setState(245);
				match(T__5);
				setState(246);
				color();
				setState(247);
				match(T__7);
				}
				break;
			case LIGHTSOFF:
				enterOuterAlt(_localctx, 2);
				{
				setState(249);
				match(LIGHTSOFF);
				setState(251);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==T__8) {
					{
					setState(250);
					match(T__8);
					}
				}

				}
				break;
			case MOVE:
				enterOuterAlt(_localctx, 3);
				{
				setState(253);
				match(MOVE);
				setState(254);
				match(T__5);
				setState(255);
				vectorParam();
				setState(256);
				match(T__6);
				setState(257);
				expression(0);
				setState(258);
				match(T__6);
				setState(259);
				expression(0);
				setState(260);
				match(T__7);
				}
				break;
			case MOVEPOS:
				enterOuterAlt(_localctx, 4);
				{
				setState(262);
				match(MOVEPOS);
				setState(263);
				match(T__5);
				setState(264);
				vectorParam();
				setState(265);
				match(T__6);
				setState(266);
				expression(0);
				setState(267);
				match(T__7);
				}
				break;
			case ROTATE:
				enterOuterAlt(_localctx, 5);
				{
				setState(269);
				match(ROTATE);
				setState(270);
				match(T__5);
				setState(271);
				vectorParam();
				setState(272);
				match(T__6);
				setState(273);
				vectorParam();
				setState(274);
				match(T__6);
				setState(275);
				expression(0);
				setState(276);
				match(T__6);
				setState(277);
				expression(0);
				setState(278);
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
		public TerminalNode PAUSE() { return getToken(FigureParser.PAUSE, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public PauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_pause; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FigureListener ) ((FigureListener)listener).enterPause(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FigureListener ) ((FigureListener)listener).exitPause(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FigureVisitor ) return ((FigureVisitor<? extends T>)visitor).visitPause(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PauseContext pause() throws RecognitionException {
		PauseContext _localctx = new PauseContext(_ctx, getState());
		enterRule(_localctx, 50, RULE_pause);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(282);
			match(PAUSE);
			setState(283);
			match(T__5);
			setState(284);
			expression(0);
			setState(285);
			match(T__7);
			setState(286);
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
		public TerminalNode RED() { return getToken(FigureParser.RED, 0); }
		public TerminalNode GREEN() { return getToken(FigureParser.GREEN, 0); }
		public TerminalNode YELLOW() { return getToken(FigureParser.YELLOW, 0); }
		public ColorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_color; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FigureListener ) ((FigureListener)listener).enterColor(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FigureListener ) ((FigureListener)listener).exitColor(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FigureVisitor ) return ((FigureVisitor<? extends T>)visitor).visitColor(this);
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
			setState(288);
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

	@SuppressWarnings("CheckReturnValue")
	public static class DivMulOperationContext extends ParserRuleContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode MUL() { return getToken(FigureParser.MUL, 0); }
		public TerminalNode DIV() { return getToken(FigureParser.DIV, 0); }
		public DivMulOperationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_divMulOperation; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FigureListener ) ((FigureListener)listener).enterDivMulOperation(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FigureListener ) ((FigureListener)listener).exitDivMulOperation(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FigureVisitor ) return ((FigureVisitor<? extends T>)visitor).visitDivMulOperation(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DivMulOperationContext divMulOperation() throws RecognitionException {
		DivMulOperationContext _localctx = new DivMulOperationContext(_ctx, getState());
		enterRule(_localctx, 54, RULE_divMulOperation);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(290);
			expression(0);
			setState(291);
			_la = _input.LA(1);
			if ( !(_la==MUL || _la==DIV) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(292);
			expression(0);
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
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode ADD() { return getToken(FigureParser.ADD, 0); }
		public TerminalNode SUB() { return getToken(FigureParser.SUB, 0); }
		public AddSubOperationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_addSubOperation; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FigureListener ) ((FigureListener)listener).enterAddSubOperation(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FigureListener ) ((FigureListener)listener).exitAddSubOperation(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FigureVisitor ) return ((FigureVisitor<? extends T>)visitor).visitAddSubOperation(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AddSubOperationContext addSubOperation() throws RecognitionException {
		AddSubOperationContext _localctx = new AddSubOperationContext(_ctx, getState());
		enterRule(_localctx, 56, RULE_addSubOperation);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(294);
			expression(0);
			setState(295);
			_la = _input.LA(1);
			if ( !(_la==ADD || _la==SUB) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(296);
			expression(0);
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
		public TerminalNode ID() { return getToken(FigureParser.ID, 0); }
		public IdContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_id; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FigureListener ) ((FigureListener)listener).enterId(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FigureListener ) ((FigureListener)listener).exitId(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FigureVisitor ) return ((FigureVisitor<? extends T>)visitor).visitId(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IdContext id() throws RecognitionException {
		IdContext _localctx = new IdContext(_ctx, getState());
		enterRule(_localctx, 58, RULE_id);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(298);
			match(ID);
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
		public TerminalNode NUMBER() { return getToken(FigureParser.NUMBER, 0); }
		public NumberContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_number; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FigureListener ) ((FigureListener)listener).enterNumber(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FigureListener ) ((FigureListener)listener).exitNumber(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FigureVisitor ) return ((FigureVisitor<? extends T>)visitor).visitNumber(this);
			else return visitor.visitChildren(this);
		}
	}

	public final NumberContext number() throws RecognitionException {
		NumberContext _localctx = new NumberContext(_ctx, getState());
		enterRule(_localctx, 60, RULE_number);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(300);
			match(NUMBER);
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
		public TerminalNode WS() { return getToken(FigureParser.WS, 0); }
		public SpaceContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_space; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FigureListener ) ((FigureListener)listener).enterSpace(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FigureListener ) ((FigureListener)listener).exitSpace(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FigureVisitor ) return ((FigureVisitor<? extends T>)visitor).visitSpace(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SpaceContext space() throws RecognitionException {
		SpaceContext _localctx = new SpaceContext(_ctx, getState());
		enterRule(_localctx, 62, RULE_space);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(302);
			match(WS);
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
		"\u0004\u0001)\u0131\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f"+
		"\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007\u0012"+
		"\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0002\u0015\u0007\u0015"+
		"\u0002\u0016\u0007\u0016\u0002\u0017\u0007\u0017\u0002\u0018\u0007\u0018"+
		"\u0002\u0019\u0007\u0019\u0002\u001a\u0007\u001a\u0002\u001b\u0007\u001b"+
		"\u0002\u001c\u0007\u001c\u0002\u001d\u0007\u001d\u0002\u001e\u0007\u001e"+
		"\u0002\u001f\u0007\u001f\u0001\u0000\u0001\u0000\u0004\u0000C\b\u0000"+
		"\u000b\u0000\f\u0000D\u0001\u0000\u0003\u0000H\b\u0000\u0001\u0000\u0001"+
		"\u0000\u0003\u0000L\b\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0004\u0002V\b"+
		"\u0002\u000b\u0002\f\u0002W\u0001\u0003\u0001\u0003\u0001\u0003\u0001"+
		"\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0003\u0003b\b"+
		"\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0005\u0001"+
		"\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\b\u0001\b"+
		"\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001"+
		"\b\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001"+
		"\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\n\u0001\n\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\u000b\u0001\u000b"+
		"\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b"+
		"\u0001\u000b\u0001\u000b\u0001\u000b\u0001\f\u0001\f\u0001\f\u0001\f\u0003"+
		"\f\u00ac\b\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0005\f\u00b4"+
		"\b\f\n\f\f\f\u00b7\t\f\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r"+
		"\u0001\r\u0001\r\u0001\u000e\u0001\u000e\u0003\u000e\u00c3\b\u000e\u0001"+
		"\u000f\u0001\u000f\u0004\u000f\u00c7\b\u000f\u000b\u000f\f\u000f\u00c8"+
		"\u0001\u000f\u0001\u000f\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010"+
		"\u0001\u0011\u0001\u0011\u0004\u0011\u00d3\b\u0011\u000b\u0011\f\u0011"+
		"\u00d4\u0001\u0011\u0001\u0011\u0001\u0012\u0004\u0012\u00da\b\u0012\u000b"+
		"\u0012\f\u0012\u00db\u0001\u0013\u0001\u0013\u0001\u0013\u0003\u0013\u00e1"+
		"\b\u0013\u0001\u0014\u0001\u0014\u0003\u0014\u00e5\b\u0014\u0001\u0015"+
		"\u0001\u0015\u0003\u0015\u00e9\b\u0015\u0001\u0016\u0004\u0016\u00ec\b"+
		"\u0016\u000b\u0016\f\u0016\u00ed\u0001\u0017\u0001\u0017\u0001\u0017\u0001"+
		"\u0017\u0001\u0017\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001"+
		"\u0018\u0001\u0018\u0001\u0018\u0003\u0018\u00fc\b\u0018\u0001\u0018\u0001"+
		"\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001"+
		"\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001"+
		"\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001"+
		"\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001"+
		"\u0018\u0001\u0018\u0003\u0018\u0119\b\u0018\u0001\u0019\u0001\u0019\u0001"+
		"\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u001a\u0001\u001a\u0001"+
		"\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001c\u0001\u001c\u0001"+
		"\u001c\u0001\u001c\u0001\u001d\u0001\u001d\u0001\u001e\u0001\u001e\u0001"+
		"\u001f\u0001\u001f\u0001\u001f\u0000\u0001\u0018 \u0000\u0002\u0004\u0006"+
		"\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018\u001a\u001c\u001e \"$&(*,."+
		"02468:<>\u0000\u0003\u0001\u0000\n\u000b\u0001\u0000\f\r\u0001\u0000\u0015"+
		"\u0017\u012d\u0000@\u0001\u0000\u0000\u0000\u0002M\u0001\u0000\u0000\u0000"+
		"\u0004R\u0001\u0000\u0000\u0000\u0006a\u0001\u0000\u0000\u0000\bc\u0001"+
		"\u0000\u0000\u0000\ng\u0001\u0000\u0000\u0000\fm\u0001\u0000\u0000\u0000"+
		"\u000es\u0001\u0000\u0000\u0000\u0010y\u0001\u0000\u0000\u0000\u0012\u0084"+
		"\u0001\u0000\u0000\u0000\u0014\u0091\u0001\u0000\u0000\u0000\u0016\u009c"+
		"\u0001\u0000\u0000\u0000\u0018\u00ab\u0001\u0000\u0000\u0000\u001a\u00b8"+
		"\u0001\u0000\u0000\u0000\u001c\u00c2\u0001\u0000\u0000\u0000\u001e\u00c4"+
		"\u0001\u0000\u0000\u0000 \u00cc\u0001\u0000\u0000\u0000\"\u00d0\u0001"+
		"\u0000\u0000\u0000$\u00d9\u0001\u0000\u0000\u0000&\u00e0\u0001\u0000\u0000"+
		"\u0000(\u00e4\u0001\u0000\u0000\u0000*\u00e8\u0001\u0000\u0000\u0000,"+
		"\u00eb\u0001\u0000\u0000\u0000.\u00ef\u0001\u0000\u0000\u00000\u0118\u0001"+
		"\u0000\u0000\u00002\u011a\u0001\u0000\u0000\u00004\u0120\u0001\u0000\u0000"+
		"\u00006\u0122\u0001\u0000\u0000\u00008\u0126\u0001\u0000\u0000\u0000:"+
		"\u012a\u0001\u0000\u0000\u0000<\u012c\u0001\u0000\u0000\u0000>\u012e\u0001"+
		"\u0000\u0000\u0000@B\u0003\u0002\u0001\u0000AC\u0003\u0006\u0003\u0000"+
		"BA\u0001\u0000\u0000\u0000CD\u0001\u0000\u0000\u0000DB\u0001\u0000\u0000"+
		"\u0000DE\u0001\u0000\u0000\u0000EG\u0001\u0000\u0000\u0000FH\u0003\u001e"+
		"\u000f\u0000GF\u0001\u0000\u0000\u0000GH\u0001\u0000\u0000\u0000HI\u0001"+
		"\u0000\u0000\u0000IK\u0003$\u0012\u0000JL\u0003\"\u0011\u0000KJ\u0001"+
		"\u0000\u0000\u0000KL\u0001\u0000\u0000\u0000L\u0001\u0001\u0000\u0000"+
		"\u0000MN\u0005\u0001\u0000\u0000NO\u0005\u0002\u0000\u0000OP\u0003\u0004"+
		"\u0002\u0000PQ\u0005\u0003\u0000\u0000Q\u0003\u0001\u0000\u0000\u0000"+
		"RU\u0005\'\u0000\u0000ST\u0005\u0004\u0000\u0000TV\u0005\'\u0000\u0000"+
		"US\u0001\u0000\u0000\u0000VW\u0001\u0000\u0000\u0000WU\u0001\u0000\u0000"+
		"\u0000WX\u0001\u0000\u0000\u0000X\u0005\u0001\u0000\u0000\u0000Yb\u0003"+
		"\b\u0004\u0000Zb\u0003\n\u0005\u0000[b\u0003\f\u0006\u0000\\b\u0003\u000e"+
		"\u0007\u0000]b\u0003\u0010\b\u0000^b\u0003\u0012\t\u0000_b\u0003\u0014"+
		"\n\u0000`b\u0003\u0016\u000b\u0000aY\u0001\u0000\u0000\u0000aZ\u0001\u0000"+
		"\u0000\u0000a[\u0001\u0000\u0000\u0000a\\\u0001\u0000\u0000\u0000a]\u0001"+
		"\u0000\u0000\u0000a^\u0001\u0000\u0000\u0000a_\u0001\u0000\u0000\u0000"+
		"a`\u0001\u0000\u0000\u0000b\u0007\u0001\u0000\u0000\u0000cd\u0005\u001e"+
		"\u0000\u0000de\u0005&\u0000\u0000ef\u0005\u0003\u0000\u0000f\t\u0001\u0000"+
		"\u0000\u0000gh\u0005\u001f\u0000\u0000hi\u0005&\u0000\u0000ij\u0005\u0005"+
		"\u0000\u0000jk\u0003\u001a\r\u0000kl\u0005\u0003\u0000\u0000l\u000b\u0001"+
		"\u0000\u0000\u0000mn\u0005\u001d\u0000\u0000no\u0005&\u0000\u0000op\u0005"+
		"\u0005\u0000\u0000pq\u0003\u0018\f\u0000qr\u0005\u0003\u0000\u0000r\r"+
		"\u0001\u0000\u0000\u0000st\u0005\u001c\u0000\u0000tu\u0005&\u0000\u0000"+
		"uv\u0005\u0005\u0000\u0000vw\u0003\u0018\f\u0000wx\u0005\u0003\u0000\u0000"+
		"x\u000f\u0001\u0000\u0000\u0000yz\u0005\u0019\u0000\u0000z{\u0005&\u0000"+
		"\u0000{|\u0005\u0006\u0000\u0000|}\u0003\u001c\u000e\u0000}~\u0005\u0007"+
		"\u0000\u0000~\u007f\u0003\u0018\f\u0000\u007f\u0080\u0005\u0007\u0000"+
		"\u0000\u0080\u0081\u0005&\u0000\u0000\u0081\u0082\u0005\b\u0000\u0000"+
		"\u0082\u0083\u0005\u0003\u0000\u0000\u0083\u0011\u0001\u0000\u0000\u0000"+
		"\u0084\u0085\u0005\u001a\u0000\u0000\u0085\u0086\u0005&\u0000\u0000\u0086"+
		"\u0087\u0005\u0006\u0000\u0000\u0087\u0088\u0003\u001c\u000e\u0000\u0088"+
		"\u0089\u0005\u0007\u0000\u0000\u0089\u008a\u0003\u0018\f\u0000\u008a\u008b"+
		"\u0005\u0007\u0000\u0000\u008b\u008c\u0003\u0018\f\u0000\u008c\u008d\u0005"+
		"\u0007\u0000\u0000\u008d\u008e\u0005&\u0000\u0000\u008e\u008f\u0005\b"+
		"\u0000\u0000\u008f\u0090\u0005\u0003\u0000\u0000\u0090\u0013\u0001\u0000"+
		"\u0000\u0000\u0091\u0092\u0005\u001b\u0000\u0000\u0092\u0093\u0005&\u0000"+
		"\u0000\u0093\u0094\u0005\u0006\u0000\u0000\u0094\u0095\u0003\u001c\u000e"+
		"\u0000\u0095\u0096\u0005\u0007\u0000\u0000\u0096\u0097\u0003\u0018\f\u0000"+
		"\u0097\u0098\u0005\u0007\u0000\u0000\u0098\u0099\u0005&\u0000\u0000\u0099"+
		"\u009a\u0005\b\u0000\u0000\u009a\u009b\u0005\u0003\u0000\u0000\u009b\u0015"+
		"\u0001\u0000\u0000\u0000\u009c\u009d\u0005\u0018\u0000\u0000\u009d\u009e"+
		"\u0005&\u0000\u0000\u009e\u009f\u0005\u0006\u0000\u0000\u009f\u00a0\u0003"+
		"\u001c\u000e\u0000\u00a0\u00a1\u0005\u0007\u0000\u0000\u00a1\u00a2\u0003"+
		"\u0018\f\u0000\u00a2\u00a3\u0005\u0007\u0000\u0000\u00a3\u00a4\u0005&"+
		"\u0000\u0000\u00a4\u00a5\u0005\b\u0000\u0000\u00a5\u00a6\u0005\u0003\u0000"+
		"\u0000\u00a6\u0017\u0001\u0000\u0000\u0000\u00a7\u00a8\u0006\f\uffff\uffff"+
		"\u0000\u00a8\u00ac\u0005\'\u0000\u0000\u00a9\u00ac\u0005\u000e\u0000\u0000"+
		"\u00aa\u00ac\u0005&\u0000\u0000\u00ab\u00a7\u0001\u0000\u0000\u0000\u00ab"+
		"\u00a9\u0001\u0000\u0000\u0000\u00ab\u00aa\u0001\u0000\u0000\u0000\u00ac"+
		"\u00b5\u0001\u0000\u0000\u0000\u00ad\u00ae\n\u0003\u0000\u0000\u00ae\u00af"+
		"\u0007\u0000\u0000\u0000\u00af\u00b4\u0003\u0018\f\u0004\u00b0\u00b1\n"+
		"\u0002\u0000\u0000\u00b1\u00b2\u0007\u0001\u0000\u0000\u00b2\u00b4\u0003"+
		"\u0018\f\u0003\u00b3\u00ad\u0001\u0000\u0000\u0000\u00b3\u00b0\u0001\u0000"+
		"\u0000\u0000\u00b4\u00b7\u0001\u0000\u0000\u0000\u00b5\u00b3\u0001\u0000"+
		"\u0000\u0000\u00b5\u00b6\u0001\u0000\u0000\u0000\u00b6\u0019\u0001\u0000"+
		"\u0000\u0000\u00b7\u00b5\u0001\u0000\u0000\u0000\u00b8\u00b9\u0005\u0006"+
		"\u0000\u0000\u00b9\u00ba\u0005\'\u0000\u0000\u00ba\u00bb\u0005\u0007\u0000"+
		"\u0000\u00bb\u00bc\u0005\'\u0000\u0000\u00bc\u00bd\u0005\u0007\u0000\u0000"+
		"\u00bd\u00be\u0005\'\u0000\u0000\u00be\u00bf\u0005\b\u0000\u0000\u00bf"+
		"\u001b\u0001\u0000\u0000\u0000\u00c0\u00c3\u0003\u001a\r\u0000\u00c1\u00c3"+
		"\u0005&\u0000\u0000\u00c2\u00c0\u0001\u0000\u0000\u0000\u00c2\u00c1\u0001"+
		"\u0000\u0000\u0000\u00c3\u001d\u0001\u0000\u0000\u0000\u00c4\u00c6\u0005"+
		"\"\u0000\u0000\u00c5\u00c7\u0003(\u0014\u0000\u00c6\u00c5\u0001\u0000"+
		"\u0000\u0000\u00c7\u00c8\u0001\u0000\u0000\u0000\u00c8\u00c6\u0001\u0000"+
		"\u0000\u0000\u00c8\u00c9\u0001\u0000\u0000\u0000\u00c9\u00ca\u0001\u0000"+
		"\u0000\u0000\u00ca\u00cb\u0005#\u0000\u0000\u00cb\u001f\u0001\u0000\u0000"+
		"\u0000\u00cc\u00cd\u0005 \u0000\u0000\u00cd\u00ce\u0003,\u0016\u0000\u00ce"+
		"\u00cf\u0005!\u0000\u0000\u00cf!\u0001\u0000\u0000\u0000\u00d0\u00d2\u0005"+
		"$\u0000\u0000\u00d1\u00d3\u0003*\u0015\u0000\u00d2\u00d1\u0001\u0000\u0000"+
		"\u0000\u00d3\u00d4\u0001\u0000\u0000\u0000\u00d4\u00d2\u0001\u0000\u0000"+
		"\u0000\u00d4\u00d5\u0001\u0000\u0000\u0000\u00d5\u00d6\u0001\u0000\u0000"+
		"\u0000\u00d6\u00d7\u0005%\u0000\u0000\u00d7#\u0001\u0000\u0000\u0000\u00d8"+
		"\u00da\u0003&\u0013\u0000\u00d9\u00d8\u0001\u0000\u0000\u0000\u00da\u00db"+
		"\u0001\u0000\u0000\u0000\u00db\u00d9\u0001\u0000\u0000\u0000\u00db\u00dc"+
		"\u0001\u0000\u0000\u0000\u00dc%\u0001\u0000\u0000\u0000\u00dd\u00e1\u0003"+
		".\u0017\u0000\u00de\u00e1\u00032\u0019\u0000\u00df\u00e1\u0003 \u0010"+
		"\u0000\u00e0\u00dd\u0001\u0000\u0000\u0000\u00e0\u00de\u0001\u0000\u0000"+
		"\u0000\u00e0\u00df\u0001\u0000\u0000\u0000\u00e1\'\u0001\u0000\u0000\u0000"+
		"\u00e2\u00e5\u0003.\u0017\u0000\u00e3\u00e5\u0003 \u0010\u0000\u00e4\u00e2"+
		"\u0001\u0000\u0000\u0000\u00e4\u00e3\u0001\u0000\u0000\u0000\u00e5)\u0001"+
		"\u0000\u0000\u0000\u00e6\u00e9\u0003.\u0017\u0000\u00e7\u00e9\u0003 \u0010"+
		"\u0000\u00e8\u00e6\u0001\u0000\u0000\u0000\u00e8\u00e7\u0001\u0000\u0000"+
		"\u0000\u00e9+\u0001\u0000\u0000\u0000\u00ea\u00ec\u0003.\u0017\u0000\u00eb"+
		"\u00ea\u0001\u0000\u0000\u0000\u00ec\u00ed\u0001\u0000\u0000\u0000\u00ed"+
		"\u00eb\u0001\u0000\u0000\u0000\u00ed\u00ee\u0001\u0000\u0000\u0000\u00ee"+
		"-\u0001\u0000\u0000\u0000\u00ef\u00f0\u0005&\u0000\u0000\u00f0\u00f1\u0005"+
		"\u0004\u0000\u0000\u00f1\u00f2\u00030\u0018\u0000\u00f2\u00f3\u0005\u0003"+
		"\u0000\u0000\u00f3/\u0001\u0000\u0000\u0000\u00f4\u00f5\u0005\u000f\u0000"+
		"\u0000\u00f5\u00f6\u0005\u0006\u0000\u0000\u00f6\u00f7\u00034\u001a\u0000"+
		"\u00f7\u00f8\u0005\b\u0000\u0000\u00f8\u0119\u0001\u0000\u0000\u0000\u00f9"+
		"\u00fb\u0005\u0010\u0000\u0000\u00fa\u00fc\u0005\t\u0000\u0000\u00fb\u00fa"+
		"\u0001\u0000\u0000\u0000\u00fb\u00fc\u0001\u0000\u0000\u0000\u00fc\u0119"+
		"\u0001\u0000\u0000\u0000\u00fd\u00fe\u0005\u0011\u0000\u0000\u00fe\u00ff"+
		"\u0005\u0006\u0000\u0000\u00ff\u0100\u0003\u001c\u000e\u0000\u0100\u0101"+
		"\u0005\u0007\u0000\u0000\u0101\u0102\u0003\u0018\f\u0000\u0102\u0103\u0005"+
		"\u0007\u0000\u0000\u0103\u0104\u0003\u0018\f\u0000\u0104\u0105\u0005\b"+
		"\u0000\u0000\u0105\u0119\u0001\u0000\u0000\u0000\u0106\u0107\u0005\u0012"+
		"\u0000\u0000\u0107\u0108\u0005\u0006\u0000\u0000\u0108\u0109\u0003\u001c"+
		"\u000e\u0000\u0109\u010a\u0005\u0007\u0000\u0000\u010a\u010b\u0003\u0018"+
		"\f\u0000\u010b\u010c\u0005\b\u0000\u0000\u010c\u0119\u0001\u0000\u0000"+
		"\u0000\u010d\u010e\u0005\u0013\u0000\u0000\u010e\u010f\u0005\u0006\u0000"+
		"\u0000\u010f\u0110\u0003\u001c\u000e\u0000\u0110\u0111\u0005\u0007\u0000"+
		"\u0000\u0111\u0112\u0003\u001c\u000e\u0000\u0112\u0113\u0005\u0007\u0000"+
		"\u0000\u0113\u0114\u0003\u0018\f\u0000\u0114\u0115\u0005\u0007\u0000\u0000"+
		"\u0115\u0116\u0003\u0018\f\u0000\u0116\u0117\u0005\b\u0000\u0000\u0117"+
		"\u0119\u0001\u0000\u0000\u0000\u0118\u00f4\u0001\u0000\u0000\u0000\u0118"+
		"\u00f9\u0001\u0000\u0000\u0000\u0118\u00fd\u0001\u0000\u0000\u0000\u0118"+
		"\u0106\u0001\u0000\u0000\u0000\u0118\u010d\u0001\u0000\u0000\u0000\u0119"+
		"1\u0001\u0000\u0000\u0000\u011a\u011b\u0005\u0014\u0000\u0000\u011b\u011c"+
		"\u0005\u0006\u0000\u0000\u011c\u011d\u0003\u0018\f\u0000\u011d\u011e\u0005"+
		"\b\u0000\u0000\u011e\u011f\u0005\u0003\u0000\u0000\u011f3\u0001\u0000"+
		"\u0000\u0000\u0120\u0121\u0007\u0002\u0000\u0000\u01215\u0001\u0000\u0000"+
		"\u0000\u0122\u0123\u0003\u0018\f\u0000\u0123\u0124\u0007\u0000\u0000\u0000"+
		"\u0124\u0125\u0003\u0018\f\u0000\u01257\u0001\u0000\u0000\u0000\u0126"+
		"\u0127\u0003\u0018\f\u0000\u0127\u0128\u0007\u0001\u0000\u0000\u0128\u0129"+
		"\u0003\u0018\f\u0000\u01299\u0001\u0000\u0000\u0000\u012a\u012b\u0005"+
		"&\u0000\u0000\u012b;\u0001\u0000\u0000\u0000\u012c\u012d\u0005\'\u0000"+
		"\u0000\u012d=\u0001\u0000\u0000\u0000\u012e\u012f\u0005(\u0000\u0000\u012f"+
		"?\u0001\u0000\u0000\u0000\u0012DGKWa\u00ab\u00b3\u00b5\u00c2\u00c8\u00d4"+
		"\u00db\u00e0\u00e4\u00e8\u00ed\u00fb\u0118";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}