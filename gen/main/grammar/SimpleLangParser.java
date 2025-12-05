// Generated from /Users/nesa/Desktop/Project/src/main/grammar/SimpleLang.g4 by ANTLR 4.13.1
package main.grammar;

    import main.ast.nodes.*;
    import main.ast.nodes.declaration.*;
    import main.ast.nodes.Specifiers.*;
    import main.ast.nodes.Statements.*;
    import main.ast.nodes.List.*;
    import main.ast.nodes.TypeSpecifiers.*;
    import main.ast.nodes.Expressions.*;
    import main.ast.nodes.Expressions.operators.AssignmentOperator;
    import main.ast.nodes.Expressions.operators.UnaryOperator;
    import main.ast.nodes.ForThings.*;



import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue"})
public class SimpleLangParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.1", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		Break=1, Char=2, Const=3, Continue=4, Do=5, Double=6, Else=7, Float=8, 
		For=9, If=10, Int=11, Long=12, Return=13, Short=14, Signed=15, Sizeof=16, 
		Switch=17, Typedef=18, Unsigned=19, Void=20, While=21, Bool=22, LeftParen=23, 
		RightParen=24, LeftBracket=25, RightBracket=26, LeftBrace=27, RightBrace=28, 
		Less=29, LessEqual=30, Greater=31, GreaterEqual=32, LeftShift=33, RightShift=34, 
		Plus=35, PlusPlus=36, Minus=37, MinusMinus=38, Star=39, Div=40, Mod=41, 
		And=42, Or=43, AndAnd=44, OrOr=45, Xor=46, Not=47, Tilde=48, Question=49, 
		Colon=50, Semi=51, Comma=52, Assign=53, StarAssign=54, DivAssign=55, ModAssign=56, 
		PlusAssign=57, MinusAssign=58, LeftShiftAssign=59, RightShiftAssign=60, 
		AndAssign=61, XorAssign=62, OrAssign=63, Equal=64, NotEqual=65, Arrow=66, 
		Dot=67, End=68, Identifier=69, Constant=70, DigitSequence=71, StringLiteral=72, 
		Directive=73, Tab=74, Whitespace=75, Newline=76, BlockComment=77, LineComment=78;
	public static final int
		RULE_program = 0, RULE_translationUnit = 1, RULE_externalDeclaration = 2, 
		RULE_functionDefinition = 3, RULE_declarationList = 4, RULE_expression = 5, 
		RULE_argumentExpressionList = 6, RULE_unaryOperator = 7, RULE_castExpression = 8, 
		RULE_assignmentOperator = 9, RULE_declaration = 10, RULE_declarationSpecifiers = 11, 
		RULE_declarationSpecifier = 12, RULE_initDeclaratorList = 13, RULE_initDeclarator = 14, 
		RULE_typeSpecifier = 15, RULE_specifierQualifierList = 16, RULE_declarator = 17, 
		RULE_directDeclarator = 18, RULE_pointer = 19, RULE_parameterList = 20, 
		RULE_parameterDeclaration = 21, RULE_identifierList = 22, RULE_typeName = 23, 
		RULE_abstractDeclarator = 24, RULE_directAbstractDeclarator = 25, RULE_initializer = 26, 
		RULE_initializerList = 27, RULE_designation = 28, RULE_designator = 29, 
		RULE_statement = 30, RULE_compoundStatement = 31, RULE_blockItem = 32, 
		RULE_expressionStatement = 33, RULE_selectionStatement = 34, RULE_iterationStatement = 35, 
		RULE_forCondition = 36, RULE_forDeclaration = 37, RULE_forExpression = 38, 
		RULE_jumpStatement = 39;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "translationUnit", "externalDeclaration", "functionDefinition", 
			"declarationList", "expression", "argumentExpressionList", "unaryOperator", 
			"castExpression", "assignmentOperator", "declaration", "declarationSpecifiers", 
			"declarationSpecifier", "initDeclaratorList", "initDeclarator", "typeSpecifier", 
			"specifierQualifierList", "declarator", "directDeclarator", "pointer", 
			"parameterList", "parameterDeclaration", "identifierList", "typeName", 
			"abstractDeclarator", "directAbstractDeclarator", "initializer", "initializerList", 
			"designation", "designator", "statement", "compoundStatement", "blockItem", 
			"expressionStatement", "selectionStatement", "iterationStatement", "forCondition", 
			"forDeclaration", "forExpression", "jumpStatement"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'break'", "'char'", "'const'", "'continue'", "'do'", "'double'", 
			"'else'", "'float'", "'for'", "'if'", "'int'", "'long'", "'return'", 
			"'short'", "'signed'", "'sizeof'", "'switch'", "'typedef'", "'unsigned'", 
			"'void'", "'while'", "'bool'", "'('", "')'", "'['", "']'", "'{'", "'}'", 
			"'<'", "'<='", "'>'", "'>='", "'<<'", "'>>'", "'+'", "'++'", "'-'", "'--'", 
			"'*'", "'/'", "'%'", "'&'", "'|'", "'&&'", "'||'", "'^'", "'!'", "'~'", 
			"'?'", "':'", "';'", "','", "'='", "'*='", "'/='", "'%='", "'+='", "'-='", 
			"'<<='", "'>>='", "'&='", "'^='", "'|='", "'=='", "'!='", "'->'", "'.'", 
			"'end'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "Break", "Char", "Const", "Continue", "Do", "Double", "Else", "Float", 
			"For", "If", "Int", "Long", "Return", "Short", "Signed", "Sizeof", "Switch", 
			"Typedef", "Unsigned", "Void", "While", "Bool", "LeftParen", "RightParen", 
			"LeftBracket", "RightBracket", "LeftBrace", "RightBrace", "Less", "LessEqual", 
			"Greater", "GreaterEqual", "LeftShift", "RightShift", "Plus", "PlusPlus", 
			"Minus", "MinusMinus", "Star", "Div", "Mod", "And", "Or", "AndAnd", "OrOr", 
			"Xor", "Not", "Tilde", "Question", "Colon", "Semi", "Comma", "Assign", 
			"StarAssign", "DivAssign", "ModAssign", "PlusAssign", "MinusAssign", 
			"LeftShiftAssign", "RightShiftAssign", "AndAssign", "XorAssign", "OrAssign", 
			"Equal", "NotEqual", "Arrow", "Dot", "End", "Identifier", "Constant", 
			"DigitSequence", "StringLiteral", "Directive", "Tab", "Whitespace", "Newline", 
			"BlockComment", "LineComment"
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
	public String getGrammarFileName() { return "SimpleLang.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public SimpleLangParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramContext extends ParserRuleContext {
		public Program programRet;
		public TranslationUnitContext tu;
		public TerminalNode EOF() { return getToken(SimpleLangParser.EOF, 0); }
		public TranslationUnitContext translationUnit() {
			return getRuleContext(TranslationUnitContext.class,0);
		}
		public List<TerminalNode> Newline() { return getTokens(SimpleLangParser.Newline); }
		public TerminalNode Newline(int i) {
			return getToken(SimpleLangParser.Newline, i);
		}
		public ProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_program; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterProgram(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitProgram(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitProgram(this);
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
			 ((ProgramContext)_localctx).programRet =  new Program(); 
			setState(90);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 549770287436L) != 0) || _la==Identifier || _la==Newline) {
				{
				setState(84);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==Newline) {
					{
					{
					setState(81);
					match(Newline);
					}
					}
					setState(86);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(87);
				((ProgramContext)_localctx).tu = translationUnit();
				_localctx.programRet.setTranslationUnit(((ProgramContext)_localctx).tu.translationUnitRet);
				}
			}

			setState(92);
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
	public static class TranslationUnitContext extends ParserRuleContext {
		public TranslationUnit translationUnitRet;
		public ExternalDeclarationContext ed;
		public List<ExternalDeclarationContext> externalDeclaration() {
			return getRuleContexts(ExternalDeclarationContext.class);
		}
		public ExternalDeclarationContext externalDeclaration(int i) {
			return getRuleContext(ExternalDeclarationContext.class,i);
		}
		public TranslationUnitContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_translationUnit; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterTranslationUnit(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitTranslationUnit(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitTranslationUnit(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TranslationUnitContext translationUnit() throws RecognitionException {
		TranslationUnitContext _localctx = new TranslationUnitContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_translationUnit);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			 ((TranslationUnitContext)_localctx).translationUnitRet = new TranslationUnit() ; 
			setState(98); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(95);
				((TranslationUnitContext)_localctx).ed = externalDeclaration();
				 _localctx.translationUnitRet.AddExternalDeclaration(((TranslationUnitContext)_localctx).ed.externalDeclarationRet);
				}
				}
				setState(100); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & 549770287436L) != 0) || _la==Identifier );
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
	public static class ExternalDeclarationContext extends ParserRuleContext {
		public ExternalDeclaration externalDeclarationRet;
		public FunctionDefinitionContext fd;
		public DeclarationContext d;
		public FunctionDefinitionContext functionDefinition() {
			return getRuleContext(FunctionDefinitionContext.class,0);
		}
		public DeclarationContext declaration() {
			return getRuleContext(DeclarationContext.class,0);
		}
		public ExternalDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_externalDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterExternalDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitExternalDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitExternalDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExternalDeclarationContext externalDeclaration() throws RecognitionException {
		ExternalDeclarationContext _localctx = new ExternalDeclarationContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_externalDeclaration);
		try {
			setState(108);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,3,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(102);
				((ExternalDeclarationContext)_localctx).fd = functionDefinition();
				((ExternalDeclarationContext)_localctx).externalDeclarationRet = ((ExternalDeclarationContext)_localctx).fd.functionDefinitionRet;
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(105);
				((ExternalDeclarationContext)_localctx).d = declaration();
				((ExternalDeclarationContext)_localctx).externalDeclarationRet = ((ExternalDeclarationContext)_localctx).d.declarationRet;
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
	public static class FunctionDefinitionContext extends ParserRuleContext {
		public FunctionDefinition functionDefinitionRet;
		public DeclarationSpecifiersContext ds;
		public DeclaratorContext d;
		public DeclarationListContext dl;
		public CompoundStatementContext c;
		public TerminalNode End() { return getToken(SimpleLangParser.End, 0); }
		public DeclaratorContext declarator() {
			return getRuleContext(DeclaratorContext.class,0);
		}
		public CompoundStatementContext compoundStatement() {
			return getRuleContext(CompoundStatementContext.class,0);
		}
		public List<TerminalNode> Newline() { return getTokens(SimpleLangParser.Newline); }
		public TerminalNode Newline(int i) {
			return getToken(SimpleLangParser.Newline, i);
		}
		public DeclarationSpecifiersContext declarationSpecifiers() {
			return getRuleContext(DeclarationSpecifiersContext.class,0);
		}
		public DeclarationListContext declarationList() {
			return getRuleContext(DeclarationListContext.class,0);
		}
		public FunctionDefinitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_functionDefinition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterFunctionDefinition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitFunctionDefinition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitFunctionDefinition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FunctionDefinitionContext functionDefinition() throws RecognitionException {
		FunctionDefinitionContext _localctx = new FunctionDefinitionContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_functionDefinition);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			 ((FunctionDefinitionContext)_localctx).functionDefinitionRet = new FunctionDefinition() ; 
			setState(114);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,4,_ctx) ) {
			case 1:
				{
				setState(111);
				((FunctionDefinitionContext)_localctx).ds = declarationSpecifiers();
				_localctx.functionDefinitionRet.setDeclarationSpecifiers(((FunctionDefinitionContext)_localctx).ds.declarationSpecifiersRet);
				}
				break;
			}
			{
			setState(116);
			((FunctionDefinitionContext)_localctx).d = declarator();
			_localctx.functionDefinitionRet.setDeclarator(((FunctionDefinitionContext)_localctx).d.declaratorRet);
			}
			setState(122);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 6084940L) != 0) || _la==Identifier) {
				{
				setState(119);
				((FunctionDefinitionContext)_localctx).dl = declarationList();
				_localctx.functionDefinitionRet.setDeclarationList(((FunctionDefinitionContext)_localctx).dl.declarationListRet);
				}
			}

			{
			setState(124);
			((FunctionDefinitionContext)_localctx).c = compoundStatement();
			_localctx.functionDefinitionRet.setCompoundStatement(((FunctionDefinitionContext)_localctx).c.compoundStatementRet);
			}
			setState(127);
			match(End);
			setState(131);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==Newline) {
				{
				{
				setState(128);
				match(Newline);
				}
				}
				setState(133);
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
	public static class DeclarationListContext extends ParserRuleContext {
		public DeclarationList declarationListRet;
		public DeclarationContext d;
		public List<DeclarationContext> declaration() {
			return getRuleContexts(DeclarationContext.class);
		}
		public DeclarationContext declaration(int i) {
			return getRuleContext(DeclarationContext.class,i);
		}
		public DeclarationListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_declarationList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterDeclarationList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitDeclarationList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitDeclarationList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeclarationListContext declarationList() throws RecognitionException {
		DeclarationListContext _localctx = new DeclarationListContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_declarationList);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(137); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(134);
				((DeclarationListContext)_localctx).d = declaration();
				_localctx.declarationListRet.AddDeclaration(((DeclarationListContext)_localctx).d.declarationRet);
				}
				}
				setState(139); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & 6084940L) != 0) || _la==Identifier );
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
		public Expression expressionRet;
		public ExpressionContext outE;
		public ExpressionContext e;
		public ExpressionContext leftOperand;
		public ExpressionContext condition;
		public Token id;
		public Token c;
		public Token s;
		public Token l;
		public TypeNameContext tn;
		public InitializerListContext il;
		public Token uo1;
		public Token sl;
		public TypeNameContext t;
		public UnaryOperatorContext uo;
		public CastExpressionContext ce;
		public Token s2;
		public Token operator;
		public ExpressionContext rightOperand;
		public Token q;
		public ExpressionContext yes;
		public ExpressionContext no;
		public AssignmentOperatorContext ao;
		public ExpressionContext inE;
		public ArgumentExpressionListContext ael;
		public TerminalNode Identifier() { return getToken(SimpleLangParser.Identifier, 0); }
		public TerminalNode Constant() { return getToken(SimpleLangParser.Constant, 0); }
		public List<TerminalNode> StringLiteral() { return getTokens(SimpleLangParser.StringLiteral); }
		public TerminalNode StringLiteral(int i) {
			return getToken(SimpleLangParser.StringLiteral, i);
		}
		public TerminalNode RightParen() { return getToken(SimpleLangParser.RightParen, 0); }
		public TerminalNode LeftParen() { return getToken(SimpleLangParser.LeftParen, 0); }
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode LeftBrace() { return getToken(SimpleLangParser.LeftBrace, 0); }
		public TerminalNode RightBrace() { return getToken(SimpleLangParser.RightBrace, 0); }
		public TypeNameContext typeName() {
			return getRuleContext(TypeNameContext.class,0);
		}
		public InitializerListContext initializerList() {
			return getRuleContext(InitializerListContext.class,0);
		}
		public TerminalNode Comma() { return getToken(SimpleLangParser.Comma, 0); }
		public List<TerminalNode> Sizeof() { return getTokens(SimpleLangParser.Sizeof); }
		public TerminalNode Sizeof(int i) {
			return getToken(SimpleLangParser.Sizeof, i);
		}
		public List<TerminalNode> PlusPlus() { return getTokens(SimpleLangParser.PlusPlus); }
		public TerminalNode PlusPlus(int i) {
			return getToken(SimpleLangParser.PlusPlus, i);
		}
		public List<TerminalNode> MinusMinus() { return getTokens(SimpleLangParser.MinusMinus); }
		public TerminalNode MinusMinus(int i) {
			return getToken(SimpleLangParser.MinusMinus, i);
		}
		public UnaryOperatorContext unaryOperator() {
			return getRuleContext(UnaryOperatorContext.class,0);
		}
		public CastExpressionContext castExpression() {
			return getRuleContext(CastExpressionContext.class,0);
		}
		public TerminalNode Star() { return getToken(SimpleLangParser.Star, 0); }
		public TerminalNode Div() { return getToken(SimpleLangParser.Div, 0); }
		public TerminalNode Mod() { return getToken(SimpleLangParser.Mod, 0); }
		public TerminalNode Plus() { return getToken(SimpleLangParser.Plus, 0); }
		public TerminalNode Minus() { return getToken(SimpleLangParser.Minus, 0); }
		public TerminalNode LeftShift() { return getToken(SimpleLangParser.LeftShift, 0); }
		public TerminalNode RightShift() { return getToken(SimpleLangParser.RightShift, 0); }
		public TerminalNode Less() { return getToken(SimpleLangParser.Less, 0); }
		public TerminalNode Greater() { return getToken(SimpleLangParser.Greater, 0); }
		public TerminalNode LessEqual() { return getToken(SimpleLangParser.LessEqual, 0); }
		public TerminalNode GreaterEqual() { return getToken(SimpleLangParser.GreaterEqual, 0); }
		public TerminalNode Equal() { return getToken(SimpleLangParser.Equal, 0); }
		public TerminalNode NotEqual() { return getToken(SimpleLangParser.NotEqual, 0); }
		public TerminalNode And() { return getToken(SimpleLangParser.And, 0); }
		public TerminalNode Xor() { return getToken(SimpleLangParser.Xor, 0); }
		public TerminalNode Or() { return getToken(SimpleLangParser.Or, 0); }
		public TerminalNode AndAnd() { return getToken(SimpleLangParser.AndAnd, 0); }
		public TerminalNode OrOr() { return getToken(SimpleLangParser.OrOr, 0); }
		public TerminalNode Colon() { return getToken(SimpleLangParser.Colon, 0); }
		public TerminalNode Question() { return getToken(SimpleLangParser.Question, 0); }
		public AssignmentOperatorContext assignmentOperator() {
			return getRuleContext(AssignmentOperatorContext.class,0);
		}
		public TerminalNode RightBracket() { return getToken(SimpleLangParser.RightBracket, 0); }
		public TerminalNode LeftBracket() { return getToken(SimpleLangParser.LeftBracket, 0); }
		public ArgumentExpressionListContext argumentExpressionList() {
			return getRuleContext(ArgumentExpressionListContext.class,0);
		}
		public ExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitExpression(this);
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
		int _startState = 10;
		enterRecursionRule(_localctx, 10, RULE_expression, _p);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(220);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,14,_ctx) ) {
			case 1:
				{
				setState(142);
				((ExpressionContext)_localctx).id = match(Identifier);
				 ((ExpressionContext)_localctx).expressionRet = new IdentifierExpression((((ExpressionContext)_localctx).id!=null?((ExpressionContext)_localctx).id.getText():null),(((ExpressionContext)_localctx).id!=null?((ExpressionContext)_localctx).id.getLine():0)) ;
				      _localctx.expressionRet.setLine((((ExpressionContext)_localctx).id!=null?((ExpressionContext)_localctx).id.getLine():0));
				}
				break;
			case 2:
				{
				setState(144);
				((ExpressionContext)_localctx).c = match(Constant);
				 ((ExpressionContext)_localctx).expressionRet = new ConstantExpression ((((ExpressionContext)_localctx).c!=null?((ExpressionContext)_localctx).c.getText():null)) ;_localctx.expressionRet.setLine((((ExpressionContext)_localctx).c!=null?((ExpressionContext)_localctx).c.getLine():0));    
				}
				break;
			case 3:
				{
				setState(148); 
				_errHandler.sync(this);
				_alt = 1;
				do {
					switch (_alt) {
					case 1:
						{
						{
						setState(146);
						((ExpressionContext)_localctx).s = match(StringLiteral);
						 ((ExpressionContext)_localctx).expressionRet = new StringExpression() ; _localctx.expressionRet.addExpression((((ExpressionContext)_localctx).s!=null?((ExpressionContext)_localctx).s.getText():null)); _localctx.expressionRet.setLine((((ExpressionContext)_localctx).s!=null?((ExpressionContext)_localctx).s.getLine():0));   
						}
						}
						break;
					default:
						throw new NoViableAltException(this);
					}
					setState(150); 
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,8,_ctx);
				} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
				}
				break;
			case 4:
				{
				setState(152);
				((ExpressionContext)_localctx).l = match(LeftParen);
				{
				setState(153);
				((ExpressionContext)_localctx).e = expression(0);
				}
				setState(154);
				match(RightParen);
				 ((ExpressionContext)_localctx).expressionRet = new SimpleExpression(((ExpressionContext)_localctx).e.expressionRet) ;  _localctx.expressionRet.setLine((((ExpressionContext)_localctx).l!=null?((ExpressionContext)_localctx).l.getLine():0)); 
				}
				break;
			case 5:
				{
				setState(157);
				((ExpressionContext)_localctx).l = match(LeftParen);
				setState(158);
				((ExpressionContext)_localctx).tn = typeName();
				setState(159);
				match(RightParen);
				setState(160);
				match(LeftBrace);
				setState(161);
				((ExpressionContext)_localctx).il = initializerList();
				setState(163);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==Comma) {
					{
					setState(162);
					match(Comma);
					}
				}

				setState(165);
				match(RightBrace);
				 ((ExpressionContext)_localctx).expressionRet = new TypeInExpression(((ExpressionContext)_localctx).il.initializerListRet,((ExpressionContext)_localctx).tn.typeNameRet) ;
				   _localctx.expressionRet.setLine((((ExpressionContext)_localctx).l!=null?((ExpressionContext)_localctx).l.getLine():0));
				}
				break;
			case 6:
				{
				((ExpressionContext)_localctx).expressionRet = new UnaryExpression();
				setState(173);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,10,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(169);
						((ExpressionContext)_localctx).uo1 = _input.LT(1);
						_la = _input.LA(1);
						if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 343597449216L) != 0)) ) {
							((ExpressionContext)_localctx).uo1 = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						_localctx.expressionRet.addPostfixOperator(UnaryOperator.fromString((((ExpressionContext)_localctx).uo1!=null?((ExpressionContext)_localctx).uo1.getText():null)));
						    _localctx.expressionRet.setLine((((ExpressionContext)_localctx).uo1!=null?((ExpressionContext)_localctx).uo1.getLine():0));
						}
						} 
					}
					setState(175);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,10,_ctx);
				}
				setState(212);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,13,_ctx) ) {
				case 1:
					{
					setState(176);
					((ExpressionContext)_localctx).id = match(Identifier);
					_localctx.expressionRet.setIdentifierNode(new IdentifierNode((((ExpressionContext)_localctx).id!=null?((ExpressionContext)_localctx).id.getText():null)));
					         _localctx.expressionRet.setLine((((ExpressionContext)_localctx).id!=null?((ExpressionContext)_localctx).id.getLine():0));
					         
					}
					break;
				case 2:
					{
					setState(178);
					((ExpressionContext)_localctx).c = match(Constant);
					_localctx.expressionRet.setConstant((((ExpressionContext)_localctx).c!=null?((ExpressionContext)_localctx).c.getText():null));
					}
					break;
				case 3:
					{
					setState(182); 
					_errHandler.sync(this);
					_alt = 1;
					do {
						switch (_alt) {
						case 1:
							{
							{
							setState(180);
							((ExpressionContext)_localctx).sl = match(StringLiteral);
							_localctx.expressionRet.addStringLiteral((((ExpressionContext)_localctx).sl!=null?((ExpressionContext)_localctx).sl.getText():null));
							       _localctx.expressionRet.setLine((((ExpressionContext)_localctx).sl!=null?((ExpressionContext)_localctx).sl.getLine():0));
							}
							}
							break;
						default:
							throw new NoViableAltException(this);
						}
						setState(184); 
						_errHandler.sync(this);
						_alt = getInterpreter().adaptivePredict(_input,11,_ctx);
					} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
					}
					break;
				case 4:
					{
					setState(186);
					((ExpressionContext)_localctx).l = match(LeftParen);
					setState(187);
					((ExpressionContext)_localctx).e = expression(0);
					setState(188);
					match(RightParen);
					_localctx.expressionRet.setExpression(((ExpressionContext)_localctx).e.expressionRet);
					         _localctx.expressionRet.setLine((((ExpressionContext)_localctx).l!=null?((ExpressionContext)_localctx).l.getLine():0));
					}
					break;
				case 5:
					{
					setState(191);
					((ExpressionContext)_localctx).l = match(LeftParen);
					setState(192);
					((ExpressionContext)_localctx).t = typeName();
					setState(193);
					match(RightParen);
					setState(194);
					match(LeftBrace);
					setState(195);
					((ExpressionContext)_localctx).il = initializerList();
					setState(197);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if (_la==Comma) {
						{
						setState(196);
						match(Comma);
						}
					}

					setState(199);
					match(RightBrace);
					      (_localctx.expressionRet).setTypeName(((ExpressionContext)_localctx).t.typeNameRet);
					                (_localctx.expressionRet).setInitializerList(((ExpressionContext)_localctx).il.initializerListRet);
					                 _localctx.expressionRet.setLine((((ExpressionContext)_localctx).l!=null?((ExpressionContext)_localctx).l.getLine():0));
					                
					}
					break;
				case 6:
					{
					{
					setState(202);
					((ExpressionContext)_localctx).uo = unaryOperator();
					}
					{
					setState(203);
					((ExpressionContext)_localctx).ce = castExpression();
					}

					              (_localctx.expressionRet).setOperand(((ExpressionContext)_localctx).uo.unaryOperatorRet);
					                (_localctx.expressionRet).setLeftOperand(((ExpressionContext)_localctx).ce.castExpressionRet);
					        
					}
					break;
				case 7:
					{
					setState(206);
					((ExpressionContext)_localctx).s2 = match(Sizeof);
					setState(207);
					match(LeftParen);
					setState(208);
					((ExpressionContext)_localctx).t = typeName();
					setState(209);
					match(RightParen);

					       _localctx.expressionRet.setTypeName(((ExpressionContext)_localctx).t.typeNameRet);
					       _localctx.expressionRet.setOperand(UnaryOperator.fromString((((ExpressionContext)_localctx).s2!=null?((ExpressionContext)_localctx).s2.getText():null)));
					        _localctx.expressionRet.setLine((((ExpressionContext)_localctx).s2!=null?((ExpressionContext)_localctx).s2.getLine():0));
					       
					}
					break;
				}
				}
				break;
			case 7:
				{
				setState(214);
				((ExpressionContext)_localctx).l = match(LeftParen);
				setState(215);
				((ExpressionContext)_localctx).tn = typeName();
				setState(216);
				match(RightParen);
				setState(217);
				((ExpressionContext)_localctx).ce = castExpression();
				 ((ExpressionContext)_localctx).expressionRet = new CastExpressionTypeName(((ExpressionContext)_localctx).ce.castExpressionRet,((ExpressionContext)_localctx).tn.typeNameRet);
				     _localctx.expressionRet.setLine((((ExpressionContext)_localctx).l!=null?((ExpressionContext)_localctx).l.getLine():0));
				}
				break;
			}
			_ctx.stop = _input.LT(-1);
			setState(260);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,17,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(258);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,16,_ctx) ) {
					case 1:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.leftOperand = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(222);
						if (!(precpred(_ctx, 3))) throw new FailedPredicateException(this, "precpred(_ctx, 3)");
						{
						setState(223);
						((ExpressionContext)_localctx).operator = _input.LT(1);
						_la = _input.LA(1);
						if ( !(((((_la - 29)) & ~0x3f) == 0 && ((1L << (_la - 29)) & 103079476607L) != 0)) ) {
							((ExpressionContext)_localctx).operator = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						}
						setState(224);
						((ExpressionContext)_localctx).rightOperand = expression(4);
						((ExpressionContext)_localctx).expressionRet = new BinaryExpression(((ExpressionContext)_localctx).leftOperand.expressionRet,(((ExpressionContext)_localctx).operator!=null?((ExpressionContext)_localctx).operator.getText():null),((ExpressionContext)_localctx).rightOperand.expressionRet);
						            _localctx.expressionRet.setLine((((ExpressionContext)_localctx).operator!=null?((ExpressionContext)_localctx).operator.getLine():0));
						             
						}
						break;
					case 2:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.condition = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(227);
						if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
						setState(228);
						((ExpressionContext)_localctx).q = match(Question);
						setState(229);
						((ExpressionContext)_localctx).yes = expression(0);
						setState(230);
						match(Colon);
						setState(231);
						((ExpressionContext)_localctx).no = expression(3);
						 ((ExpressionContext)_localctx).expressionRet = new IfExpressionExpression(((ExpressionContext)_localctx).condition.expressionRet,((ExpressionContext)_localctx).yes.expressionRet,((ExpressionContext)_localctx).no.expressionRet) ;
						             _localctx.expressionRet.setLine((((ExpressionContext)_localctx).q!=null?((ExpressionContext)_localctx).q.getLine():0)); 
						}
						break;
					case 3:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.leftOperand = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(234);
						if (!(precpred(_ctx, 1))) throw new FailedPredicateException(this, "precpred(_ctx, 1)");
						setState(235);
						((ExpressionContext)_localctx).ao = assignmentOperator();
						setState(236);
						((ExpressionContext)_localctx).rightOperand = expression(2);
						 ((ExpressionContext)_localctx).expressionRet = new AssignmentExpression(((ExpressionContext)_localctx).leftOperand.expressionRet,((ExpressionContext)_localctx).ao.assignmentOperatorRet,((ExpressionContext)_localctx).rightOperand.expressionRet) ;
						                 _localctx.expressionRet.setLine(((ExpressionContext)_localctx).ao.assignmentOperatorRet.getLine());
						              
						}
						break;
					case 4:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.outE = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(239);
						if (!(precpred(_ctx, 8))) throw new FailedPredicateException(this, "precpred(_ctx, 8)");
						setState(240);
						((ExpressionContext)_localctx).l = match(LeftBracket);
						setState(241);
						((ExpressionContext)_localctx).inE = expression(0);
						setState(242);
						match(RightBracket);
						 ((ExpressionContext)_localctx).expressionRet = new ArrayIndexedExpression(((ExpressionContext)_localctx).inE.expressionRet,((ExpressionContext)_localctx).outE.expressionRet) ;
						              _localctx.expressionRet.setLine((((ExpressionContext)_localctx).l!=null?((ExpressionContext)_localctx).l.getLine():0));
						}
						break;
					case 5:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.e = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(245);
						if (!(precpred(_ctx, 7))) throw new FailedPredicateException(this, "precpred(_ctx, 7)");
						((ExpressionContext)_localctx).expressionRet = new ArgumentExpression(((ExpressionContext)_localctx).e.expressionRet) ;
						setState(247);
						((ExpressionContext)_localctx).l = match(LeftParen);
						setState(251);
						_errHandler.sync(this);
						_la = _input.LA(1);
						if (((((_la - 16)) & ~0x3f) == 0 && ((1L << (_la - 16)) & 99079198327963777L) != 0)) {
							{
							setState(248);
							((ExpressionContext)_localctx).ael = argumentExpressionList();
							_localctx.expressionRet.setArgumentExpressionList(((ExpressionContext)_localctx).ael.argumentExpressionListRet);
							}
						}

						setState(253);
						match(RightParen);



						               _localctx.expressionRet.setLine((((ExpressionContext)_localctx).l!=null?((ExpressionContext)_localctx).l.getLine():0));
						}
						break;
					case 6:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.leftOperand = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(255);
						if (!(precpred(_ctx, 6))) throw new FailedPredicateException(this, "precpred(_ctx, 6)");
						{
						setState(256);
						((ExpressionContext)_localctx).operator = _input.LT(1);
						_la = _input.LA(1);
						if ( !(_la==PlusPlus || _la==MinusMinus) ) {
							((ExpressionContext)_localctx).operator = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						}
						 ((ExpressionContext)_localctx).expressionRet = new PostFixExpression(((ExpressionContext)_localctx).leftOperand.expressionRet,(((ExpressionContext)_localctx).operator!=null?((ExpressionContext)_localctx).operator.getText():null)) ;
						              _localctx.expressionRet.setLine((((ExpressionContext)_localctx).operator!=null?((ExpressionContext)_localctx).operator.getLine():0));
						             
						}
						break;
					}
					} 
				}
				setState(262);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,17,_ctx);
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
	public static class ArgumentExpressionListContext extends ParserRuleContext {
		public ArgumentExpressionList argumentExpressionListRet;
		public ExpressionContext e1;
		public ExpressionContext e2;
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public List<TerminalNode> Comma() { return getTokens(SimpleLangParser.Comma); }
		public TerminalNode Comma(int i) {
			return getToken(SimpleLangParser.Comma, i);
		}
		public ArgumentExpressionListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_argumentExpressionList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterArgumentExpressionList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitArgumentExpressionList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitArgumentExpressionList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArgumentExpressionListContext argumentExpressionList() throws RecognitionException {
		ArgumentExpressionListContext _localctx = new ArgumentExpressionListContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_argumentExpressionList);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(263);
			((ArgumentExpressionListContext)_localctx).e1 = expression(0);
			((ArgumentExpressionListContext)_localctx).argumentExpressionListRet =  new ArgumentExpressionList(((ArgumentExpressionListContext)_localctx).e1.expressionRet);
			  
			setState(271);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==Comma) {
				{
				{
				setState(265);
				match(Comma);
				{
				setState(266);
				((ArgumentExpressionListContext)_localctx).e2 = expression(0);
				_localctx.argumentExpressionListRet.addExpression(((ArgumentExpressionListContext)_localctx).e2.expressionRet);
				}
				}
				}
				setState(273);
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
	public static class UnaryOperatorContext extends ParserRuleContext {
		public UnaryOperator unaryOperatorRet;
		public Token UO;
		public TerminalNode And() { return getToken(SimpleLangParser.And, 0); }
		public TerminalNode Star() { return getToken(SimpleLangParser.Star, 0); }
		public TerminalNode Plus() { return getToken(SimpleLangParser.Plus, 0); }
		public TerminalNode Minus() { return getToken(SimpleLangParser.Minus, 0); }
		public TerminalNode Tilde() { return getToken(SimpleLangParser.Tilde, 0); }
		public TerminalNode Not() { return getToken(SimpleLangParser.Not, 0); }
		public UnaryOperatorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_unaryOperator; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterUnaryOperator(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitUnaryOperator(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitUnaryOperator(this);
			else return visitor.visitChildren(this);
		}
	}

	public final UnaryOperatorContext unaryOperator() throws RecognitionException {
		UnaryOperatorContext _localctx = new UnaryOperatorContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_unaryOperator);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(274);
			((UnaryOperatorContext)_localctx).UO = _input.LT(1);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 427332066082816L) != 0)) ) {
				((UnaryOperatorContext)_localctx).UO = (Token)_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			((UnaryOperatorContext)_localctx).unaryOperatorRet =  UnaryOperator.fromString((((UnaryOperatorContext)_localctx).UO!=null?((UnaryOperatorContext)_localctx).UO.getText():null));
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
	public static class CastExpressionContext extends ParserRuleContext {
		public CastExpression castExpressionRet;
		public TypeNameContext tn;
		public CastExpressionContext ce;
		public ExpressionContext e;
		public Token d;
		public TerminalNode LeftParen() { return getToken(SimpleLangParser.LeftParen, 0); }
		public TerminalNode RightParen() { return getToken(SimpleLangParser.RightParen, 0); }
		public TypeNameContext typeName() {
			return getRuleContext(TypeNameContext.class,0);
		}
		public CastExpressionContext castExpression() {
			return getRuleContext(CastExpressionContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode DigitSequence() { return getToken(SimpleLangParser.DigitSequence, 0); }
		public CastExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_castExpression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterCastExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitCastExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitCastExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CastExpressionContext castExpression() throws RecognitionException {
		CastExpressionContext _localctx = new CastExpressionContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_castExpression);
		try {
			setState(288);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,19,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(277);
				match(LeftParen);
				{
				setState(278);
				((CastExpressionContext)_localctx).tn = typeName();
				}
				setState(279);
				match(RightParen);
				{
				setState(280);
				((CastExpressionContext)_localctx).ce = castExpression();
				}
				((CastExpressionContext)_localctx).castExpressionRet = new CastExpressionTypeName(((CastExpressionContext)_localctx).ce.castExpressionRet,((CastExpressionContext)_localctx).tn.typeNameRet);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				{
				setState(283);
				((CastExpressionContext)_localctx).e = expression(0);
				}
				((CastExpressionContext)_localctx).castExpressionRet = ((CastExpressionContext)_localctx).e.expressionRet;
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(286);
				((CastExpressionContext)_localctx).d = match(DigitSequence);
				((CastExpressionContext)_localctx).castExpressionRet = new CastExpressionDigit((((CastExpressionContext)_localctx).d!=null?((CastExpressionContext)_localctx).d.getText():null));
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
	public static class AssignmentOperatorContext extends ParserRuleContext {
		public AssignmentOperator assignmentOperatorRet;
		public Token ao;
		public TerminalNode Assign() { return getToken(SimpleLangParser.Assign, 0); }
		public TerminalNode StarAssign() { return getToken(SimpleLangParser.StarAssign, 0); }
		public TerminalNode DivAssign() { return getToken(SimpleLangParser.DivAssign, 0); }
		public TerminalNode ModAssign() { return getToken(SimpleLangParser.ModAssign, 0); }
		public TerminalNode PlusAssign() { return getToken(SimpleLangParser.PlusAssign, 0); }
		public TerminalNode MinusAssign() { return getToken(SimpleLangParser.MinusAssign, 0); }
		public TerminalNode LeftShiftAssign() { return getToken(SimpleLangParser.LeftShiftAssign, 0); }
		public TerminalNode RightShiftAssign() { return getToken(SimpleLangParser.RightShiftAssign, 0); }
		public TerminalNode AndAssign() { return getToken(SimpleLangParser.AndAssign, 0); }
		public TerminalNode XorAssign() { return getToken(SimpleLangParser.XorAssign, 0); }
		public TerminalNode OrAssign() { return getToken(SimpleLangParser.OrAssign, 0); }
		public AssignmentOperatorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_assignmentOperator; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterAssignmentOperator(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitAssignmentOperator(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitAssignmentOperator(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AssignmentOperatorContext assignmentOperator() throws RecognitionException {
		AssignmentOperatorContext _localctx = new AssignmentOperatorContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_assignmentOperator);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(290);
			((AssignmentOperatorContext)_localctx).ao = _input.LT(1);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & -9007199254740992L) != 0)) ) {
				((AssignmentOperatorContext)_localctx).ao = (Token)_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}

			           ((AssignmentOperatorContext)_localctx).assignmentOperatorRet =  AssignmentOperator.fromString((((AssignmentOperatorContext)_localctx).ao!=null?((AssignmentOperatorContext)_localctx).ao.getText():null));
			           _localctx.assignmentOperatorRet.setLine((((AssignmentOperatorContext)_localctx).ao!=null?((AssignmentOperatorContext)_localctx).ao.getLine():0));
			       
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
		public Declaration declarationRet;
		public DeclarationSpecifiersContext d;
		public InitDeclaratorListContext idl;
		public Token s;
		public DeclarationSpecifiersContext declarationSpecifiers() {
			return getRuleContext(DeclarationSpecifiersContext.class,0);
		}
		public List<TerminalNode> Newline() { return getTokens(SimpleLangParser.Newline); }
		public TerminalNode Newline(int i) {
			return getToken(SimpleLangParser.Newline, i);
		}
		public InitDeclaratorListContext initDeclaratorList() {
			return getRuleContext(InitDeclaratorListContext.class,0);
		}
		public DeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_declaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeclarationContext declaration() throws RecognitionException {
		DeclarationContext _localctx = new DeclarationContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_declaration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			((DeclarationContext)_localctx).declarationRet =  new Declaration();
			{
			setState(294);
			((DeclarationContext)_localctx).d = declarationSpecifiers();
			_localctx.declarationRet.setDeclarationSpecifiers(((DeclarationContext)_localctx).d.declarationSpecifiersRet);
			}
			setState(300);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (((((_la - 23)) & ~0x3f) == 0 && ((1L << (_la - 23)) & 70368744243201L) != 0)) {
				{
				setState(297);
				((DeclarationContext)_localctx).idl = initDeclaratorList();
				_localctx.declarationRet .setInitDeclaratorList(((DeclarationContext)_localctx).idl.initDeclaratorListRet);
				}
			}

			{
			setState(302);
			((DeclarationContext)_localctx).s = match(Newline);
			_localctx.declarationRet.setLine((((DeclarationContext)_localctx).s!=null?((DeclarationContext)_localctx).s.getLine():0));
			setState(307);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==Newline) {
				{
				{
				setState(304);
				match(Newline);
				}
				}
				setState(309);
				_errHandler.sync(this);
				_la = _input.LA(1);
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
	public static class DeclarationSpecifiersContext extends ParserRuleContext {
		public DeclarationSpecifiers declarationSpecifiersRet;
		public DeclarationSpecifierContext ds;
		public List<DeclarationSpecifierContext> declarationSpecifier() {
			return getRuleContexts(DeclarationSpecifierContext.class);
		}
		public DeclarationSpecifierContext declarationSpecifier(int i) {
			return getRuleContext(DeclarationSpecifierContext.class,i);
		}
		public DeclarationSpecifiersContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_declarationSpecifiers; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterDeclarationSpecifiers(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitDeclarationSpecifiers(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitDeclarationSpecifiers(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeclarationSpecifiersContext declarationSpecifiers() throws RecognitionException {
		DeclarationSpecifiersContext _localctx = new DeclarationSpecifiersContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_declarationSpecifiers);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			((DeclarationSpecifiersContext)_localctx).declarationSpecifiersRet =  new DeclarationSpecifiers();
			setState(314); 
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					{
					setState(311);
					((DeclarationSpecifiersContext)_localctx).ds = declarationSpecifier();
					_localctx.declarationSpecifiersRet.AddDeclarationSpecifier(((DeclarationSpecifiersContext)_localctx).ds.declarationSpecifierRet);
					}
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(316); 
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,22,_ctx);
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
	public static class DeclarationSpecifierContext extends ParserRuleContext {
		public DeclarationSpecifier declarationSpecifierRet;
		public Token t;
		public TypeSpecifierContext ts;
		public Token c;
		public TerminalNode Typedef() { return getToken(SimpleLangParser.Typedef, 0); }
		public TypeSpecifierContext typeSpecifier() {
			return getRuleContext(TypeSpecifierContext.class,0);
		}
		public TerminalNode Const() { return getToken(SimpleLangParser.Const, 0); }
		public DeclarationSpecifierContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_declarationSpecifier; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterDeclarationSpecifier(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitDeclarationSpecifier(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitDeclarationSpecifier(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeclarationSpecifierContext declarationSpecifier() throws RecognitionException {
		DeclarationSpecifierContext _localctx = new DeclarationSpecifierContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_declarationSpecifier);
		try {
			setState(325);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case Typedef:
				enterOuterAlt(_localctx, 1);
				{
				{
				setState(318);
				((DeclarationSpecifierContext)_localctx).t = match(Typedef);
				((DeclarationSpecifierContext)_localctx).declarationSpecifierRet = new DummyDeclarationSpecifier(true,false);_localctx.declarationSpecifierRet.setLine((((DeclarationSpecifierContext)_localctx).t!=null?((DeclarationSpecifierContext)_localctx).t.getLine():0));
				}
				}
				break;
			case Char:
			case Double:
			case Float:
			case Int:
			case Long:
			case Short:
			case Signed:
			case Unsigned:
			case Void:
			case Bool:
			case Identifier:
				enterOuterAlt(_localctx, 2);
				{
				{
				setState(320);
				((DeclarationSpecifierContext)_localctx).ts = typeSpecifier();
				((DeclarationSpecifierContext)_localctx).declarationSpecifierRet = ((DeclarationSpecifierContext)_localctx).ts.typeSpecifierRet;
				}
				}
				break;
			case Const:
				enterOuterAlt(_localctx, 3);
				{
				{
				setState(323);
				((DeclarationSpecifierContext)_localctx).c = match(Const);
				((DeclarationSpecifierContext)_localctx).declarationSpecifierRet = new DummyDeclarationSpecifier(false,true);_localctx.declarationSpecifierRet.setLine((((DeclarationSpecifierContext)_localctx).c!=null?((DeclarationSpecifierContext)_localctx).c.getLine():0));
				}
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
	public static class InitDeclaratorListContext extends ParserRuleContext {
		public InitDeclaratorList initDeclaratorListRet;
		public InitDeclaratorContext id;
		public Token c;
		public List<InitDeclaratorContext> initDeclarator() {
			return getRuleContexts(InitDeclaratorContext.class);
		}
		public InitDeclaratorContext initDeclarator(int i) {
			return getRuleContext(InitDeclaratorContext.class,i);
		}
		public List<TerminalNode> Comma() { return getTokens(SimpleLangParser.Comma); }
		public TerminalNode Comma(int i) {
			return getToken(SimpleLangParser.Comma, i);
		}
		public InitDeclaratorListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_initDeclaratorList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterInitDeclaratorList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitInitDeclaratorList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitInitDeclaratorList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InitDeclaratorListContext initDeclaratorList() throws RecognitionException {
		InitDeclaratorListContext _localctx = new InitDeclaratorListContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_initDeclaratorList);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			((InitDeclaratorListContext)_localctx).initDeclaratorListRet = new InitDeclaratorList(); 
			{
			setState(328);
			((InitDeclaratorListContext)_localctx).id = initDeclarator();
			_localctx.initDeclaratorListRet.AddInitDeclarator(((InitDeclaratorListContext)_localctx).id.initDeclaratorRet);
			}
			setState(339);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==Comma) {
				{
				{
				{
				setState(331);
				((InitDeclaratorListContext)_localctx).c = match(Comma);
				_localctx.initDeclaratorListRet.setLine((((InitDeclaratorListContext)_localctx).c!=null?((InitDeclaratorListContext)_localctx).c.getLine():0));
				    _localctx.initDeclaratorListRet.setCommaAvailable(true);
				}
				{
				setState(334);
				((InitDeclaratorListContext)_localctx).id = initDeclarator();
				_localctx.initDeclaratorListRet.AddInitDeclarator(((InitDeclaratorListContext)_localctx).id.initDeclaratorRet);
				}
				}
				}
				setState(341);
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
	public static class InitDeclaratorContext extends ParserRuleContext {
		public InitDeclarator initDeclaratorRet;
		public DeclaratorContext d;
		public Token a;
		public InitializerContext i;
		public DeclaratorContext declarator() {
			return getRuleContext(DeclaratorContext.class,0);
		}
		public TerminalNode Assign() { return getToken(SimpleLangParser.Assign, 0); }
		public InitializerContext initializer() {
			return getRuleContext(InitializerContext.class,0);
		}
		public InitDeclaratorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_initDeclarator; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterInitDeclarator(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitInitDeclarator(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitInitDeclarator(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InitDeclaratorContext initDeclarator() throws RecognitionException {
		InitDeclaratorContext _localctx = new InitDeclaratorContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_initDeclarator);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			((InitDeclaratorContext)_localctx).initDeclaratorRet = new InitDeclarator();
			{
			setState(343);
			((InitDeclaratorContext)_localctx).d = declarator();
			_localctx.initDeclaratorRet.setDeclarator(((InitDeclaratorContext)_localctx).d.declaratorRet);
			}
			setState(351);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==Assign) {
				{
				setState(346);
				((InitDeclaratorContext)_localctx).a = match(Assign);
				_localctx.initDeclaratorRet.setAssignmentOperator(AssignmentOperator.fromString((((InitDeclaratorContext)_localctx).a!=null?((InitDeclaratorContext)_localctx).a.getText():null)) );
				   _localctx.initDeclaratorRet.setLine((((InitDeclaratorContext)_localctx).a!=null?((InitDeclaratorContext)_localctx).a.getLine():0));
				{
				setState(348);
				((InitDeclaratorContext)_localctx).i = initializer();
				_localctx.initDeclaratorRet.setInitializer(((InitDeclaratorContext)_localctx).i.initializerRet);
				  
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
	public static class TypeSpecifierContext extends ParserRuleContext {
		public TypeSpecifier typeSpecifierRet;
		public Token v;
		public Token c;
		public Token s;
		public Token i;
		public Token l;
		public Token f;
		public Token d;
		public Token si;
		public Token u;
		public Token b;
		public Token id;
		public TerminalNode Void() { return getToken(SimpleLangParser.Void, 0); }
		public TerminalNode Char() { return getToken(SimpleLangParser.Char, 0); }
		public TerminalNode Short() { return getToken(SimpleLangParser.Short, 0); }
		public TerminalNode Int() { return getToken(SimpleLangParser.Int, 0); }
		public TerminalNode Long() { return getToken(SimpleLangParser.Long, 0); }
		public TerminalNode Float() { return getToken(SimpleLangParser.Float, 0); }
		public TerminalNode Double() { return getToken(SimpleLangParser.Double, 0); }
		public TerminalNode Signed() { return getToken(SimpleLangParser.Signed, 0); }
		public TerminalNode Unsigned() { return getToken(SimpleLangParser.Unsigned, 0); }
		public TerminalNode Bool() { return getToken(SimpleLangParser.Bool, 0); }
		public TerminalNode Identifier() { return getToken(SimpleLangParser.Identifier, 0); }
		public TypeSpecifierContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_typeSpecifier; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterTypeSpecifier(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitTypeSpecifier(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitTypeSpecifier(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TypeSpecifierContext typeSpecifier() throws RecognitionException {
		TypeSpecifierContext _localctx = new TypeSpecifierContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_typeSpecifier);
		try {
			setState(375);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case Void:
				enterOuterAlt(_localctx, 1);
				{
				{
				setState(353);
				((TypeSpecifierContext)_localctx).v = match(Void);
				   ((TypeSpecifierContext)_localctx).typeSpecifierRet =  new VoidType_(); _localctx.typeSpecifierRet.setLine((((TypeSpecifierContext)_localctx).v!=null?((TypeSpecifierContext)_localctx).v.getLine():0)); 
				}
				}
				break;
			case Char:
				enterOuterAlt(_localctx, 2);
				{
				{
				setState(355);
				((TypeSpecifierContext)_localctx).c = match(Char);
				 ((TypeSpecifierContext)_localctx).typeSpecifierRet =  new CharType(); _localctx.typeSpecifierRet.setLine((((TypeSpecifierContext)_localctx).c!=null?((TypeSpecifierContext)_localctx).c.getLine():0)); 
				}
				}
				break;
			case Short:
				enterOuterAlt(_localctx, 3);
				{
				{
				setState(357);
				((TypeSpecifierContext)_localctx).s = match(Short);
				 ((TypeSpecifierContext)_localctx).typeSpecifierRet =  new ShortType(); _localctx.typeSpecifierRet.setLine((((TypeSpecifierContext)_localctx).s!=null?((TypeSpecifierContext)_localctx).s.getLine():0)); 
				}
				}
				break;
			case Int:
				enterOuterAlt(_localctx, 4);
				{
				{
				setState(359);
				((TypeSpecifierContext)_localctx).i = match(Int);
				    ((TypeSpecifierContext)_localctx).typeSpecifierRet =  new IntType(); _localctx.typeSpecifierRet.setLine((((TypeSpecifierContext)_localctx).i!=null?((TypeSpecifierContext)_localctx).i.getLine():0)); 
				}
				}
				break;
			case Long:
				enterOuterAlt(_localctx, 5);
				{
				{
				setState(361);
				((TypeSpecifierContext)_localctx).l = match(Long);
				 ((TypeSpecifierContext)_localctx).typeSpecifierRet =  new LongType(); _localctx.typeSpecifierRet.setLine((((TypeSpecifierContext)_localctx).l!=null?((TypeSpecifierContext)_localctx).l.getLine():0)); 
				}
				}
				break;
			case Float:
				enterOuterAlt(_localctx, 6);
				{
				{
				setState(363);
				((TypeSpecifierContext)_localctx).f = match(Float);
				 ((TypeSpecifierContext)_localctx).typeSpecifierRet =  new FloatType(); _localctx.typeSpecifierRet.setLine((((TypeSpecifierContext)_localctx).f!=null?((TypeSpecifierContext)_localctx).f.getLine():0)); 
				}
				}
				break;
			case Double:
				enterOuterAlt(_localctx, 7);
				{
				{
				setState(365);
				((TypeSpecifierContext)_localctx).d = match(Double);
				 ((TypeSpecifierContext)_localctx).typeSpecifierRet =  new DoubleType(); _localctx.typeSpecifierRet.setLine((((TypeSpecifierContext)_localctx).d!=null?((TypeSpecifierContext)_localctx).d.getLine():0)); 
				}
				}
				break;
			case Signed:
				enterOuterAlt(_localctx, 8);
				{
				{
				setState(367);
				((TypeSpecifierContext)_localctx).si = match(Signed);
				 ((TypeSpecifierContext)_localctx).typeSpecifierRet =  new SignedType(); _localctx.typeSpecifierRet.setLine((((TypeSpecifierContext)_localctx).si!=null?((TypeSpecifierContext)_localctx).si.getLine():0)); 
				}
				}
				break;
			case Unsigned:
				enterOuterAlt(_localctx, 9);
				{
				{
				setState(369);
				((TypeSpecifierContext)_localctx).u = match(Unsigned);
				 ((TypeSpecifierContext)_localctx).typeSpecifierRet =  new UnsignedType(); _localctx.typeSpecifierRet.setLine((((TypeSpecifierContext)_localctx).u!=null?((TypeSpecifierContext)_localctx).u.getLine():0)); 
				}
				}
				break;
			case Bool:
				enterOuterAlt(_localctx, 10);
				{
				{
				setState(371);
				((TypeSpecifierContext)_localctx).b = match(Bool);
				((TypeSpecifierContext)_localctx).typeSpecifierRet =  new BoolType();   _localctx.typeSpecifierRet.setLine((((TypeSpecifierContext)_localctx).b!=null?((TypeSpecifierContext)_localctx).b.getLine():0)); 
				}
				}
				break;
			case Identifier:
				enterOuterAlt(_localctx, 11);
				{
				{
				setState(373);
				((TypeSpecifierContext)_localctx).id = match(Identifier);
				 ((TypeSpecifierContext)_localctx).typeSpecifierRet =  new IdentifierType((((TypeSpecifierContext)_localctx).id!=null?((TypeSpecifierContext)_localctx).id.getText():null)); _localctx.typeSpecifierRet.setLine((((TypeSpecifierContext)_localctx).id!=null?((TypeSpecifierContext)_localctx).id.getLine():0)); 
				}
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
	public static class SpecifierQualifierListContext extends ParserRuleContext {
		public SpecifierQualifierList specifierQualifierListRet;
		public TypeSpecifierContext ts;
		public Token c;
		public SpecifierQualifierListContext sql;
		public TypeSpecifierContext typeSpecifier() {
			return getRuleContext(TypeSpecifierContext.class,0);
		}
		public SpecifierQualifierListContext specifierQualifierList() {
			return getRuleContext(SpecifierQualifierListContext.class,0);
		}
		public TerminalNode Const() { return getToken(SimpleLangParser.Const, 0); }
		public SpecifierQualifierListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_specifierQualifierList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterSpecifierQualifierList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitSpecifierQualifierList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitSpecifierQualifierList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SpecifierQualifierListContext specifierQualifierList() throws RecognitionException {
		SpecifierQualifierListContext _localctx = new SpecifierQualifierListContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_specifierQualifierList);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			((SpecifierQualifierListContext)_localctx).specifierQualifierListRet = new SpecifierQualifierList(); 
			setState(383);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case Char:
			case Double:
			case Float:
			case Int:
			case Long:
			case Short:
			case Signed:
			case Unsigned:
			case Void:
			case Bool:
			case Identifier:
				{
				setState(378);
				((SpecifierQualifierListContext)_localctx).ts = typeSpecifier();
				_localctx.specifierQualifierListRet.setTypeSpecifier(((SpecifierQualifierListContext)_localctx).ts.typeSpecifierRet);
				}
				break;
			case Const:
				{
				{
				setState(381);
				((SpecifierQualifierListContext)_localctx).c = match(Const);
				_localctx.specifierQualifierListRet.setLine((((SpecifierQualifierListContext)_localctx).c!=null?((SpecifierQualifierListContext)_localctx).c.getLine():0));
				}
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(388);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 5822796L) != 0) || _la==Identifier) {
				{
				setState(385);
				((SpecifierQualifierListContext)_localctx).sql = specifierQualifierList();
				_localctx.specifierQualifierListRet.setSpecifierQualifierList(((SpecifierQualifierListContext)_localctx).sql.specifierQualifierListRet);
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
	public static class DeclaratorContext extends ParserRuleContext {
		public Declarator declaratorRet;
		public PointerContext p;
		public DirectDeclaratorContext dd;
		public DirectDeclaratorContext directDeclarator() {
			return getRuleContext(DirectDeclaratorContext.class,0);
		}
		public PointerContext pointer() {
			return getRuleContext(PointerContext.class,0);
		}
		public DeclaratorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_declarator; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterDeclarator(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitDeclarator(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitDeclarator(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeclaratorContext declarator() throws RecognitionException {
		DeclaratorContext _localctx = new DeclaratorContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_declarator);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			((DeclaratorContext)_localctx).declaratorRet =  new Declarator(); 
			setState(394);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==Star) {
				{
				setState(391);
				((DeclaratorContext)_localctx).p = pointer();
				_localctx.declaratorRet.AddPointer(((DeclaratorContext)_localctx).p.pointerRet);
				}
			}

			{
			setState(396);
			((DeclaratorContext)_localctx).dd = directDeclarator(0);
			_localctx.declaratorRet.setDirectDeclarator(((DeclaratorContext)_localctx).dd.directDeclaratorRet);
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
	public static class DirectDeclaratorContext extends ParserRuleContext {
		public DirectDeclarator directDeclaratorRet;
		public DirectDeclaratorContext dd;
		public Token id;
		public DeclaratorContext d;
		public ExpressionContext e;
		public ParameterListContext pl;
		public IdentifierListContext il;
		public TerminalNode Identifier() { return getToken(SimpleLangParser.Identifier, 0); }
		public TerminalNode LeftParen() { return getToken(SimpleLangParser.LeftParen, 0); }
		public TerminalNode RightParen() { return getToken(SimpleLangParser.RightParen, 0); }
		public DeclaratorContext declarator() {
			return getRuleContext(DeclaratorContext.class,0);
		}
		public TerminalNode LeftBracket() { return getToken(SimpleLangParser.LeftBracket, 0); }
		public TerminalNode RightBracket() { return getToken(SimpleLangParser.RightBracket, 0); }
		public DirectDeclaratorContext directDeclarator() {
			return getRuleContext(DirectDeclaratorContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ParameterListContext parameterList() {
			return getRuleContext(ParameterListContext.class,0);
		}
		public IdentifierListContext identifierList() {
			return getRuleContext(IdentifierListContext.class,0);
		}
		public DirectDeclaratorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_directDeclarator; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterDirectDeclarator(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitDirectDeclarator(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitDirectDeclarator(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DirectDeclaratorContext directDeclarator() throws RecognitionException {
		return directDeclarator(0);
	}

	private DirectDeclaratorContext directDeclarator(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		DirectDeclaratorContext _localctx = new DirectDeclaratorContext(_ctx, _parentState);
		DirectDeclaratorContext _prevctx = _localctx;
		int _startState = 36;
		enterRecursionRule(_localctx, 36, RULE_directDeclarator, _p);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(408);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case Identifier:
				{
				{
				setState(400);
				((DirectDeclaratorContext)_localctx).id = match(Identifier);
				((DirectDeclaratorContext)_localctx).directDeclaratorRet = new IdentifierDeclarator(new IdentifierNode((((DirectDeclaratorContext)_localctx).id!=null?((DirectDeclaratorContext)_localctx).id.getText():null)),(((DirectDeclaratorContext)_localctx).id!=null?((DirectDeclaratorContext)_localctx).id.getLine():0));
				                    _localctx.directDeclaratorRet.setLine((((DirectDeclaratorContext)_localctx).id!=null?((DirectDeclaratorContext)_localctx).id.getLine():0));  
				}
				}
				break;
			case LeftParen:
				{
				setState(402);
				match(LeftParen);
				{
				setState(403);
				((DirectDeclaratorContext)_localctx).d = declarator();
				((DirectDeclaratorContext)_localctx).directDeclaratorRet = new DeclaratorDeclarator(((DirectDeclaratorContext)_localctx).d.declaratorRet);
				}
				setState(406);
				match(RightParen);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			_ctx.stop = _input.LT(-1);
			setState(435);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,35,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(433);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,34,_ctx) ) {
					case 1:
						{
						_localctx = new DirectDeclaratorContext(_parentctx, _parentState);
						_localctx.dd = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_directDeclarator);
						setState(410);
						if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
						((DirectDeclaratorContext)_localctx).directDeclaratorRet = new ExpressionDeclarator(((DirectDeclaratorContext)_localctx).dd.directDeclaratorRet);
						setState(412);
						match(LeftBracket);
						setState(416);
						_errHandler.sync(this);
						_la = _input.LA(1);
						if (((((_la - 16)) & ~0x3f) == 0 && ((1L << (_la - 16)) & 99079198327963777L) != 0)) {
							{
							setState(413);
							((DirectDeclaratorContext)_localctx).e = expression(0);
							_localctx.directDeclaratorRet.setExpression(((DirectDeclaratorContext)_localctx).e.expressionRet);
							}
						}

						setState(418);
						match(RightBracket);
						}
						break;
					case 2:
						{
						_localctx = new DirectDeclaratorContext(_parentctx, _parentState);
						_localctx.dd = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_directDeclarator);
						setState(419);
						if (!(precpred(_ctx, 1))) throw new FailedPredicateException(this, "precpred(_ctx, 1)");
						((DirectDeclaratorContext)_localctx).directDeclaratorRet = new ParaIdDeclarator(((DirectDeclaratorContext)_localctx).dd.directDeclaratorRet);
						setState(421);
						match(LeftParen);
						setState(430);
						_errHandler.sync(this);
						switch ( getInterpreter().adaptivePredict(_input,33,_ctx) ) {
						case 1:
							{
							setState(422);
							((DirectDeclaratorContext)_localctx).pl = parameterList();
							_localctx.directDeclaratorRet.setParameterList(((DirectDeclaratorContext)_localctx).pl.parameterListRet);
							}
							break;
						case 2:
							{
							setState(428);
							_errHandler.sync(this);
							_la = _input.LA(1);
							if (_la==Identifier) {
								{
								setState(425);
								((DirectDeclaratorContext)_localctx).il = identifierList();
								_localctx.directDeclaratorRet.setIdentifierList(((DirectDeclaratorContext)_localctx).il.identifierListRet);
								}
							}

							}
							break;
						}
						setState(432);
						match(RightParen);
						}
						break;
					}
					} 
				}
				setState(437);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,35,_ctx);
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
	public static class PointerContext extends ParserRuleContext {
		public Pointer pointerRet;
		public List<TerminalNode> Star() { return getTokens(SimpleLangParser.Star); }
		public TerminalNode Star(int i) {
			return getToken(SimpleLangParser.Star, i);
		}
		public List<TerminalNode> Const() { return getTokens(SimpleLangParser.Const); }
		public TerminalNode Const(int i) {
			return getToken(SimpleLangParser.Const, i);
		}
		public PointerContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_pointer; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterPointer(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitPointer(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitPointer(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PointerContext pointer() throws RecognitionException {
		PointerContext _localctx = new PointerContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_pointer);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			((PointerContext)_localctx).pointerRet =  new Pointer();
			setState(450); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				{
				setState(439);
				match(Star);
				_localctx.pointerRet.setTempCount();_localctx.pointerRet.addNumStar();
				}
				setState(448);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==Const) {
					{
					setState(444); 
					_errHandler.sync(this);
					_la = _input.LA(1);
					do {
						{
						{
						setState(442);
						match(Const);
						_localctx.pointerRet.addCount();
						}
						}
						setState(446); 
						_errHandler.sync(this);
						_la = _input.LA(1);
					} while ( _la==Const );
					}
				}

				}
				}
				setState(452); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==Star );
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
	public static class ParameterListContext extends ParserRuleContext {
		public ParameterList parameterListRet;
		public ParameterDeclarationContext pd;
		public ParameterDeclarationContext pd1;
		public List<ParameterDeclarationContext> parameterDeclaration() {
			return getRuleContexts(ParameterDeclarationContext.class);
		}
		public ParameterDeclarationContext parameterDeclaration(int i) {
			return getRuleContext(ParameterDeclarationContext.class,i);
		}
		public List<TerminalNode> Comma() { return getTokens(SimpleLangParser.Comma); }
		public TerminalNode Comma(int i) {
			return getToken(SimpleLangParser.Comma, i);
		}
		public ParameterListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_parameterList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterParameterList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitParameterList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitParameterList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ParameterListContext parameterList() throws RecognitionException {
		ParameterListContext _localctx = new ParameterListContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_parameterList);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			((ParameterListContext)_localctx).parameterListRet = new ParameterList();
			{
			setState(455);
			((ParameterListContext)_localctx).pd = parameterDeclaration();
			_localctx.parameterListRet.addParameterDeclaration(((ParameterListContext)_localctx).pd.parameterDeclarationRet);
			}
			setState(464);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==Comma) {
				{
				{
				setState(458);
				match(Comma);
				{
				setState(459);
				((ParameterListContext)_localctx).pd1 = parameterDeclaration();
				_localctx.parameterListRet.addParameterDeclaration(((ParameterListContext)_localctx).pd1.parameterDeclarationRet);
				}
				}
				}
				setState(466);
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
	public static class ParameterDeclarationContext extends ParserRuleContext {
		public ParameterDeclaration parameterDeclarationRet;
		public DeclarationSpecifiersContext ds;
		public DeclaratorContext d;
		public AbstractDeclaratorContext ad;
		public DeclarationSpecifiersContext declarationSpecifiers() {
			return getRuleContext(DeclarationSpecifiersContext.class,0);
		}
		public DeclaratorContext declarator() {
			return getRuleContext(DeclaratorContext.class,0);
		}
		public AbstractDeclaratorContext abstractDeclarator() {
			return getRuleContext(AbstractDeclaratorContext.class,0);
		}
		public ParameterDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_parameterDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterParameterDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitParameterDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitParameterDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ParameterDeclarationContext parameterDeclaration() throws RecognitionException {
		ParameterDeclarationContext _localctx = new ParameterDeclarationContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_parameterDeclaration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			{
			setState(467);
			((ParameterDeclarationContext)_localctx).ds = declarationSpecifiers();
			((ParameterDeclarationContext)_localctx).parameterDeclarationRet =  new ParameterDeclaration(((ParameterDeclarationContext)_localctx).ds.declarationSpecifiersRet);
			}
			setState(478);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,41,_ctx) ) {
			case 1:
				{
				{
				setState(470);
				((ParameterDeclarationContext)_localctx).d = declarator();
				_localctx.parameterDeclarationRet.setDeclarator(((ParameterDeclarationContext)_localctx).d.declaratorRet);
				}
				}
				break;
			case 2:
				{
				setState(476);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 549797756928L) != 0)) {
					{
					setState(473);
					((ParameterDeclarationContext)_localctx).ad = abstractDeclarator();
					_localctx.parameterDeclarationRet.setAbstractDeclarator(((ParameterDeclarationContext)_localctx).ad.abstractDeclaratorRet);
					}
				}

				}
				break;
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
	public static class IdentifierListContext extends ParserRuleContext {
		public IdentifierList identifierListRet;
		public Token id;
		public Token id2;
		public List<TerminalNode> Identifier() { return getTokens(SimpleLangParser.Identifier); }
		public TerminalNode Identifier(int i) {
			return getToken(SimpleLangParser.Identifier, i);
		}
		public List<TerminalNode> Comma() { return getTokens(SimpleLangParser.Comma); }
		public TerminalNode Comma(int i) {
			return getToken(SimpleLangParser.Comma, i);
		}
		public IdentifierListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_identifierList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterIdentifierList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitIdentifierList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitIdentifierList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IdentifierListContext identifierList() throws RecognitionException {
		IdentifierListContext _localctx = new IdentifierListContext(_ctx, getState());
		enterRule(_localctx, 44, RULE_identifierList);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			((IdentifierListContext)_localctx).identifierListRet = new IdentifierList();
			{
			setState(481);
			((IdentifierListContext)_localctx).id = match(Identifier);
			_localctx.identifierListRet.AddIdentifierNode(new  IdentifierNode((((IdentifierListContext)_localctx).id!=null?((IdentifierListContext)_localctx).id.getText():null)));
			}
			setState(489);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==Comma) {
				{
				{
				setState(484);
				match(Comma);
				{
				setState(485);
				((IdentifierListContext)_localctx).id2 = match(Identifier);
				_localctx.identifierListRet.AddIdentifierNode(new  IdentifierNode((((IdentifierListContext)_localctx).id2!=null?((IdentifierListContext)_localctx).id2.getText():null)));
				}
				}
				}
				setState(491);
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
	public static class TypeNameContext extends ParserRuleContext {
		public TypeName typeNameRet;
		public SpecifierQualifierListContext sql;
		public AbstractDeclaratorContext ad;
		public SpecifierQualifierListContext specifierQualifierList() {
			return getRuleContext(SpecifierQualifierListContext.class,0);
		}
		public AbstractDeclaratorContext abstractDeclarator() {
			return getRuleContext(AbstractDeclaratorContext.class,0);
		}
		public TypeNameContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_typeName; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterTypeName(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitTypeName(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitTypeName(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TypeNameContext typeName() throws RecognitionException {
		TypeNameContext _localctx = new TypeNameContext(_ctx, getState());
		enterRule(_localctx, 46, RULE_typeName);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			{
			setState(492);
			((TypeNameContext)_localctx).sql = specifierQualifierList();
			((TypeNameContext)_localctx).typeNameRet = new TypeName(((TypeNameContext)_localctx).sql.specifierQualifierListRet);
			}
			setState(498);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 549797756928L) != 0)) {
				{
				setState(495);
				((TypeNameContext)_localctx).ad = abstractDeclarator();
				_localctx.typeNameRet.setAbstractDeclarator(((TypeNameContext)_localctx).ad.abstractDeclaratorRet);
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
	public static class AbstractDeclaratorContext extends ParserRuleContext {
		public AbstractDeclarator abstractDeclaratorRet;
		public PointerContext p;
		public PointerContext pointer() {
			return getRuleContext(PointerContext.class,0);
		}
		public DirectAbstractDeclaratorContext directAbstractDeclarator() {
			return getRuleContext(DirectAbstractDeclaratorContext.class,0);
		}
		public AbstractDeclaratorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_abstractDeclarator; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterAbstractDeclarator(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitAbstractDeclarator(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitAbstractDeclarator(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AbstractDeclaratorContext abstractDeclarator() throws RecognitionException {
		AbstractDeclaratorContext _localctx = new AbstractDeclaratorContext(_ctx, getState());
		enterRule(_localctx, 48, RULE_abstractDeclarator);
		int _la;
		try {
			setState(507);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,45,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				{
				setState(500);
				((AbstractDeclaratorContext)_localctx).p = pointer();
				((AbstractDeclaratorContext)_localctx).abstractDeclaratorRet = ((AbstractDeclaratorContext)_localctx).p.pointerRet;
				}
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(504);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==Star) {
					{
					setState(503);
					pointer();
					}
				}

				setState(506);
				directAbstractDeclarator(0);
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
	public static class DirectAbstractDeclaratorContext extends ParserRuleContext {
		public DirectAbstractDeclarator directAbstractDeclaratorRet;
		public DirectAbstractDeclaratorContext d;
		public ExpressionContext e;
		public AbstractDeclaratorContext a;
		public ParameterListContext p;
		public TerminalNode LeftBracket() { return getToken(SimpleLangParser.LeftBracket, 0); }
		public TerminalNode RightBracket() { return getToken(SimpleLangParser.RightBracket, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode LeftParen() { return getToken(SimpleLangParser.LeftParen, 0); }
		public TerminalNode RightParen() { return getToken(SimpleLangParser.RightParen, 0); }
		public AbstractDeclaratorContext abstractDeclarator() {
			return getRuleContext(AbstractDeclaratorContext.class,0);
		}
		public ParameterListContext parameterList() {
			return getRuleContext(ParameterListContext.class,0);
		}
		public DirectAbstractDeclaratorContext directAbstractDeclarator() {
			return getRuleContext(DirectAbstractDeclaratorContext.class,0);
		}
		public DirectAbstractDeclaratorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_directAbstractDeclarator; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterDirectAbstractDeclarator(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitDirectAbstractDeclarator(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitDirectAbstractDeclarator(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DirectAbstractDeclaratorContext directAbstractDeclarator() throws RecognitionException {
		return directAbstractDeclarator(0);
	}

	private DirectAbstractDeclaratorContext directAbstractDeclarator(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		DirectAbstractDeclaratorContext _localctx = new DirectAbstractDeclaratorContext(_ctx, _parentState);
		DirectAbstractDeclaratorContext _prevctx = _localctx;
		int _startState = 50;
		enterRecursionRule(_localctx, 50, RULE_directAbstractDeclarator, _p);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(528);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case LeftBracket:
				{
				setState(510);
				match(LeftBracket);
				setState(514);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (((((_la - 16)) & ~0x3f) == 0 && ((1L << (_la - 16)) & 99079198327963777L) != 0)) {
					{
					setState(511);
					((DirectAbstractDeclaratorContext)_localctx).e = expression(0);

					                          ((DirectAbstractDeclaratorContext)_localctx).directAbstractDeclaratorRet = new DirectAbstractArray(((DirectAbstractDeclaratorContext)_localctx).e.expressionRet);

					                      
					}
				}

				setState(516);
				match(RightBracket);
				}
				break;
			case LeftParen:
				{
				setState(517);
				match(LeftParen);
				setState(525);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case LeftParen:
				case LeftBracket:
				case Star:
					{
					setState(518);
					((DirectAbstractDeclaratorContext)_localctx).a = abstractDeclarator();

					                  ((DirectAbstractDeclaratorContext)_localctx).directAbstractDeclaratorRet = new DirectAbstractFunction(((DirectAbstractDeclaratorContext)_localctx).a.abstractDeclaratorRet);

					              
					}
					break;
				case Char:
				case Const:
				case Double:
				case Float:
				case Int:
				case Long:
				case Short:
				case Signed:
				case Typedef:
				case Unsigned:
				case Void:
				case Bool:
				case RightParen:
				case Identifier:
					{
					setState(522);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 6084940L) != 0) || _la==Identifier) {
						{
						setState(521);
						((DirectAbstractDeclaratorContext)_localctx).p = parameterList();
						}
					}



					                  _localctx.directAbstractDeclaratorRet.setParameterList(((DirectAbstractDeclaratorContext)_localctx).p.parameterListRet);
					              
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(527);
				match(RightParen);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			_ctx.stop = _input.LT(-1);
			setState(550);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,53,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(548);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,52,_ctx) ) {
					case 1:
						{
						_localctx = new DirectAbstractDeclaratorContext(_parentctx, _parentState);
						_localctx.d = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_directAbstractDeclarator);
						setState(530);
						if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
						  ((DirectAbstractDeclaratorContext)_localctx).directAbstractDeclaratorRet = new NestedDirectAbstractArray(((DirectAbstractDeclaratorContext)_localctx).d.directAbstractDeclaratorRet);
						setState(532);
						match(LeftBracket);
						setState(536);
						_errHandler.sync(this);
						_la = _input.LA(1);
						if (((((_la - 16)) & ~0x3f) == 0 && ((1L << (_la - 16)) & 99079198327963777L) != 0)) {
							{
							setState(533);
							((DirectAbstractDeclaratorContext)_localctx).e = expression(0);

							                       _localctx.directAbstractDeclaratorRet.setExpression(((DirectAbstractDeclaratorContext)_localctx).e.expressionRet);

							                   
							}
						}

						setState(538);
						match(RightBracket);
						}
						break;
					case 2:
						{
						_localctx = new DirectAbstractDeclaratorContext(_parentctx, _parentState);
						_localctx.d = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_directAbstractDeclarator);
						setState(539);
						if (!(precpred(_ctx, 1))) throw new FailedPredicateException(this, "precpred(_ctx, 1)");
						 ((DirectAbstractDeclaratorContext)_localctx).directAbstractDeclaratorRet = new NestedDirectAbstractArray(((DirectAbstractDeclaratorContext)_localctx).d.directAbstractDeclaratorRet);
						setState(541);
						match(LeftParen);
						{
						setState(543);
						_errHandler.sync(this);
						_la = _input.LA(1);
						if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 6084940L) != 0) || _la==Identifier) {
							{
							setState(542);
							((DirectAbstractDeclaratorContext)_localctx).p = parameterList();
							}
						}



						                    _localctx.directAbstractDeclaratorRet.setParameterList(((DirectAbstractDeclaratorContext)_localctx).p.parameterListRet);
						                    
						}
						setState(547);
						match(RightParen);
						}
						break;
					}
					} 
				}
				setState(552);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,53,_ctx);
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
	public static class InitializerContext extends ParserRuleContext {
		public Initializer initializerRet;
		public ExpressionContext e;
		public InitializerListContext il;
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode LeftBrace() { return getToken(SimpleLangParser.LeftBrace, 0); }
		public TerminalNode RightBrace() { return getToken(SimpleLangParser.RightBrace, 0); }
		public InitializerListContext initializerList() {
			return getRuleContext(InitializerListContext.class,0);
		}
		public TerminalNode Comma() { return getToken(SimpleLangParser.Comma, 0); }
		public InitializerContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_initializer; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterInitializer(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitInitializer(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitInitializer(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InitializerContext initializer() throws RecognitionException {
		InitializerContext _localctx = new InitializerContext(_ctx, getState());
		enterRule(_localctx, 52, RULE_initializer);
		int _la;
		try {
			setState(565);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case Sizeof:
			case LeftParen:
			case Plus:
			case PlusPlus:
			case Minus:
			case MinusMinus:
			case Star:
			case And:
			case Not:
			case Tilde:
			case Identifier:
			case Constant:
			case StringLiteral:
				enterOuterAlt(_localctx, 1);
				{
				{
				setState(553);
				((InitializerContext)_localctx).e = expression(0);
				((InitializerContext)_localctx).initializerRet =  new InitializerExpression(((InitializerContext)_localctx).e.expressionRet);
				    
				}
				}
				break;
			case LeftBrace:
				enterOuterAlt(_localctx, 2);
				{
				setState(556);
				match(LeftBrace);
				{
				setState(557);
				((InitializerContext)_localctx).il = initializerList();
				((InitializerContext)_localctx).initializerRet =  new InitializerInitializerList(((InitializerContext)_localctx).il.initializerListRet);
				}
				setState(561);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==Comma) {
					{
					setState(560);
					match(Comma);
					}
				}

				setState(563);
				match(RightBrace);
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
	public static class InitializerListContext extends ParserRuleContext {
		public InitializerList initializerListRet;
		public DesignationContext d;
		public InitializerContext i;
		public DesignationContext d2;
		public InitializerContext i2;
		public List<InitializerContext> initializer() {
			return getRuleContexts(InitializerContext.class);
		}
		public InitializerContext initializer(int i) {
			return getRuleContext(InitializerContext.class,i);
		}
		public List<TerminalNode> Comma() { return getTokens(SimpleLangParser.Comma); }
		public TerminalNode Comma(int i) {
			return getToken(SimpleLangParser.Comma, i);
		}
		public List<DesignationContext> designation() {
			return getRuleContexts(DesignationContext.class);
		}
		public DesignationContext designation(int i) {
			return getRuleContext(DesignationContext.class,i);
		}
		public InitializerListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_initializerList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterInitializerList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitInitializerList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitInitializerList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InitializerListContext initializerList() throws RecognitionException {
		InitializerListContext _localctx = new InitializerListContext(_ctx, getState());
		enterRule(_localctx, 54, RULE_initializerList);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			((InitializerListContext)_localctx).initializerListRet = new InitializerList();
			setState(571);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==LeftBracket || _la==Dot) {
				{
				setState(568);
				((InitializerListContext)_localctx).d = designation();
				_localctx.initializerListRet.setDesignation(((InitializerListContext)_localctx).d.designationRet);
				}
			}

			{
			setState(573);
			((InitializerListContext)_localctx).i = initializer();
			_localctx.initializerListRet.setInitializer(((InitializerListContext)_localctx).i.initializerRet);
			}
			setState(587);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,58,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(576);
					match(Comma);
					setState(580);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if (_la==LeftBracket || _la==Dot) {
						{
						setState(577);
						((InitializerListContext)_localctx).d2 = designation();
						_localctx.initializerListRet.setTempDesignation(((InitializerListContext)_localctx).d2.designationRet);
						}
					}

					{
					setState(582);
					((InitializerListContext)_localctx).i2 = initializer();
					_localctx.initializerListRet.AddDesignationAndInitializer(((InitializerListContext)_localctx).i2.initializerRet);
					}
					}
					} 
				}
				setState(589);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,58,_ctx);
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
	public static class DesignationContext extends ParserRuleContext {
		public Designation designationRet;
		public DesignatorContext d;
		public TerminalNode Assign() { return getToken(SimpleLangParser.Assign, 0); }
		public List<DesignatorContext> designator() {
			return getRuleContexts(DesignatorContext.class);
		}
		public DesignatorContext designator(int i) {
			return getRuleContext(DesignatorContext.class,i);
		}
		public DesignationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_designation; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterDesignation(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitDesignation(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitDesignation(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DesignationContext designation() throws RecognitionException {
		DesignationContext _localctx = new DesignationContext(_ctx, getState());
		enterRule(_localctx, 56, RULE_designation);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			((DesignationContext)_localctx).designationRet = new Designation();
			setState(594); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(591);
				((DesignationContext)_localctx).d = designator();
				_localctx.designationRet.AddDesignator(((DesignationContext)_localctx).d.designatorRet);
				}
				}
				setState(596); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==LeftBracket || _la==Dot );
			setState(598);
			match(Assign);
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
	public static class DesignatorContext extends ParserRuleContext {
		public Designator designatorRet;
		public ExpressionContext e;
		public Token id;
		public TerminalNode LeftBracket() { return getToken(SimpleLangParser.LeftBracket, 0); }
		public TerminalNode RightBracket() { return getToken(SimpleLangParser.RightBracket, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode Dot() { return getToken(SimpleLangParser.Dot, 0); }
		public TerminalNode Identifier() { return getToken(SimpleLangParser.Identifier, 0); }
		public DesignatorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_designator; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterDesignator(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitDesignator(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitDesignator(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DesignatorContext designator() throws RecognitionException {
		DesignatorContext _localctx = new DesignatorContext(_ctx, getState());
		enterRule(_localctx, 58, RULE_designator);
		try {
			setState(609);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case LeftBracket:
				enterOuterAlt(_localctx, 1);
				{
				setState(600);
				match(LeftBracket);
				{
				setState(601);
				((DesignatorContext)_localctx).e = expression(0);
				((DesignatorContext)_localctx).designatorRet = new DesignatorExpression(((DesignatorContext)_localctx).e.expressionRet);
				}
				setState(604);
				match(RightBracket);
				}
				break;
			case Dot:
				enterOuterAlt(_localctx, 2);
				{
				setState(606);
				match(Dot);
				{
				setState(607);
				((DesignatorContext)_localctx).id = match(Identifier);
				((DesignatorContext)_localctx).designatorRet = new DesignatorIdentifier(new IdentifierNode((((DesignatorContext)_localctx).id!=null?((DesignatorContext)_localctx).id.getText():null)));
				}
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
	public static class StatementContext extends ParserRuleContext {
		public Statement statementRet;
		public ExpressionStatementContext es;
		public SelectionStatementContext ss;
		public IterationStatementContext is;
		public JumpStatementContext js;
		public ExpressionStatementContext expressionStatement() {
			return getRuleContext(ExpressionStatementContext.class,0);
		}
		public SelectionStatementContext selectionStatement() {
			return getRuleContext(SelectionStatementContext.class,0);
		}
		public IterationStatementContext iterationStatement() {
			return getRuleContext(IterationStatementContext.class,0);
		}
		public JumpStatementContext jumpStatement() {
			return getRuleContext(JumpStatementContext.class,0);
		}
		public StatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StatementContext statement() throws RecognitionException {
		StatementContext _localctx = new StatementContext(_ctx, getState());
		enterRule(_localctx, 60, RULE_statement);
		try {
			setState(623);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case Sizeof:
			case LeftParen:
			case Plus:
			case PlusPlus:
			case Minus:
			case MinusMinus:
			case Star:
			case And:
			case Not:
			case Tilde:
			case Identifier:
			case Constant:
			case StringLiteral:
			case Newline:
				enterOuterAlt(_localctx, 1);
				{
				{
				setState(611);
				((StatementContext)_localctx).es = expressionStatement();
				 ((StatementContext)_localctx).statementRet =  ((StatementContext)_localctx).es.expressionStatementRet; 
				}
				}
				break;
			case Else:
			case If:
				enterOuterAlt(_localctx, 2);
				{
				{
				setState(614);
				((StatementContext)_localctx).ss = selectionStatement();
				 ((StatementContext)_localctx).statementRet =  ((StatementContext)_localctx).ss.selectionStatementRet; 
				}
				}
				break;
			case Do:
			case For:
			case While:
				enterOuterAlt(_localctx, 3);
				{
				{
				setState(617);
				((StatementContext)_localctx).is = iterationStatement();
				 ((StatementContext)_localctx).statementRet =  ((StatementContext)_localctx).is.iterationStatementRet; 
				}
				}
				break;
			case Break:
			case Continue:
			case Return:
				enterOuterAlt(_localctx, 4);
				{
				{
				setState(620);
				((StatementContext)_localctx).js = jumpStatement();
				 ((StatementContext)_localctx).statementRet =  ((StatementContext)_localctx).js.jumpStatementRet; 
				}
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
	public static class CompoundStatementContext extends ParserRuleContext {
		public CompoundStatement compoundStatementRet;
		public Token lb;
		public Token t;
		public BlockItemContext bi;
		public TerminalNode Colon() { return getToken(SimpleLangParser.Colon, 0); }
		public List<TerminalNode> Newline() { return getTokens(SimpleLangParser.Newline); }
		public TerminalNode Newline(int i) {
			return getToken(SimpleLangParser.Newline, i);
		}
		public List<TerminalNode> Tab() { return getTokens(SimpleLangParser.Tab); }
		public TerminalNode Tab(int i) {
			return getToken(SimpleLangParser.Tab, i);
		}
		public List<BlockItemContext> blockItem() {
			return getRuleContexts(BlockItemContext.class);
		}
		public BlockItemContext blockItem(int i) {
			return getRuleContext(BlockItemContext.class,i);
		}
		public CompoundStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_compoundStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterCompoundStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitCompoundStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitCompoundStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CompoundStatementContext compoundStatement() throws RecognitionException {
		CompoundStatementContext _localctx = new CompoundStatementContext(_ctx, getState());
		enterRule(_localctx, 62, RULE_compoundStatement);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			((CompoundStatementContext)_localctx).compoundStatementRet = new CompoundStatement();
			{
			setState(626);
			((CompoundStatementContext)_localctx).lb = match(Colon);
			_localctx.compoundStatementRet.setLine((((CompoundStatementContext)_localctx).lb!=null?((CompoundStatementContext)_localctx).lb.getLine():0));
			setState(629); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(628);
				match(Newline);
				}
				}
				setState(631); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==Newline );
			}
			setState(642);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==Tab) {
				{
				setState(638); 
				_errHandler.sync(this);
				_la = _input.LA(1);
				do {
					{
					{
					setState(633);
					((CompoundStatementContext)_localctx).t = match(Tab);
					_localctx.compoundStatementRet.setTabHolder((((CompoundStatementContext)_localctx).t!=null?((CompoundStatementContext)_localctx).t.getText():null));
					setState(635);
					((CompoundStatementContext)_localctx).bi = blockItem();
					((CompoundStatementContext)_localctx).bi.blockItemRet.setTabCounter(_localctx.compoundStatementRet.getTabHolder());
					     _localctx.compoundStatementRet.AddBlockItem(((CompoundStatementContext)_localctx).bi.blockItemRet);
					}
					}
					setState(640); 
					_errHandler.sync(this);
					_la = _input.LA(1);
				} while ( _la==Tab );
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
	public static class BlockItemContext extends ParserRuleContext {
		public BlockItem blockItemRet;
		public StatementContext s;
		public DeclarationContext d;
		public StatementContext statement() {
			return getRuleContext(StatementContext.class,0);
		}
		public DeclarationContext declaration() {
			return getRuleContext(DeclarationContext.class,0);
		}
		public BlockItemContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_blockItem; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterBlockItem(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitBlockItem(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitBlockItem(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BlockItemContext blockItem() throws RecognitionException {
		BlockItemContext _localctx = new BlockItemContext(_ctx, getState());
		enterRule(_localctx, 64, RULE_blockItem);
		try {
			setState(650);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,65,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				{
				setState(644);
				((BlockItemContext)_localctx).s = statement();
				((BlockItemContext)_localctx).blockItemRet = ((BlockItemContext)_localctx).s.statementRet;
				}
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				{
				setState(647);
				((BlockItemContext)_localctx).d = declaration();
				((BlockItemContext)_localctx).blockItemRet = ((BlockItemContext)_localctx).d.declarationRet;
				}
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
	public static class ExpressionStatementContext extends ParserRuleContext {
		public ExpressionStatement expressionStatementRet;
		public ExpressionContext e;
		public Token s;
		public List<TerminalNode> Newline() { return getTokens(SimpleLangParser.Newline); }
		public TerminalNode Newline(int i) {
			return getToken(SimpleLangParser.Newline, i);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ExpressionStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expressionStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterExpressionStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitExpressionStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitExpressionStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExpressionStatementContext expressionStatement() throws RecognitionException {
		ExpressionStatementContext _localctx = new ExpressionStatementContext(_ctx, getState());
		enterRule(_localctx, 66, RULE_expressionStatement);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			((ExpressionStatementContext)_localctx).expressionStatementRet =  new ExpressionStatement();
			setState(656);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (((((_la - 16)) & ~0x3f) == 0 && ((1L << (_la - 16)) & 99079198327963777L) != 0)) {
				{
				setState(653);
				((ExpressionStatementContext)_localctx).e = expression(0);
				_localctx.expressionStatementRet.setExpression(((ExpressionStatementContext)_localctx).e.expressionRet);
				}
			}

			{
			setState(658);
			((ExpressionStatementContext)_localctx).s = match(Newline);
			_localctx.expressionStatementRet.setLine((((ExpressionStatementContext)_localctx).s!=null?((ExpressionStatementContext)_localctx).s.getLine():0));
			setState(663);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==Newline) {
				{
				{
				setState(660);
				match(Newline);
				}
				}
				setState(665);
				_errHandler.sync(this);
				_la = _input.LA(1);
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
	public static class SelectionStatementContext extends ParserRuleContext {
		public SelectionStatement selectionStatementRet;
		public Token i;
		public ExpressionContext e;
		public TerminalNode LeftParen() { return getToken(SimpleLangParser.LeftParen, 0); }
		public TerminalNode RightParen() { return getToken(SimpleLangParser.RightParen, 0); }
		public TerminalNode Colon() { return getToken(SimpleLangParser.Colon, 0); }
		public TerminalNode Newline() { return getToken(SimpleLangParser.Newline, 0); }
		public TerminalNode Else() { return getToken(SimpleLangParser.Else, 0); }
		public TerminalNode If() { return getToken(SimpleLangParser.If, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public SelectionStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_selectionStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterSelectionStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitSelectionStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitSelectionStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SelectionStatementContext selectionStatement() throws RecognitionException {
		SelectionStatementContext _localctx = new SelectionStatementContext(_ctx, getState());
		enterRule(_localctx, 68, RULE_selectionStatement);
		int _la;
		try {
			setState(688);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,69,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				 ((SelectionStatementContext)_localctx).selectionStatementRet =  new SelectionStatement(); 
				setState(669);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==Else) {
					{
					setState(667);
					match(Else);
					 _localctx.selectionStatementRet.setElse(true); 
					}
				}

				{
				setState(671);
				((SelectionStatementContext)_localctx).i = match(If);

				if(_localctx.selectionStatementRet.isElse()) ((SelectionStatementContext)_localctx).selectionStatementRet =  new SelectionStatement(2);
				else ((SelectionStatementContext)_localctx).selectionStatementRet =  new SelectionStatement(0);
				_localctx.selectionStatementRet.setLine((((SelectionStatementContext)_localctx).i!=null?((SelectionStatementContext)_localctx).i.getLine():0));

				}
				setState(674);
				match(LeftParen);
				{
				setState(675);
				((SelectionStatementContext)_localctx).e = expression(0);
				_localctx.selectionStatementRet.setIfExpression(((SelectionStatementContext)_localctx).e.expressionRet);
				}
				setState(678);
				match(RightParen);
				setState(679);
				match(Colon);
				setState(680);
				match(Newline);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				 ((SelectionStatementContext)_localctx).selectionStatementRet =  new SelectionStatement(1); 
				{
				setState(683);
				((SelectionStatementContext)_localctx).i = match(Else);
				_localctx.selectionStatementRet.setLine((((SelectionStatementContext)_localctx).i!=null?((SelectionStatementContext)_localctx).i.getLine():0));
				}
				setState(686);
				match(Colon);
				setState(687);
				match(Newline);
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
	public static class IterationStatementContext extends ParserRuleContext {
		public IterationStatement iterationStatementRet;
		public Token w;
		public ExpressionContext e1;
		public Token d;
		public StatementContext s;
		public ExpressionContext e;
		public Token s3;
		public Token f1;
		public ForConditionContext f;
		public TerminalNode LeftParen() { return getToken(SimpleLangParser.LeftParen, 0); }
		public TerminalNode RightParen() { return getToken(SimpleLangParser.RightParen, 0); }
		public TerminalNode Colon() { return getToken(SimpleLangParser.Colon, 0); }
		public TerminalNode While() { return getToken(SimpleLangParser.While, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public List<TerminalNode> Newline() { return getTokens(SimpleLangParser.Newline); }
		public TerminalNode Newline(int i) {
			return getToken(SimpleLangParser.Newline, i);
		}
		public TerminalNode Do() { return getToken(SimpleLangParser.Do, 0); }
		public StatementContext statement() {
			return getRuleContext(StatementContext.class,0);
		}
		public TerminalNode Semi() { return getToken(SimpleLangParser.Semi, 0); }
		public TerminalNode For() { return getToken(SimpleLangParser.For, 0); }
		public ForConditionContext forCondition() {
			return getRuleContext(ForConditionContext.class,0);
		}
		public IterationStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_iterationStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterIterationStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitIterationStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitIterationStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IterationStatementContext iterationStatement() throws RecognitionException {
		IterationStatementContext _localctx = new IterationStatementContext(_ctx, getState());
		enterRule(_localctx, 70, RULE_iterationStatement);
		int _la;
		try {
			setState(727);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case While:
				enterOuterAlt(_localctx, 1);
				{
				setState(690);
				((IterationStatementContext)_localctx).w = match(While);
				setState(691);
				match(LeftParen);
				{
				setState(692);
				((IterationStatementContext)_localctx).e1 = expression(0);

				    ((IterationStatementContext)_localctx).iterationStatementRet = new WhileStatement();
				    _localctx.iterationStatementRet.setExpression(((IterationStatementContext)_localctx).e1.expressionRet);
				    _localctx.iterationStatementRet.setLine((((IterationStatementContext)_localctx).w!=null?((IterationStatementContext)_localctx).w.getLine():0));
				    
				}
				setState(695);
				match(RightParen);
				setState(696);
				match(Colon);
				setState(698); 
				_errHandler.sync(this);
				_la = _input.LA(1);
				do {
					{
					{
					setState(697);
					match(Newline);
					}
					}
					setState(700); 
					_errHandler.sync(this);
					_la = _input.LA(1);
				} while ( _la==Newline );
				}
				break;
			case Do:
				enterOuterAlt(_localctx, 2);
				{
				setState(702);
				((IterationStatementContext)_localctx).d = match(Do);
				{
				setState(703);
				((IterationStatementContext)_localctx).s = statement();

				      ((IterationStatementContext)_localctx).iterationStatementRet = new DoWhileStatement();
				    _localctx.iterationStatementRet.setStatement(((IterationStatementContext)_localctx).s.statementRet);
				     _localctx.iterationStatementRet.setLine((((IterationStatementContext)_localctx).d!=null?((IterationStatementContext)_localctx).d.getLine():0));
				    
				}
				setState(706);
				match(While);
				setState(707);
				match(LeftParen);
				{
				setState(708);
				((IterationStatementContext)_localctx).e = expression(0);
				_localctx.iterationStatementRet.setExpression(((IterationStatementContext)_localctx).e.expressionRet);
				}
				setState(711);
				match(RightParen);
				{
				setState(712);
				((IterationStatementContext)_localctx).s3 = match(Semi);
				_localctx.iterationStatementRet.setLine((((IterationStatementContext)_localctx).s3!=null?((IterationStatementContext)_localctx).s3.getLine():0));
				}
				}
				break;
			case For:
				enterOuterAlt(_localctx, 3);
				{
				setState(715);
				((IterationStatementContext)_localctx).f1 = match(For);
				setState(716);
				match(LeftParen);
				{
				setState(717);
				((IterationStatementContext)_localctx).f = forCondition();

				     ((IterationStatementContext)_localctx).iterationStatementRet = new ForStatement();
				    _localctx.iterationStatementRet.setForCondition(((IterationStatementContext)_localctx).f.forConditionRet);
				    _localctx.iterationStatementRet.setLine((((IterationStatementContext)_localctx).f1!=null?((IterationStatementContext)_localctx).f1.getLine():0));
				    
				}
				setState(720);
				match(RightParen);
				setState(721);
				match(Colon);
				setState(723); 
				_errHandler.sync(this);
				_la = _input.LA(1);
				do {
					{
					{
					setState(722);
					match(Newline);
					}
					}
					setState(725); 
					_errHandler.sync(this);
					_la = _input.LA(1);
				} while ( _la==Newline );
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
	public static class ForConditionContext extends ParserRuleContext {
		public ForCondition forConditionRet;
		public ForDeclarationContext fd;
		public ExpressionContext e;
		public ForExpressionContext fe1;
		public ForExpressionContext fe2;
		public List<TerminalNode> Semi() { return getTokens(SimpleLangParser.Semi); }
		public TerminalNode Semi(int i) {
			return getToken(SimpleLangParser.Semi, i);
		}
		public List<ForExpressionContext> forExpression() {
			return getRuleContexts(ForExpressionContext.class);
		}
		public ForExpressionContext forExpression(int i) {
			return getRuleContext(ForExpressionContext.class,i);
		}
		public ForDeclarationContext forDeclaration() {
			return getRuleContext(ForDeclarationContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ForConditionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_forCondition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterForCondition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitForCondition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitForCondition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ForConditionContext forCondition() throws RecognitionException {
		ForConditionContext _localctx = new ForConditionContext(_ctx, getState());
		enterRule(_localctx, 72, RULE_forCondition);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			((ForConditionContext)_localctx).forConditionRet = new ForCondition();
			setState(738);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,74,_ctx) ) {
			case 1:
				{
				{
				setState(730);
				((ForConditionContext)_localctx).fd = forDeclaration();
				_localctx.forConditionRet.setForDeclaration(((ForConditionContext)_localctx).fd.forDeclarationRet);
				}
				}
				break;
			case 2:
				{
				setState(736);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (((((_la - 16)) & ~0x3f) == 0 && ((1L << (_la - 16)) & 99079198327963777L) != 0)) {
					{
					setState(733);
					((ForConditionContext)_localctx).e = expression(0);
					_localctx.forConditionRet.setFirstExpression(((ForConditionContext)_localctx).e.expressionRet);
					}
				}

				}
				break;
			}
			setState(740);
			match(Semi);
			setState(744);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (((((_la - 16)) & ~0x3f) == 0 && ((1L << (_la - 16)) & 99079198327963777L) != 0)) {
				{
				setState(741);
				((ForConditionContext)_localctx).fe1 = forExpression();
				_localctx.forConditionRet.setSecExpression(((ForConditionContext)_localctx).fe1.forExpressionRet);
				}
			}

			setState(746);
			match(Semi);
			setState(750);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (((((_la - 16)) & ~0x3f) == 0 && ((1L << (_la - 16)) & 99079198327963777L) != 0)) {
				{
				setState(747);
				((ForConditionContext)_localctx).fe2 = forExpression();
				_localctx.forConditionRet.setThirdExpression(((ForConditionContext)_localctx).fe2.forExpressionRet);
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
	public static class ForDeclarationContext extends ParserRuleContext {
		public ForDeclaration forDeclarationRet;
		public DeclarationSpecifiersContext ds;
		public InitDeclaratorListContext idl;
		public DeclarationSpecifiersContext declarationSpecifiers() {
			return getRuleContext(DeclarationSpecifiersContext.class,0);
		}
		public InitDeclaratorListContext initDeclaratorList() {
			return getRuleContext(InitDeclaratorListContext.class,0);
		}
		public ForDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_forDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterForDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitForDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitForDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ForDeclarationContext forDeclaration() throws RecognitionException {
		ForDeclarationContext _localctx = new ForDeclarationContext(_ctx, getState());
		enterRule(_localctx, 74, RULE_forDeclaration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			{
			setState(752);
			((ForDeclarationContext)_localctx).ds = declarationSpecifiers();
			((ForDeclarationContext)_localctx).forDeclarationRet = new ForDeclaration(((ForDeclarationContext)_localctx).ds.declarationSpecifiersRet); 
			}
			setState(758);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (((((_la - 23)) & ~0x3f) == 0 && ((1L << (_la - 23)) & 70368744243201L) != 0)) {
				{
				setState(755);
				((ForDeclarationContext)_localctx).idl = initDeclaratorList();
				_localctx.forDeclarationRet.setInitDeclaratorList(((ForDeclarationContext)_localctx).idl.initDeclaratorListRet);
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
	public static class ForExpressionContext extends ParserRuleContext {
		public ForExpression forExpressionRet;
		public ExpressionContext e1;
		public ExpressionContext e2;
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public List<TerminalNode> Comma() { return getTokens(SimpleLangParser.Comma); }
		public TerminalNode Comma(int i) {
			return getToken(SimpleLangParser.Comma, i);
		}
		public ForExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_forExpression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterForExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitForExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitForExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ForExpressionContext forExpression() throws RecognitionException {
		ForExpressionContext _localctx = new ForExpressionContext(_ctx, getState());
		enterRule(_localctx, 76, RULE_forExpression);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			((ForExpressionContext)_localctx).forExpressionRet = new ForExpression();
			{
			setState(761);
			((ForExpressionContext)_localctx).e1 = expression(0);
			_localctx.forExpressionRet.addExpression(((ForExpressionContext)_localctx).e1.expressionRet);
			}
			setState(770);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==Comma) {
				{
				{
				setState(764);
				match(Comma);
				{
				setState(765);
				((ForExpressionContext)_localctx).e2 = expression(0);
				_localctx.forExpressionRet.addExpression(((ForExpressionContext)_localctx).e2.expressionRet);
				}
				}
				}
				setState(772);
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
	public static class JumpStatementContext extends ParserRuleContext {
		public JumpStatement jumpStatementRet;
		public Token c;
		public Token b;
		public Token r;
		public ExpressionContext e;
		public Token s;
		public List<TerminalNode> Newline() { return getTokens(SimpleLangParser.Newline); }
		public TerminalNode Newline(int i) {
			return getToken(SimpleLangParser.Newline, i);
		}
		public TerminalNode Continue() { return getToken(SimpleLangParser.Continue, 0); }
		public TerminalNode Break() { return getToken(SimpleLangParser.Break, 0); }
		public TerminalNode Return() { return getToken(SimpleLangParser.Return, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public JumpStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_jumpStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterJumpStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitJumpStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitJumpStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final JumpStatementContext jumpStatement() throws RecognitionException {
		JumpStatementContext _localctx = new JumpStatementContext(_ctx, getState());
		enterRule(_localctx, 78, RULE_jumpStatement);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(785);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case Continue:
				{
				{
				setState(773);
				((JumpStatementContext)_localctx).c = match(Continue);
				((JumpStatementContext)_localctx).jumpStatementRet = new ContinueStatement();
				}
				}
				break;
			case Break:
				{
				{
				setState(775);
				((JumpStatementContext)_localctx).b = match(Break);
				((JumpStatementContext)_localctx).jumpStatementRet = new BreakStatement();
				}
				}
				break;
			case Return:
				{
				{
				setState(777);
				((JumpStatementContext)_localctx).r = match(Return);
				((JumpStatementContext)_localctx).jumpStatementRet = new ReturnStatement();
				}
				setState(783);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (((((_la - 16)) & ~0x3f) == 0 && ((1L << (_la - 16)) & 99079198327963777L) != 0)) {
					{
					setState(780);
					((JumpStatementContext)_localctx).e = expression(0);
					_localctx.jumpStatementRet.setExpression(((JumpStatementContext)_localctx).e.expressionRet);
					}
				}

				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			{
			setState(787);
			((JumpStatementContext)_localctx).s = match(Newline);
			_localctx.jumpStatementRet.setLine((((JumpStatementContext)_localctx).s!=null?((JumpStatementContext)_localctx).s.getLine():0));
			}
			setState(793);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==Newline) {
				{
				{
				setState(790);
				match(Newline);
				}
				}
				setState(795);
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

	public boolean sempred(RuleContext _localctx, int ruleIndex, int predIndex) {
		switch (ruleIndex) {
		case 5:
			return expression_sempred((ExpressionContext)_localctx, predIndex);
		case 18:
			return directDeclarator_sempred((DirectDeclaratorContext)_localctx, predIndex);
		case 25:
			return directAbstractDeclarator_sempred((DirectAbstractDeclaratorContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean expression_sempred(ExpressionContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return precpred(_ctx, 3);
		case 1:
			return precpred(_ctx, 2);
		case 2:
			return precpred(_ctx, 1);
		case 3:
			return precpred(_ctx, 8);
		case 4:
			return precpred(_ctx, 7);
		case 5:
			return precpred(_ctx, 6);
		}
		return true;
	}
	private boolean directDeclarator_sempred(DirectDeclaratorContext _localctx, int predIndex) {
		switch (predIndex) {
		case 6:
			return precpred(_ctx, 2);
		case 7:
			return precpred(_ctx, 1);
		}
		return true;
	}
	private boolean directAbstractDeclarator_sempred(DirectAbstractDeclaratorContext _localctx, int predIndex) {
		switch (predIndex) {
		case 8:
			return precpred(_ctx, 2);
		case 9:
			return precpred(_ctx, 1);
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u0001N\u031d\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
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
		"#\u0007#\u0002$\u0007$\u0002%\u0007%\u0002&\u0007&\u0002\'\u0007\'\u0001"+
		"\u0000\u0001\u0000\u0005\u0000S\b\u0000\n\u0000\f\u0000V\t\u0000\u0001"+
		"\u0000\u0001\u0000\u0001\u0000\u0003\u0000[\b\u0000\u0001\u0000\u0001"+
		"\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0004\u0001c\b"+
		"\u0001\u000b\u0001\f\u0001d\u0001\u0002\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0003\u0002m\b\u0002\u0001\u0003\u0001"+
		"\u0003\u0001\u0003\u0001\u0003\u0003\u0003s\b\u0003\u0001\u0003\u0001"+
		"\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0003\u0003{\b"+
		"\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0005"+
		"\u0003\u0082\b\u0003\n\u0003\f\u0003\u0085\t\u0003\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0004\u0004\u008a\b\u0004\u000b\u0004\f\u0004\u008b\u0001"+
		"\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001"+
		"\u0005\u0004\u0005\u0095\b\u0005\u000b\u0005\f\u0005\u0096\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0003\u0005\u00a4\b\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0005\u0005\u00ac\b\u0005\n\u0005\f\u0005\u00af\t\u0005\u0001\u0005\u0001"+
		"\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0004\u0005\u00b7"+
		"\b\u0005\u000b\u0005\f\u0005\u00b8\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0003\u0005\u00c6\b\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0003\u0005"+
		"\u00d5\b\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0003\u0005\u00dd\b\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0003\u0005\u00fc\b\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0005\u0005\u0103\b\u0005\n\u0005"+
		"\f\u0005\u0106\t\u0005\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0005\u0006\u010e\b\u0006\n\u0006\f\u0006\u0111"+
		"\t\u0006\u0001\u0007\u0001\u0007\u0001\u0007\u0001\b\u0001\b\u0001\b\u0001"+
		"\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0003\b\u0121"+
		"\b\b\u0001\t\u0001\t\u0001\t\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0003\n\u012d\b\n\u0001\n\u0001\n\u0001\n\u0005\n\u0132\b\n"+
		"\n\n\f\n\u0135\t\n\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0004"+
		"\u000b\u013b\b\u000b\u000b\u000b\f\u000b\u013c\u0001\f\u0001\f\u0001\f"+
		"\u0001\f\u0001\f\u0001\f\u0001\f\u0003\f\u0146\b\f\u0001\r\u0001\r\u0001"+
		"\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0005\r\u0152"+
		"\b\r\n\r\f\r\u0155\t\r\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e"+
		"\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0003\u000e"+
		"\u0160\b\u000e\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f"+
		"\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f"+
		"\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f"+
		"\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0003\u000f"+
		"\u0178\b\u000f\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010"+
		"\u0001\u0010\u0003\u0010\u0180\b\u0010\u0001\u0010\u0001\u0010\u0001\u0010"+
		"\u0003\u0010\u0185\b\u0010\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011"+
		"\u0003\u0011\u018b\b\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0012"+
		"\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012"+
		"\u0001\u0012\u0001\u0012\u0003\u0012\u0199\b\u0012\u0001\u0012\u0001\u0012"+
		"\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0003\u0012\u01a1\b\u0012"+
		"\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012"+
		"\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0003\u0012\u01ad\b\u0012"+
		"\u0003\u0012\u01af\b\u0012\u0001\u0012\u0005\u0012\u01b2\b\u0012\n\u0012"+
		"\f\u0012\u01b5\t\u0012\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013"+
		"\u0001\u0013\u0001\u0013\u0004\u0013\u01bd\b\u0013\u000b\u0013\f\u0013"+
		"\u01be\u0003\u0013\u01c1\b\u0013\u0004\u0013\u01c3\b\u0013\u000b\u0013"+
		"\f\u0013\u01c4\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014"+
		"\u0001\u0014\u0001\u0014\u0001\u0014\u0005\u0014\u01cf\b\u0014\n\u0014"+
		"\f\u0014\u01d2\t\u0014\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015"+
		"\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0003\u0015"+
		"\u01dd\b\u0015\u0003\u0015\u01df\b\u0015\u0001\u0016\u0001\u0016\u0001"+
		"\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0005\u0016\u01e8"+
		"\b\u0016\n\u0016\f\u0016\u01eb\t\u0016\u0001\u0017\u0001\u0017\u0001\u0017"+
		"\u0001\u0017\u0001\u0017\u0001\u0017\u0003\u0017\u01f3\b\u0017\u0001\u0018"+
		"\u0001\u0018\u0001\u0018\u0001\u0018\u0003\u0018\u01f9\b\u0018\u0001\u0018"+
		"\u0003\u0018\u01fc\b\u0018\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019"+
		"\u0001\u0019\u0003\u0019\u0203\b\u0019\u0001\u0019\u0001\u0019\u0001\u0019"+
		"\u0001\u0019\u0001\u0019\u0001\u0019\u0003\u0019\u020b\b\u0019\u0001\u0019"+
		"\u0003\u0019\u020e\b\u0019\u0001\u0019\u0003\u0019\u0211\b\u0019\u0001"+
		"\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0003"+
		"\u0019\u0219\b\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001"+
		"\u0019\u0003\u0019\u0220\b\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0005"+
		"\u0019\u0225\b\u0019\n\u0019\f\u0019\u0228\t\u0019\u0001\u001a\u0001\u001a"+
		"\u0001\u001a\u0001\u001a\u0001\u001a\u0001\u001a\u0001\u001a\u0001\u001a"+
		"\u0003\u001a\u0232\b\u001a\u0001\u001a\u0001\u001a\u0003\u001a\u0236\b"+
		"\u001a\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0003\u001b\u023c"+
		"\b\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001"+
		"\u001b\u0001\u001b\u0003\u001b\u0245\b\u001b\u0001\u001b\u0001\u001b\u0001"+
		"\u001b\u0005\u001b\u024a\b\u001b\n\u001b\f\u001b\u024d\t\u001b\u0001\u001c"+
		"\u0001\u001c\u0001\u001c\u0001\u001c\u0004\u001c\u0253\b\u001c\u000b\u001c"+
		"\f\u001c\u0254\u0001\u001c\u0001\u001c\u0001\u001d\u0001\u001d\u0001\u001d"+
		"\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001d"+
		"\u0003\u001d\u0262\b\u001d\u0001\u001e\u0001\u001e\u0001\u001e\u0001\u001e"+
		"\u0001\u001e\u0001\u001e\u0001\u001e\u0001\u001e\u0001\u001e\u0001\u001e"+
		"\u0001\u001e\u0001\u001e\u0003\u001e\u0270\b\u001e\u0001\u001f\u0001\u001f"+
		"\u0001\u001f\u0001\u001f\u0004\u001f\u0276\b\u001f\u000b\u001f\f\u001f"+
		"\u0277\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0004"+
		"\u001f\u027f\b\u001f\u000b\u001f\f\u001f\u0280\u0003\u001f\u0283\b\u001f"+
		"\u0001 \u0001 \u0001 \u0001 \u0001 \u0001 \u0003 \u028b\b \u0001!\u0001"+
		"!\u0001!\u0001!\u0003!\u0291\b!\u0001!\u0001!\u0001!\u0005!\u0296\b!\n"+
		"!\f!\u0299\t!\u0001\"\u0001\"\u0001\"\u0003\"\u029e\b\"\u0001\"\u0001"+
		"\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001"+
		"\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0003\"\u02b1\b\"\u0001"+
		"#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0004#\u02bb\b#\u000b"+
		"#\f#\u02bc\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001"+
		"#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001"+
		"#\u0001#\u0001#\u0004#\u02d4\b#\u000b#\f#\u02d5\u0003#\u02d8\b#\u0001"+
		"$\u0001$\u0001$\u0001$\u0001$\u0001$\u0001$\u0003$\u02e1\b$\u0003$\u02e3"+
		"\b$\u0001$\u0001$\u0001$\u0001$\u0003$\u02e9\b$\u0001$\u0001$\u0001$\u0001"+
		"$\u0003$\u02ef\b$\u0001%\u0001%\u0001%\u0001%\u0001%\u0001%\u0003%\u02f7"+
		"\b%\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0005&\u0301"+
		"\b&\n&\f&\u0304\t&\u0001\'\u0001\'\u0001\'\u0001\'\u0001\'\u0001\'\u0001"+
		"\'\u0001\'\u0001\'\u0001\'\u0003\'\u0310\b\'\u0003\'\u0312\b\'\u0001\'"+
		"\u0001\'\u0001\'\u0001\'\u0005\'\u0318\b\'\n\'\f\'\u031b\t\'\u0001\'\u0000"+
		"\u0003\n$2(\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016"+
		"\u0018\u001a\u001c\u001e \"$&(*,.02468:<>@BDFHJLN\u0000\u0005\u0003\u0000"+
		"\u0010\u0010$$&&\u0004\u0000\u001d#%%\'.@A\u0002\u0000$$&&\u0005\u0000"+
		"##%%\'\'**/0\u0001\u00005?\u0363\u0000P\u0001\u0000\u0000\u0000\u0002"+
		"^\u0001\u0000\u0000\u0000\u0004l\u0001\u0000\u0000\u0000\u0006n\u0001"+
		"\u0000\u0000\u0000\b\u0089\u0001\u0000\u0000\u0000\n\u00dc\u0001\u0000"+
		"\u0000\u0000\f\u0107\u0001\u0000\u0000\u0000\u000e\u0112\u0001\u0000\u0000"+
		"\u0000\u0010\u0120\u0001\u0000\u0000\u0000\u0012\u0122\u0001\u0000\u0000"+
		"\u0000\u0014\u0125\u0001\u0000\u0000\u0000\u0016\u0136\u0001\u0000\u0000"+
		"\u0000\u0018\u0145\u0001\u0000\u0000\u0000\u001a\u0147\u0001\u0000\u0000"+
		"\u0000\u001c\u0156\u0001\u0000\u0000\u0000\u001e\u0177\u0001\u0000\u0000"+
		"\u0000 \u0179\u0001\u0000\u0000\u0000\"\u0186\u0001\u0000\u0000\u0000"+
		"$\u0198\u0001\u0000\u0000\u0000&\u01b6\u0001\u0000\u0000\u0000(\u01c6"+
		"\u0001\u0000\u0000\u0000*\u01d3\u0001\u0000\u0000\u0000,\u01e0\u0001\u0000"+
		"\u0000\u0000.\u01ec\u0001\u0000\u0000\u00000\u01fb\u0001\u0000\u0000\u0000"+
		"2\u0210\u0001\u0000\u0000\u00004\u0235\u0001\u0000\u0000\u00006\u0237"+
		"\u0001\u0000\u0000\u00008\u024e\u0001\u0000\u0000\u0000:\u0261\u0001\u0000"+
		"\u0000\u0000<\u026f\u0001\u0000\u0000\u0000>\u0271\u0001\u0000\u0000\u0000"+
		"@\u028a\u0001\u0000\u0000\u0000B\u028c\u0001\u0000\u0000\u0000D\u02b0"+
		"\u0001\u0000\u0000\u0000F\u02d7\u0001\u0000\u0000\u0000H\u02d9\u0001\u0000"+
		"\u0000\u0000J\u02f0\u0001\u0000\u0000\u0000L\u02f8\u0001\u0000\u0000\u0000"+
		"N\u0311\u0001\u0000\u0000\u0000PZ\u0006\u0000\uffff\uffff\u0000QS\u0005"+
		"L\u0000\u0000RQ\u0001\u0000\u0000\u0000SV\u0001\u0000\u0000\u0000TR\u0001"+
		"\u0000\u0000\u0000TU\u0001\u0000\u0000\u0000UW\u0001\u0000\u0000\u0000"+
		"VT\u0001\u0000\u0000\u0000WX\u0003\u0002\u0001\u0000XY\u0006\u0000\uffff"+
		"\uffff\u0000Y[\u0001\u0000\u0000\u0000ZT\u0001\u0000\u0000\u0000Z[\u0001"+
		"\u0000\u0000\u0000[\\\u0001\u0000\u0000\u0000\\]\u0005\u0000\u0000\u0001"+
		"]\u0001\u0001\u0000\u0000\u0000^b\u0006\u0001\uffff\uffff\u0000_`\u0003"+
		"\u0004\u0002\u0000`a\u0006\u0001\uffff\uffff\u0000ac\u0001\u0000\u0000"+
		"\u0000b_\u0001\u0000\u0000\u0000cd\u0001\u0000\u0000\u0000db\u0001\u0000"+
		"\u0000\u0000de\u0001\u0000\u0000\u0000e\u0003\u0001\u0000\u0000\u0000"+
		"fg\u0003\u0006\u0003\u0000gh\u0006\u0002\uffff\uffff\u0000hm\u0001\u0000"+
		"\u0000\u0000ij\u0003\u0014\n\u0000jk\u0006\u0002\uffff\uffff\u0000km\u0001"+
		"\u0000\u0000\u0000lf\u0001\u0000\u0000\u0000li\u0001\u0000\u0000\u0000"+
		"m\u0005\u0001\u0000\u0000\u0000nr\u0006\u0003\uffff\uffff\u0000op\u0003"+
		"\u0016\u000b\u0000pq\u0006\u0003\uffff\uffff\u0000qs\u0001\u0000\u0000"+
		"\u0000ro\u0001\u0000\u0000\u0000rs\u0001\u0000\u0000\u0000st\u0001\u0000"+
		"\u0000\u0000tu\u0003\"\u0011\u0000uv\u0006\u0003\uffff\uffff\u0000vz\u0001"+
		"\u0000\u0000\u0000wx\u0003\b\u0004\u0000xy\u0006\u0003\uffff\uffff\u0000"+
		"y{\u0001\u0000\u0000\u0000zw\u0001\u0000\u0000\u0000z{\u0001\u0000\u0000"+
		"\u0000{|\u0001\u0000\u0000\u0000|}\u0003>\u001f\u0000}~\u0006\u0003\uffff"+
		"\uffff\u0000~\u007f\u0001\u0000\u0000\u0000\u007f\u0083\u0005D\u0000\u0000"+
		"\u0080\u0082\u0005L\u0000\u0000\u0081\u0080\u0001\u0000\u0000\u0000\u0082"+
		"\u0085\u0001\u0000\u0000\u0000\u0083\u0081\u0001\u0000\u0000\u0000\u0083"+
		"\u0084\u0001\u0000\u0000\u0000\u0084\u0007\u0001\u0000\u0000\u0000\u0085"+
		"\u0083\u0001\u0000\u0000\u0000\u0086\u0087\u0003\u0014\n\u0000\u0087\u0088"+
		"\u0006\u0004\uffff\uffff\u0000\u0088\u008a\u0001\u0000\u0000\u0000\u0089"+
		"\u0086\u0001\u0000\u0000\u0000\u008a\u008b\u0001\u0000\u0000\u0000\u008b"+
		"\u0089\u0001\u0000\u0000\u0000\u008b\u008c\u0001\u0000\u0000\u0000\u008c"+
		"\t\u0001\u0000\u0000\u0000\u008d\u008e\u0006\u0005\uffff\uffff\u0000\u008e"+
		"\u008f\u0005E\u0000\u0000\u008f\u00dd\u0006\u0005\uffff\uffff\u0000\u0090"+
		"\u0091\u0005F\u0000\u0000\u0091\u00dd\u0006\u0005\uffff\uffff\u0000\u0092"+
		"\u0093\u0005H\u0000\u0000\u0093\u0095\u0006\u0005\uffff\uffff\u0000\u0094"+
		"\u0092\u0001\u0000\u0000\u0000\u0095\u0096\u0001\u0000\u0000\u0000\u0096"+
		"\u0094\u0001\u0000\u0000\u0000\u0096\u0097\u0001\u0000\u0000\u0000\u0097"+
		"\u00dd\u0001\u0000\u0000\u0000\u0098\u0099\u0005\u0017\u0000\u0000\u0099"+
		"\u009a\u0003\n\u0005\u0000\u009a\u009b\u0005\u0018\u0000\u0000\u009b\u009c"+
		"\u0006\u0005\uffff\uffff\u0000\u009c\u00dd\u0001\u0000\u0000\u0000\u009d"+
		"\u009e\u0005\u0017\u0000\u0000\u009e\u009f\u0003.\u0017\u0000\u009f\u00a0"+
		"\u0005\u0018\u0000\u0000\u00a0\u00a1\u0005\u001b\u0000\u0000\u00a1\u00a3"+
		"\u00036\u001b\u0000\u00a2\u00a4\u00054\u0000\u0000\u00a3\u00a2\u0001\u0000"+
		"\u0000\u0000\u00a3\u00a4\u0001\u0000\u0000\u0000\u00a4\u00a5\u0001\u0000"+
		"\u0000\u0000\u00a5\u00a6\u0005\u001c\u0000\u0000\u00a6\u00a7\u0006\u0005"+
		"\uffff\uffff\u0000\u00a7\u00dd\u0001\u0000\u0000\u0000\u00a8\u00ad\u0006"+
		"\u0005\uffff\uffff\u0000\u00a9\u00aa\u0007\u0000\u0000\u0000\u00aa\u00ac"+
		"\u0006\u0005\uffff\uffff\u0000\u00ab\u00a9\u0001\u0000\u0000\u0000\u00ac"+
		"\u00af\u0001\u0000\u0000\u0000\u00ad\u00ab\u0001\u0000\u0000\u0000\u00ad"+
		"\u00ae\u0001\u0000\u0000\u0000\u00ae\u00d4\u0001\u0000\u0000\u0000\u00af"+
		"\u00ad\u0001\u0000\u0000\u0000\u00b0\u00b1\u0005E\u0000\u0000\u00b1\u00d5"+
		"\u0006\u0005\uffff\uffff\u0000\u00b2\u00b3\u0005F\u0000\u0000\u00b3\u00d5"+
		"\u0006\u0005\uffff\uffff\u0000\u00b4\u00b5\u0005H\u0000\u0000\u00b5\u00b7"+
		"\u0006\u0005\uffff\uffff\u0000\u00b6\u00b4\u0001\u0000\u0000\u0000\u00b7"+
		"\u00b8\u0001\u0000\u0000\u0000\u00b8\u00b6\u0001\u0000\u0000\u0000\u00b8"+
		"\u00b9\u0001\u0000\u0000\u0000\u00b9\u00d5\u0001\u0000\u0000\u0000\u00ba"+
		"\u00bb\u0005\u0017\u0000\u0000\u00bb\u00bc\u0003\n\u0005\u0000\u00bc\u00bd"+
		"\u0005\u0018\u0000\u0000\u00bd\u00be\u0006\u0005\uffff\uffff\u0000\u00be"+
		"\u00d5\u0001\u0000\u0000\u0000\u00bf\u00c0\u0005\u0017\u0000\u0000\u00c0"+
		"\u00c1\u0003.\u0017\u0000\u00c1\u00c2\u0005\u0018\u0000\u0000\u00c2\u00c3"+
		"\u0005\u001b\u0000\u0000\u00c3\u00c5\u00036\u001b\u0000\u00c4\u00c6\u0005"+
		"4\u0000\u0000\u00c5\u00c4\u0001\u0000\u0000\u0000\u00c5\u00c6\u0001\u0000"+
		"\u0000\u0000\u00c6\u00c7\u0001\u0000\u0000\u0000\u00c7\u00c8\u0005\u001c"+
		"\u0000\u0000\u00c8\u00c9\u0006\u0005\uffff\uffff\u0000\u00c9\u00d5\u0001"+
		"\u0000\u0000\u0000\u00ca\u00cb\u0003\u000e\u0007\u0000\u00cb\u00cc\u0003"+
		"\u0010\b\u0000\u00cc\u00cd\u0006\u0005\uffff\uffff\u0000\u00cd\u00d5\u0001"+
		"\u0000\u0000\u0000\u00ce\u00cf\u0005\u0010\u0000\u0000\u00cf\u00d0\u0005"+
		"\u0017\u0000\u0000\u00d0\u00d1\u0003.\u0017\u0000\u00d1\u00d2\u0005\u0018"+
		"\u0000\u0000\u00d2\u00d3\u0006\u0005\uffff\uffff\u0000\u00d3\u00d5\u0001"+
		"\u0000\u0000\u0000\u00d4\u00b0\u0001\u0000\u0000\u0000\u00d4\u00b2\u0001"+
		"\u0000\u0000\u0000\u00d4\u00b6\u0001\u0000\u0000\u0000\u00d4\u00ba\u0001"+
		"\u0000\u0000\u0000\u00d4\u00bf\u0001\u0000\u0000\u0000\u00d4\u00ca\u0001"+
		"\u0000\u0000\u0000\u00d4\u00ce\u0001\u0000\u0000\u0000\u00d5\u00dd\u0001"+
		"\u0000\u0000\u0000\u00d6\u00d7\u0005\u0017\u0000\u0000\u00d7\u00d8\u0003"+
		".\u0017\u0000\u00d8\u00d9\u0005\u0018\u0000\u0000\u00d9\u00da\u0003\u0010"+
		"\b\u0000\u00da\u00db\u0006\u0005\uffff\uffff\u0000\u00db\u00dd\u0001\u0000"+
		"\u0000\u0000\u00dc\u008d\u0001\u0000\u0000\u0000\u00dc\u0090\u0001\u0000"+
		"\u0000\u0000\u00dc\u0094\u0001\u0000\u0000\u0000\u00dc\u0098\u0001\u0000"+
		"\u0000\u0000\u00dc\u009d\u0001\u0000\u0000\u0000\u00dc\u00a8\u0001\u0000"+
		"\u0000\u0000\u00dc\u00d6\u0001\u0000\u0000\u0000\u00dd\u0104\u0001\u0000"+
		"\u0000\u0000\u00de\u00df\n\u0003\u0000\u0000\u00df\u00e0\u0007\u0001\u0000"+
		"\u0000\u00e0\u00e1\u0003\n\u0005\u0004\u00e1\u00e2\u0006\u0005\uffff\uffff"+
		"\u0000\u00e2\u0103\u0001\u0000\u0000\u0000\u00e3\u00e4\n\u0002\u0000\u0000"+
		"\u00e4\u00e5\u00051\u0000\u0000\u00e5\u00e6\u0003\n\u0005\u0000\u00e6"+
		"\u00e7\u00052\u0000\u0000\u00e7\u00e8\u0003\n\u0005\u0003\u00e8\u00e9"+
		"\u0006\u0005\uffff\uffff\u0000\u00e9\u0103\u0001\u0000\u0000\u0000\u00ea"+
		"\u00eb\n\u0001\u0000\u0000\u00eb\u00ec\u0003\u0012\t\u0000\u00ec\u00ed"+
		"\u0003\n\u0005\u0002\u00ed\u00ee\u0006\u0005\uffff\uffff\u0000\u00ee\u0103"+
		"\u0001\u0000\u0000\u0000\u00ef\u00f0\n\b\u0000\u0000\u00f0\u00f1\u0005"+
		"\u0019\u0000\u0000\u00f1\u00f2\u0003\n\u0005\u0000\u00f2\u00f3\u0005\u001a"+
		"\u0000\u0000\u00f3\u00f4\u0006\u0005\uffff\uffff\u0000\u00f4\u0103\u0001"+
		"\u0000\u0000\u0000\u00f5\u00f6\n\u0007\u0000\u0000\u00f6\u00f7\u0006\u0005"+
		"\uffff\uffff\u0000\u00f7\u00fb\u0005\u0017\u0000\u0000\u00f8\u00f9\u0003"+
		"\f\u0006\u0000\u00f9\u00fa\u0006\u0005\uffff\uffff\u0000\u00fa\u00fc\u0001"+
		"\u0000\u0000\u0000\u00fb\u00f8\u0001\u0000\u0000\u0000\u00fb\u00fc\u0001"+
		"\u0000\u0000\u0000\u00fc\u00fd\u0001\u0000\u0000\u0000\u00fd\u00fe\u0005"+
		"\u0018\u0000\u0000\u00fe\u0103\u0006\u0005\uffff\uffff\u0000\u00ff\u0100"+
		"\n\u0006\u0000\u0000\u0100\u0101\u0007\u0002\u0000\u0000\u0101\u0103\u0006"+
		"\u0005\uffff\uffff\u0000\u0102\u00de\u0001\u0000\u0000\u0000\u0102\u00e3"+
		"\u0001\u0000\u0000\u0000\u0102\u00ea\u0001\u0000\u0000\u0000\u0102\u00ef"+
		"\u0001\u0000\u0000\u0000\u0102\u00f5\u0001\u0000\u0000\u0000\u0102\u00ff"+
		"\u0001\u0000\u0000\u0000\u0103\u0106\u0001\u0000\u0000\u0000\u0104\u0102"+
		"\u0001\u0000\u0000\u0000\u0104\u0105\u0001\u0000\u0000\u0000\u0105\u000b"+
		"\u0001\u0000\u0000\u0000\u0106\u0104\u0001\u0000\u0000\u0000\u0107\u0108"+
		"\u0003\n\u0005\u0000\u0108\u010f\u0006\u0006\uffff\uffff\u0000\u0109\u010a"+
		"\u00054\u0000\u0000\u010a\u010b\u0003\n\u0005\u0000\u010b\u010c\u0006"+
		"\u0006\uffff\uffff\u0000\u010c\u010e\u0001\u0000\u0000\u0000\u010d\u0109"+
		"\u0001\u0000\u0000\u0000\u010e\u0111\u0001\u0000\u0000\u0000\u010f\u010d"+
		"\u0001\u0000\u0000\u0000\u010f\u0110\u0001\u0000\u0000\u0000\u0110\r\u0001"+
		"\u0000\u0000\u0000\u0111\u010f\u0001\u0000\u0000\u0000\u0112\u0113\u0007"+
		"\u0003\u0000\u0000\u0113\u0114\u0006\u0007\uffff\uffff\u0000\u0114\u000f"+
		"\u0001\u0000\u0000\u0000\u0115\u0116\u0005\u0017\u0000\u0000\u0116\u0117"+
		"\u0003.\u0017\u0000\u0117\u0118\u0005\u0018\u0000\u0000\u0118\u0119\u0003"+
		"\u0010\b\u0000\u0119\u011a\u0006\b\uffff\uffff\u0000\u011a\u0121\u0001"+
		"\u0000\u0000\u0000\u011b\u011c\u0003\n\u0005\u0000\u011c\u011d\u0006\b"+
		"\uffff\uffff\u0000\u011d\u0121\u0001\u0000\u0000\u0000\u011e\u011f\u0005"+
		"G\u0000\u0000\u011f\u0121\u0006\b\uffff\uffff\u0000\u0120\u0115\u0001"+
		"\u0000\u0000\u0000\u0120\u011b\u0001\u0000\u0000\u0000\u0120\u011e\u0001"+
		"\u0000\u0000\u0000\u0121\u0011\u0001\u0000\u0000\u0000\u0122\u0123\u0007"+
		"\u0004\u0000\u0000\u0123\u0124\u0006\t\uffff\uffff\u0000\u0124\u0013\u0001"+
		"\u0000\u0000\u0000\u0125\u0126\u0006\n\uffff\uffff\u0000\u0126\u0127\u0003"+
		"\u0016\u000b\u0000\u0127\u0128\u0006\n\uffff\uffff\u0000\u0128\u012c\u0001"+
		"\u0000\u0000\u0000\u0129\u012a\u0003\u001a\r\u0000\u012a\u012b\u0006\n"+
		"\uffff\uffff\u0000\u012b\u012d\u0001\u0000\u0000\u0000\u012c\u0129\u0001"+
		"\u0000\u0000\u0000\u012c\u012d\u0001\u0000\u0000\u0000\u012d\u012e\u0001"+
		"\u0000\u0000\u0000\u012e\u012f\u0005L\u0000\u0000\u012f\u0133\u0006\n"+
		"\uffff\uffff\u0000\u0130\u0132\u0005L\u0000\u0000\u0131\u0130\u0001\u0000"+
		"\u0000\u0000\u0132\u0135\u0001\u0000\u0000\u0000\u0133\u0131\u0001\u0000"+
		"\u0000\u0000\u0133\u0134\u0001\u0000\u0000\u0000\u0134\u0015\u0001\u0000"+
		"\u0000\u0000\u0135\u0133\u0001\u0000\u0000\u0000\u0136\u013a\u0006\u000b"+
		"\uffff\uffff\u0000\u0137\u0138\u0003\u0018\f\u0000\u0138\u0139\u0006\u000b"+
		"\uffff\uffff\u0000\u0139\u013b\u0001\u0000\u0000\u0000\u013a\u0137\u0001"+
		"\u0000\u0000\u0000\u013b\u013c\u0001\u0000\u0000\u0000\u013c\u013a\u0001"+
		"\u0000\u0000\u0000\u013c\u013d\u0001\u0000\u0000\u0000\u013d\u0017\u0001"+
		"\u0000\u0000\u0000\u013e\u013f\u0005\u0012\u0000\u0000\u013f\u0146\u0006"+
		"\f\uffff\uffff\u0000\u0140\u0141\u0003\u001e\u000f\u0000\u0141\u0142\u0006"+
		"\f\uffff\uffff\u0000\u0142\u0146\u0001\u0000\u0000\u0000\u0143\u0144\u0005"+
		"\u0003\u0000\u0000\u0144\u0146\u0006\f\uffff\uffff\u0000\u0145\u013e\u0001"+
		"\u0000\u0000\u0000\u0145\u0140\u0001\u0000\u0000\u0000\u0145\u0143\u0001"+
		"\u0000\u0000\u0000\u0146\u0019\u0001\u0000\u0000\u0000\u0147\u0148\u0006"+
		"\r\uffff\uffff\u0000\u0148\u0149\u0003\u001c\u000e\u0000\u0149\u014a\u0006"+
		"\r\uffff\uffff\u0000\u014a\u0153\u0001\u0000\u0000\u0000\u014b\u014c\u0005"+
		"4\u0000\u0000\u014c\u014d\u0006\r\uffff\uffff\u0000\u014d\u014e\u0001"+
		"\u0000\u0000\u0000\u014e\u014f\u0003\u001c\u000e\u0000\u014f\u0150\u0006"+
		"\r\uffff\uffff\u0000\u0150\u0152\u0001\u0000\u0000\u0000\u0151\u014b\u0001"+
		"\u0000\u0000\u0000\u0152\u0155\u0001\u0000\u0000\u0000\u0153\u0151\u0001"+
		"\u0000\u0000\u0000\u0153\u0154\u0001\u0000\u0000\u0000\u0154\u001b\u0001"+
		"\u0000\u0000\u0000\u0155\u0153\u0001\u0000\u0000\u0000\u0156\u0157\u0006"+
		"\u000e\uffff\uffff\u0000\u0157\u0158\u0003\"\u0011\u0000\u0158\u0159\u0006"+
		"\u000e\uffff\uffff\u0000\u0159\u015f\u0001\u0000\u0000\u0000\u015a\u015b"+
		"\u00055\u0000\u0000\u015b\u015c\u0006\u000e\uffff\uffff\u0000\u015c\u015d"+
		"\u00034\u001a\u0000\u015d\u015e\u0006\u000e\uffff\uffff\u0000\u015e\u0160"+
		"\u0001\u0000\u0000\u0000\u015f\u015a\u0001\u0000\u0000\u0000\u015f\u0160"+
		"\u0001\u0000\u0000\u0000\u0160\u001d\u0001\u0000\u0000\u0000\u0161\u0162"+
		"\u0005\u0014\u0000\u0000\u0162\u0178\u0006\u000f\uffff\uffff\u0000\u0163"+
		"\u0164\u0005\u0002\u0000\u0000\u0164\u0178\u0006\u000f\uffff\uffff\u0000"+
		"\u0165\u0166\u0005\u000e\u0000\u0000\u0166\u0178\u0006\u000f\uffff\uffff"+
		"\u0000\u0167\u0168\u0005\u000b\u0000\u0000\u0168\u0178\u0006\u000f\uffff"+
		"\uffff\u0000\u0169\u016a\u0005\f\u0000\u0000\u016a\u0178\u0006\u000f\uffff"+
		"\uffff\u0000\u016b\u016c\u0005\b\u0000\u0000\u016c\u0178\u0006\u000f\uffff"+
		"\uffff\u0000\u016d\u016e\u0005\u0006\u0000\u0000\u016e\u0178\u0006\u000f"+
		"\uffff\uffff\u0000\u016f\u0170\u0005\u000f\u0000\u0000\u0170\u0178\u0006"+
		"\u000f\uffff\uffff\u0000\u0171\u0172\u0005\u0013\u0000\u0000\u0172\u0178"+
		"\u0006\u000f\uffff\uffff\u0000\u0173\u0174\u0005\u0016\u0000\u0000\u0174"+
		"\u0178\u0006\u000f\uffff\uffff\u0000\u0175\u0176\u0005E\u0000\u0000\u0176"+
		"\u0178\u0006\u000f\uffff\uffff\u0000\u0177\u0161\u0001\u0000\u0000\u0000"+
		"\u0177\u0163\u0001\u0000\u0000\u0000\u0177\u0165\u0001\u0000\u0000\u0000"+
		"\u0177\u0167\u0001\u0000\u0000\u0000\u0177\u0169\u0001\u0000\u0000\u0000"+
		"\u0177\u016b\u0001\u0000\u0000\u0000\u0177\u016d\u0001\u0000\u0000\u0000"+
		"\u0177\u016f\u0001\u0000\u0000\u0000\u0177\u0171\u0001\u0000\u0000\u0000"+
		"\u0177\u0173\u0001\u0000\u0000\u0000\u0177\u0175\u0001\u0000\u0000\u0000"+
		"\u0178\u001f\u0001\u0000\u0000\u0000\u0179\u017f\u0006\u0010\uffff\uffff"+
		"\u0000\u017a\u017b\u0003\u001e\u000f\u0000\u017b\u017c\u0006\u0010\uffff"+
		"\uffff\u0000\u017c\u0180\u0001\u0000\u0000\u0000\u017d\u017e\u0005\u0003"+
		"\u0000\u0000\u017e\u0180\u0006\u0010\uffff\uffff\u0000\u017f\u017a\u0001"+
		"\u0000\u0000\u0000\u017f\u017d\u0001\u0000\u0000\u0000\u0180\u0184\u0001"+
		"\u0000\u0000\u0000\u0181\u0182\u0003 \u0010\u0000\u0182\u0183\u0006\u0010"+
		"\uffff\uffff\u0000\u0183\u0185\u0001\u0000\u0000\u0000\u0184\u0181\u0001"+
		"\u0000\u0000\u0000\u0184\u0185\u0001\u0000\u0000\u0000\u0185!\u0001\u0000"+
		"\u0000\u0000\u0186\u018a\u0006\u0011\uffff\uffff\u0000\u0187\u0188\u0003"+
		"&\u0013\u0000\u0188\u0189\u0006\u0011\uffff\uffff\u0000\u0189\u018b\u0001"+
		"\u0000\u0000\u0000\u018a\u0187\u0001\u0000\u0000\u0000\u018a\u018b\u0001"+
		"\u0000\u0000\u0000\u018b\u018c\u0001\u0000\u0000\u0000\u018c\u018d\u0003"+
		"$\u0012\u0000\u018d\u018e\u0006\u0011\uffff\uffff\u0000\u018e#\u0001\u0000"+
		"\u0000\u0000\u018f\u0190\u0006\u0012\uffff\uffff\u0000\u0190\u0191\u0005"+
		"E\u0000\u0000\u0191\u0199\u0006\u0012\uffff\uffff\u0000\u0192\u0193\u0005"+
		"\u0017\u0000\u0000\u0193\u0194\u0003\"\u0011\u0000\u0194\u0195\u0006\u0012"+
		"\uffff\uffff\u0000\u0195\u0196\u0001\u0000\u0000\u0000\u0196\u0197\u0005"+
		"\u0018\u0000\u0000\u0197\u0199\u0001\u0000\u0000\u0000\u0198\u018f\u0001"+
		"\u0000\u0000\u0000\u0198\u0192\u0001\u0000\u0000\u0000\u0199\u01b3\u0001"+
		"\u0000\u0000\u0000\u019a\u019b\n\u0002\u0000\u0000\u019b\u019c\u0006\u0012"+
		"\uffff\uffff\u0000\u019c\u01a0\u0005\u0019\u0000\u0000\u019d\u019e\u0003"+
		"\n\u0005\u0000\u019e\u019f\u0006\u0012\uffff\uffff\u0000\u019f\u01a1\u0001"+
		"\u0000\u0000\u0000\u01a0\u019d\u0001\u0000\u0000\u0000\u01a0\u01a1\u0001"+
		"\u0000\u0000\u0000\u01a1\u01a2\u0001\u0000\u0000\u0000\u01a2\u01b2\u0005"+
		"\u001a\u0000\u0000\u01a3\u01a4\n\u0001\u0000\u0000\u01a4\u01a5\u0006\u0012"+
		"\uffff\uffff\u0000\u01a5\u01ae\u0005\u0017\u0000\u0000\u01a6\u01a7\u0003"+
		"(\u0014\u0000\u01a7\u01a8\u0006\u0012\uffff\uffff\u0000\u01a8\u01af\u0001"+
		"\u0000\u0000\u0000\u01a9\u01aa\u0003,\u0016\u0000\u01aa\u01ab\u0006\u0012"+
		"\uffff\uffff\u0000\u01ab\u01ad\u0001\u0000\u0000\u0000\u01ac\u01a9\u0001"+
		"\u0000\u0000\u0000\u01ac\u01ad\u0001\u0000\u0000\u0000\u01ad\u01af\u0001"+
		"\u0000\u0000\u0000\u01ae\u01a6\u0001\u0000\u0000\u0000\u01ae\u01ac\u0001"+
		"\u0000\u0000\u0000\u01af\u01b0\u0001\u0000\u0000\u0000\u01b0\u01b2\u0005"+
		"\u0018\u0000\u0000\u01b1\u019a\u0001\u0000\u0000\u0000\u01b1\u01a3\u0001"+
		"\u0000\u0000\u0000\u01b2\u01b5\u0001\u0000\u0000\u0000\u01b3\u01b1\u0001"+
		"\u0000\u0000\u0000\u01b3\u01b4\u0001\u0000\u0000\u0000\u01b4%\u0001\u0000"+
		"\u0000\u0000\u01b5\u01b3\u0001\u0000\u0000\u0000\u01b6\u01c2\u0006\u0013"+
		"\uffff\uffff\u0000\u01b7\u01b8\u0005\'\u0000\u0000\u01b8\u01b9\u0006\u0013"+
		"\uffff\uffff\u0000\u01b9\u01c0\u0001\u0000\u0000\u0000\u01ba\u01bb\u0005"+
		"\u0003\u0000\u0000\u01bb\u01bd\u0006\u0013\uffff\uffff\u0000\u01bc\u01ba"+
		"\u0001\u0000\u0000\u0000\u01bd\u01be\u0001\u0000\u0000\u0000\u01be\u01bc"+
		"\u0001\u0000\u0000\u0000\u01be\u01bf\u0001\u0000\u0000\u0000\u01bf\u01c1"+
		"\u0001\u0000\u0000\u0000\u01c0\u01bc\u0001\u0000\u0000\u0000\u01c0\u01c1"+
		"\u0001\u0000\u0000\u0000\u01c1\u01c3\u0001\u0000\u0000\u0000\u01c2\u01b7"+
		"\u0001\u0000\u0000\u0000\u01c3\u01c4\u0001\u0000\u0000\u0000\u01c4\u01c2"+
		"\u0001\u0000\u0000\u0000\u01c4\u01c5\u0001\u0000\u0000\u0000\u01c5\'\u0001"+
		"\u0000\u0000\u0000\u01c6\u01c7\u0006\u0014\uffff\uffff\u0000\u01c7\u01c8"+
		"\u0003*\u0015\u0000\u01c8\u01c9\u0006\u0014\uffff\uffff\u0000\u01c9\u01d0"+
		"\u0001\u0000\u0000\u0000\u01ca\u01cb\u00054\u0000\u0000\u01cb\u01cc\u0003"+
		"*\u0015\u0000\u01cc\u01cd\u0006\u0014\uffff\uffff\u0000\u01cd\u01cf\u0001"+
		"\u0000\u0000\u0000\u01ce\u01ca\u0001\u0000\u0000\u0000\u01cf\u01d2\u0001"+
		"\u0000\u0000\u0000\u01d0\u01ce\u0001\u0000\u0000\u0000\u01d0\u01d1\u0001"+
		"\u0000\u0000\u0000\u01d1)\u0001\u0000\u0000\u0000\u01d2\u01d0\u0001\u0000"+
		"\u0000\u0000\u01d3\u01d4\u0003\u0016\u000b\u0000\u01d4\u01d5\u0006\u0015"+
		"\uffff\uffff\u0000\u01d5\u01de\u0001\u0000\u0000\u0000\u01d6\u01d7\u0003"+
		"\"\u0011\u0000\u01d7\u01d8\u0006\u0015\uffff\uffff\u0000\u01d8\u01df\u0001"+
		"\u0000\u0000\u0000\u01d9\u01da\u00030\u0018\u0000\u01da\u01db\u0006\u0015"+
		"\uffff\uffff\u0000\u01db\u01dd\u0001\u0000\u0000\u0000\u01dc\u01d9\u0001"+
		"\u0000\u0000\u0000\u01dc\u01dd\u0001\u0000\u0000\u0000\u01dd\u01df\u0001"+
		"\u0000\u0000\u0000\u01de\u01d6\u0001\u0000\u0000\u0000\u01de\u01dc\u0001"+
		"\u0000\u0000\u0000\u01df+\u0001\u0000\u0000\u0000\u01e0\u01e1\u0006\u0016"+
		"\uffff\uffff\u0000\u01e1\u01e2\u0005E\u0000\u0000\u01e2\u01e3\u0006\u0016"+
		"\uffff\uffff\u0000\u01e3\u01e9\u0001\u0000\u0000\u0000\u01e4\u01e5\u0005"+
		"4\u0000\u0000\u01e5\u01e6\u0005E\u0000\u0000\u01e6\u01e8\u0006\u0016\uffff"+
		"\uffff\u0000\u01e7\u01e4\u0001\u0000\u0000\u0000\u01e8\u01eb\u0001\u0000"+
		"\u0000\u0000\u01e9\u01e7\u0001\u0000\u0000\u0000\u01e9\u01ea\u0001\u0000"+
		"\u0000\u0000\u01ea-\u0001\u0000\u0000\u0000\u01eb\u01e9\u0001\u0000\u0000"+
		"\u0000\u01ec\u01ed\u0003 \u0010\u0000\u01ed\u01ee\u0006\u0017\uffff\uffff"+
		"\u0000\u01ee\u01f2\u0001\u0000\u0000\u0000\u01ef\u01f0\u00030\u0018\u0000"+
		"\u01f0\u01f1\u0006\u0017\uffff\uffff\u0000\u01f1\u01f3\u0001\u0000\u0000"+
		"\u0000\u01f2\u01ef\u0001\u0000\u0000\u0000\u01f2\u01f3\u0001\u0000\u0000"+
		"\u0000\u01f3/\u0001\u0000\u0000\u0000\u01f4\u01f5\u0003&\u0013\u0000\u01f5"+
		"\u01f6\u0006\u0018\uffff\uffff\u0000\u01f6\u01fc\u0001\u0000\u0000\u0000"+
		"\u01f7\u01f9\u0003&\u0013\u0000\u01f8\u01f7\u0001\u0000\u0000\u0000\u01f8"+
		"\u01f9\u0001\u0000\u0000\u0000\u01f9\u01fa\u0001\u0000\u0000\u0000\u01fa"+
		"\u01fc\u00032\u0019\u0000\u01fb\u01f4\u0001\u0000\u0000\u0000\u01fb\u01f8"+
		"\u0001\u0000\u0000\u0000\u01fc1\u0001\u0000\u0000\u0000\u01fd\u01fe\u0006"+
		"\u0019\uffff\uffff\u0000\u01fe\u0202\u0005\u0019\u0000\u0000\u01ff\u0200"+
		"\u0003\n\u0005\u0000\u0200\u0201\u0006\u0019\uffff\uffff\u0000\u0201\u0203"+
		"\u0001\u0000\u0000\u0000\u0202\u01ff\u0001\u0000\u0000\u0000\u0202\u0203"+
		"\u0001\u0000\u0000\u0000\u0203\u0204\u0001\u0000\u0000\u0000\u0204\u0211"+
		"\u0005\u001a\u0000\u0000\u0205\u020d\u0005\u0017\u0000\u0000\u0206\u0207"+
		"\u00030\u0018\u0000\u0207\u0208\u0006\u0019\uffff\uffff\u0000\u0208\u020e"+
		"\u0001\u0000\u0000\u0000\u0209\u020b\u0003(\u0014\u0000\u020a\u0209\u0001"+
		"\u0000\u0000\u0000\u020a\u020b\u0001\u0000\u0000\u0000\u020b\u020c\u0001"+
		"\u0000\u0000\u0000\u020c\u020e\u0006\u0019\uffff\uffff\u0000\u020d\u0206"+
		"\u0001\u0000\u0000\u0000\u020d\u020a\u0001\u0000\u0000\u0000\u020e\u020f"+
		"\u0001\u0000\u0000\u0000\u020f\u0211\u0005\u0018\u0000\u0000\u0210\u01fd"+
		"\u0001\u0000\u0000\u0000\u0210\u0205\u0001\u0000\u0000\u0000\u0211\u0226"+
		"\u0001\u0000\u0000\u0000\u0212\u0213\n\u0002\u0000\u0000\u0213\u0214\u0006"+
		"\u0019\uffff\uffff\u0000\u0214\u0218\u0005\u0019\u0000\u0000\u0215\u0216"+
		"\u0003\n\u0005\u0000\u0216\u0217\u0006\u0019\uffff\uffff\u0000\u0217\u0219"+
		"\u0001\u0000\u0000\u0000\u0218\u0215\u0001\u0000\u0000\u0000\u0218\u0219"+
		"\u0001\u0000\u0000\u0000\u0219\u021a\u0001\u0000\u0000\u0000\u021a\u0225"+
		"\u0005\u001a\u0000\u0000\u021b\u021c\n\u0001\u0000\u0000\u021c\u021d\u0006"+
		"\u0019\uffff\uffff\u0000\u021d\u021f\u0005\u0017\u0000\u0000\u021e\u0220"+
		"\u0003(\u0014\u0000\u021f\u021e\u0001\u0000\u0000\u0000\u021f\u0220\u0001"+
		"\u0000\u0000\u0000\u0220\u0221\u0001\u0000\u0000\u0000\u0221\u0222\u0006"+
		"\u0019\uffff\uffff\u0000\u0222\u0223\u0001\u0000\u0000\u0000\u0223\u0225"+
		"\u0005\u0018\u0000\u0000\u0224\u0212\u0001\u0000\u0000\u0000\u0224\u021b"+
		"\u0001\u0000\u0000\u0000\u0225\u0228\u0001\u0000\u0000\u0000\u0226\u0224"+
		"\u0001\u0000\u0000\u0000\u0226\u0227\u0001\u0000\u0000\u0000\u02273\u0001"+
		"\u0000\u0000\u0000\u0228\u0226\u0001\u0000\u0000\u0000\u0229\u022a\u0003"+
		"\n\u0005\u0000\u022a\u022b\u0006\u001a\uffff\uffff\u0000\u022b\u0236\u0001"+
		"\u0000\u0000\u0000\u022c\u022d\u0005\u001b\u0000\u0000\u022d\u022e\u0003"+
		"6\u001b\u0000\u022e\u022f\u0006\u001a\uffff\uffff\u0000\u022f\u0231\u0001"+
		"\u0000\u0000\u0000\u0230\u0232\u00054\u0000\u0000\u0231\u0230\u0001\u0000"+
		"\u0000\u0000\u0231\u0232\u0001\u0000\u0000\u0000\u0232\u0233\u0001\u0000"+
		"\u0000\u0000\u0233\u0234\u0005\u001c\u0000\u0000\u0234\u0236\u0001\u0000"+
		"\u0000\u0000\u0235\u0229\u0001\u0000\u0000\u0000\u0235\u022c\u0001\u0000"+
		"\u0000\u0000\u02365\u0001\u0000\u0000\u0000\u0237\u023b\u0006\u001b\uffff"+
		"\uffff\u0000\u0238\u0239\u00038\u001c\u0000\u0239\u023a\u0006\u001b\uffff"+
		"\uffff\u0000\u023a\u023c\u0001\u0000\u0000\u0000\u023b\u0238\u0001\u0000"+
		"\u0000\u0000\u023b\u023c\u0001\u0000\u0000\u0000\u023c\u023d\u0001\u0000"+
		"\u0000\u0000\u023d\u023e\u00034\u001a\u0000\u023e\u023f\u0006\u001b\uffff"+
		"\uffff\u0000\u023f\u024b\u0001\u0000\u0000\u0000\u0240\u0244\u00054\u0000"+
		"\u0000\u0241\u0242\u00038\u001c\u0000\u0242\u0243\u0006\u001b\uffff\uffff"+
		"\u0000\u0243\u0245\u0001\u0000\u0000\u0000\u0244\u0241\u0001\u0000\u0000"+
		"\u0000\u0244\u0245\u0001\u0000\u0000\u0000\u0245\u0246\u0001\u0000\u0000"+
		"\u0000\u0246\u0247\u00034\u001a\u0000\u0247\u0248\u0006\u001b\uffff\uffff"+
		"\u0000\u0248\u024a\u0001\u0000\u0000\u0000\u0249\u0240\u0001\u0000\u0000"+
		"\u0000\u024a\u024d\u0001\u0000\u0000\u0000\u024b\u0249\u0001\u0000\u0000"+
		"\u0000\u024b\u024c\u0001\u0000\u0000\u0000\u024c7\u0001\u0000\u0000\u0000"+
		"\u024d\u024b\u0001\u0000\u0000\u0000\u024e\u0252\u0006\u001c\uffff\uffff"+
		"\u0000\u024f\u0250\u0003:\u001d\u0000\u0250\u0251\u0006\u001c\uffff\uffff"+
		"\u0000\u0251\u0253\u0001\u0000\u0000\u0000\u0252\u024f\u0001\u0000\u0000"+
		"\u0000\u0253\u0254\u0001\u0000\u0000\u0000\u0254\u0252\u0001\u0000\u0000"+
		"\u0000\u0254\u0255\u0001\u0000\u0000\u0000\u0255\u0256\u0001\u0000\u0000"+
		"\u0000\u0256\u0257\u00055\u0000\u0000\u02579\u0001\u0000\u0000\u0000\u0258"+
		"\u0259\u0005\u0019\u0000\u0000\u0259\u025a\u0003\n\u0005\u0000\u025a\u025b"+
		"\u0006\u001d\uffff\uffff\u0000\u025b\u025c\u0001\u0000\u0000\u0000\u025c"+
		"\u025d\u0005\u001a\u0000\u0000\u025d\u0262\u0001\u0000\u0000\u0000\u025e"+
		"\u025f\u0005C\u0000\u0000\u025f\u0260\u0005E\u0000\u0000\u0260\u0262\u0006"+
		"\u001d\uffff\uffff\u0000\u0261\u0258\u0001\u0000\u0000\u0000\u0261\u025e"+
		"\u0001\u0000\u0000\u0000\u0262;\u0001\u0000\u0000\u0000\u0263\u0264\u0003"+
		"B!\u0000\u0264\u0265\u0006\u001e\uffff\uffff\u0000\u0265\u0270\u0001\u0000"+
		"\u0000\u0000\u0266\u0267\u0003D\"\u0000\u0267\u0268\u0006\u001e\uffff"+
		"\uffff\u0000\u0268\u0270\u0001\u0000\u0000\u0000\u0269\u026a\u0003F#\u0000"+
		"\u026a\u026b\u0006\u001e\uffff\uffff\u0000\u026b\u0270\u0001\u0000\u0000"+
		"\u0000\u026c\u026d\u0003N\'\u0000\u026d\u026e\u0006\u001e\uffff\uffff"+
		"\u0000\u026e\u0270\u0001\u0000\u0000\u0000\u026f\u0263\u0001\u0000\u0000"+
		"\u0000\u026f\u0266\u0001\u0000\u0000\u0000\u026f\u0269\u0001\u0000\u0000"+
		"\u0000\u026f\u026c\u0001\u0000\u0000\u0000\u0270=\u0001\u0000\u0000\u0000"+
		"\u0271\u0272\u0006\u001f\uffff\uffff\u0000\u0272\u0273\u00052\u0000\u0000"+
		"\u0273\u0275\u0006\u001f\uffff\uffff\u0000\u0274\u0276\u0005L\u0000\u0000"+
		"\u0275\u0274\u0001\u0000\u0000\u0000\u0276\u0277\u0001\u0000\u0000\u0000"+
		"\u0277\u0275\u0001\u0000\u0000\u0000\u0277\u0278\u0001\u0000\u0000\u0000"+
		"\u0278\u0282\u0001\u0000\u0000\u0000\u0279\u027a\u0005J\u0000\u0000\u027a"+
		"\u027b\u0006\u001f\uffff\uffff\u0000\u027b\u027c\u0003@ \u0000\u027c\u027d"+
		"\u0006\u001f\uffff\uffff\u0000\u027d\u027f\u0001\u0000\u0000\u0000\u027e"+
		"\u0279\u0001\u0000\u0000\u0000\u027f\u0280\u0001\u0000\u0000\u0000\u0280"+
		"\u027e\u0001\u0000\u0000\u0000\u0280\u0281\u0001\u0000\u0000\u0000\u0281"+
		"\u0283\u0001\u0000\u0000\u0000\u0282\u027e\u0001\u0000\u0000\u0000\u0282"+
		"\u0283\u0001\u0000\u0000\u0000\u0283?\u0001\u0000\u0000\u0000\u0284\u0285"+
		"\u0003<\u001e\u0000\u0285\u0286\u0006 \uffff\uffff\u0000\u0286\u028b\u0001"+
		"\u0000\u0000\u0000\u0287\u0288\u0003\u0014\n\u0000\u0288\u0289\u0006 "+
		"\uffff\uffff\u0000\u0289\u028b\u0001\u0000\u0000\u0000\u028a\u0284\u0001"+
		"\u0000\u0000\u0000\u028a\u0287\u0001\u0000\u0000\u0000\u028bA\u0001\u0000"+
		"\u0000\u0000\u028c\u0290\u0006!\uffff\uffff\u0000\u028d\u028e\u0003\n"+
		"\u0005\u0000\u028e\u028f\u0006!\uffff\uffff\u0000\u028f\u0291\u0001\u0000"+
		"\u0000\u0000\u0290\u028d\u0001\u0000\u0000\u0000\u0290\u0291\u0001\u0000"+
		"\u0000\u0000\u0291\u0292\u0001\u0000\u0000\u0000\u0292\u0293\u0005L\u0000"+
		"\u0000\u0293\u0297\u0006!\uffff\uffff\u0000\u0294\u0296\u0005L\u0000\u0000"+
		"\u0295\u0294\u0001\u0000\u0000\u0000\u0296\u0299\u0001\u0000\u0000\u0000"+
		"\u0297\u0295\u0001\u0000\u0000\u0000\u0297\u0298\u0001\u0000\u0000\u0000"+
		"\u0298C\u0001\u0000\u0000\u0000\u0299\u0297\u0001\u0000\u0000\u0000\u029a"+
		"\u029d\u0006\"\uffff\uffff\u0000\u029b\u029c\u0005\u0007\u0000\u0000\u029c"+
		"\u029e\u0006\"\uffff\uffff\u0000\u029d\u029b\u0001\u0000\u0000\u0000\u029d"+
		"\u029e\u0001\u0000\u0000\u0000\u029e\u029f\u0001\u0000\u0000\u0000\u029f"+
		"\u02a0\u0005\n\u0000\u0000\u02a0\u02a1\u0006\"\uffff\uffff\u0000\u02a1"+
		"\u02a2\u0001\u0000\u0000\u0000\u02a2\u02a3\u0005\u0017\u0000\u0000\u02a3"+
		"\u02a4\u0003\n\u0005\u0000\u02a4\u02a5\u0006\"\uffff\uffff\u0000\u02a5"+
		"\u02a6\u0001\u0000\u0000\u0000\u02a6\u02a7\u0005\u0018\u0000\u0000\u02a7"+
		"\u02a8\u00052\u0000\u0000\u02a8\u02a9\u0005L\u0000\u0000\u02a9\u02b1\u0001"+
		"\u0000\u0000\u0000\u02aa\u02ab\u0006\"\uffff\uffff\u0000\u02ab\u02ac\u0005"+
		"\u0007\u0000\u0000\u02ac\u02ad\u0006\"\uffff\uffff\u0000\u02ad\u02ae\u0001"+
		"\u0000\u0000\u0000\u02ae\u02af\u00052\u0000\u0000\u02af\u02b1\u0005L\u0000"+
		"\u0000\u02b0\u029a\u0001\u0000\u0000\u0000\u02b0\u02aa\u0001\u0000\u0000"+
		"\u0000\u02b1E\u0001\u0000\u0000\u0000\u02b2\u02b3\u0005\u0015\u0000\u0000"+
		"\u02b3\u02b4\u0005\u0017\u0000\u0000\u02b4\u02b5\u0003\n\u0005\u0000\u02b5"+
		"\u02b6\u0006#\uffff\uffff\u0000\u02b6\u02b7\u0001\u0000\u0000\u0000\u02b7"+
		"\u02b8\u0005\u0018\u0000\u0000\u02b8\u02ba\u00052\u0000\u0000\u02b9\u02bb"+
		"\u0005L\u0000\u0000\u02ba\u02b9\u0001\u0000\u0000\u0000\u02bb\u02bc\u0001"+
		"\u0000\u0000\u0000\u02bc\u02ba\u0001\u0000\u0000\u0000\u02bc\u02bd\u0001"+
		"\u0000\u0000\u0000\u02bd\u02d8\u0001\u0000\u0000\u0000\u02be\u02bf\u0005"+
		"\u0005\u0000\u0000\u02bf\u02c0\u0003<\u001e\u0000\u02c0\u02c1\u0006#\uffff"+
		"\uffff\u0000\u02c1\u02c2\u0001\u0000\u0000\u0000\u02c2\u02c3\u0005\u0015"+
		"\u0000\u0000\u02c3\u02c4\u0005\u0017\u0000\u0000\u02c4\u02c5\u0003\n\u0005"+
		"\u0000\u02c5\u02c6\u0006#\uffff\uffff\u0000\u02c6\u02c7\u0001\u0000\u0000"+
		"\u0000\u02c7\u02c8\u0005\u0018\u0000\u0000\u02c8\u02c9\u00053\u0000\u0000"+
		"\u02c9\u02ca\u0006#\uffff\uffff\u0000\u02ca\u02d8\u0001\u0000\u0000\u0000"+
		"\u02cb\u02cc\u0005\t\u0000\u0000\u02cc\u02cd\u0005\u0017\u0000\u0000\u02cd"+
		"\u02ce\u0003H$\u0000\u02ce\u02cf\u0006#\uffff\uffff\u0000\u02cf\u02d0"+
		"\u0001\u0000\u0000\u0000\u02d0\u02d1\u0005\u0018\u0000\u0000\u02d1\u02d3"+
		"\u00052\u0000\u0000\u02d2\u02d4\u0005L\u0000\u0000\u02d3\u02d2\u0001\u0000"+
		"\u0000\u0000\u02d4\u02d5\u0001\u0000\u0000\u0000\u02d5\u02d3\u0001\u0000"+
		"\u0000\u0000\u02d5\u02d6\u0001\u0000\u0000\u0000\u02d6\u02d8\u0001\u0000"+
		"\u0000\u0000\u02d7\u02b2\u0001\u0000\u0000\u0000\u02d7\u02be\u0001\u0000"+
		"\u0000\u0000\u02d7\u02cb\u0001\u0000\u0000\u0000\u02d8G\u0001\u0000\u0000"+
		"\u0000\u02d9\u02e2\u0006$\uffff\uffff\u0000\u02da\u02db\u0003J%\u0000"+
		"\u02db\u02dc\u0006$\uffff\uffff\u0000\u02dc\u02e3\u0001\u0000\u0000\u0000"+
		"\u02dd\u02de\u0003\n\u0005\u0000\u02de\u02df\u0006$\uffff\uffff\u0000"+
		"\u02df\u02e1\u0001\u0000\u0000\u0000\u02e0\u02dd\u0001\u0000\u0000\u0000"+
		"\u02e0\u02e1\u0001\u0000\u0000\u0000\u02e1\u02e3\u0001\u0000\u0000\u0000"+
		"\u02e2\u02da\u0001\u0000\u0000\u0000\u02e2\u02e0\u0001\u0000\u0000\u0000"+
		"\u02e3\u02e4\u0001\u0000\u0000\u0000\u02e4\u02e8\u00053\u0000\u0000\u02e5"+
		"\u02e6\u0003L&\u0000\u02e6\u02e7\u0006$\uffff\uffff\u0000\u02e7\u02e9"+
		"\u0001\u0000\u0000\u0000\u02e8\u02e5\u0001\u0000\u0000\u0000\u02e8\u02e9"+
		"\u0001\u0000\u0000\u0000\u02e9\u02ea\u0001\u0000\u0000\u0000\u02ea\u02ee"+
		"\u00053\u0000\u0000\u02eb\u02ec\u0003L&\u0000\u02ec\u02ed\u0006$\uffff"+
		"\uffff\u0000\u02ed\u02ef\u0001\u0000\u0000\u0000\u02ee\u02eb\u0001\u0000"+
		"\u0000\u0000\u02ee\u02ef\u0001\u0000\u0000\u0000\u02efI\u0001\u0000\u0000"+
		"\u0000\u02f0\u02f1\u0003\u0016\u000b\u0000\u02f1\u02f2\u0006%\uffff\uffff"+
		"\u0000\u02f2\u02f6\u0001\u0000\u0000\u0000\u02f3\u02f4\u0003\u001a\r\u0000"+
		"\u02f4\u02f5\u0006%\uffff\uffff\u0000\u02f5\u02f7\u0001\u0000\u0000\u0000"+
		"\u02f6\u02f3\u0001\u0000\u0000\u0000\u02f6\u02f7\u0001\u0000\u0000\u0000"+
		"\u02f7K\u0001\u0000\u0000\u0000\u02f8\u02f9\u0006&\uffff\uffff\u0000\u02f9"+
		"\u02fa\u0003\n\u0005\u0000\u02fa\u02fb\u0006&\uffff\uffff\u0000\u02fb"+
		"\u0302\u0001\u0000\u0000\u0000\u02fc\u02fd\u00054\u0000\u0000\u02fd\u02fe"+
		"\u0003\n\u0005\u0000\u02fe\u02ff\u0006&\uffff\uffff\u0000\u02ff\u0301"+
		"\u0001\u0000\u0000\u0000\u0300\u02fc\u0001\u0000\u0000\u0000\u0301\u0304"+
		"\u0001\u0000\u0000\u0000\u0302\u0300\u0001\u0000\u0000\u0000\u0302\u0303"+
		"\u0001\u0000\u0000\u0000\u0303M\u0001\u0000\u0000\u0000\u0304\u0302\u0001"+
		"\u0000\u0000\u0000\u0305\u0306\u0005\u0004\u0000\u0000\u0306\u0312\u0006"+
		"\'\uffff\uffff\u0000\u0307\u0308\u0005\u0001\u0000\u0000\u0308\u0312\u0006"+
		"\'\uffff\uffff\u0000\u0309\u030a\u0005\r\u0000\u0000\u030a\u030b\u0006"+
		"\'\uffff\uffff\u0000\u030b\u030f\u0001\u0000\u0000\u0000\u030c\u030d\u0003"+
		"\n\u0005\u0000\u030d\u030e\u0006\'\uffff\uffff\u0000\u030e\u0310\u0001"+
		"\u0000\u0000\u0000\u030f\u030c\u0001\u0000\u0000\u0000\u030f\u0310\u0001"+
		"\u0000\u0000\u0000\u0310\u0312\u0001\u0000\u0000\u0000\u0311\u0305\u0001"+
		"\u0000\u0000\u0000\u0311\u0307\u0001\u0000\u0000\u0000\u0311\u0309\u0001"+
		"\u0000\u0000\u0000\u0312\u0313\u0001\u0000\u0000\u0000\u0313\u0314\u0005"+
		"L\u0000\u0000\u0314\u0315\u0006\'\uffff\uffff\u0000\u0315\u0319\u0001"+
		"\u0000\u0000\u0000\u0316\u0318\u0005L\u0000\u0000\u0317\u0316\u0001\u0000"+
		"\u0000\u0000\u0318\u031b\u0001\u0000\u0000\u0000\u0319\u0317\u0001\u0000"+
		"\u0000\u0000\u0319\u031a\u0001\u0000\u0000\u0000\u031aO\u0001\u0000\u0000"+
		"\u0000\u031b\u0319\u0001\u0000\u0000\u0000RTZdlrz\u0083\u008b\u0096\u00a3"+
		"\u00ad\u00b8\u00c5\u00d4\u00dc\u00fb\u0102\u0104\u010f\u0120\u012c\u0133"+
		"\u013c\u0145\u0153\u015f\u0177\u017f\u0184\u018a\u0198\u01a0\u01ac\u01ae"+
		"\u01b1\u01b3\u01be\u01c0\u01c4\u01d0\u01dc\u01de\u01e9\u01f2\u01f8\u01fb"+
		"\u0202\u020a\u020d\u0210\u0218\u021f\u0224\u0226\u0231\u0235\u023b\u0244"+
		"\u024b\u0254\u0261\u026f\u0277\u0280\u0282\u028a\u0290\u0297\u029d\u02b0"+
		"\u02bc\u02d5\u02d7\u02e0\u02e2\u02e8\u02ee\u02f6\u0302\u030f\u0311\u0319";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}