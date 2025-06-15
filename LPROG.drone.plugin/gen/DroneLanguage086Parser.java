// Generated from DroneLanguage086.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class DroneLanguage086Parser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		T__0=1, T__1=2, T__2=3, T__3=4, T__4=5, T__5=6, T__6=7, T__7=8, T__8=9, 
		T__9=10, T__10=11, T__11=12, T__12=13, T__13=14, T__14=15, T__15=16, T__16=17, 
		T__17=18, T__18=19, T__19=20, T__20=21, T__21=22, TYPE_NAME=23, ID=24, 
		NUMBER=25, PI=26, MUL=27, DIV=28, ADD=29, SUB=30, COLOR=31, WS=32, COMMENT=33;
	public static final int
		RULE_program = 0, RULE_header = 1, RULE_versionNumber = 2, RULE_typeDefinition = 3, 
		RULE_simpleType = 4, RULE_floatingPointType = 5, RULE_integerType = 6, 
		RULE_variablesSection = 7, RULE_variableDeclaration = 8, RULE_expression = 9, 
		RULE_vectorExpr = 10, RULE_arrayExpr = 11, RULE_floatExpr = 12, RULE_instructionsSection = 13, 
		RULE_instruction = 14;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "header", "versionNumber", "typeDefinition", "simpleType", 
			"floatingPointType", "integerType", "variablesSection", "variableDeclaration", 
			"expression", "vectorExpr", "arrayExpr", "floatExpr", "instructionsSection", 
			"instruction"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'DroneOne'", "'programming'", "'language'", "'version'", "'.'", 
			"'floating'", "'point'", "'number'", "'integer'", "'='", "';'", "'('", 
			"','", "')'", "'takeOff'", "'land'", "'move'", "'movePath'", "'hoover'", 
			"'lightsOn'", "'lightsOff'", "'blink'", null, null, null, "'PI'", "'*'", 
			"'/'", "'+'", "'-'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, null, "TYPE_NAME", 
			"ID", "NUMBER", "PI", "MUL", "DIV", "ADD", "SUB", "COLOR", "WS", "COMMENT"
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
	public String getGrammarFileName() { return "DroneLanguage086.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public DroneLanguage086Parser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramContext extends ParserRuleContext {
		public HeaderContext header() {
			return getRuleContext(HeaderContext.class,0);
		}
		public List<VariablesSectionContext> variablesSection() {
			return getRuleContexts(VariablesSectionContext.class);
		}
		public VariablesSectionContext variablesSection(int i) {
			return getRuleContext(VariablesSectionContext.class,i);
		}
		public List<InstructionsSectionContext> instructionsSection() {
			return getRuleContexts(InstructionsSectionContext.class);
		}
		public InstructionsSectionContext instructionsSection(int i) {
			return getRuleContext(InstructionsSectionContext.class,i);
		}
		public ProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_program; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DroneLanguage086Listener ) ((DroneLanguage086Listener)listener).enterProgram(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DroneLanguage086Listener ) ((DroneLanguage086Listener)listener).exitProgram(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DroneLanguage086Visitor ) return ((DroneLanguage086Visitor<? extends T>)visitor).visitProgram(this);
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
			setState(30);
			header();
			setState(34);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==TYPE_NAME) {
				{
				{
				setState(31);
				variablesSection();
				}
				}
				setState(36);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(40);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 8355840L) != 0)) {
				{
				{
				setState(37);
				instructionsSection();
				}
				}
				setState(42);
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
			if ( listener instanceof DroneLanguage086Listener ) ((DroneLanguage086Listener)listener).enterHeader(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DroneLanguage086Listener ) ((DroneLanguage086Listener)listener).exitHeader(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DroneLanguage086Visitor ) return ((DroneLanguage086Visitor<? extends T>)visitor).visitHeader(this);
			else return visitor.visitChildren(this);
		}
	}

	public final HeaderContext header() throws RecognitionException {
		HeaderContext _localctx = new HeaderContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_header);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(43);
			match(T__0);
			setState(44);
			match(T__1);
			setState(45);
			match(T__2);
			setState(46);
			match(T__3);
			setState(47);
			versionNumber();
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
		public List<TerminalNode> NUMBER() { return getTokens(DroneLanguage086Parser.NUMBER); }
		public TerminalNode NUMBER(int i) {
			return getToken(DroneLanguage086Parser.NUMBER, i);
		}
		public VersionNumberContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_versionNumber; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DroneLanguage086Listener ) ((DroneLanguage086Listener)listener).enterVersionNumber(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DroneLanguage086Listener ) ((DroneLanguage086Listener)listener).exitVersionNumber(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DroneLanguage086Visitor ) return ((DroneLanguage086Visitor<? extends T>)visitor).visitVersionNumber(this);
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
			setState(49);
			match(NUMBER);
			setState(56);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==T__4) {
				{
				setState(52); 
				_errHandler.sync(this);
				_la = _input.LA(1);
				do {
					{
					{
					setState(50);
					match(T__4);
					setState(51);
					match(NUMBER);
					}
					}
					setState(54); 
					_errHandler.sync(this);
					_la = _input.LA(1);
				} while ( _la==T__4 );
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
	public static class TypeDefinitionContext extends ParserRuleContext {
		public SimpleTypeContext simpleType() {
			return getRuleContext(SimpleTypeContext.class,0);
		}
		public FloatingPointTypeContext floatingPointType() {
			return getRuleContext(FloatingPointTypeContext.class,0);
		}
		public IntegerTypeContext integerType() {
			return getRuleContext(IntegerTypeContext.class,0);
		}
		public TypeDefinitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_typeDefinition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DroneLanguage086Listener ) ((DroneLanguage086Listener)listener).enterTypeDefinition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DroneLanguage086Listener ) ((DroneLanguage086Listener)listener).exitTypeDefinition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DroneLanguage086Visitor ) return ((DroneLanguage086Visitor<? extends T>)visitor).visitTypeDefinition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TypeDefinitionContext typeDefinition() throws RecognitionException {
		TypeDefinitionContext _localctx = new TypeDefinitionContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_typeDefinition);
		try {
			setState(61);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,4,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(58);
				simpleType();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(59);
				floatingPointType();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(60);
				integerType();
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
	public static class SimpleTypeContext extends ParserRuleContext {
		public SimpleTypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_simpleType; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DroneLanguage086Listener ) ((DroneLanguage086Listener)listener).enterSimpleType(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DroneLanguage086Listener ) ((DroneLanguage086Listener)listener).exitSimpleType(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DroneLanguage086Visitor ) return ((DroneLanguage086Visitor<? extends T>)visitor).visitSimpleType(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SimpleTypeContext simpleType() throws RecognitionException {
		SimpleTypeContext _localctx = new SimpleTypeContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_simpleType);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(63);
			match(T__5);
			setState(64);
			match(T__6);
			setState(65);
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
	public static class FloatingPointTypeContext extends ParserRuleContext {
		public FloatingPointTypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_floatingPointType; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DroneLanguage086Listener ) ((DroneLanguage086Listener)listener).enterFloatingPointType(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DroneLanguage086Listener ) ((DroneLanguage086Listener)listener).exitFloatingPointType(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DroneLanguage086Visitor ) return ((DroneLanguage086Visitor<? extends T>)visitor).visitFloatingPointType(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FloatingPointTypeContext floatingPointType() throws RecognitionException {
		FloatingPointTypeContext _localctx = new FloatingPointTypeContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_floatingPointType);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(67);
			match(T__5);
			setState(68);
			match(T__6);
			setState(69);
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
	public static class IntegerTypeContext extends ParserRuleContext {
		public IntegerTypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_integerType; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DroneLanguage086Listener ) ((DroneLanguage086Listener)listener).enterIntegerType(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DroneLanguage086Listener ) ((DroneLanguage086Listener)listener).exitIntegerType(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DroneLanguage086Visitor ) return ((DroneLanguage086Visitor<? extends T>)visitor).visitIntegerType(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IntegerTypeContext integerType() throws RecognitionException {
		IntegerTypeContext _localctx = new IntegerTypeContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_integerType);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(71);
			match(T__8);
			setState(72);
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
	public static class VariablesSectionContext extends ParserRuleContext {
		public List<VariableDeclarationContext> variableDeclaration() {
			return getRuleContexts(VariableDeclarationContext.class);
		}
		public VariableDeclarationContext variableDeclaration(int i) {
			return getRuleContext(VariableDeclarationContext.class,i);
		}
		public VariablesSectionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variablesSection; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DroneLanguage086Listener ) ((DroneLanguage086Listener)listener).enterVariablesSection(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DroneLanguage086Listener ) ((DroneLanguage086Listener)listener).exitVariablesSection(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DroneLanguage086Visitor ) return ((DroneLanguage086Visitor<? extends T>)visitor).visitVariablesSection(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VariablesSectionContext variablesSection() throws RecognitionException {
		VariablesSectionContext _localctx = new VariablesSectionContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_variablesSection);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(75); 
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					{
					setState(74);
					variableDeclaration();
					}
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(77); 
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

	@SuppressWarnings("CheckReturnValue")
	public static class VariableDeclarationContext extends ParserRuleContext {
		public TerminalNode TYPE_NAME() { return getToken(DroneLanguage086Parser.TYPE_NAME, 0); }
		public TerminalNode ID() { return getToken(DroneLanguage086Parser.ID, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public VariableDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variableDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DroneLanguage086Listener ) ((DroneLanguage086Listener)listener).enterVariableDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DroneLanguage086Listener ) ((DroneLanguage086Listener)listener).exitVariableDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DroneLanguage086Visitor ) return ((DroneLanguage086Visitor<? extends T>)visitor).visitVariableDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VariableDeclarationContext variableDeclaration() throws RecognitionException {
		VariableDeclarationContext _localctx = new VariableDeclarationContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_variableDeclaration);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(79);
			match(TYPE_NAME);
			setState(80);
			match(ID);
			setState(81);
			match(T__9);
			setState(82);
			expression();
			setState(83);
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
	public static class ExpressionContext extends ParserRuleContext {
		public ExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expression; }
	 
		public ExpressionContext() { }
		public void copyFrom(ExpressionContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class VectorSubtractionContext extends ExpressionContext {
		public List<VectorExprContext> vectorExpr() {
			return getRuleContexts(VectorExprContext.class);
		}
		public VectorExprContext vectorExpr(int i) {
			return getRuleContext(VectorExprContext.class,i);
		}
		public TerminalNode SUB() { return getToken(DroneLanguage086Parser.SUB, 0); }
		public VectorSubtractionContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DroneLanguage086Listener ) ((DroneLanguage086Listener)listener).enterVectorSubtraction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DroneLanguage086Listener ) ((DroneLanguage086Listener)listener).exitVectorSubtraction(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DroneLanguage086Visitor ) return ((DroneLanguage086Visitor<? extends T>)visitor).visitVectorSubtraction(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ArrayExpressionContext extends ExpressionContext {
		public ArrayExprContext arrayExpr() {
			return getRuleContext(ArrayExprContext.class,0);
		}
		public ArrayExpressionContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DroneLanguage086Listener ) ((DroneLanguage086Listener)listener).enterArrayExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DroneLanguage086Listener ) ((DroneLanguage086Listener)listener).exitArrayExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DroneLanguage086Visitor ) return ((DroneLanguage086Visitor<? extends T>)visitor).visitArrayExpression(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class VectorExpressionContext extends ExpressionContext {
		public VectorExprContext vectorExpr() {
			return getRuleContext(VectorExprContext.class,0);
		}
		public VectorExpressionContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DroneLanguage086Listener ) ((DroneLanguage086Listener)listener).enterVectorExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DroneLanguage086Listener ) ((DroneLanguage086Listener)listener).exitVectorExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DroneLanguage086Visitor ) return ((DroneLanguage086Visitor<? extends T>)visitor).visitVectorExpression(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class FloatExpressionContext extends ExpressionContext {
		public FloatExprContext floatExpr() {
			return getRuleContext(FloatExprContext.class,0);
		}
		public FloatExpressionContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DroneLanguage086Listener ) ((DroneLanguage086Listener)listener).enterFloatExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DroneLanguage086Listener ) ((DroneLanguage086Listener)listener).exitFloatExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DroneLanguage086Visitor ) return ((DroneLanguage086Visitor<? extends T>)visitor).visitFloatExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExpressionContext expression() throws RecognitionException {
		ExpressionContext _localctx = new ExpressionContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_expression);
		try {
			setState(92);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,6,_ctx) ) {
			case 1:
				_localctx = new VectorExpressionContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(85);
				vectorExpr();
				}
				break;
			case 2:
				_localctx = new VectorSubtractionContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(86);
				vectorExpr();
				setState(87);
				match(SUB);
				setState(88);
				vectorExpr();
				}
				break;
			case 3:
				_localctx = new FloatExpressionContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(90);
				floatExpr(0);
				}
				break;
			case 4:
				_localctx = new ArrayExpressionContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(91);
				arrayExpr();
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
	public static class VectorExprContext extends ParserRuleContext {
		public List<FloatExprContext> floatExpr() {
			return getRuleContexts(FloatExprContext.class);
		}
		public FloatExprContext floatExpr(int i) {
			return getRuleContext(FloatExprContext.class,i);
		}
		public VectorExprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_vectorExpr; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DroneLanguage086Listener ) ((DroneLanguage086Listener)listener).enterVectorExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DroneLanguage086Listener ) ((DroneLanguage086Listener)listener).exitVectorExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DroneLanguage086Visitor ) return ((DroneLanguage086Visitor<? extends T>)visitor).visitVectorExpr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VectorExprContext vectorExpr() throws RecognitionException {
		VectorExprContext _localctx = new VectorExprContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_vectorExpr);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(94);
			match(T__11);
			setState(95);
			floatExpr(0);
			setState(96);
			match(T__12);
			setState(97);
			floatExpr(0);
			setState(98);
			match(T__12);
			setState(99);
			floatExpr(0);
			setState(100);
			match(T__13);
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
	public static class ArrayExprContext extends ParserRuleContext {
		public List<VectorExprContext> vectorExpr() {
			return getRuleContexts(VectorExprContext.class);
		}
		public VectorExprContext vectorExpr(int i) {
			return getRuleContext(VectorExprContext.class,i);
		}
		public ArrayExprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arrayExpr; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DroneLanguage086Listener ) ((DroneLanguage086Listener)listener).enterArrayExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DroneLanguage086Listener ) ((DroneLanguage086Listener)listener).exitArrayExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DroneLanguage086Visitor ) return ((DroneLanguage086Visitor<? extends T>)visitor).visitArrayExpr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArrayExprContext arrayExpr() throws RecognitionException {
		ArrayExprContext _localctx = new ArrayExprContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_arrayExpr);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(102);
			match(T__11);
			setState(103);
			vectorExpr();
			setState(108);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__12) {
				{
				{
				setState(104);
				match(T__12);
				setState(105);
				vectorExpr();
				}
				}
				setState(110);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(111);
			match(T__13);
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
	public static class FloatExprContext extends ParserRuleContext {
		public Token op;
		public TerminalNode NUMBER() { return getToken(DroneLanguage086Parser.NUMBER, 0); }
		public TerminalNode PI() { return getToken(DroneLanguage086Parser.PI, 0); }
		public TerminalNode ID() { return getToken(DroneLanguage086Parser.ID, 0); }
		public List<FloatExprContext> floatExpr() {
			return getRuleContexts(FloatExprContext.class);
		}
		public FloatExprContext floatExpr(int i) {
			return getRuleContext(FloatExprContext.class,i);
		}
		public TerminalNode MUL() { return getToken(DroneLanguage086Parser.MUL, 0); }
		public TerminalNode DIV() { return getToken(DroneLanguage086Parser.DIV, 0); }
		public TerminalNode ADD() { return getToken(DroneLanguage086Parser.ADD, 0); }
		public TerminalNode SUB() { return getToken(DroneLanguage086Parser.SUB, 0); }
		public FloatExprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_floatExpr; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DroneLanguage086Listener ) ((DroneLanguage086Listener)listener).enterFloatExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DroneLanguage086Listener ) ((DroneLanguage086Listener)listener).exitFloatExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DroneLanguage086Visitor ) return ((DroneLanguage086Visitor<? extends T>)visitor).visitFloatExpr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FloatExprContext floatExpr() throws RecognitionException {
		return floatExpr(0);
	}

	private FloatExprContext floatExpr(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		FloatExprContext _localctx = new FloatExprContext(_ctx, _parentState);
		FloatExprContext _prevctx = _localctx;
		int _startState = 24;
		enterRecursionRule(_localctx, 24, RULE_floatExpr, _p);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(117);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case NUMBER:
				{
				setState(114);
				match(NUMBER);
				}
				break;
			case PI:
				{
				setState(115);
				match(PI);
				}
				break;
			case ID:
				{
				setState(116);
				match(ID);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			_ctx.stop = _input.LT(-1);
			setState(124);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,9,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					{
					_localctx = new FloatExprContext(_parentctx, _parentState);
					pushNewRecursionContext(_localctx, _startState, RULE_floatExpr);
					setState(119);
					if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
					setState(120);
					((FloatExprContext)_localctx).op = _input.LT(1);
					_la = _input.LA(1);
					if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 2013265920L) != 0)) ) {
						((FloatExprContext)_localctx).op = (Token)_errHandler.recoverInline(this);
					}
					else {
						if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
						_errHandler.reportMatch(this);
						consume();
					}
					setState(121);
					floatExpr(3);
					}
					} 
				}
				setState(126);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,9,_ctx);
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
	public static class InstructionsSectionContext extends ParserRuleContext {
		public List<InstructionContext> instruction() {
			return getRuleContexts(InstructionContext.class);
		}
		public InstructionContext instruction(int i) {
			return getRuleContext(InstructionContext.class,i);
		}
		public InstructionsSectionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_instructionsSection; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DroneLanguage086Listener ) ((DroneLanguage086Listener)listener).enterInstructionsSection(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DroneLanguage086Listener ) ((DroneLanguage086Listener)listener).exitInstructionsSection(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DroneLanguage086Visitor ) return ((DroneLanguage086Visitor<? extends T>)visitor).visitInstructionsSection(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InstructionsSectionContext instructionsSection() throws RecognitionException {
		InstructionsSectionContext _localctx = new InstructionsSectionContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_instructionsSection);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(128); 
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					{
					setState(127);
					instruction();
					}
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(130); 
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,10,_ctx);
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
	public static class InstructionContext extends ParserRuleContext {
		public List<FloatExprContext> floatExpr() {
			return getRuleContexts(FloatExprContext.class);
		}
		public FloatExprContext floatExpr(int i) {
			return getRuleContext(FloatExprContext.class,i);
		}
		public List<TerminalNode> ID() { return getTokens(DroneLanguage086Parser.ID); }
		public TerminalNode ID(int i) {
			return getToken(DroneLanguage086Parser.ID, i);
		}
		public VectorExprContext vectorExpr() {
			return getRuleContext(VectorExprContext.class,0);
		}
		public ArrayExprContext arrayExpr() {
			return getRuleContext(ArrayExprContext.class,0);
		}
		public TerminalNode COLOR() { return getToken(DroneLanguage086Parser.COLOR, 0); }
		public InstructionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_instruction; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DroneLanguage086Listener ) ((DroneLanguage086Listener)listener).enterInstruction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DroneLanguage086Listener ) ((DroneLanguage086Listener)listener).exitInstruction(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DroneLanguage086Visitor ) return ((DroneLanguage086Visitor<? extends T>)visitor).visitInstruction(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InstructionContext instruction() throws RecognitionException {
		InstructionContext _localctx = new InstructionContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_instruction);
		int _la;
		try {
			setState(214);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__14:
				enterOuterAlt(_localctx, 1);
				{
				setState(132);
				match(T__14);
				setState(133);
				match(T__11);
				setState(136);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,11,_ctx) ) {
				case 1:
					{
					setState(134);
					floatExpr(0);
					}
					break;
				case 2:
					{
					setState(135);
					match(ID);
					}
					break;
				}
				setState(138);
				match(T__12);
				setState(141);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,12,_ctx) ) {
				case 1:
					{
					setState(139);
					floatExpr(0);
					}
					break;
				case 2:
					{
					setState(140);
					match(ID);
					}
					break;
				}
				setState(143);
				match(T__13);
				setState(144);
				match(T__10);
				}
				break;
			case T__15:
				enterOuterAlt(_localctx, 2);
				{
				setState(145);
				match(T__15);
				setState(146);
				match(T__11);
				setState(149);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,13,_ctx) ) {
				case 1:
					{
					setState(147);
					floatExpr(0);
					}
					break;
				case 2:
					{
					setState(148);
					match(ID);
					}
					break;
				}
				setState(151);
				match(T__13);
				setState(152);
				match(T__10);
				}
				break;
			case T__16:
				enterOuterAlt(_localctx, 3);
				{
				setState(153);
				match(T__16);
				setState(154);
				match(T__11);
				setState(158);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,14,_ctx) ) {
				case 1:
					{
					setState(155);
					vectorExpr();
					}
					break;
				case 2:
					{
					setState(156);
					match(ID);
					}
					break;
				case 3:
					{
					setState(157);
					arrayExpr();
					}
					break;
				}
				setState(160);
				match(T__12);
				setState(163);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,15,_ctx) ) {
				case 1:
					{
					setState(161);
					floatExpr(0);
					}
					break;
				case 2:
					{
					setState(162);
					match(ID);
					}
					break;
				}
				setState(170);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==T__12) {
					{
					setState(165);
					match(T__12);
					setState(168);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,16,_ctx) ) {
					case 1:
						{
						setState(166);
						floatExpr(0);
						}
						break;
					case 2:
						{
						setState(167);
						match(ID);
						}
						break;
					}
					}
				}

				setState(172);
				match(T__13);
				setState(173);
				match(T__10);
				}
				break;
			case T__17:
				enterOuterAlt(_localctx, 4);
				{
				setState(174);
				match(T__17);
				setState(175);
				match(T__11);
				setState(178);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case T__11:
					{
					setState(176);
					arrayExpr();
					}
					break;
				case ID:
					{
					setState(177);
					match(ID);
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(180);
				match(T__12);
				setState(183);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,19,_ctx) ) {
				case 1:
					{
					setState(181);
					floatExpr(0);
					}
					break;
				case 2:
					{
					setState(182);
					match(ID);
					}
					break;
				}
				setState(185);
				match(T__13);
				setState(186);
				match(T__10);
				}
				break;
			case T__18:
				enterOuterAlt(_localctx, 5);
				{
				setState(187);
				match(T__18);
				setState(188);
				match(T__11);
				setState(191);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,20,_ctx) ) {
				case 1:
					{
					setState(189);
					floatExpr(0);
					}
					break;
				case 2:
					{
					setState(190);
					match(ID);
					}
					break;
				}
				setState(193);
				match(T__13);
				setState(194);
				match(T__10);
				}
				break;
			case T__19:
				enterOuterAlt(_localctx, 6);
				{
				setState(195);
				match(T__19);
				setState(196);
				match(T__11);
				setState(198);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==COLOR) {
					{
					setState(197);
					match(COLOR);
					}
				}

				setState(200);
				match(T__13);
				setState(201);
				match(T__10);
				}
				break;
			case T__20:
				enterOuterAlt(_localctx, 7);
				{
				setState(202);
				match(T__20);
				setState(203);
				match(T__11);
				setState(204);
				match(T__13);
				setState(205);
				match(T__10);
				}
				break;
			case T__21:
				enterOuterAlt(_localctx, 8);
				{
				setState(206);
				match(T__21);
				setState(207);
				match(T__11);
				setState(210);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,22,_ctx) ) {
				case 1:
					{
					setState(208);
					floatExpr(0);
					}
					break;
				case 2:
					{
					setState(209);
					match(ID);
					}
					break;
				}
				setState(212);
				match(T__13);
				setState(213);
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

	public boolean sempred(RuleContext _localctx, int ruleIndex, int predIndex) {
		switch (ruleIndex) {
		case 12:
			return floatExpr_sempred((FloatExprContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean floatExpr_sempred(FloatExprContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return precpred(_ctx, 2);
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u0001!\u00d9\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0001\u0000\u0001\u0000"+
		"\u0005\u0000!\b\u0000\n\u0000\f\u0000$\t\u0000\u0001\u0000\u0005\u0000"+
		"\'\b\u0000\n\u0000\f\u0000*\t\u0000\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0002\u0001\u0002\u0001\u0002"+
		"\u0004\u00025\b\u0002\u000b\u0002\f\u00026\u0003\u00029\b\u0002\u0001"+
		"\u0003\u0001\u0003\u0001\u0003\u0003\u0003>\b\u0003\u0001\u0004\u0001"+
		"\u0004\u0001\u0004\u0001\u0004\u0001\u0005\u0001\u0005\u0001\u0005\u0001"+
		"\u0005\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0007\u0004\u0007L\b"+
		"\u0007\u000b\u0007\f\u0007M\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001"+
		"\b\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0003\t]\b"+
		"\t\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001"+
		"\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0005\u000bk\b\u000b\n\u000b"+
		"\f\u000bn\t\u000b\u0001\u000b\u0001\u000b\u0001\f\u0001\f\u0001\f\u0001"+
		"\f\u0003\fv\b\f\u0001\f\u0001\f\u0001\f\u0005\f{\b\f\n\f\f\f~\t\f\u0001"+
		"\r\u0004\r\u0081\b\r\u000b\r\f\r\u0082\u0001\u000e\u0001\u000e\u0001\u000e"+
		"\u0001\u000e\u0003\u000e\u0089\b\u000e\u0001\u000e\u0001\u000e\u0001\u000e"+
		"\u0003\u000e\u008e\b\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e"+
		"\u0001\u000e\u0001\u000e\u0003\u000e\u0096\b\u000e\u0001\u000e\u0001\u000e"+
		"\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0003\u000e"+
		"\u009f\b\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0003\u000e\u00a4\b"+
		"\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0003\u000e\u00a9\b\u000e\u0003"+
		"\u000e\u00ab\b\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001"+
		"\u000e\u0001\u000e\u0003\u000e\u00b3\b\u000e\u0001\u000e\u0001\u000e\u0001"+
		"\u000e\u0003\u000e\u00b8\b\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001"+
		"\u000e\u0001\u000e\u0001\u000e\u0003\u000e\u00c0\b\u000e\u0001\u000e\u0001"+
		"\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0003\u000e\u00c7\b\u000e\u0001"+
		"\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001"+
		"\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0003\u000e\u00d3\b\u000e\u0001"+
		"\u000e\u0001\u000e\u0003\u000e\u00d7\b\u000e\u0001\u000e\u0000\u0001\u0018"+
		"\u000f\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018"+
		"\u001a\u001c\u0000\u0001\u0001\u0000\u001b\u001e\u00ec\u0000\u001e\u0001"+
		"\u0000\u0000\u0000\u0002+\u0001\u0000\u0000\u0000\u00041\u0001\u0000\u0000"+
		"\u0000\u0006=\u0001\u0000\u0000\u0000\b?\u0001\u0000\u0000\u0000\nC\u0001"+
		"\u0000\u0000\u0000\fG\u0001\u0000\u0000\u0000\u000eK\u0001\u0000\u0000"+
		"\u0000\u0010O\u0001\u0000\u0000\u0000\u0012\\\u0001\u0000\u0000\u0000"+
		"\u0014^\u0001\u0000\u0000\u0000\u0016f\u0001\u0000\u0000\u0000\u0018u"+
		"\u0001\u0000\u0000\u0000\u001a\u0080\u0001\u0000\u0000\u0000\u001c\u00d6"+
		"\u0001\u0000\u0000\u0000\u001e\"\u0003\u0002\u0001\u0000\u001f!\u0003"+
		"\u000e\u0007\u0000 \u001f\u0001\u0000\u0000\u0000!$\u0001\u0000\u0000"+
		"\u0000\" \u0001\u0000\u0000\u0000\"#\u0001\u0000\u0000\u0000#(\u0001\u0000"+
		"\u0000\u0000$\"\u0001\u0000\u0000\u0000%\'\u0003\u001a\r\u0000&%\u0001"+
		"\u0000\u0000\u0000\'*\u0001\u0000\u0000\u0000(&\u0001\u0000\u0000\u0000"+
		"()\u0001\u0000\u0000\u0000)\u0001\u0001\u0000\u0000\u0000*(\u0001\u0000"+
		"\u0000\u0000+,\u0005\u0001\u0000\u0000,-\u0005\u0002\u0000\u0000-.\u0005"+
		"\u0003\u0000\u0000./\u0005\u0004\u0000\u0000/0\u0003\u0004\u0002\u0000"+
		"0\u0003\u0001\u0000\u0000\u000018\u0005\u0019\u0000\u000023\u0005\u0005"+
		"\u0000\u000035\u0005\u0019\u0000\u000042\u0001\u0000\u0000\u000056\u0001"+
		"\u0000\u0000\u000064\u0001\u0000\u0000\u000067\u0001\u0000\u0000\u0000"+
		"79\u0001\u0000\u0000\u000084\u0001\u0000\u0000\u000089\u0001\u0000\u0000"+
		"\u00009\u0005\u0001\u0000\u0000\u0000:>\u0003\b\u0004\u0000;>\u0003\n"+
		"\u0005\u0000<>\u0003\f\u0006\u0000=:\u0001\u0000\u0000\u0000=;\u0001\u0000"+
		"\u0000\u0000=<\u0001\u0000\u0000\u0000>\u0007\u0001\u0000\u0000\u0000"+
		"?@\u0005\u0006\u0000\u0000@A\u0005\u0007\u0000\u0000AB\u0005\b\u0000\u0000"+
		"B\t\u0001\u0000\u0000\u0000CD\u0005\u0006\u0000\u0000DE\u0005\u0007\u0000"+
		"\u0000EF\u0005\b\u0000\u0000F\u000b\u0001\u0000\u0000\u0000GH\u0005\t"+
		"\u0000\u0000HI\u0005\b\u0000\u0000I\r\u0001\u0000\u0000\u0000JL\u0003"+
		"\u0010\b\u0000KJ\u0001\u0000\u0000\u0000LM\u0001\u0000\u0000\u0000MK\u0001"+
		"\u0000\u0000\u0000MN\u0001\u0000\u0000\u0000N\u000f\u0001\u0000\u0000"+
		"\u0000OP\u0005\u0017\u0000\u0000PQ\u0005\u0018\u0000\u0000QR\u0005\n\u0000"+
		"\u0000RS\u0003\u0012\t\u0000ST\u0005\u000b\u0000\u0000T\u0011\u0001\u0000"+
		"\u0000\u0000U]\u0003\u0014\n\u0000VW\u0003\u0014\n\u0000WX\u0005\u001e"+
		"\u0000\u0000XY\u0003\u0014\n\u0000Y]\u0001\u0000\u0000\u0000Z]\u0003\u0018"+
		"\f\u0000[]\u0003\u0016\u000b\u0000\\U\u0001\u0000\u0000\u0000\\V\u0001"+
		"\u0000\u0000\u0000\\Z\u0001\u0000\u0000\u0000\\[\u0001\u0000\u0000\u0000"+
		"]\u0013\u0001\u0000\u0000\u0000^_\u0005\f\u0000\u0000_`\u0003\u0018\f"+
		"\u0000`a\u0005\r\u0000\u0000ab\u0003\u0018\f\u0000bc\u0005\r\u0000\u0000"+
		"cd\u0003\u0018\f\u0000de\u0005\u000e\u0000\u0000e\u0015\u0001\u0000\u0000"+
		"\u0000fg\u0005\f\u0000\u0000gl\u0003\u0014\n\u0000hi\u0005\r\u0000\u0000"+
		"ik\u0003\u0014\n\u0000jh\u0001\u0000\u0000\u0000kn\u0001\u0000\u0000\u0000"+
		"lj\u0001\u0000\u0000\u0000lm\u0001\u0000\u0000\u0000mo\u0001\u0000\u0000"+
		"\u0000nl\u0001\u0000\u0000\u0000op\u0005\u000e\u0000\u0000p\u0017\u0001"+
		"\u0000\u0000\u0000qr\u0006\f\uffff\uffff\u0000rv\u0005\u0019\u0000\u0000"+
		"sv\u0005\u001a\u0000\u0000tv\u0005\u0018\u0000\u0000uq\u0001\u0000\u0000"+
		"\u0000us\u0001\u0000\u0000\u0000ut\u0001\u0000\u0000\u0000v|\u0001\u0000"+
		"\u0000\u0000wx\n\u0002\u0000\u0000xy\u0007\u0000\u0000\u0000y{\u0003\u0018"+
		"\f\u0003zw\u0001\u0000\u0000\u0000{~\u0001\u0000\u0000\u0000|z\u0001\u0000"+
		"\u0000\u0000|}\u0001\u0000\u0000\u0000}\u0019\u0001\u0000\u0000\u0000"+
		"~|\u0001\u0000\u0000\u0000\u007f\u0081\u0003\u001c\u000e\u0000\u0080\u007f"+
		"\u0001\u0000\u0000\u0000\u0081\u0082\u0001\u0000\u0000\u0000\u0082\u0080"+
		"\u0001\u0000\u0000\u0000\u0082\u0083\u0001\u0000\u0000\u0000\u0083\u001b"+
		"\u0001\u0000\u0000\u0000\u0084\u0085\u0005\u000f\u0000\u0000\u0085\u0088"+
		"\u0005\f\u0000\u0000\u0086\u0089\u0003\u0018\f\u0000\u0087\u0089\u0005"+
		"\u0018\u0000\u0000\u0088\u0086\u0001\u0000\u0000\u0000\u0088\u0087\u0001"+
		"\u0000\u0000\u0000\u0089\u008a\u0001\u0000\u0000\u0000\u008a\u008d\u0005"+
		"\r\u0000\u0000\u008b\u008e\u0003\u0018\f\u0000\u008c\u008e\u0005\u0018"+
		"\u0000\u0000\u008d\u008b\u0001\u0000\u0000\u0000\u008d\u008c\u0001\u0000"+
		"\u0000\u0000\u008e\u008f\u0001\u0000\u0000\u0000\u008f\u0090\u0005\u000e"+
		"\u0000\u0000\u0090\u00d7\u0005\u000b\u0000\u0000\u0091\u0092\u0005\u0010"+
		"\u0000\u0000\u0092\u0095\u0005\f\u0000\u0000\u0093\u0096\u0003\u0018\f"+
		"\u0000\u0094\u0096\u0005\u0018\u0000\u0000\u0095\u0093\u0001\u0000\u0000"+
		"\u0000\u0095\u0094\u0001\u0000\u0000\u0000\u0096\u0097\u0001\u0000\u0000"+
		"\u0000\u0097\u0098\u0005\u000e\u0000\u0000\u0098\u00d7\u0005\u000b\u0000"+
		"\u0000\u0099\u009a\u0005\u0011\u0000\u0000\u009a\u009e\u0005\f\u0000\u0000"+
		"\u009b\u009f\u0003\u0014\n\u0000\u009c\u009f\u0005\u0018\u0000\u0000\u009d"+
		"\u009f\u0003\u0016\u000b\u0000\u009e\u009b\u0001\u0000\u0000\u0000\u009e"+
		"\u009c\u0001\u0000\u0000\u0000\u009e\u009d\u0001\u0000\u0000\u0000\u009f"+
		"\u00a0\u0001\u0000\u0000\u0000\u00a0\u00a3\u0005\r\u0000\u0000\u00a1\u00a4"+
		"\u0003\u0018\f\u0000\u00a2\u00a4\u0005\u0018\u0000\u0000\u00a3\u00a1\u0001"+
		"\u0000\u0000\u0000\u00a3\u00a2\u0001\u0000\u0000\u0000\u00a4\u00aa\u0001"+
		"\u0000\u0000\u0000\u00a5\u00a8\u0005\r\u0000\u0000\u00a6\u00a9\u0003\u0018"+
		"\f\u0000\u00a7\u00a9\u0005\u0018\u0000\u0000\u00a8\u00a6\u0001\u0000\u0000"+
		"\u0000\u00a8\u00a7\u0001\u0000\u0000\u0000\u00a9\u00ab\u0001\u0000\u0000"+
		"\u0000\u00aa\u00a5\u0001\u0000\u0000\u0000\u00aa\u00ab\u0001\u0000\u0000"+
		"\u0000\u00ab\u00ac\u0001\u0000\u0000\u0000\u00ac\u00ad\u0005\u000e\u0000"+
		"\u0000\u00ad\u00d7\u0005\u000b\u0000\u0000\u00ae\u00af\u0005\u0012\u0000"+
		"\u0000\u00af\u00b2\u0005\f\u0000\u0000\u00b0\u00b3\u0003\u0016\u000b\u0000"+
		"\u00b1\u00b3\u0005\u0018\u0000\u0000\u00b2\u00b0\u0001\u0000\u0000\u0000"+
		"\u00b2\u00b1\u0001\u0000\u0000\u0000\u00b3\u00b4\u0001\u0000\u0000\u0000"+
		"\u00b4\u00b7\u0005\r\u0000\u0000\u00b5\u00b8\u0003\u0018\f\u0000\u00b6"+
		"\u00b8\u0005\u0018\u0000\u0000\u00b7\u00b5\u0001\u0000\u0000\u0000\u00b7"+
		"\u00b6\u0001\u0000\u0000\u0000\u00b8\u00b9\u0001\u0000\u0000\u0000\u00b9"+
		"\u00ba\u0005\u000e\u0000\u0000\u00ba\u00d7\u0005\u000b\u0000\u0000\u00bb"+
		"\u00bc\u0005\u0013\u0000\u0000\u00bc\u00bf\u0005\f\u0000\u0000\u00bd\u00c0"+
		"\u0003\u0018\f\u0000\u00be\u00c0\u0005\u0018\u0000\u0000\u00bf\u00bd\u0001"+
		"\u0000\u0000\u0000\u00bf\u00be\u0001\u0000\u0000\u0000\u00c0\u00c1\u0001"+
		"\u0000\u0000\u0000\u00c1\u00c2\u0005\u000e\u0000\u0000\u00c2\u00d7\u0005"+
		"\u000b\u0000\u0000\u00c3\u00c4\u0005\u0014\u0000\u0000\u00c4\u00c6\u0005"+
		"\f\u0000\u0000\u00c5\u00c7\u0005\u001f\u0000\u0000\u00c6\u00c5\u0001\u0000"+
		"\u0000\u0000\u00c6\u00c7\u0001\u0000\u0000\u0000\u00c7\u00c8\u0001\u0000"+
		"\u0000\u0000\u00c8\u00c9\u0005\u000e\u0000\u0000\u00c9\u00d7\u0005\u000b"+
		"\u0000\u0000\u00ca\u00cb\u0005\u0015\u0000\u0000\u00cb\u00cc\u0005\f\u0000"+
		"\u0000\u00cc\u00cd\u0005\u000e\u0000\u0000\u00cd\u00d7\u0005\u000b\u0000"+
		"\u0000\u00ce\u00cf\u0005\u0016\u0000\u0000\u00cf\u00d2\u0005\f\u0000\u0000"+
		"\u00d0\u00d3\u0003\u0018\f\u0000\u00d1\u00d3\u0005\u0018\u0000\u0000\u00d2"+
		"\u00d0\u0001\u0000\u0000\u0000\u00d2\u00d1\u0001\u0000\u0000\u0000\u00d3"+
		"\u00d4\u0001\u0000\u0000\u0000\u00d4\u00d5\u0005\u000e\u0000\u0000\u00d5"+
		"\u00d7\u0005\u000b\u0000\u0000\u00d6\u0084\u0001\u0000\u0000\u0000\u00d6"+
		"\u0091\u0001\u0000\u0000\u0000\u00d6\u0099\u0001\u0000\u0000\u0000\u00d6"+
		"\u00ae\u0001\u0000\u0000\u0000\u00d6\u00bb\u0001\u0000\u0000\u0000\u00d6"+
		"\u00c3\u0001\u0000\u0000\u0000\u00d6\u00ca\u0001\u0000\u0000\u0000\u00d6"+
		"\u00ce\u0001\u0000\u0000\u0000\u00d7\u001d\u0001\u0000\u0000\u0000\u0018"+
		"\"(68=M\\lu|\u0082\u0088\u008d\u0095\u009e\u00a3\u00a8\u00aa\u00b2\u00b7"+
		"\u00bf\u00c6\u00d2\u00d6";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}