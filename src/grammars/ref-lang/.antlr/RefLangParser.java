// Generated from c:/elan-language/LanguageAndIDE/src/grammars/ref-lang/RefLang.g4 by ANTLR 4.13.1
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue"})
public class RefLangParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.1", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		CLASS=1, ELIF=2, ELSE=3, ENUM=4, FOR=5, IF=6, IN=7, LAMBDA=8, MAIN=9, 
		RETURN=10, TRY=11, WHILE=12, IF_=13, ABSTRACT=14, ASSERT=15, ASSIGN=16, 
		BE=17, CALL=18, CATCH=19, CONSTANT=20, CONSTRUCTOR=21, COPY=22, DIV=23, 
		END=24, EVALUATES=25, FROM=26, FUNCTION=27, INHERITS=28, LET=29, NEW=30, 
		OF=31, PRIVATE=32, PROCEDURE=33, PROPERTY=34, RETURNS=35, SET=36, STEP=37, 
		TEST=38, THEN=39, THROW=40, TO=41, VARIABLE=42, ABSTRACT_METHOD=43, ASSERT_EQUAL=44, 
		AS=45, DEF=46, EXCEPT=47, INIT=48, NONE=49, PASS=50, RAISE=51, TESTCASE=52, 
		TUPLE=53, INT_NAME=54, FLOAT_NAME=55, BOOL_NAME=56, STRING_NAME=57, LIST_NAME=58, 
		DICT_NAME=59, FUNC_NAME=60, TRUE=61, FALSE=62, AND=63, OR=64, NOT=65, 
		EQUAL=66, NOT_EQUAL=67, MOD=68, ARROW=69, POWER=70, BINARY_PREFIX=71, 
		HEX_PREFIX=72, THIS_INSTANCE=73, SINGLE_EQUALS=74, OPEN_BRACE=75, CLOSE_BRACE=76, 
		OPEN_SQ_BRACKET=77, CLOSE_SQ_BRACKET=78, OPEN_BRACKET=79, CLOSE_BRACKET=80, 
		DOT=81, COMMA=82, COLON=83, PLUS=84, MINUS=85, MULT=86, DIVIDE=87, LT=88, 
		GT=89, LE=90, GE=91, DOUBLE_QUOTES=92, WS=93, NL=94, NAME_STARTING_UNDERSCORE=95, 
		NAME_STARTING_TEST_=96, NAME_STARTING_LC=97, NAME_ALL_CAPS=98, NAME_STARTING_UC=99, 
		LITERAL_BINARY=100, LITERAL_HEX=101, LITERAL_INTEGER=102, LITERAL_FLOAT=103, 
		START_INTERPOLATED_STRING=104, LITERAL_STRING=105, WHITESPACES=106, TEXT=107, 
		GHOSTED=108, FUNCTION_ANNOTATION=109, PROCECDURE_ANNOTATION=110, CONSTANT_ANNOTATION=111, 
		ENUM_ANNOTATION=112, CONCRETE_CLASS_ANNOTATION=113, ABSTRACT_CLASS_ANNOTATION=114, 
		VARIABLE_ANNOTATION=115, ASSIGNMENT_ANNOTATION=116, INPUT_ANNOTATION=117, 
		CALL_ANNOTATION=118, LET_ANNOTATION=119, ELSE_IF_ANNOTATION=120, PROPERTY_ANNOTATION=121, 
		FUNCTION_METHOD_ANNOTATION=122, PROCEDURE_METHOD_ANNOTATION=123, COMMENT=124, 
		Grapheme=125, EscapedLeftBrace=126, EscapedDoubleQuotes=127;
	public static final int
		RULE_file = 0, RULE_pasteableGlobals = 1, RULE_global = 2, RULE_main = 3, 
		RULE_function = 4, RULE_test = 5, RULE_testStatement = 6, RULE_procedure = 7, 
		RULE_constant = 8, RULE_enum = 9, RULE_concreteClass = 10, RULE_concreteClassMember = 11, 
		RULE_abstractClass = 12, RULE_abstractClassMember = 13, RULE_comment = 14, 
		RULE_commentText = 15, RULE_pasteableStatements = 16, RULE_selectableStatement = 17, 
		RULE_ordinaryStatement = 18, RULE_variableDefinition = 19, RULE_assignment = 20, 
		RULE_ifStatement = 21, RULE_thenClause = 22, RULE_elseIfClause = 23, RULE_elseClause = 24, 
		RULE_whileLoop = 25, RULE_forLoop = 26, RULE_procedureCall = 27, RULE_tryStatement = 28, 
		RULE_tryClause = 29, RULE_catchClause = 30, RULE_throwStatement = 31, 
		RULE_errorMessage = 32, RULE_assert = 33, RULE_returnStatement = 34, RULE_pasteableMembers = 35, 
		RULE_selectableMember = 36, RULE_constructorMember = 37, RULE_property = 38, 
		RULE_functionMethod = 39, RULE_procedureMethod = 40, RULE_abstractFunction = 41, 
		RULE_abstractProcedure = 42, RULE_standardName = 43, RULE_identifierDef = 44, 
		RULE_identifierUse = 45, RULE_assignable = 46, RULE_enumMemberDef = 47, 
		RULE_methodName = 48, RULE_testName = 49, RULE_typeName = 50, RULE_constantValue = 51, 
		RULE_argList = 52, RULE_argument = 53, RULE_paramList = 54, RULE_identifierList = 55, 
		RULE_expressionList = 56, RULE_type = 57, RULE_assertActual = 58, RULE_assertExpected = 59, 
		RULE_litValue = 60, RULE_litBoolean = 61, RULE_litInt = 62, RULE_litFloat = 63, 
		RULE_litString = 64, RULE_interpolatedString = 65, RULE_segment = 66, 
		RULE_interpolatedStringText = 67, RULE_interpolatedStringExpression = 68, 
		RULE_enumMemberUse = 69, RULE_index = 70, RULE_expression = 71, RULE_term = 72, 
		RULE_chainable = 73, RULE_thisInstance = 74, RULE_bracketedExpression = 75, 
		RULE_unaryExpression = 76, RULE_negateNumeric = 77, RULE_negateLogical = 78, 
		RULE_binaryExpression = 79, RULE_list = 80, RULE_tuple = 81, RULE_dictionary = 82, 
		RULE_kvpList = 83, RULE_kvp = 84, RULE_methodCall = 85, RULE_binaryOperator = 86, 
		RULE_newInstance = 87, RULE_paramDef = 88, RULE_typeGeneric = 89, RULE_typeFunc = 90, 
		RULE_typeTuple = 91, RULE_lambda = 92;
	private static String[] makeRuleNames() {
		return new String[] {
			"file", "pasteableGlobals", "global", "main", "function", "test", "testStatement", 
			"procedure", "constant", "enum", "concreteClass", "concreteClassMember", 
			"abstractClass", "abstractClassMember", "comment", "commentText", "pasteableStatements", 
			"selectableStatement", "ordinaryStatement", "variableDefinition", "assignment", 
			"ifStatement", "thenClause", "elseIfClause", "elseClause", "whileLoop", 
			"forLoop", "procedureCall", "tryStatement", "tryClause", "catchClause", 
			"throwStatement", "errorMessage", "assert", "returnStatement", "pasteableMembers", 
			"selectableMember", "constructorMember", "property", "functionMethod", 
			"procedureMethod", "abstractFunction", "abstractProcedure", "standardName", 
			"identifierDef", "identifierUse", "assignable", "enumMemberDef", "methodName", 
			"testName", "typeName", "constantValue", "argList", "argument", "paramList", 
			"identifierList", "expressionList", "type", "assertActual", "assertExpected", 
			"litValue", "litBoolean", "litInt", "litFloat", "litString", "interpolatedString", 
			"segment", "interpolatedStringText", "interpolatedStringExpression", 
			"enumMemberUse", "index", "expression", "term", "chainable", "thisInstance", 
			"bracketedExpression", "unaryExpression", "negateNumeric", "negateLogical", 
			"binaryExpression", "list", "tuple", "dictionary", "kvpList", "kvp", 
			"methodCall", "binaryOperator", "newInstance", "paramDef", "typeGeneric", 
			"typeFunc", "typeTuple", "lambda"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'class'", "'elif'", "'else'", "'enum'", "'for'", "'if'", "'in'", 
			"'lambda'", "'main'", "'return'", "'try'", "'while'", "'if_'", "'abstract'", 
			"'assert'", "'assign'", "'be'", "'call'", "'catch'", "'constant'", "'constructor'", 
			"'copy'", "'div'", "'end'", "'evaluates'", "'from'", "'function'", "'inherits'", 
			"'let'", "'new'", "'of'", "'private'", "'procedure'", "'property'", "'returns'", 
			"'set'", "'step'", "'test'", "'then'", "'throw'", "'to'", "'variable'", 
			"'@abstractmethod'", "'assertEqual'", "'as'", "'def'", "'except'", "'__init__'", 
			"'None'", "'pass'", "'raise'", "'unittest.TestCase'", "'tuple'", "'Int'", 
			"'Float'", "'Boolean'", "'String'", "'List'", "'Dictionary'", "'Func'", 
			"'true'", "'false'", "'and'", "'or'", "'not'", "'is'", "'isnt'", "'mod'", 
			"'=>'", "'^'", "'0b'", "'0x'", "'this'", "'='", "'{'", null, "'['", "']'", 
			"'('", "')'", "'.'", "','", "':'", "'+'", "'-'", "'*'", "'/'", "'<'", 
			"'>'", "'<='", "'>='", null, null, null, null, null, null, null, null, 
			null, null, null, null, "'$\"'", null, null, null, "'[ghosted]'", "'# function'", 
			"'# procedure'", "'# constant'", "'# enum'", "'# concrete class'", "'# abstract class'", 
			"'# variable definition'", "'# assignment'", "'# input statement'", "'# procedure call'", 
			"'# let'", "'# else if'", "'# property'", "'# function method'", "'# procedure method'", 
			null, null, "'\\{'", "'\\\"'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "CLASS", "ELIF", "ELSE", "ENUM", "FOR", "IF", "IN", "LAMBDA", "MAIN", 
			"RETURN", "TRY", "WHILE", "IF_", "ABSTRACT", "ASSERT", "ASSIGN", "BE", 
			"CALL", "CATCH", "CONSTANT", "CONSTRUCTOR", "COPY", "DIV", "END", "EVALUATES", 
			"FROM", "FUNCTION", "INHERITS", "LET", "NEW", "OF", "PRIVATE", "PROCEDURE", 
			"PROPERTY", "RETURNS", "SET", "STEP", "TEST", "THEN", "THROW", "TO", 
			"VARIABLE", "ABSTRACT_METHOD", "ASSERT_EQUAL", "AS", "DEF", "EXCEPT", 
			"INIT", "NONE", "PASS", "RAISE", "TESTCASE", "TUPLE", "INT_NAME", "FLOAT_NAME", 
			"BOOL_NAME", "STRING_NAME", "LIST_NAME", "DICT_NAME", "FUNC_NAME", "TRUE", 
			"FALSE", "AND", "OR", "NOT", "EQUAL", "NOT_EQUAL", "MOD", "ARROW", "POWER", 
			"BINARY_PREFIX", "HEX_PREFIX", "THIS_INSTANCE", "SINGLE_EQUALS", "OPEN_BRACE", 
			"CLOSE_BRACE", "OPEN_SQ_BRACKET", "CLOSE_SQ_BRACKET", "OPEN_BRACKET", 
			"CLOSE_BRACKET", "DOT", "COMMA", "COLON", "PLUS", "MINUS", "MULT", "DIVIDE", 
			"LT", "GT", "LE", "GE", "DOUBLE_QUOTES", "WS", "NL", "NAME_STARTING_UNDERSCORE", 
			"NAME_STARTING_TEST_", "NAME_STARTING_LC", "NAME_ALL_CAPS", "NAME_STARTING_UC", 
			"LITERAL_BINARY", "LITERAL_HEX", "LITERAL_INTEGER", "LITERAL_FLOAT", 
			"START_INTERPOLATED_STRING", "LITERAL_STRING", "WHITESPACES", "TEXT", 
			"GHOSTED", "FUNCTION_ANNOTATION", "PROCECDURE_ANNOTATION", "CONSTANT_ANNOTATION", 
			"ENUM_ANNOTATION", "CONCRETE_CLASS_ANNOTATION", "ABSTRACT_CLASS_ANNOTATION", 
			"VARIABLE_ANNOTATION", "ASSIGNMENT_ANNOTATION", "INPUT_ANNOTATION", "CALL_ANNOTATION", 
			"LET_ANNOTATION", "ELSE_IF_ANNOTATION", "PROPERTY_ANNOTATION", "FUNCTION_METHOD_ANNOTATION", 
			"PROCEDURE_METHOD_ANNOTATION", "COMMENT", "Grapheme", "EscapedLeftBrace", 
			"EscapedDoubleQuotes"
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
	public String getGrammarFileName() { return "RefLang.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public RefLangParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FileContext extends ParserRuleContext {
		public TerminalNode EOF() { return getToken(RefLangParser.EOF, 0); }
		public List<GlobalContext> global() {
			return getRuleContexts(GlobalContext.class);
		}
		public GlobalContext global(int i) {
			return getRuleContext(GlobalContext.class,i);
		}
		public List<TerminalNode> NL() { return getTokens(RefLangParser.NL); }
		public TerminalNode NL(int i) {
			return getToken(RefLangParser.NL, i);
		}
		public FileContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_file; }
	}

	public final FileContext file() throws RecognitionException {
		FileContext _localctx = new FileContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_file);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(189);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 283603124754L) != 0) || _la==GHOSTED || _la==COMMENT) {
				{
				{
				setState(186);
				global();
				}
				}
				setState(191);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(195);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==NL) {
				{
				{
				setState(192);
				match(NL);
				}
				}
				setState(197);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(198);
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
	public static class PasteableGlobalsContext extends ParserRuleContext {
		public List<GlobalContext> global() {
			return getRuleContexts(GlobalContext.class);
		}
		public GlobalContext global(int i) {
			return getRuleContext(GlobalContext.class,i);
		}
		public PasteableGlobalsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_pasteableGlobals; }
	}

	public final PasteableGlobalsContext pasteableGlobals() throws RecognitionException {
		PasteableGlobalsContext _localctx = new PasteableGlobalsContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_pasteableGlobals);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(201); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(200);
				global();
				}
				}
				setState(203); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & 283603124754L) != 0) || _la==GHOSTED || _la==COMMENT );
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
	public static class GlobalContext extends ParserRuleContext {
		public MainContext main() {
			return getRuleContext(MainContext.class,0);
		}
		public FunctionContext function() {
			return getRuleContext(FunctionContext.class,0);
		}
		public TestContext test() {
			return getRuleContext(TestContext.class,0);
		}
		public ProcedureContext procedure() {
			return getRuleContext(ProcedureContext.class,0);
		}
		public ConstantContext constant() {
			return getRuleContext(ConstantContext.class,0);
		}
		public EnumContext enum_() {
			return getRuleContext(EnumContext.class,0);
		}
		public ConcreteClassContext concreteClass() {
			return getRuleContext(ConcreteClassContext.class,0);
		}
		public AbstractClassContext abstractClass() {
			return getRuleContext(AbstractClassContext.class,0);
		}
		public CommentContext comment() {
			return getRuleContext(CommentContext.class,0);
		}
		public GlobalContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_global; }
	}

	public final GlobalContext global() throws RecognitionException {
		GlobalContext _localctx = new GlobalContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_global);
		try {
			setState(214);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,3,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(205);
				main();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(206);
				function();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(207);
				test();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(208);
				procedure();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(209);
				constant();
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(210);
				enum_();
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(211);
				concreteClass();
				}
				break;
			case 8:
				enterOuterAlt(_localctx, 8);
				{
				setState(212);
				abstractClass();
				}
				break;
			case 9:
				enterOuterAlt(_localctx, 9);
				{
				setState(213);
				comment();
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
	public static class MainContext extends ParserRuleContext {
		public List<TerminalNode> MAIN() { return getTokens(RefLangParser.MAIN); }
		public TerminalNode MAIN(int i) {
			return getToken(RefLangParser.MAIN, i);
		}
		public List<TerminalNode> NL() { return getTokens(RefLangParser.NL); }
		public TerminalNode NL(int i) {
			return getToken(RefLangParser.NL, i);
		}
		public TerminalNode END() { return getToken(RefLangParser.END, 0); }
		public TerminalNode GHOSTED() { return getToken(RefLangParser.GHOSTED, 0); }
		public List<OrdinaryStatementContext> ordinaryStatement() {
			return getRuleContexts(OrdinaryStatementContext.class);
		}
		public OrdinaryStatementContext ordinaryStatement(int i) {
			return getRuleContext(OrdinaryStatementContext.class,i);
		}
		public MainContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_main; }
	}

	public final MainContext main() throws RecognitionException {
		MainContext _localctx = new MainContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_main);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(217);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED) {
				{
				setState(216);
				match(GHOSTED);
				}
			}

			setState(219);
			match(MAIN);
			setState(220);
			match(NL);
			setState(224);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 5497558472800L) != 0) || _la==GHOSTED || _la==COMMENT) {
				{
				{
				setState(221);
				ordinaryStatement();
				}
				}
				setState(226);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(227);
			match(END);
			setState(228);
			match(MAIN);
			setState(229);
			match(NL);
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
	public static class FunctionContext extends ParserRuleContext {
		public List<TerminalNode> FUNCTION() { return getTokens(RefLangParser.FUNCTION); }
		public TerminalNode FUNCTION(int i) {
			return getToken(RefLangParser.FUNCTION, i);
		}
		public MethodNameContext methodName() {
			return getRuleContext(MethodNameContext.class,0);
		}
		public TerminalNode OPEN_BRACKET() { return getToken(RefLangParser.OPEN_BRACKET, 0); }
		public TerminalNode CLOSE_BRACKET() { return getToken(RefLangParser.CLOSE_BRACKET, 0); }
		public TerminalNode RETURNS() { return getToken(RefLangParser.RETURNS, 0); }
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public List<TerminalNode> NL() { return getTokens(RefLangParser.NL); }
		public TerminalNode NL(int i) {
			return getToken(RefLangParser.NL, i);
		}
		public ReturnStatementContext returnStatement() {
			return getRuleContext(ReturnStatementContext.class,0);
		}
		public TerminalNode END() { return getToken(RefLangParser.END, 0); }
		public TerminalNode GHOSTED() { return getToken(RefLangParser.GHOSTED, 0); }
		public ParamListContext paramList() {
			return getRuleContext(ParamListContext.class,0);
		}
		public List<OrdinaryStatementContext> ordinaryStatement() {
			return getRuleContexts(OrdinaryStatementContext.class);
		}
		public OrdinaryStatementContext ordinaryStatement(int i) {
			return getRuleContext(OrdinaryStatementContext.class,i);
		}
		public FunctionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_function; }
	}

	public final FunctionContext function() throws RecognitionException {
		FunctionContext _localctx = new FunctionContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_function);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(232);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED) {
				{
				setState(231);
				match(GHOSTED);
				}
			}

			setState(234);
			match(FUNCTION);
			setState(235);
			methodName();
			setState(236);
			match(OPEN_BRACKET);
			setState(238);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==NAME_STARTING_UNDERSCORE || _la==NAME_STARTING_LC) {
				{
				setState(237);
				paramList();
				}
			}

			setState(240);
			match(CLOSE_BRACKET);
			setState(241);
			match(RETURNS);
			setState(242);
			type();
			setState(243);
			match(NL);
			setState(247);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 5497558472800L) != 0) || _la==GHOSTED || _la==COMMENT) {
				{
				{
				setState(244);
				ordinaryStatement();
				}
				}
				setState(249);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(250);
			returnStatement();
			setState(251);
			match(END);
			setState(252);
			match(FUNCTION);
			setState(253);
			match(NL);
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
	public static class TestContext extends ParserRuleContext {
		public List<TerminalNode> TEST() { return getTokens(RefLangParser.TEST); }
		public TerminalNode TEST(int i) {
			return getToken(RefLangParser.TEST, i);
		}
		public TestNameContext testName() {
			return getRuleContext(TestNameContext.class,0);
		}
		public List<TerminalNode> NL() { return getTokens(RefLangParser.NL); }
		public TerminalNode NL(int i) {
			return getToken(RefLangParser.NL, i);
		}
		public TerminalNode END() { return getToken(RefLangParser.END, 0); }
		public TerminalNode GHOSTED() { return getToken(RefLangParser.GHOSTED, 0); }
		public List<TestStatementContext> testStatement() {
			return getRuleContexts(TestStatementContext.class);
		}
		public TestStatementContext testStatement(int i) {
			return getRuleContext(TestStatementContext.class,i);
		}
		public TestContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_test; }
	}

	public final TestContext test() throws RecognitionException {
		TestContext _localctx = new TestContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_test);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(256);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED) {
				{
				setState(255);
				match(GHOSTED);
				}
			}

			setState(258);
			match(TEST);
			setState(259);
			testName();
			setState(260);
			match(NL);
			setState(264);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==ASSERT || _la==VARIABLE || _la==GHOSTED || _la==COMMENT) {
				{
				{
				setState(261);
				testStatement();
				}
				}
				setState(266);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(267);
			match(END);
			setState(268);
			match(TEST);
			setState(269);
			match(NL);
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
	public static class TestStatementContext extends ParserRuleContext {
		public AssertContext assert_() {
			return getRuleContext(AssertContext.class,0);
		}
		public VariableDefinitionContext variableDefinition() {
			return getRuleContext(VariableDefinitionContext.class,0);
		}
		public CommentContext comment() {
			return getRuleContext(CommentContext.class,0);
		}
		public TestStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_testStatement; }
	}

	public final TestStatementContext testStatement() throws RecognitionException {
		TestStatementContext _localctx = new TestStatementContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_testStatement);
		try {
			setState(274);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,11,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(271);
				assert_();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(272);
				variableDefinition();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(273);
				comment();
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
	public static class ProcedureContext extends ParserRuleContext {
		public List<TerminalNode> PROCEDURE() { return getTokens(RefLangParser.PROCEDURE); }
		public TerminalNode PROCEDURE(int i) {
			return getToken(RefLangParser.PROCEDURE, i);
		}
		public MethodNameContext methodName() {
			return getRuleContext(MethodNameContext.class,0);
		}
		public TerminalNode OPEN_BRACKET() { return getToken(RefLangParser.OPEN_BRACKET, 0); }
		public TerminalNode CLOSE_BRACKET() { return getToken(RefLangParser.CLOSE_BRACKET, 0); }
		public List<TerminalNode> NL() { return getTokens(RefLangParser.NL); }
		public TerminalNode NL(int i) {
			return getToken(RefLangParser.NL, i);
		}
		public TerminalNode END() { return getToken(RefLangParser.END, 0); }
		public TerminalNode GHOSTED() { return getToken(RefLangParser.GHOSTED, 0); }
		public ParamListContext paramList() {
			return getRuleContext(ParamListContext.class,0);
		}
		public List<OrdinaryStatementContext> ordinaryStatement() {
			return getRuleContexts(OrdinaryStatementContext.class);
		}
		public OrdinaryStatementContext ordinaryStatement(int i) {
			return getRuleContext(OrdinaryStatementContext.class,i);
		}
		public ProcedureContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_procedure; }
	}

	public final ProcedureContext procedure() throws RecognitionException {
		ProcedureContext _localctx = new ProcedureContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_procedure);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(277);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED) {
				{
				setState(276);
				match(GHOSTED);
				}
			}

			setState(279);
			match(PROCEDURE);
			setState(280);
			methodName();
			setState(281);
			match(OPEN_BRACKET);
			setState(283);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==NAME_STARTING_UNDERSCORE || _la==NAME_STARTING_LC) {
				{
				setState(282);
				paramList();
				}
			}

			setState(285);
			match(CLOSE_BRACKET);
			setState(286);
			match(NL);
			setState(290);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 5497558472800L) != 0) || _la==GHOSTED || _la==COMMENT) {
				{
				{
				setState(287);
				ordinaryStatement();
				}
				}
				setState(292);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(293);
			match(END);
			setState(294);
			match(PROCEDURE);
			setState(295);
			match(NL);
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
	public static class ConstantContext extends ParserRuleContext {
		public TerminalNode CONSTANT() { return getToken(RefLangParser.CONSTANT, 0); }
		public IdentifierDefContext identifierDef() {
			return getRuleContext(IdentifierDefContext.class,0);
		}
		public TerminalNode SET() { return getToken(RefLangParser.SET, 0); }
		public TerminalNode TO() { return getToken(RefLangParser.TO, 0); }
		public ConstantValueContext constantValue() {
			return getRuleContext(ConstantValueContext.class,0);
		}
		public TerminalNode NL() { return getToken(RefLangParser.NL, 0); }
		public TerminalNode GHOSTED() { return getToken(RefLangParser.GHOSTED, 0); }
		public ConstantContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_constant; }
	}

	public final ConstantContext constant() throws RecognitionException {
		ConstantContext _localctx = new ConstantContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_constant);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(298);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED) {
				{
				setState(297);
				match(GHOSTED);
				}
			}

			setState(300);
			match(CONSTANT);
			setState(301);
			identifierDef();
			setState(302);
			match(SET);
			setState(303);
			match(TO);
			setState(304);
			constantValue();
			setState(305);
			match(NL);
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
	public static class EnumContext extends ParserRuleContext {
		public List<TerminalNode> ENUM() { return getTokens(RefLangParser.ENUM); }
		public TerminalNode ENUM(int i) {
			return getToken(RefLangParser.ENUM, i);
		}
		public TypeNameContext typeName() {
			return getRuleContext(TypeNameContext.class,0);
		}
		public List<TerminalNode> NL() { return getTokens(RefLangParser.NL); }
		public TerminalNode NL(int i) {
			return getToken(RefLangParser.NL, i);
		}
		public TerminalNode END() { return getToken(RefLangParser.END, 0); }
		public TerminalNode GHOSTED() { return getToken(RefLangParser.GHOSTED, 0); }
		public List<EnumMemberDefContext> enumMemberDef() {
			return getRuleContexts(EnumMemberDefContext.class);
		}
		public EnumMemberDefContext enumMemberDef(int i) {
			return getRuleContext(EnumMemberDefContext.class,i);
		}
		public EnumContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_enum; }
	}

	public final EnumContext enum_() throws RecognitionException {
		EnumContext _localctx = new EnumContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_enum);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(308);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED) {
				{
				setState(307);
				match(GHOSTED);
				}
			}

			setState(310);
			match(ENUM);
			setState(311);
			typeName();
			setState(312);
			match(NL);
			setState(316);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (((((_la - 95)) & ~0x3f) == 0 && ((1L << (_la - 95)) & 8197L) != 0)) {
				{
				{
				setState(313);
				enumMemberDef();
				}
				}
				setState(318);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(319);
			match(END);
			setState(320);
			match(ENUM);
			setState(321);
			match(NL);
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
	public static class ConcreteClassContext extends ParserRuleContext {
		public TypeNameContext classTypeName;
		public TypeNameContext inheritsTypeName;
		public List<TerminalNode> CLASS() { return getTokens(RefLangParser.CLASS); }
		public TerminalNode CLASS(int i) {
			return getToken(RefLangParser.CLASS, i);
		}
		public List<TerminalNode> NL() { return getTokens(RefLangParser.NL); }
		public TerminalNode NL(int i) {
			return getToken(RefLangParser.NL, i);
		}
		public ConstructorMemberContext constructorMember() {
			return getRuleContext(ConstructorMemberContext.class,0);
		}
		public TerminalNode END() { return getToken(RefLangParser.END, 0); }
		public List<TypeNameContext> typeName() {
			return getRuleContexts(TypeNameContext.class);
		}
		public TypeNameContext typeName(int i) {
			return getRuleContext(TypeNameContext.class,i);
		}
		public TerminalNode GHOSTED() { return getToken(RefLangParser.GHOSTED, 0); }
		public TerminalNode INHERITS() { return getToken(RefLangParser.INHERITS, 0); }
		public List<ConcreteClassMemberContext> concreteClassMember() {
			return getRuleContexts(ConcreteClassMemberContext.class);
		}
		public ConcreteClassMemberContext concreteClassMember(int i) {
			return getRuleContext(ConcreteClassMemberContext.class,i);
		}
		public ConcreteClassContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_concreteClass; }
	}

	public final ConcreteClassContext concreteClass() throws RecognitionException {
		ConcreteClassContext _localctx = new ConcreteClassContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_concreteClass);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(324);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED) {
				{
				setState(323);
				match(GHOSTED);
				}
			}

			setState(326);
			match(CLASS);
			setState(327);
			((ConcreteClassContext)_localctx).classTypeName = typeName();
			setState(330);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==INHERITS) {
				{
				setState(328);
				match(INHERITS);
				setState(329);
				((ConcreteClassContext)_localctx).inheritsTypeName = typeName();
				}
			}

			setState(332);
			match(NL);
			setState(333);
			constructorMember();
			setState(337);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 30198988800L) != 0) || _la==GHOSTED || _la==COMMENT) {
				{
				{
				setState(334);
				concreteClassMember();
				}
				}
				setState(339);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(340);
			match(END);
			setState(341);
			match(CLASS);
			setState(342);
			match(NL);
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
	public static class ConcreteClassMemberContext extends ParserRuleContext {
		public PropertyContext property() {
			return getRuleContext(PropertyContext.class,0);
		}
		public FunctionMethodContext functionMethod() {
			return getRuleContext(FunctionMethodContext.class,0);
		}
		public ProcedureMethodContext procedureMethod() {
			return getRuleContext(ProcedureMethodContext.class,0);
		}
		public CommentContext comment() {
			return getRuleContext(CommentContext.class,0);
		}
		public ConcreteClassMemberContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_concreteClassMember; }
	}

	public final ConcreteClassMemberContext concreteClassMember() throws RecognitionException {
		ConcreteClassMemberContext _localctx = new ConcreteClassMemberContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_concreteClassMember);
		try {
			setState(348);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,21,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(344);
				property();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(345);
				functionMethod();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(346);
				procedureMethod();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(347);
				comment();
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
	public static class AbstractClassContext extends ParserRuleContext {
		public TypeNameContext classTypeName;
		public TypeNameContext inheritsTypeName;
		public TerminalNode ABSTRACT() { return getToken(RefLangParser.ABSTRACT, 0); }
		public List<TerminalNode> CLASS() { return getTokens(RefLangParser.CLASS); }
		public TerminalNode CLASS(int i) {
			return getToken(RefLangParser.CLASS, i);
		}
		public List<TerminalNode> NL() { return getTokens(RefLangParser.NL); }
		public TerminalNode NL(int i) {
			return getToken(RefLangParser.NL, i);
		}
		public TerminalNode END() { return getToken(RefLangParser.END, 0); }
		public List<TypeNameContext> typeName() {
			return getRuleContexts(TypeNameContext.class);
		}
		public TypeNameContext typeName(int i) {
			return getRuleContext(TypeNameContext.class,i);
		}
		public TerminalNode GHOSTED() { return getToken(RefLangParser.GHOSTED, 0); }
		public TerminalNode INHERITS() { return getToken(RefLangParser.INHERITS, 0); }
		public List<AbstractClassMemberContext> abstractClassMember() {
			return getRuleContexts(AbstractClassMemberContext.class);
		}
		public AbstractClassMemberContext abstractClassMember(int i) {
			return getRuleContext(AbstractClassMemberContext.class,i);
		}
		public AbstractClassContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_abstractClass; }
	}

	public final AbstractClassContext abstractClass() throws RecognitionException {
		AbstractClassContext _localctx = new AbstractClassContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_abstractClass);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(351);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED) {
				{
				setState(350);
				match(GHOSTED);
				}
			}

			setState(353);
			match(ABSTRACT);
			setState(354);
			match(CLASS);
			setState(355);
			((AbstractClassContext)_localctx).classTypeName = typeName();
			setState(358);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==INHERITS) {
				{
				setState(356);
				match(INHERITS);
				setState(357);
				((AbstractClassContext)_localctx).inheritsTypeName = typeName();
				}
			}

			setState(360);
			match(NL);
			setState(364);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 30199005184L) != 0) || _la==GHOSTED || _la==COMMENT) {
				{
				{
				setState(361);
				abstractClassMember();
				}
				}
				setState(366);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(367);
			match(END);
			setState(368);
			match(CLASS);
			setState(369);
			match(NL);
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
	public static class AbstractClassMemberContext extends ParserRuleContext {
		public PropertyContext property() {
			return getRuleContext(PropertyContext.class,0);
		}
		public FunctionMethodContext functionMethod() {
			return getRuleContext(FunctionMethodContext.class,0);
		}
		public ProcedureMethodContext procedureMethod() {
			return getRuleContext(ProcedureMethodContext.class,0);
		}
		public AbstractFunctionContext abstractFunction() {
			return getRuleContext(AbstractFunctionContext.class,0);
		}
		public AbstractProcedureContext abstractProcedure() {
			return getRuleContext(AbstractProcedureContext.class,0);
		}
		public CommentContext comment() {
			return getRuleContext(CommentContext.class,0);
		}
		public AbstractClassMemberContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_abstractClassMember; }
	}

	public final AbstractClassMemberContext abstractClassMember() throws RecognitionException {
		AbstractClassMemberContext _localctx = new AbstractClassMemberContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_abstractClassMember);
		try {
			setState(377);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,25,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(371);
				property();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(372);
				functionMethod();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(373);
				procedureMethod();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(374);
				abstractFunction();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(375);
				abstractProcedure();
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(376);
				comment();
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
	public static class CommentContext extends ParserRuleContext {
		public CommentTextContext commentText() {
			return getRuleContext(CommentTextContext.class,0);
		}
		public TerminalNode NL() { return getToken(RefLangParser.NL, 0); }
		public TerminalNode GHOSTED() { return getToken(RefLangParser.GHOSTED, 0); }
		public CommentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_comment; }
	}

	public final CommentContext comment() throws RecognitionException {
		CommentContext _localctx = new CommentContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_comment);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(380);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED) {
				{
				setState(379);
				match(GHOSTED);
				}
			}

			setState(382);
			commentText();
			setState(383);
			match(NL);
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
	public static class CommentTextContext extends ParserRuleContext {
		public TerminalNode COMMENT() { return getToken(RefLangParser.COMMENT, 0); }
		public CommentTextContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_commentText; }
	}

	public final CommentTextContext commentText() throws RecognitionException {
		CommentTextContext _localctx = new CommentTextContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_commentText);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(385);
			match(COMMENT);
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
	public static class PasteableStatementsContext extends ParserRuleContext {
		public List<SelectableStatementContext> selectableStatement() {
			return getRuleContexts(SelectableStatementContext.class);
		}
		public SelectableStatementContext selectableStatement(int i) {
			return getRuleContext(SelectableStatementContext.class,i);
		}
		public PasteableStatementsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_pasteableStatements; }
	}

	public final PasteableStatementsContext pasteableStatements() throws RecognitionException {
		PasteableStatementsContext _localctx = new PasteableStatementsContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_pasteableStatements);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(388); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(387);
				selectableStatement();
				}
				}
				setState(390); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & 5497559029868L) != 0) || _la==GHOSTED || _la==COMMENT );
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
	public static class SelectableStatementContext extends ParserRuleContext {
		public VariableDefinitionContext variableDefinition() {
			return getRuleContext(VariableDefinitionContext.class,0);
		}
		public AssertContext assert_() {
			return getRuleContext(AssertContext.class,0);
		}
		public AssignmentContext assignment() {
			return getRuleContext(AssignmentContext.class,0);
		}
		public IfStatementContext ifStatement() {
			return getRuleContext(IfStatementContext.class,0);
		}
		public ElseIfClauseContext elseIfClause() {
			return getRuleContext(ElseIfClauseContext.class,0);
		}
		public ElseClauseContext elseClause() {
			return getRuleContext(ElseClauseContext.class,0);
		}
		public WhileLoopContext whileLoop() {
			return getRuleContext(WhileLoopContext.class,0);
		}
		public ForLoopContext forLoop() {
			return getRuleContext(ForLoopContext.class,0);
		}
		public ProcedureCallContext procedureCall() {
			return getRuleContext(ProcedureCallContext.class,0);
		}
		public TryStatementContext tryStatement() {
			return getRuleContext(TryStatementContext.class,0);
		}
		public CatchClauseContext catchClause() {
			return getRuleContext(CatchClauseContext.class,0);
		}
		public ThrowStatementContext throwStatement() {
			return getRuleContext(ThrowStatementContext.class,0);
		}
		public CommentContext comment() {
			return getRuleContext(CommentContext.class,0);
		}
		public SelectableStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_selectableStatement; }
	}

	public final SelectableStatementContext selectableStatement() throws RecognitionException {
		SelectableStatementContext _localctx = new SelectableStatementContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_selectableStatement);
		try {
			setState(405);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,28,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(392);
				variableDefinition();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(393);
				assert_();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(394);
				assignment();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(395);
				ifStatement();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(396);
				elseIfClause();
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(397);
				elseClause();
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(398);
				whileLoop();
				}
				break;
			case 8:
				enterOuterAlt(_localctx, 8);
				{
				setState(399);
				forLoop();
				}
				break;
			case 9:
				enterOuterAlt(_localctx, 9);
				{
				setState(400);
				procedureCall();
				}
				break;
			case 10:
				enterOuterAlt(_localctx, 10);
				{
				setState(401);
				tryStatement();
				}
				break;
			case 11:
				enterOuterAlt(_localctx, 11);
				{
				setState(402);
				catchClause();
				}
				break;
			case 12:
				enterOuterAlt(_localctx, 12);
				{
				setState(403);
				throwStatement();
				}
				break;
			case 13:
				enterOuterAlt(_localctx, 13);
				{
				setState(404);
				comment();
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
	public static class OrdinaryStatementContext extends ParserRuleContext {
		public VariableDefinitionContext variableDefinition() {
			return getRuleContext(VariableDefinitionContext.class,0);
		}
		public AssignmentContext assignment() {
			return getRuleContext(AssignmentContext.class,0);
		}
		public IfStatementContext ifStatement() {
			return getRuleContext(IfStatementContext.class,0);
		}
		public WhileLoopContext whileLoop() {
			return getRuleContext(WhileLoopContext.class,0);
		}
		public ForLoopContext forLoop() {
			return getRuleContext(ForLoopContext.class,0);
		}
		public ProcedureCallContext procedureCall() {
			return getRuleContext(ProcedureCallContext.class,0);
		}
		public TryStatementContext tryStatement() {
			return getRuleContext(TryStatementContext.class,0);
		}
		public ThrowStatementContext throwStatement() {
			return getRuleContext(ThrowStatementContext.class,0);
		}
		public CommentContext comment() {
			return getRuleContext(CommentContext.class,0);
		}
		public OrdinaryStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ordinaryStatement; }
	}

	public final OrdinaryStatementContext ordinaryStatement() throws RecognitionException {
		OrdinaryStatementContext _localctx = new OrdinaryStatementContext(_ctx, getState());
		enterRule(_localctx, 36, RULE_ordinaryStatement);
		try {
			setState(416);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,29,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(407);
				variableDefinition();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(408);
				assignment();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(409);
				ifStatement();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(410);
				whileLoop();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(411);
				forLoop();
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(412);
				procedureCall();
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(413);
				tryStatement();
				}
				break;
			case 8:
				enterOuterAlt(_localctx, 8);
				{
				setState(414);
				throwStatement();
				}
				break;
			case 9:
				enterOuterAlt(_localctx, 9);
				{
				setState(415);
				comment();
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
	public static class VariableDefinitionContext extends ParserRuleContext {
		public TerminalNode VARIABLE() { return getToken(RefLangParser.VARIABLE, 0); }
		public IdentifierDefContext identifierDef() {
			return getRuleContext(IdentifierDefContext.class,0);
		}
		public TerminalNode SET() { return getToken(RefLangParser.SET, 0); }
		public TerminalNode TO() { return getToken(RefLangParser.TO, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode NL() { return getToken(RefLangParser.NL, 0); }
		public TerminalNode GHOSTED() { return getToken(RefLangParser.GHOSTED, 0); }
		public VariableDefinitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variableDefinition; }
	}

	public final VariableDefinitionContext variableDefinition() throws RecognitionException {
		VariableDefinitionContext _localctx = new VariableDefinitionContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_variableDefinition);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(419);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED) {
				{
				setState(418);
				match(GHOSTED);
				}
			}

			setState(421);
			match(VARIABLE);
			setState(422);
			identifierDef();
			setState(423);
			match(SET);
			setState(424);
			match(TO);
			setState(425);
			expression();
			setState(426);
			match(NL);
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
	public static class AssignmentContext extends ParserRuleContext {
		public TerminalNode ASSIGN() { return getToken(RefLangParser.ASSIGN, 0); }
		public AssignableContext assignable() {
			return getRuleContext(AssignableContext.class,0);
		}
		public TerminalNode TO() { return getToken(RefLangParser.TO, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode NL() { return getToken(RefLangParser.NL, 0); }
		public TerminalNode GHOSTED() { return getToken(RefLangParser.GHOSTED, 0); }
		public AssignmentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_assignment; }
	}

	public final AssignmentContext assignment() throws RecognitionException {
		AssignmentContext _localctx = new AssignmentContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_assignment);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(429);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED) {
				{
				setState(428);
				match(GHOSTED);
				}
			}

			setState(431);
			match(ASSIGN);
			setState(432);
			assignable(0);
			setState(433);
			match(TO);
			setState(434);
			expression();
			setState(435);
			match(NL);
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
	public static class IfStatementContext extends ParserRuleContext {
		public ExpressionContext condition;
		public List<TerminalNode> IF() { return getTokens(RefLangParser.IF); }
		public TerminalNode IF(int i) {
			return getToken(RefLangParser.IF, i);
		}
		public TerminalNode THEN() { return getToken(RefLangParser.THEN, 0); }
		public List<TerminalNode> NL() { return getTokens(RefLangParser.NL); }
		public TerminalNode NL(int i) {
			return getToken(RefLangParser.NL, i);
		}
		public ThenClauseContext thenClause() {
			return getRuleContext(ThenClauseContext.class,0);
		}
		public TerminalNode END() { return getToken(RefLangParser.END, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode GHOSTED() { return getToken(RefLangParser.GHOSTED, 0); }
		public List<ElseIfClauseContext> elseIfClause() {
			return getRuleContexts(ElseIfClauseContext.class);
		}
		public ElseIfClauseContext elseIfClause(int i) {
			return getRuleContext(ElseIfClauseContext.class,i);
		}
		public ElseClauseContext elseClause() {
			return getRuleContext(ElseClauseContext.class,0);
		}
		public IfStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ifStatement; }
	}

	public final IfStatementContext ifStatement() throws RecognitionException {
		IfStatementContext _localctx = new IfStatementContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_ifStatement);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(438);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED) {
				{
				setState(437);
				match(GHOSTED);
				}
			}

			setState(440);
			match(IF);
			setState(441);
			((IfStatementContext)_localctx).condition = expression();
			setState(442);
			match(THEN);
			setState(443);
			match(NL);
			setState(444);
			thenClause();
			setState(448);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,33,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(445);
					elseIfClause();
					}
					} 
				}
				setState(450);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,33,_ctx);
			}
			setState(452);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ELSE || _la==GHOSTED) {
				{
				setState(451);
				elseClause();
				}
			}

			setState(454);
			match(END);
			setState(455);
			match(IF);
			setState(456);
			match(NL);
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
	public static class ThenClauseContext extends ParserRuleContext {
		public List<OrdinaryStatementContext> ordinaryStatement() {
			return getRuleContexts(OrdinaryStatementContext.class);
		}
		public OrdinaryStatementContext ordinaryStatement(int i) {
			return getRuleContext(OrdinaryStatementContext.class,i);
		}
		public ThenClauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_thenClause; }
	}

	public final ThenClauseContext thenClause() throws RecognitionException {
		ThenClauseContext _localctx = new ThenClauseContext(_ctx, getState());
		enterRule(_localctx, 44, RULE_thenClause);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(461);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,35,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(458);
					ordinaryStatement();
					}
					} 
				}
				setState(463);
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
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ElseIfClauseContext extends ParserRuleContext {
		public TerminalNode ELIF() { return getToken(RefLangParser.ELIF, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode THEN() { return getToken(RefLangParser.THEN, 0); }
		public TerminalNode NL() { return getToken(RefLangParser.NL, 0); }
		public TerminalNode GHOSTED() { return getToken(RefLangParser.GHOSTED, 0); }
		public List<OrdinaryStatementContext> ordinaryStatement() {
			return getRuleContexts(OrdinaryStatementContext.class);
		}
		public OrdinaryStatementContext ordinaryStatement(int i) {
			return getRuleContext(OrdinaryStatementContext.class,i);
		}
		public ElseIfClauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_elseIfClause; }
	}

	public final ElseIfClauseContext elseIfClause() throws RecognitionException {
		ElseIfClauseContext _localctx = new ElseIfClauseContext(_ctx, getState());
		enterRule(_localctx, 46, RULE_elseIfClause);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(465);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED) {
				{
				setState(464);
				match(GHOSTED);
				}
			}

			setState(467);
			match(ELIF);
			setState(468);
			expression();
			setState(469);
			match(THEN);
			setState(470);
			match(NL);
			setState(474);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,37,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(471);
					ordinaryStatement();
					}
					} 
				}
				setState(476);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,37,_ctx);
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
	public static class ElseClauseContext extends ParserRuleContext {
		public TerminalNode ELSE() { return getToken(RefLangParser.ELSE, 0); }
		public TerminalNode NL() { return getToken(RefLangParser.NL, 0); }
		public TerminalNode GHOSTED() { return getToken(RefLangParser.GHOSTED, 0); }
		public List<OrdinaryStatementContext> ordinaryStatement() {
			return getRuleContexts(OrdinaryStatementContext.class);
		}
		public OrdinaryStatementContext ordinaryStatement(int i) {
			return getRuleContext(OrdinaryStatementContext.class,i);
		}
		public ElseClauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_elseClause; }
	}

	public final ElseClauseContext elseClause() throws RecognitionException {
		ElseClauseContext _localctx = new ElseClauseContext(_ctx, getState());
		enterRule(_localctx, 48, RULE_elseClause);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(478);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED) {
				{
				setState(477);
				match(GHOSTED);
				}
			}

			setState(480);
			match(ELSE);
			setState(481);
			match(NL);
			setState(485);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,39,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(482);
					ordinaryStatement();
					}
					} 
				}
				setState(487);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,39,_ctx);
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
	public static class WhileLoopContext extends ParserRuleContext {
		public ExpressionContext condition;
		public List<TerminalNode> WHILE() { return getTokens(RefLangParser.WHILE); }
		public TerminalNode WHILE(int i) {
			return getToken(RefLangParser.WHILE, i);
		}
		public List<TerminalNode> NL() { return getTokens(RefLangParser.NL); }
		public TerminalNode NL(int i) {
			return getToken(RefLangParser.NL, i);
		}
		public TerminalNode END() { return getToken(RefLangParser.END, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode GHOSTED() { return getToken(RefLangParser.GHOSTED, 0); }
		public List<OrdinaryStatementContext> ordinaryStatement() {
			return getRuleContexts(OrdinaryStatementContext.class);
		}
		public OrdinaryStatementContext ordinaryStatement(int i) {
			return getRuleContext(OrdinaryStatementContext.class,i);
		}
		public WhileLoopContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_whileLoop; }
	}

	public final WhileLoopContext whileLoop() throws RecognitionException {
		WhileLoopContext _localctx = new WhileLoopContext(_ctx, getState());
		enterRule(_localctx, 50, RULE_whileLoop);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(489);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED) {
				{
				setState(488);
				match(GHOSTED);
				}
			}

			setState(491);
			match(WHILE);
			setState(492);
			((WhileLoopContext)_localctx).condition = expression();
			setState(493);
			match(NL);
			setState(497);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 5497558472800L) != 0) || _la==GHOSTED || _la==COMMENT) {
				{
				{
				setState(494);
				ordinaryStatement();
				}
				}
				setState(499);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(500);
			match(END);
			setState(501);
			match(WHILE);
			setState(502);
			match(NL);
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
	public static class ForLoopContext extends ParserRuleContext {
		public List<TerminalNode> FOR() { return getTokens(RefLangParser.FOR); }
		public TerminalNode FOR(int i) {
			return getToken(RefLangParser.FOR, i);
		}
		public IdentifierDefContext identifierDef() {
			return getRuleContext(IdentifierDefContext.class,0);
		}
		public TerminalNode IN() { return getToken(RefLangParser.IN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public List<TerminalNode> NL() { return getTokens(RefLangParser.NL); }
		public TerminalNode NL(int i) {
			return getToken(RefLangParser.NL, i);
		}
		public TerminalNode END() { return getToken(RefLangParser.END, 0); }
		public TerminalNode GHOSTED() { return getToken(RefLangParser.GHOSTED, 0); }
		public List<OrdinaryStatementContext> ordinaryStatement() {
			return getRuleContexts(OrdinaryStatementContext.class);
		}
		public OrdinaryStatementContext ordinaryStatement(int i) {
			return getRuleContext(OrdinaryStatementContext.class,i);
		}
		public ForLoopContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_forLoop; }
	}

	public final ForLoopContext forLoop() throws RecognitionException {
		ForLoopContext _localctx = new ForLoopContext(_ctx, getState());
		enterRule(_localctx, 52, RULE_forLoop);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(505);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED) {
				{
				setState(504);
				match(GHOSTED);
				}
			}

			setState(507);
			match(FOR);
			setState(508);
			identifierDef();
			setState(509);
			match(IN);
			setState(510);
			expression();
			setState(511);
			match(NL);
			setState(515);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 5497558472800L) != 0) || _la==GHOSTED || _la==COMMENT) {
				{
				{
				setState(512);
				ordinaryStatement();
				}
				}
				setState(517);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(518);
			match(END);
			setState(519);
			match(FOR);
			setState(520);
			match(NL);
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
	public static class ProcedureCallContext extends ParserRuleContext {
		public TerminalNode CALL() { return getToken(RefLangParser.CALL, 0); }
		public TermContext term() {
			return getRuleContext(TermContext.class,0);
		}
		public TerminalNode NL() { return getToken(RefLangParser.NL, 0); }
		public TerminalNode GHOSTED() { return getToken(RefLangParser.GHOSTED, 0); }
		public ProcedureCallContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_procedureCall; }
	}

	public final ProcedureCallContext procedureCall() throws RecognitionException {
		ProcedureCallContext _localctx = new ProcedureCallContext(_ctx, getState());
		enterRule(_localctx, 54, RULE_procedureCall);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(523);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED) {
				{
				setState(522);
				match(GHOSTED);
				}
			}

			setState(525);
			match(CALL);
			setState(526);
			term(0);
			setState(527);
			match(NL);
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
	public static class TryStatementContext extends ParserRuleContext {
		public List<TerminalNode> TRY() { return getTokens(RefLangParser.TRY); }
		public TerminalNode TRY(int i) {
			return getToken(RefLangParser.TRY, i);
		}
		public List<TerminalNode> NL() { return getTokens(RefLangParser.NL); }
		public TerminalNode NL(int i) {
			return getToken(RefLangParser.NL, i);
		}
		public TryClauseContext tryClause() {
			return getRuleContext(TryClauseContext.class,0);
		}
		public TerminalNode END() { return getToken(RefLangParser.END, 0); }
		public TerminalNode GHOSTED() { return getToken(RefLangParser.GHOSTED, 0); }
		public List<CatchClauseContext> catchClause() {
			return getRuleContexts(CatchClauseContext.class);
		}
		public CatchClauseContext catchClause(int i) {
			return getRuleContext(CatchClauseContext.class,i);
		}
		public TryStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_tryStatement; }
	}

	public final TryStatementContext tryStatement() throws RecognitionException {
		TryStatementContext _localctx = new TryStatementContext(_ctx, getState());
		enterRule(_localctx, 56, RULE_tryStatement);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(530);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED) {
				{
				setState(529);
				match(GHOSTED);
				}
			}

			setState(532);
			match(TRY);
			setState(533);
			match(NL);
			setState(534);
			tryClause();
			setState(536); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(535);
				catchClause();
				}
				}
				setState(538); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==CATCH || _la==GHOSTED );
			setState(540);
			match(END);
			setState(541);
			match(TRY);
			setState(542);
			match(NL);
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
	public static class TryClauseContext extends ParserRuleContext {
		public List<OrdinaryStatementContext> ordinaryStatement() {
			return getRuleContexts(OrdinaryStatementContext.class);
		}
		public OrdinaryStatementContext ordinaryStatement(int i) {
			return getRuleContext(OrdinaryStatementContext.class,i);
		}
		public TryClauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_tryClause; }
	}

	public final TryClauseContext tryClause() throws RecognitionException {
		TryClauseContext _localctx = new TryClauseContext(_ctx, getState());
		enterRule(_localctx, 58, RULE_tryClause);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(547);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,47,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(544);
					ordinaryStatement();
					}
					} 
				}
				setState(549);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,47,_ctx);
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
	public static class CatchClauseContext extends ParserRuleContext {
		public TerminalNode CATCH() { return getToken(RefLangParser.CATCH, 0); }
		public IdentifierDefContext identifierDef() {
			return getRuleContext(IdentifierDefContext.class,0);
		}
		public TerminalNode AS() { return getToken(RefLangParser.AS, 0); }
		public TypeNameContext typeName() {
			return getRuleContext(TypeNameContext.class,0);
		}
		public TerminalNode NL() { return getToken(RefLangParser.NL, 0); }
		public TerminalNode GHOSTED() { return getToken(RefLangParser.GHOSTED, 0); }
		public List<OrdinaryStatementContext> ordinaryStatement() {
			return getRuleContexts(OrdinaryStatementContext.class);
		}
		public OrdinaryStatementContext ordinaryStatement(int i) {
			return getRuleContext(OrdinaryStatementContext.class,i);
		}
		public CatchClauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_catchClause; }
	}

	public final CatchClauseContext catchClause() throws RecognitionException {
		CatchClauseContext _localctx = new CatchClauseContext(_ctx, getState());
		enterRule(_localctx, 60, RULE_catchClause);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(551);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED) {
				{
				setState(550);
				match(GHOSTED);
				}
			}

			setState(553);
			match(CATCH);
			setState(554);
			identifierDef();
			setState(555);
			match(AS);
			setState(556);
			typeName();
			setState(557);
			match(NL);
			setState(561);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,49,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(558);
					ordinaryStatement();
					}
					} 
				}
				setState(563);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,49,_ctx);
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
	public static class ThrowStatementContext extends ParserRuleContext {
		public TerminalNode THROW() { return getToken(RefLangParser.THROW, 0); }
		public TypeNameContext typeName() {
			return getRuleContext(TypeNameContext.class,0);
		}
		public ErrorMessageContext errorMessage() {
			return getRuleContext(ErrorMessageContext.class,0);
		}
		public TerminalNode NL() { return getToken(RefLangParser.NL, 0); }
		public TerminalNode GHOSTED() { return getToken(RefLangParser.GHOSTED, 0); }
		public ThrowStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_throwStatement; }
	}

	public final ThrowStatementContext throwStatement() throws RecognitionException {
		ThrowStatementContext _localctx = new ThrowStatementContext(_ctx, getState());
		enterRule(_localctx, 62, RULE_throwStatement);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(565);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED) {
				{
				setState(564);
				match(GHOSTED);
				}
			}

			setState(567);
			match(THROW);
			setState(568);
			typeName();
			setState(569);
			errorMessage();
			setState(570);
			match(NL);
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
	public static class ErrorMessageContext extends ParserRuleContext {
		public LitStringContext litString() {
			return getRuleContext(LitStringContext.class,0);
		}
		public InterpolatedStringContext interpolatedString() {
			return getRuleContext(InterpolatedStringContext.class,0);
		}
		public IdentifierUseContext identifierUse() {
			return getRuleContext(IdentifierUseContext.class,0);
		}
		public ErrorMessageContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_errorMessage; }
	}

	public final ErrorMessageContext errorMessage() throws RecognitionException {
		ErrorMessageContext _localctx = new ErrorMessageContext(_ctx, getState());
		enterRule(_localctx, 64, RULE_errorMessage);
		try {
			setState(575);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case LITERAL_STRING:
				enterOuterAlt(_localctx, 1);
				{
				setState(572);
				litString();
				}
				break;
			case START_INTERPOLATED_STRING:
				enterOuterAlt(_localctx, 2);
				{
				setState(573);
				interpolatedString();
				}
				break;
			case NAME_STARTING_UNDERSCORE:
			case NAME_STARTING_LC:
				enterOuterAlt(_localctx, 3);
				{
				setState(574);
				identifierUse();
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
	public static class AssertContext extends ParserRuleContext {
		public TerminalNode ASSERT() { return getToken(RefLangParser.ASSERT, 0); }
		public AssertActualContext assertActual() {
			return getRuleContext(AssertActualContext.class,0);
		}
		public TerminalNode EVALUATES() { return getToken(RefLangParser.EVALUATES, 0); }
		public TerminalNode TO() { return getToken(RefLangParser.TO, 0); }
		public AssertExpectedContext assertExpected() {
			return getRuleContext(AssertExpectedContext.class,0);
		}
		public TerminalNode NL() { return getToken(RefLangParser.NL, 0); }
		public TerminalNode GHOSTED() { return getToken(RefLangParser.GHOSTED, 0); }
		public AssertContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_assert; }
	}

	public final AssertContext assert_() throws RecognitionException {
		AssertContext _localctx = new AssertContext(_ctx, getState());
		enterRule(_localctx, 66, RULE_assert);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(578);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED) {
				{
				setState(577);
				match(GHOSTED);
				}
			}

			setState(580);
			match(ASSERT);
			setState(581);
			assertActual();
			setState(582);
			match(EVALUATES);
			setState(583);
			match(TO);
			setState(584);
			assertExpected();
			setState(585);
			match(NL);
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
	public static class ReturnStatementContext extends ParserRuleContext {
		public TerminalNode RETURN() { return getToken(RefLangParser.RETURN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode NL() { return getToken(RefLangParser.NL, 0); }
		public ReturnStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_returnStatement; }
	}

	public final ReturnStatementContext returnStatement() throws RecognitionException {
		ReturnStatementContext _localctx = new ReturnStatementContext(_ctx, getState());
		enterRule(_localctx, 68, RULE_returnStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(587);
			match(RETURN);
			setState(588);
			expression();
			setState(589);
			match(NL);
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
	public static class PasteableMembersContext extends ParserRuleContext {
		public List<SelectableMemberContext> selectableMember() {
			return getRuleContexts(SelectableMemberContext.class);
		}
		public SelectableMemberContext selectableMember(int i) {
			return getRuleContext(SelectableMemberContext.class,i);
		}
		public PasteableMembersContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_pasteableMembers; }
	}

	public final PasteableMembersContext pasteableMembers() throws RecognitionException {
		PasteableMembersContext _localctx = new PasteableMembersContext(_ctx, getState());
		enterRule(_localctx, 70, RULE_pasteableMembers);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(592); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(591);
				selectableMember();
				}
				}
				setState(594); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & 30199005184L) != 0) || _la==GHOSTED );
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
	public static class SelectableMemberContext extends ParserRuleContext {
		public PropertyContext property() {
			return getRuleContext(PropertyContext.class,0);
		}
		public FunctionMethodContext functionMethod() {
			return getRuleContext(FunctionMethodContext.class,0);
		}
		public ProcedureMethodContext procedureMethod() {
			return getRuleContext(ProcedureMethodContext.class,0);
		}
		public AbstractFunctionContext abstractFunction() {
			return getRuleContext(AbstractFunctionContext.class,0);
		}
		public AbstractProcedureContext abstractProcedure() {
			return getRuleContext(AbstractProcedureContext.class,0);
		}
		public SelectableMemberContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_selectableMember; }
	}

	public final SelectableMemberContext selectableMember() throws RecognitionException {
		SelectableMemberContext _localctx = new SelectableMemberContext(_ctx, getState());
		enterRule(_localctx, 72, RULE_selectableMember);
		try {
			setState(601);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,54,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(596);
				property();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(597);
				functionMethod();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(598);
				procedureMethod();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(599);
				abstractFunction();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(600);
				abstractProcedure();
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
	public static class ConstructorMemberContext extends ParserRuleContext {
		public List<TerminalNode> CONSTRUCTOR() { return getTokens(RefLangParser.CONSTRUCTOR); }
		public TerminalNode CONSTRUCTOR(int i) {
			return getToken(RefLangParser.CONSTRUCTOR, i);
		}
		public TerminalNode OPEN_BRACKET() { return getToken(RefLangParser.OPEN_BRACKET, 0); }
		public TerminalNode CLOSE_BRACKET() { return getToken(RefLangParser.CLOSE_BRACKET, 0); }
		public List<TerminalNode> NL() { return getTokens(RefLangParser.NL); }
		public TerminalNode NL(int i) {
			return getToken(RefLangParser.NL, i);
		}
		public TerminalNode END() { return getToken(RefLangParser.END, 0); }
		public TerminalNode GHOSTED() { return getToken(RefLangParser.GHOSTED, 0); }
		public ParamListContext paramList() {
			return getRuleContext(ParamListContext.class,0);
		}
		public List<OrdinaryStatementContext> ordinaryStatement() {
			return getRuleContexts(OrdinaryStatementContext.class);
		}
		public OrdinaryStatementContext ordinaryStatement(int i) {
			return getRuleContext(OrdinaryStatementContext.class,i);
		}
		public ConstructorMemberContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_constructorMember; }
	}

	public final ConstructorMemberContext constructorMember() throws RecognitionException {
		ConstructorMemberContext _localctx = new ConstructorMemberContext(_ctx, getState());
		enterRule(_localctx, 74, RULE_constructorMember);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(604);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED) {
				{
				setState(603);
				match(GHOSTED);
				}
			}

			setState(606);
			match(CONSTRUCTOR);
			setState(607);
			match(OPEN_BRACKET);
			setState(609);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==NAME_STARTING_UNDERSCORE || _la==NAME_STARTING_LC) {
				{
				setState(608);
				paramList();
				}
			}

			setState(611);
			match(CLOSE_BRACKET);
			setState(612);
			match(NL);
			setState(616);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 5497558472800L) != 0) || _la==GHOSTED || _la==COMMENT) {
				{
				{
				setState(613);
				ordinaryStatement();
				}
				}
				setState(618);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(619);
			match(END);
			setState(620);
			match(CONSTRUCTOR);
			setState(621);
			match(NL);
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
	public static class PropertyContext extends ParserRuleContext {
		public TerminalNode PROPERTY() { return getToken(RefLangParser.PROPERTY, 0); }
		public IdentifierDefContext identifierDef() {
			return getRuleContext(IdentifierDefContext.class,0);
		}
		public TerminalNode AS() { return getToken(RefLangParser.AS, 0); }
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public TerminalNode NL() { return getToken(RefLangParser.NL, 0); }
		public TerminalNode GHOSTED() { return getToken(RefLangParser.GHOSTED, 0); }
		public TerminalNode PRIVATE() { return getToken(RefLangParser.PRIVATE, 0); }
		public TerminalNode SET() { return getToken(RefLangParser.SET, 0); }
		public TerminalNode TO() { return getToken(RefLangParser.TO, 0); }
		public ConstantValueContext constantValue() {
			return getRuleContext(ConstantValueContext.class,0);
		}
		public PropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_property; }
	}

	public final PropertyContext property() throws RecognitionException {
		PropertyContext _localctx = new PropertyContext(_ctx, getState());
		enterRule(_localctx, 76, RULE_property);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(624);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED) {
				{
				setState(623);
				match(GHOSTED);
				}
			}

			setState(627);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==PRIVATE) {
				{
				setState(626);
				match(PRIVATE);
				}
			}

			setState(629);
			match(PROPERTY);
			setState(630);
			identifierDef();
			setState(631);
			match(AS);
			setState(632);
			type();
			setState(636);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==SET) {
				{
				setState(633);
				match(SET);
				setState(634);
				match(TO);
				setState(635);
				constantValue();
				}
			}

			setState(638);
			match(NL);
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
	public static class FunctionMethodContext extends ParserRuleContext {
		public List<TerminalNode> FUNCTION() { return getTokens(RefLangParser.FUNCTION); }
		public TerminalNode FUNCTION(int i) {
			return getToken(RefLangParser.FUNCTION, i);
		}
		public MethodNameContext methodName() {
			return getRuleContext(MethodNameContext.class,0);
		}
		public TerminalNode OPEN_BRACKET() { return getToken(RefLangParser.OPEN_BRACKET, 0); }
		public TerminalNode CLOSE_BRACKET() { return getToken(RefLangParser.CLOSE_BRACKET, 0); }
		public TerminalNode RETURNS() { return getToken(RefLangParser.RETURNS, 0); }
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public List<TerminalNode> NL() { return getTokens(RefLangParser.NL); }
		public TerminalNode NL(int i) {
			return getToken(RefLangParser.NL, i);
		}
		public ReturnStatementContext returnStatement() {
			return getRuleContext(ReturnStatementContext.class,0);
		}
		public TerminalNode END() { return getToken(RefLangParser.END, 0); }
		public TerminalNode GHOSTED() { return getToken(RefLangParser.GHOSTED, 0); }
		public TerminalNode PRIVATE() { return getToken(RefLangParser.PRIVATE, 0); }
		public ParamListContext paramList() {
			return getRuleContext(ParamListContext.class,0);
		}
		public List<OrdinaryStatementContext> ordinaryStatement() {
			return getRuleContexts(OrdinaryStatementContext.class);
		}
		public OrdinaryStatementContext ordinaryStatement(int i) {
			return getRuleContext(OrdinaryStatementContext.class,i);
		}
		public FunctionMethodContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_functionMethod; }
	}

	public final FunctionMethodContext functionMethod() throws RecognitionException {
		FunctionMethodContext _localctx = new FunctionMethodContext(_ctx, getState());
		enterRule(_localctx, 78, RULE_functionMethod);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(641);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED) {
				{
				setState(640);
				match(GHOSTED);
				}
			}

			setState(644);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==PRIVATE) {
				{
				setState(643);
				match(PRIVATE);
				}
			}

			setState(646);
			match(FUNCTION);
			setState(647);
			methodName();
			setState(648);
			match(OPEN_BRACKET);
			setState(650);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==NAME_STARTING_UNDERSCORE || _la==NAME_STARTING_LC) {
				{
				setState(649);
				paramList();
				}
			}

			setState(652);
			match(CLOSE_BRACKET);
			setState(653);
			match(RETURNS);
			setState(654);
			type();
			setState(655);
			match(NL);
			setState(659);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 5497558472800L) != 0) || _la==GHOSTED || _la==COMMENT) {
				{
				{
				setState(656);
				ordinaryStatement();
				}
				}
				setState(661);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(662);
			returnStatement();
			setState(663);
			match(END);
			setState(664);
			match(FUNCTION);
			setState(665);
			match(NL);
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
	public static class ProcedureMethodContext extends ParserRuleContext {
		public List<TerminalNode> PROCEDURE() { return getTokens(RefLangParser.PROCEDURE); }
		public TerminalNode PROCEDURE(int i) {
			return getToken(RefLangParser.PROCEDURE, i);
		}
		public MethodNameContext methodName() {
			return getRuleContext(MethodNameContext.class,0);
		}
		public TerminalNode OPEN_BRACKET() { return getToken(RefLangParser.OPEN_BRACKET, 0); }
		public TerminalNode CLOSE_BRACKET() { return getToken(RefLangParser.CLOSE_BRACKET, 0); }
		public List<TerminalNode> NL() { return getTokens(RefLangParser.NL); }
		public TerminalNode NL(int i) {
			return getToken(RefLangParser.NL, i);
		}
		public TerminalNode END() { return getToken(RefLangParser.END, 0); }
		public TerminalNode GHOSTED() { return getToken(RefLangParser.GHOSTED, 0); }
		public TerminalNode PRIVATE() { return getToken(RefLangParser.PRIVATE, 0); }
		public ParamListContext paramList() {
			return getRuleContext(ParamListContext.class,0);
		}
		public List<OrdinaryStatementContext> ordinaryStatement() {
			return getRuleContexts(OrdinaryStatementContext.class);
		}
		public OrdinaryStatementContext ordinaryStatement(int i) {
			return getRuleContext(OrdinaryStatementContext.class,i);
		}
		public ProcedureMethodContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_procedureMethod; }
	}

	public final ProcedureMethodContext procedureMethod() throws RecognitionException {
		ProcedureMethodContext _localctx = new ProcedureMethodContext(_ctx, getState());
		enterRule(_localctx, 80, RULE_procedureMethod);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(668);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED) {
				{
				setState(667);
				match(GHOSTED);
				}
			}

			setState(671);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==PRIVATE) {
				{
				setState(670);
				match(PRIVATE);
				}
			}

			setState(673);
			match(PROCEDURE);
			setState(674);
			methodName();
			setState(675);
			match(OPEN_BRACKET);
			setState(677);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==NAME_STARTING_UNDERSCORE || _la==NAME_STARTING_LC) {
				{
				setState(676);
				paramList();
				}
			}

			setState(679);
			match(CLOSE_BRACKET);
			setState(680);
			match(NL);
			setState(684);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 5497558472800L) != 0) || _la==GHOSTED || _la==COMMENT) {
				{
				{
				setState(681);
				ordinaryStatement();
				}
				}
				setState(686);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(687);
			match(END);
			setState(688);
			match(PROCEDURE);
			setState(689);
			match(NL);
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
	public static class AbstractFunctionContext extends ParserRuleContext {
		public TerminalNode ABSTRACT() { return getToken(RefLangParser.ABSTRACT, 0); }
		public TerminalNode FUNCTION() { return getToken(RefLangParser.FUNCTION, 0); }
		public MethodNameContext methodName() {
			return getRuleContext(MethodNameContext.class,0);
		}
		public TerminalNode OPEN_BRACKET() { return getToken(RefLangParser.OPEN_BRACKET, 0); }
		public TerminalNode CLOSE_BRACKET() { return getToken(RefLangParser.CLOSE_BRACKET, 0); }
		public TerminalNode RETURNS() { return getToken(RefLangParser.RETURNS, 0); }
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public TerminalNode NL() { return getToken(RefLangParser.NL, 0); }
		public TerminalNode GHOSTED() { return getToken(RefLangParser.GHOSTED, 0); }
		public ParamListContext paramList() {
			return getRuleContext(ParamListContext.class,0);
		}
		public AbstractFunctionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_abstractFunction; }
	}

	public final AbstractFunctionContext abstractFunction() throws RecognitionException {
		AbstractFunctionContext _localctx = new AbstractFunctionContext(_ctx, getState());
		enterRule(_localctx, 82, RULE_abstractFunction);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(692);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED) {
				{
				setState(691);
				match(GHOSTED);
				}
			}

			setState(694);
			match(ABSTRACT);
			setState(695);
			match(FUNCTION);
			setState(696);
			methodName();
			setState(697);
			match(OPEN_BRACKET);
			setState(699);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==NAME_STARTING_UNDERSCORE || _la==NAME_STARTING_LC) {
				{
				setState(698);
				paramList();
				}
			}

			setState(701);
			match(CLOSE_BRACKET);
			setState(702);
			match(RETURNS);
			setState(703);
			type();
			setState(704);
			match(NL);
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
	public static class AbstractProcedureContext extends ParserRuleContext {
		public TerminalNode ABSTRACT() { return getToken(RefLangParser.ABSTRACT, 0); }
		public TerminalNode PROCEDURE() { return getToken(RefLangParser.PROCEDURE, 0); }
		public MethodNameContext methodName() {
			return getRuleContext(MethodNameContext.class,0);
		}
		public TerminalNode OPEN_BRACKET() { return getToken(RefLangParser.OPEN_BRACKET, 0); }
		public TerminalNode CLOSE_BRACKET() { return getToken(RefLangParser.CLOSE_BRACKET, 0); }
		public TerminalNode NL() { return getToken(RefLangParser.NL, 0); }
		public TerminalNode GHOSTED() { return getToken(RefLangParser.GHOSTED, 0); }
		public ParamListContext paramList() {
			return getRuleContext(ParamListContext.class,0);
		}
		public AbstractProcedureContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_abstractProcedure; }
	}

	public final AbstractProcedureContext abstractProcedure() throws RecognitionException {
		AbstractProcedureContext _localctx = new AbstractProcedureContext(_ctx, getState());
		enterRule(_localctx, 84, RULE_abstractProcedure);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(707);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED) {
				{
				setState(706);
				match(GHOSTED);
				}
			}

			setState(709);
			match(ABSTRACT);
			setState(710);
			match(PROCEDURE);
			setState(711);
			methodName();
			setState(712);
			match(OPEN_BRACKET);
			setState(714);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==NAME_STARTING_UNDERSCORE || _la==NAME_STARTING_LC) {
				{
				setState(713);
				paramList();
				}
			}

			setState(716);
			match(CLOSE_BRACKET);
			setState(717);
			match(NL);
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
	public static class StandardNameContext extends ParserRuleContext {
		public TerminalNode NAME_STARTING_LC() { return getToken(RefLangParser.NAME_STARTING_LC, 0); }
		public TerminalNode NAME_STARTING_UNDERSCORE() { return getToken(RefLangParser.NAME_STARTING_UNDERSCORE, 0); }
		public StandardNameContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_standardName; }
	}

	public final StandardNameContext standardName() throws RecognitionException {
		StandardNameContext _localctx = new StandardNameContext(_ctx, getState());
		enterRule(_localctx, 86, RULE_standardName);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(719);
			_la = _input.LA(1);
			if ( !(_la==NAME_STARTING_UNDERSCORE || _la==NAME_STARTING_LC) ) {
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
	public static class IdentifierDefContext extends ParserRuleContext {
		public StandardNameContext standardName() {
			return getRuleContext(StandardNameContext.class,0);
		}
		public IdentifierDefContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_identifierDef; }
	}

	public final IdentifierDefContext identifierDef() throws RecognitionException {
		IdentifierDefContext _localctx = new IdentifierDefContext(_ctx, getState());
		enterRule(_localctx, 88, RULE_identifierDef);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(721);
			standardName();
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
	public static class IdentifierUseContext extends ParserRuleContext {
		public StandardNameContext standardName() {
			return getRuleContext(StandardNameContext.class,0);
		}
		public IdentifierUseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_identifierUse; }
	}

	public final IdentifierUseContext identifierUse() throws RecognitionException {
		IdentifierUseContext _localctx = new IdentifierUseContext(_ctx, getState());
		enterRule(_localctx, 90, RULE_identifierUse);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(723);
			standardName();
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
	public static class AssignableContext extends ParserRuleContext {
		public AssignableContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_assignable; }
	 
		public AssignableContext() { }
		public void copyFrom(AssignableContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class SimpleAssignableContext extends AssignableContext {
		public IdentifierUseContext identifierUse() {
			return getRuleContext(IdentifierUseContext.class,0);
		}
		public SimpleAssignableContext(AssignableContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class IndexedAssignableContext extends AssignableContext {
		public AssignableContext assignable() {
			return getRuleContext(AssignableContext.class,0);
		}
		public IndexContext index() {
			return getRuleContext(IndexContext.class,0);
		}
		public IndexedAssignableContext(AssignableContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ThisAssignableContext extends AssignableContext {
		public TerminalNode THIS_INSTANCE() { return getToken(RefLangParser.THIS_INSTANCE, 0); }
		public TerminalNode DOT() { return getToken(RefLangParser.DOT, 0); }
		public IdentifierUseContext identifierUse() {
			return getRuleContext(IdentifierUseContext.class,0);
		}
		public ThisAssignableContext(AssignableContext ctx) { copyFrom(ctx); }
	}

	public final AssignableContext assignable() throws RecognitionException {
		return assignable(0);
	}

	private AssignableContext assignable(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		AssignableContext _localctx = new AssignableContext(_ctx, _parentState);
		AssignableContext _prevctx = _localctx;
		int _startState = 92;
		enterRecursionRule(_localctx, 92, RULE_assignable, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(730);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case NAME_STARTING_UNDERSCORE:
			case NAME_STARTING_LC:
				{
				_localctx = new SimpleAssignableContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;

				setState(726);
				identifierUse();
				}
				break;
			case THIS_INSTANCE:
				{
				_localctx = new ThisAssignableContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(727);
				match(THIS_INSTANCE);
				setState(728);
				match(DOT);
				setState(729);
				identifierUse();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			_ctx.stop = _input.LT(-1);
			setState(736);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,74,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					{
					_localctx = new IndexedAssignableContext(new AssignableContext(_parentctx, _parentState));
					pushNewRecursionContext(_localctx, _startState, RULE_assignable);
					setState(732);
					if (!(precpred(_ctx, 1))) throw new FailedPredicateException(this, "precpred(_ctx, 1)");
					setState(733);
					index();
					}
					} 
				}
				setState(738);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,74,_ctx);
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
	public static class EnumMemberDefContext extends ParserRuleContext {
		public StandardNameContext standardName() {
			return getRuleContext(StandardNameContext.class,0);
		}
		public TerminalNode NL() { return getToken(RefLangParser.NL, 0); }
		public TerminalNode GHOSTED() { return getToken(RefLangParser.GHOSTED, 0); }
		public EnumMemberDefContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_enumMemberDef; }
	}

	public final EnumMemberDefContext enumMemberDef() throws RecognitionException {
		EnumMemberDefContext _localctx = new EnumMemberDefContext(_ctx, getState());
		enterRule(_localctx, 94, RULE_enumMemberDef);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(740);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED) {
				{
				setState(739);
				match(GHOSTED);
				}
			}

			setState(742);
			standardName();
			setState(743);
			match(NL);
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
	public static class MethodNameContext extends ParserRuleContext {
		public StandardNameContext standardName() {
			return getRuleContext(StandardNameContext.class,0);
		}
		public MethodNameContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_methodName; }
	}

	public final MethodNameContext methodName() throws RecognitionException {
		MethodNameContext _localctx = new MethodNameContext(_ctx, getState());
		enterRule(_localctx, 96, RULE_methodName);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(745);
			standardName();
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
	public static class TestNameContext extends ParserRuleContext {
		public TerminalNode NAME_STARTING_TEST_() { return getToken(RefLangParser.NAME_STARTING_TEST_, 0); }
		public TestNameContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_testName; }
	}

	public final TestNameContext testName() throws RecognitionException {
		TestNameContext _localctx = new TestNameContext(_ctx, getState());
		enterRule(_localctx, 98, RULE_testName);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(747);
			match(NAME_STARTING_TEST_);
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
		public TypeNameContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_typeName; }
	 
		public TypeNameContext() { }
		public void copyFrom(TypeNameContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class IntTypeNameContext extends TypeNameContext {
		public TerminalNode INT_NAME() { return getToken(RefLangParser.INT_NAME, 0); }
		public IntTypeNameContext(TypeNameContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ListTypeNameContext extends TypeNameContext {
		public TerminalNode LIST_NAME() { return getToken(RefLangParser.LIST_NAME, 0); }
		public ListTypeNameContext(TypeNameContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class UdtTypeNameContext extends TypeNameContext {
		public TerminalNode NAME_STARTING_UC() { return getToken(RefLangParser.NAME_STARTING_UC, 0); }
		public UdtTypeNameContext(TypeNameContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BoolTypeNameContext extends TypeNameContext {
		public TerminalNode BOOL_NAME() { return getToken(RefLangParser.BOOL_NAME, 0); }
		public BoolTypeNameContext(TypeNameContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class DictTypeNameContext extends TypeNameContext {
		public TerminalNode DICT_NAME() { return getToken(RefLangParser.DICT_NAME, 0); }
		public DictTypeNameContext(TypeNameContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class FloatTypeNameContext extends TypeNameContext {
		public TerminalNode FLOAT_NAME() { return getToken(RefLangParser.FLOAT_NAME, 0); }
		public FloatTypeNameContext(TypeNameContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class StringTypeNameContext extends TypeNameContext {
		public TerminalNode STRING_NAME() { return getToken(RefLangParser.STRING_NAME, 0); }
		public StringTypeNameContext(TypeNameContext ctx) { copyFrom(ctx); }
	}

	public final TypeNameContext typeName() throws RecognitionException {
		TypeNameContext _localctx = new TypeNameContext(_ctx, getState());
		enterRule(_localctx, 100, RULE_typeName);
		try {
			setState(756);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case INT_NAME:
				_localctx = new IntTypeNameContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(749);
				match(INT_NAME);
				}
				break;
			case FLOAT_NAME:
				_localctx = new FloatTypeNameContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(750);
				match(FLOAT_NAME);
				}
				break;
			case BOOL_NAME:
				_localctx = new BoolTypeNameContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(751);
				match(BOOL_NAME);
				}
				break;
			case STRING_NAME:
				_localctx = new StringTypeNameContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(752);
				match(STRING_NAME);
				}
				break;
			case LIST_NAME:
				_localctx = new ListTypeNameContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(753);
				match(LIST_NAME);
				}
				break;
			case DICT_NAME:
				_localctx = new DictTypeNameContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(754);
				match(DICT_NAME);
				}
				break;
			case NAME_STARTING_UC:
				_localctx = new UdtTypeNameContext(_localctx);
				enterOuterAlt(_localctx, 7);
				{
				setState(755);
				match(NAME_STARTING_UC);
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
	public static class ConstantValueContext extends ParserRuleContext {
		public LitBooleanContext litBoolean() {
			return getRuleContext(LitBooleanContext.class,0);
		}
		public LitIntContext litInt() {
			return getRuleContext(LitIntContext.class,0);
		}
		public LitFloatContext litFloat() {
			return getRuleContext(LitFloatContext.class,0);
		}
		public LitStringContext litString() {
			return getRuleContext(LitStringContext.class,0);
		}
		public ConstantValueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_constantValue; }
	}

	public final ConstantValueContext constantValue() throws RecognitionException {
		ConstantValueContext _localctx = new ConstantValueContext(_ctx, getState());
		enterRule(_localctx, 102, RULE_constantValue);
		try {
			setState(762);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case TRUE:
			case FALSE:
				enterOuterAlt(_localctx, 1);
				{
				setState(758);
				litBoolean();
				}
				break;
			case LITERAL_BINARY:
			case LITERAL_HEX:
			case LITERAL_INTEGER:
				enterOuterAlt(_localctx, 2);
				{
				setState(759);
				litInt();
				}
				break;
			case LITERAL_FLOAT:
				enterOuterAlt(_localctx, 3);
				{
				setState(760);
				litFloat();
				}
				break;
			case LITERAL_STRING:
				enterOuterAlt(_localctx, 4);
				{
				setState(761);
				litString();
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
	public static class ArgListContext extends ParserRuleContext {
		public List<ArgumentContext> argument() {
			return getRuleContexts(ArgumentContext.class);
		}
		public ArgumentContext argument(int i) {
			return getRuleContext(ArgumentContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(RefLangParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(RefLangParser.COMMA, i);
		}
		public ArgListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_argList; }
	}

	public final ArgListContext argList() throws RecognitionException {
		ArgListContext _localctx = new ArgListContext(_ctx, getState());
		enterRule(_localctx, 104, RULE_argList);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(764);
			argument();
			setState(769);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(765);
				match(COMMA);
				setState(766);
				argument();
				}
				}
				setState(771);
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
	public static class ArgumentContext extends ParserRuleContext {
		public LambdaContext lambda() {
			return getRuleContext(LambdaContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ArgumentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_argument; }
	}

	public final ArgumentContext argument() throws RecognitionException {
		ArgumentContext _localctx = new ArgumentContext(_ctx, getState());
		enterRule(_localctx, 106, RULE_argument);
		try {
			setState(774);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case LAMBDA:
				enterOuterAlt(_localctx, 1);
				{
				setState(772);
				lambda();
				}
				break;
			case IF_:
			case NEW:
			case INT_NAME:
			case FLOAT_NAME:
			case BOOL_NAME:
			case STRING_NAME:
			case LIST_NAME:
			case DICT_NAME:
			case TRUE:
			case FALSE:
			case NOT:
			case THIS_INSTANCE:
			case OPEN_SQ_BRACKET:
			case OPEN_BRACKET:
			case MINUS:
			case NAME_STARTING_UNDERSCORE:
			case NAME_STARTING_LC:
			case NAME_STARTING_UC:
			case LITERAL_BINARY:
			case LITERAL_HEX:
			case LITERAL_INTEGER:
			case LITERAL_FLOAT:
			case START_INTERPOLATED_STRING:
			case LITERAL_STRING:
				enterOuterAlt(_localctx, 2);
				{
				setState(773);
				expression();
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
	public static class ParamListContext extends ParserRuleContext {
		public List<ParamDefContext> paramDef() {
			return getRuleContexts(ParamDefContext.class);
		}
		public ParamDefContext paramDef(int i) {
			return getRuleContext(ParamDefContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(RefLangParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(RefLangParser.COMMA, i);
		}
		public ParamListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_paramList; }
	}

	public final ParamListContext paramList() throws RecognitionException {
		ParamListContext _localctx = new ParamListContext(_ctx, getState());
		enterRule(_localctx, 108, RULE_paramList);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(776);
			paramDef();
			setState(781);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(777);
				match(COMMA);
				setState(778);
				paramDef();
				}
				}
				setState(783);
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
	public static class IdentifierListContext extends ParserRuleContext {
		public List<IdentifierDefContext> identifierDef() {
			return getRuleContexts(IdentifierDefContext.class);
		}
		public IdentifierDefContext identifierDef(int i) {
			return getRuleContext(IdentifierDefContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(RefLangParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(RefLangParser.COMMA, i);
		}
		public IdentifierListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_identifierList; }
	}

	public final IdentifierListContext identifierList() throws RecognitionException {
		IdentifierListContext _localctx = new IdentifierListContext(_ctx, getState());
		enterRule(_localctx, 110, RULE_identifierList);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(784);
			identifierDef();
			setState(789);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(785);
				match(COMMA);
				setState(786);
				identifierDef();
				}
				}
				setState(791);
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
	public static class ExpressionListContext extends ParserRuleContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(RefLangParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(RefLangParser.COMMA, i);
		}
		public ExpressionListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expressionList; }
	}

	public final ExpressionListContext expressionList() throws RecognitionException {
		ExpressionListContext _localctx = new ExpressionListContext(_ctx, getState());
		enterRule(_localctx, 112, RULE_expressionList);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(792);
			expression();
			setState(797);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(793);
				match(COMMA);
				setState(794);
				expression();
				}
				}
				setState(799);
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
	public static class TypeContext extends ParserRuleContext {
		public TypeTupleContext typeTuple() {
			return getRuleContext(TypeTupleContext.class,0);
		}
		public TypeNameContext typeName() {
			return getRuleContext(TypeNameContext.class,0);
		}
		public TypeGenericContext typeGeneric() {
			return getRuleContext(TypeGenericContext.class,0);
		}
		public TypeFuncContext typeFunc() {
			return getRuleContext(TypeFuncContext.class,0);
		}
		public TypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_type; }
	}

	public final TypeContext type() throws RecognitionException {
		TypeContext _localctx = new TypeContext(_ctx, getState());
		enterRule(_localctx, 114, RULE_type);
		try {
			setState(804);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,83,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(800);
				typeTuple();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(801);
				typeName();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(802);
				typeGeneric();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(803);
				typeFunc();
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
	public static class AssertActualContext extends ParserRuleContext {
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public AssertActualContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_assertActual; }
	}

	public final AssertActualContext assertActual() throws RecognitionException {
		AssertActualContext _localctx = new AssertActualContext(_ctx, getState());
		enterRule(_localctx, 116, RULE_assertActual);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(806);
			expression();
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
	public static class AssertExpectedContext extends ParserRuleContext {
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public AssertExpectedContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_assertExpected; }
	}

	public final AssertExpectedContext assertExpected() throws RecognitionException {
		AssertExpectedContext _localctx = new AssertExpectedContext(_ctx, getState());
		enterRule(_localctx, 118, RULE_assertExpected);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(808);
			expression();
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
	public static class LitValueContext extends ParserRuleContext {
		public LitBooleanContext litBoolean() {
			return getRuleContext(LitBooleanContext.class,0);
		}
		public LitIntContext litInt() {
			return getRuleContext(LitIntContext.class,0);
		}
		public LitFloatContext litFloat() {
			return getRuleContext(LitFloatContext.class,0);
		}
		public LitStringContext litString() {
			return getRuleContext(LitStringContext.class,0);
		}
		public InterpolatedStringContext interpolatedString() {
			return getRuleContext(InterpolatedStringContext.class,0);
		}
		public EnumMemberUseContext enumMemberUse() {
			return getRuleContext(EnumMemberUseContext.class,0);
		}
		public LitValueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_litValue; }
	}

	public final LitValueContext litValue() throws RecognitionException {
		LitValueContext _localctx = new LitValueContext(_ctx, getState());
		enterRule(_localctx, 120, RULE_litValue);
		try {
			setState(816);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case TRUE:
			case FALSE:
				enterOuterAlt(_localctx, 1);
				{
				setState(810);
				litBoolean();
				}
				break;
			case LITERAL_BINARY:
			case LITERAL_HEX:
			case LITERAL_INTEGER:
				enterOuterAlt(_localctx, 2);
				{
				setState(811);
				litInt();
				}
				break;
			case LITERAL_FLOAT:
				enterOuterAlt(_localctx, 3);
				{
				setState(812);
				litFloat();
				}
				break;
			case LITERAL_STRING:
				enterOuterAlt(_localctx, 4);
				{
				setState(813);
				litString();
				}
				break;
			case START_INTERPOLATED_STRING:
				enterOuterAlt(_localctx, 5);
				{
				setState(814);
				interpolatedString();
				}
				break;
			case INT_NAME:
			case FLOAT_NAME:
			case BOOL_NAME:
			case STRING_NAME:
			case LIST_NAME:
			case DICT_NAME:
			case NAME_STARTING_UC:
				enterOuterAlt(_localctx, 6);
				{
				setState(815);
				enumMemberUse();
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
	public static class LitBooleanContext extends ParserRuleContext {
		public LitBooleanContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_litBoolean; }
	 
		public LitBooleanContext() { }
		public void copyFrom(LitBooleanContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LitBooleanFalseContext extends LitBooleanContext {
		public TerminalNode FALSE() { return getToken(RefLangParser.FALSE, 0); }
		public LitBooleanFalseContext(LitBooleanContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LitBooleanTrueContext extends LitBooleanContext {
		public TerminalNode TRUE() { return getToken(RefLangParser.TRUE, 0); }
		public LitBooleanTrueContext(LitBooleanContext ctx) { copyFrom(ctx); }
	}

	public final LitBooleanContext litBoolean() throws RecognitionException {
		LitBooleanContext _localctx = new LitBooleanContext(_ctx, getState());
		enterRule(_localctx, 122, RULE_litBoolean);
		try {
			setState(820);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case TRUE:
				_localctx = new LitBooleanTrueContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(818);
				match(TRUE);
				}
				break;
			case FALSE:
				_localctx = new LitBooleanFalseContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(819);
				match(FALSE);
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
	public static class LitIntContext extends ParserRuleContext {
		public LitIntContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_litInt; }
	 
		public LitIntContext() { }
		public void copyFrom(LitIntContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LitBinaryContext extends LitIntContext {
		public TerminalNode LITERAL_BINARY() { return getToken(RefLangParser.LITERAL_BINARY, 0); }
		public LitBinaryContext(LitIntContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LitIntegerContext extends LitIntContext {
		public TerminalNode LITERAL_INTEGER() { return getToken(RefLangParser.LITERAL_INTEGER, 0); }
		public LitIntegerContext(LitIntContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LitHexContext extends LitIntContext {
		public TerminalNode LITERAL_HEX() { return getToken(RefLangParser.LITERAL_HEX, 0); }
		public LitHexContext(LitIntContext ctx) { copyFrom(ctx); }
	}

	public final LitIntContext litInt() throws RecognitionException {
		LitIntContext _localctx = new LitIntContext(_ctx, getState());
		enterRule(_localctx, 124, RULE_litInt);
		try {
			setState(825);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case LITERAL_INTEGER:
				_localctx = new LitIntegerContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(822);
				match(LITERAL_INTEGER);
				}
				break;
			case LITERAL_BINARY:
				_localctx = new LitBinaryContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(823);
				match(LITERAL_BINARY);
				}
				break;
			case LITERAL_HEX:
				_localctx = new LitHexContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(824);
				match(LITERAL_HEX);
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
	public static class LitFloatContext extends ParserRuleContext {
		public TerminalNode LITERAL_FLOAT() { return getToken(RefLangParser.LITERAL_FLOAT, 0); }
		public LitFloatContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_litFloat; }
	}

	public final LitFloatContext litFloat() throws RecognitionException {
		LitFloatContext _localctx = new LitFloatContext(_ctx, getState());
		enterRule(_localctx, 126, RULE_litFloat);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(827);
			match(LITERAL_FLOAT);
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
	public static class LitStringContext extends ParserRuleContext {
		public TerminalNode LITERAL_STRING() { return getToken(RefLangParser.LITERAL_STRING, 0); }
		public LitStringContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_litString; }
	}

	public final LitStringContext litString() throws RecognitionException {
		LitStringContext _localctx = new LitStringContext(_ctx, getState());
		enterRule(_localctx, 128, RULE_litString);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(829);
			match(LITERAL_STRING);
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
	public static class InterpolatedStringContext extends ParserRuleContext {
		public TerminalNode START_INTERPOLATED_STRING() { return getToken(RefLangParser.START_INTERPOLATED_STRING, 0); }
		public TerminalNode DOUBLE_QUOTES() { return getToken(RefLangParser.DOUBLE_QUOTES, 0); }
		public List<SegmentContext> segment() {
			return getRuleContexts(SegmentContext.class);
		}
		public SegmentContext segment(int i) {
			return getRuleContext(SegmentContext.class,i);
		}
		public InterpolatedStringContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_interpolatedString; }
	}

	public final InterpolatedStringContext interpolatedString() throws RecognitionException {
		InterpolatedStringContext _localctx = new InterpolatedStringContext(_ctx, getState());
		enterRule(_localctx, 130, RULE_interpolatedString);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(831);
			match(START_INTERPOLATED_STRING);
			setState(835);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==OPEN_BRACE || _la==Grapheme) {
				{
				{
				setState(832);
				segment();
				}
				}
				setState(837);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(838);
			match(DOUBLE_QUOTES);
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
	public static class SegmentContext extends ParserRuleContext {
		public InterpolatedStringTextContext interpolatedStringText() {
			return getRuleContext(InterpolatedStringTextContext.class,0);
		}
		public InterpolatedStringExpressionContext interpolatedStringExpression() {
			return getRuleContext(InterpolatedStringExpressionContext.class,0);
		}
		public SegmentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_segment; }
	}

	public final SegmentContext segment() throws RecognitionException {
		SegmentContext _localctx = new SegmentContext(_ctx, getState());
		enterRule(_localctx, 132, RULE_segment);
		try {
			setState(842);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case Grapheme:
				enterOuterAlt(_localctx, 1);
				{
				setState(840);
				interpolatedStringText();
				}
				break;
			case OPEN_BRACE:
				enterOuterAlt(_localctx, 2);
				{
				setState(841);
				interpolatedStringExpression();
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
	public static class InterpolatedStringTextContext extends ParserRuleContext {
		public List<TerminalNode> Grapheme() { return getTokens(RefLangParser.Grapheme); }
		public TerminalNode Grapheme(int i) {
			return getToken(RefLangParser.Grapheme, i);
		}
		public InterpolatedStringTextContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_interpolatedStringText; }
	}

	public final InterpolatedStringTextContext interpolatedStringText() throws RecognitionException {
		InterpolatedStringTextContext _localctx = new InterpolatedStringTextContext(_ctx, getState());
		enterRule(_localctx, 134, RULE_interpolatedStringText);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(845); 
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					{
					setState(844);
					match(Grapheme);
					}
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(847); 
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,89,_ctx);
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
	public static class InterpolatedStringExpressionContext extends ParserRuleContext {
		public TerminalNode OPEN_BRACE() { return getToken(RefLangParser.OPEN_BRACE, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode CLOSE_BRACE() { return getToken(RefLangParser.CLOSE_BRACE, 0); }
		public InterpolatedStringExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_interpolatedStringExpression; }
	}

	public final InterpolatedStringExpressionContext interpolatedStringExpression() throws RecognitionException {
		InterpolatedStringExpressionContext _localctx = new InterpolatedStringExpressionContext(_ctx, getState());
		enterRule(_localctx, 136, RULE_interpolatedStringExpression);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(849);
			match(OPEN_BRACE);
			setState(850);
			expression();
			setState(851);
			match(CLOSE_BRACE);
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
	public static class EnumMemberUseContext extends ParserRuleContext {
		public TypeNameContext typeName() {
			return getRuleContext(TypeNameContext.class,0);
		}
		public TerminalNode DOT() { return getToken(RefLangParser.DOT, 0); }
		public IdentifierUseContext identifierUse() {
			return getRuleContext(IdentifierUseContext.class,0);
		}
		public EnumMemberUseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_enumMemberUse; }
	}

	public final EnumMemberUseContext enumMemberUse() throws RecognitionException {
		EnumMemberUseContext _localctx = new EnumMemberUseContext(_ctx, getState());
		enterRule(_localctx, 138, RULE_enumMemberUse);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(853);
			typeName();
			setState(854);
			match(DOT);
			setState(855);
			identifierUse();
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
	public static class IndexContext extends ParserRuleContext {
		public TerminalNode OPEN_SQ_BRACKET() { return getToken(RefLangParser.OPEN_SQ_BRACKET, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode CLOSE_SQ_BRACKET() { return getToken(RefLangParser.CLOSE_SQ_BRACKET, 0); }
		public IndexContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_index; }
	}

	public final IndexContext index() throws RecognitionException {
		IndexContext _localctx = new IndexContext(_ctx, getState());
		enterRule(_localctx, 140, RULE_index);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(857);
			match(OPEN_SQ_BRACKET);
			setState(858);
			expression();
			setState(859);
			match(CLOSE_SQ_BRACKET);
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
	public static class BinaryExpressionLabelContext extends ExpressionContext {
		public BinaryExpressionContext binaryExpression() {
			return getRuleContext(BinaryExpressionContext.class,0);
		}
		public BinaryExpressionLabelContext(ExpressionContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NewInstanceExpressionContext extends ExpressionContext {
		public NewInstanceContext newInstance() {
			return getRuleContext(NewInstanceContext.class,0);
		}
		public NewInstanceExpressionContext(ExpressionContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class IfExpressionContext extends ExpressionContext {
		public ExpressionContext condition;
		public ExpressionContext trueExpr;
		public ExpressionContext falseExpr;
		public TerminalNode IF_() { return getToken(RefLangParser.IF_, 0); }
		public TerminalNode OPEN_BRACKET() { return getToken(RefLangParser.OPEN_BRACKET, 0); }
		public List<TerminalNode> COMMA() { return getTokens(RefLangParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(RefLangParser.COMMA, i);
		}
		public TerminalNode CLOSE_BRACKET() { return getToken(RefLangParser.CLOSE_BRACKET, 0); }
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public IfExpressionContext(ExpressionContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TermExpressionContext extends ExpressionContext {
		public TermContext term() {
			return getRuleContext(TermContext.class,0);
		}
		public TermExpressionContext(ExpressionContext ctx) { copyFrom(ctx); }
	}

	public final ExpressionContext expression() throws RecognitionException {
		ExpressionContext _localctx = new ExpressionContext(_ctx, getState());
		enterRule(_localctx, 142, RULE_expression);
		try {
			setState(873);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,90,_ctx) ) {
			case 1:
				_localctx = new NewInstanceExpressionContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(861);
				newInstance();
				}
				break;
			case 2:
				_localctx = new TermExpressionContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(862);
				term(0);
				}
				break;
			case 3:
				_localctx = new BinaryExpressionLabelContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(863);
				binaryExpression();
				}
				break;
			case 4:
				_localctx = new IfExpressionContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(864);
				match(IF_);
				setState(865);
				match(OPEN_BRACKET);
				setState(866);
				((IfExpressionContext)_localctx).condition = expression();
				setState(867);
				match(COMMA);
				setState(868);
				((IfExpressionContext)_localctx).trueExpr = expression();
				setState(869);
				match(COMMA);
				setState(870);
				((IfExpressionContext)_localctx).falseExpr = expression();
				setState(871);
				match(CLOSE_BRACKET);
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
	public static class TermContext extends ParserRuleContext {
		public TermContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_term; }
	 
		public TermContext() { }
		public void copyFrom(TermContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class IdentifierUseTermContext extends TermContext {
		public IdentifierUseContext identifierUse() {
			return getRuleContext(IdentifierUseContext.class,0);
		}
		public IdentifierUseTermContext(TermContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class MethodCallTermContext extends TermContext {
		public MethodCallContext methodCall() {
			return getRuleContext(MethodCallContext.class,0);
		}
		public MethodCallTermContext(TermContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class IndexedTermContext extends TermContext {
		public TermContext term() {
			return getRuleContext(TermContext.class,0);
		}
		public IndexContext index() {
			return getRuleContext(IndexContext.class,0);
		}
		public IndexedTermContext(TermContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LitValueTermContext extends TermContext {
		public LitValueContext litValue() {
			return getRuleContext(LitValueContext.class,0);
		}
		public LitValueTermContext(TermContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class DictionaryTermContext extends TermContext {
		public DictionaryContext dictionary() {
			return getRuleContext(DictionaryContext.class,0);
		}
		public DictionaryTermContext(TermContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class UnaryExpressionTermContext extends TermContext {
		public UnaryExpressionContext unaryExpression() {
			return getRuleContext(UnaryExpressionContext.class,0);
		}
		public UnaryExpressionTermContext(TermContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BracketedExpressionTermContext extends TermContext {
		public BracketedExpressionContext bracketedExpression() {
			return getRuleContext(BracketedExpressionContext.class,0);
		}
		public BracketedExpressionTermContext(TermContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ChainableTermContext extends TermContext {
		public TermContext term() {
			return getRuleContext(TermContext.class,0);
		}
		public TerminalNode DOT() { return getToken(RefLangParser.DOT, 0); }
		public ChainableContext chainable() {
			return getRuleContext(ChainableContext.class,0);
		}
		public ChainableTermContext(TermContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TupleTermContext extends TermContext {
		public TupleContext tuple() {
			return getRuleContext(TupleContext.class,0);
		}
		public TupleTermContext(TermContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ThisInstanceTermContext extends TermContext {
		public ThisInstanceContext thisInstance() {
			return getRuleContext(ThisInstanceContext.class,0);
		}
		public ThisInstanceTermContext(TermContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ListTermContext extends TermContext {
		public ListContext list() {
			return getRuleContext(ListContext.class,0);
		}
		public ListTermContext(TermContext ctx) { copyFrom(ctx); }
	}

	public final TermContext term() throws RecognitionException {
		return term(0);
	}

	private TermContext term(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		TermContext _localctx = new TermContext(_ctx, _parentState);
		TermContext _prevctx = _localctx;
		int _startState = 144;
		enterRecursionRule(_localctx, 144, RULE_term, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(885);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,91,_ctx) ) {
			case 1:
				{
				_localctx = new ThisInstanceTermContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;

				setState(876);
				thisInstance();
				}
				break;
			case 2:
				{
				_localctx = new BracketedExpressionTermContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(877);
				bracketedExpression();
				}
				break;
			case 3:
				{
				_localctx = new UnaryExpressionTermContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(878);
				unaryExpression();
				}
				break;
			case 4:
				{
				_localctx = new LitValueTermContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(879);
				litValue();
				}
				break;
			case 5:
				{
				_localctx = new ListTermContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(880);
				list();
				}
				break;
			case 6:
				{
				_localctx = new DictionaryTermContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(881);
				dictionary();
				}
				break;
			case 7:
				{
				_localctx = new TupleTermContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(882);
				tuple();
				}
				break;
			case 8:
				{
				_localctx = new IdentifierUseTermContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(883);
				identifierUse();
				}
				break;
			case 9:
				{
				_localctx = new MethodCallTermContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(884);
				methodCall();
				}
				break;
			}
			_ctx.stop = _input.LT(-1);
			setState(894);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,93,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(892);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,92,_ctx) ) {
					case 1:
						{
						_localctx = new IndexedTermContext(new TermContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_term);
						setState(887);
						if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
						setState(888);
						index();
						}
						break;
					case 2:
						{
						_localctx = new ChainableTermContext(new TermContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_term);
						setState(889);
						if (!(precpred(_ctx, 1))) throw new FailedPredicateException(this, "precpred(_ctx, 1)");
						setState(890);
						match(DOT);
						setState(891);
						chainable();
						}
						break;
					}
					} 
				}
				setState(896);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,93,_ctx);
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
	public static class ChainableContext extends ParserRuleContext {
		public IdentifierUseContext identifierUse() {
			return getRuleContext(IdentifierUseContext.class,0);
		}
		public MethodCallContext methodCall() {
			return getRuleContext(MethodCallContext.class,0);
		}
		public ChainableContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_chainable; }
	}

	public final ChainableContext chainable() throws RecognitionException {
		ChainableContext _localctx = new ChainableContext(_ctx, getState());
		enterRule(_localctx, 146, RULE_chainable);
		try {
			setState(899);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,94,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(897);
				identifierUse();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(898);
				methodCall();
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
	public static class ThisInstanceContext extends ParserRuleContext {
		public TerminalNode THIS_INSTANCE() { return getToken(RefLangParser.THIS_INSTANCE, 0); }
		public ThisInstanceContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_thisInstance; }
	}

	public final ThisInstanceContext thisInstance() throws RecognitionException {
		ThisInstanceContext _localctx = new ThisInstanceContext(_ctx, getState());
		enterRule(_localctx, 148, RULE_thisInstance);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(901);
			match(THIS_INSTANCE);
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
	public static class BracketedExpressionContext extends ParserRuleContext {
		public TerminalNode OPEN_BRACKET() { return getToken(RefLangParser.OPEN_BRACKET, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode CLOSE_BRACKET() { return getToken(RefLangParser.CLOSE_BRACKET, 0); }
		public BracketedExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_bracketedExpression; }
	}

	public final BracketedExpressionContext bracketedExpression() throws RecognitionException {
		BracketedExpressionContext _localctx = new BracketedExpressionContext(_ctx, getState());
		enterRule(_localctx, 150, RULE_bracketedExpression);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(903);
			match(OPEN_BRACKET);
			setState(904);
			expression();
			setState(905);
			match(CLOSE_BRACKET);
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
	public static class UnaryExpressionContext extends ParserRuleContext {
		public NegateNumericContext negateNumeric() {
			return getRuleContext(NegateNumericContext.class,0);
		}
		public NegateLogicalContext negateLogical() {
			return getRuleContext(NegateLogicalContext.class,0);
		}
		public UnaryExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_unaryExpression; }
	}

	public final UnaryExpressionContext unaryExpression() throws RecognitionException {
		UnaryExpressionContext _localctx = new UnaryExpressionContext(_ctx, getState());
		enterRule(_localctx, 152, RULE_unaryExpression);
		try {
			setState(909);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case MINUS:
				enterOuterAlt(_localctx, 1);
				{
				setState(907);
				negateNumeric();
				}
				break;
			case NOT:
				enterOuterAlt(_localctx, 2);
				{
				setState(908);
				negateLogical();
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
	public static class NegateNumericContext extends ParserRuleContext {
		public TerminalNode MINUS() { return getToken(RefLangParser.MINUS, 0); }
		public TermContext term() {
			return getRuleContext(TermContext.class,0);
		}
		public NegateNumericContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_negateNumeric; }
	}

	public final NegateNumericContext negateNumeric() throws RecognitionException {
		NegateNumericContext _localctx = new NegateNumericContext(_ctx, getState());
		enterRule(_localctx, 154, RULE_negateNumeric);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(911);
			match(MINUS);
			setState(912);
			term(0);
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
	public static class NegateLogicalContext extends ParserRuleContext {
		public TerminalNode NOT() { return getToken(RefLangParser.NOT, 0); }
		public TermContext term() {
			return getRuleContext(TermContext.class,0);
		}
		public NegateLogicalContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_negateLogical; }
	}

	public final NegateLogicalContext negateLogical() throws RecognitionException {
		NegateLogicalContext _localctx = new NegateLogicalContext(_ctx, getState());
		enterRule(_localctx, 156, RULE_negateLogical);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(914);
			match(NOT);
			setState(915);
			term(0);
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
	public static class BinaryExpressionContext extends ParserRuleContext {
		public TermContext left;
		public ExpressionContext right;
		public BinaryOperatorContext binaryOperator() {
			return getRuleContext(BinaryOperatorContext.class,0);
		}
		public TermContext term() {
			return getRuleContext(TermContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public BinaryExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_binaryExpression; }
	}

	public final BinaryExpressionContext binaryExpression() throws RecognitionException {
		BinaryExpressionContext _localctx = new BinaryExpressionContext(_ctx, getState());
		enterRule(_localctx, 158, RULE_binaryExpression);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(917);
			((BinaryExpressionContext)_localctx).left = term(0);
			setState(918);
			binaryOperator();
			setState(919);
			((BinaryExpressionContext)_localctx).right = expression();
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
	public static class ListContext extends ParserRuleContext {
		public TerminalNode OPEN_SQ_BRACKET() { return getToken(RefLangParser.OPEN_SQ_BRACKET, 0); }
		public ExpressionListContext expressionList() {
			return getRuleContext(ExpressionListContext.class,0);
		}
		public TerminalNode CLOSE_SQ_BRACKET() { return getToken(RefLangParser.CLOSE_SQ_BRACKET, 0); }
		public ListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_list; }
	}

	public final ListContext list() throws RecognitionException {
		ListContext _localctx = new ListContext(_ctx, getState());
		enterRule(_localctx, 160, RULE_list);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(921);
			match(OPEN_SQ_BRACKET);
			setState(922);
			expressionList();
			setState(923);
			match(CLOSE_SQ_BRACKET);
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
	public static class TupleContext extends ParserRuleContext {
		public TerminalNode OPEN_BRACKET() { return getToken(RefLangParser.OPEN_BRACKET, 0); }
		public ExpressionListContext expressionList() {
			return getRuleContext(ExpressionListContext.class,0);
		}
		public TerminalNode CLOSE_BRACKET() { return getToken(RefLangParser.CLOSE_BRACKET, 0); }
		public TupleContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_tuple; }
	}

	public final TupleContext tuple() throws RecognitionException {
		TupleContext _localctx = new TupleContext(_ctx, getState());
		enterRule(_localctx, 162, RULE_tuple);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(925);
			match(OPEN_BRACKET);
			setState(926);
			expressionList();
			setState(927);
			match(CLOSE_BRACKET);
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
	public static class DictionaryContext extends ParserRuleContext {
		public TerminalNode OPEN_SQ_BRACKET() { return getToken(RefLangParser.OPEN_SQ_BRACKET, 0); }
		public KvpListContext kvpList() {
			return getRuleContext(KvpListContext.class,0);
		}
		public TerminalNode CLOSE_SQ_BRACKET() { return getToken(RefLangParser.CLOSE_SQ_BRACKET, 0); }
		public DictionaryContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_dictionary; }
	}

	public final DictionaryContext dictionary() throws RecognitionException {
		DictionaryContext _localctx = new DictionaryContext(_ctx, getState());
		enterRule(_localctx, 164, RULE_dictionary);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(929);
			match(OPEN_SQ_BRACKET);
			setState(930);
			kvpList();
			setState(931);
			match(CLOSE_SQ_BRACKET);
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
	public static class KvpListContext extends ParserRuleContext {
		public List<KvpContext> kvp() {
			return getRuleContexts(KvpContext.class);
		}
		public KvpContext kvp(int i) {
			return getRuleContext(KvpContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(RefLangParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(RefLangParser.COMMA, i);
		}
		public KvpListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_kvpList; }
	}

	public final KvpListContext kvpList() throws RecognitionException {
		KvpListContext _localctx = new KvpListContext(_ctx, getState());
		enterRule(_localctx, 166, RULE_kvpList);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(933);
			kvp();
			setState(938);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(934);
				match(COMMA);
				setState(935);
				kvp();
				}
				}
				setState(940);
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
	public static class KvpContext extends ParserRuleContext {
		public ExpressionContext key;
		public ExpressionContext value;
		public TerminalNode COLON() { return getToken(RefLangParser.COLON, 0); }
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public KvpContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_kvp; }
	}

	public final KvpContext kvp() throws RecognitionException {
		KvpContext _localctx = new KvpContext(_ctx, getState());
		enterRule(_localctx, 168, RULE_kvp);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(941);
			((KvpContext)_localctx).key = expression();
			setState(942);
			match(COLON);
			setState(943);
			((KvpContext)_localctx).value = expression();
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
		public MethodNameContext methodName() {
			return getRuleContext(MethodNameContext.class,0);
		}
		public TerminalNode OPEN_BRACKET() { return getToken(RefLangParser.OPEN_BRACKET, 0); }
		public TerminalNode CLOSE_BRACKET() { return getToken(RefLangParser.CLOSE_BRACKET, 0); }
		public ArgListContext argList() {
			return getRuleContext(ArgListContext.class,0);
		}
		public MethodCallContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_methodCall; }
	}

	public final MethodCallContext methodCall() throws RecognitionException {
		MethodCallContext _localctx = new MethodCallContext(_ctx, getState());
		enterRule(_localctx, 170, RULE_methodCall);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(945);
			methodName();
			setState(946);
			match(OPEN_BRACKET);
			setState(948);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 8052436134812197120L) != 0) || ((((_la - 65)) & ~0x3f) == 0 && ((1L << (_la - 65)) & 2187213164801L) != 0)) {
				{
				setState(947);
				argList();
				}
			}

			setState(950);
			match(CLOSE_BRACKET);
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
	public static class BinaryOperatorContext extends ParserRuleContext {
		public BinaryOperatorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_binaryOperator; }
	 
		public BinaryOperatorContext() { }
		public void copyFrom(BinaryOperatorContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class OpPLUSContext extends BinaryOperatorContext {
		public TerminalNode PLUS() { return getToken(RefLangParser.PLUS, 0); }
		public OpPLUSContext(BinaryOperatorContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class OpREF_NOT_EQUALContext extends BinaryOperatorContext {
		public TerminalNode NOT_EQUAL() { return getToken(RefLangParser.NOT_EQUAL, 0); }
		public OpREF_NOT_EQUALContext(BinaryOperatorContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class OpANDContext extends BinaryOperatorContext {
		public TerminalNode AND() { return getToken(RefLangParser.AND, 0); }
		public OpANDContext(BinaryOperatorContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class OpDIVIDEContext extends BinaryOperatorContext {
		public TerminalNode DIVIDE() { return getToken(RefLangParser.DIVIDE, 0); }
		public OpDIVIDEContext(BinaryOperatorContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class OpMULTContext extends BinaryOperatorContext {
		public TerminalNode MULT() { return getToken(RefLangParser.MULT, 0); }
		public OpMULTContext(BinaryOperatorContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class OpGEContext extends BinaryOperatorContext {
		public TerminalNode GE() { return getToken(RefLangParser.GE, 0); }
		public OpGEContext(BinaryOperatorContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class OpREF_EQUALContext extends BinaryOperatorContext {
		public TerminalNode EQUAL() { return getToken(RefLangParser.EQUAL, 0); }
		public OpREF_EQUALContext(BinaryOperatorContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class OpLEContext extends BinaryOperatorContext {
		public TerminalNode LE() { return getToken(RefLangParser.LE, 0); }
		public OpLEContext(BinaryOperatorContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class OpORContext extends BinaryOperatorContext {
		public TerminalNode OR() { return getToken(RefLangParser.OR, 0); }
		public OpORContext(BinaryOperatorContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class OpMODContext extends BinaryOperatorContext {
		public TerminalNode MOD() { return getToken(RefLangParser.MOD, 0); }
		public OpMODContext(BinaryOperatorContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class OpEQUALContext extends BinaryOperatorContext {
		public TerminalNode EQUAL() { return getToken(RefLangParser.EQUAL, 0); }
		public OpEQUALContext(BinaryOperatorContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class OpGTContext extends BinaryOperatorContext {
		public TerminalNode GT() { return getToken(RefLangParser.GT, 0); }
		public OpGTContext(BinaryOperatorContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class OpPOWERContext extends BinaryOperatorContext {
		public TerminalNode POWER() { return getToken(RefLangParser.POWER, 0); }
		public OpPOWERContext(BinaryOperatorContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class OpNOT_EQUALContext extends BinaryOperatorContext {
		public TerminalNode NOT_EQUAL() { return getToken(RefLangParser.NOT_EQUAL, 0); }
		public OpNOT_EQUALContext(BinaryOperatorContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class OpLTContext extends BinaryOperatorContext {
		public TerminalNode LT() { return getToken(RefLangParser.LT, 0); }
		public OpLTContext(BinaryOperatorContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class OpMINUSContext extends BinaryOperatorContext {
		public TerminalNode MINUS() { return getToken(RefLangParser.MINUS, 0); }
		public OpMINUSContext(BinaryOperatorContext ctx) { copyFrom(ctx); }
	}

	public final BinaryOperatorContext binaryOperator() throws RecognitionException {
		BinaryOperatorContext _localctx = new BinaryOperatorContext(_ctx, getState());
		enterRule(_localctx, 172, RULE_binaryOperator);
		try {
			setState(968);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,98,_ctx) ) {
			case 1:
				_localctx = new OpEQUALContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(952);
				match(EQUAL);
				}
				break;
			case 2:
				_localctx = new OpNOT_EQUALContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(953);
				match(NOT_EQUAL);
				}
				break;
			case 3:
				_localctx = new OpREF_EQUALContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(954);
				match(EQUAL);
				}
				break;
			case 4:
				_localctx = new OpREF_NOT_EQUALContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(955);
				match(NOT_EQUAL);
				}
				break;
			case 5:
				_localctx = new OpGTContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(956);
				match(GT);
				}
				break;
			case 6:
				_localctx = new OpLTContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(957);
				match(LT);
				}
				break;
			case 7:
				_localctx = new OpGEContext(_localctx);
				enterOuterAlt(_localctx, 7);
				{
				setState(958);
				match(GE);
				}
				break;
			case 8:
				_localctx = new OpLEContext(_localctx);
				enterOuterAlt(_localctx, 8);
				{
				setState(959);
				match(LE);
				}
				break;
			case 9:
				_localctx = new OpMULTContext(_localctx);
				enterOuterAlt(_localctx, 9);
				{
				setState(960);
				match(MULT);
				}
				break;
			case 10:
				_localctx = new OpDIVIDEContext(_localctx);
				enterOuterAlt(_localctx, 10);
				{
				setState(961);
				match(DIVIDE);
				}
				break;
			case 11:
				_localctx = new OpPLUSContext(_localctx);
				enterOuterAlt(_localctx, 11);
				{
				setState(962);
				match(PLUS);
				}
				break;
			case 12:
				_localctx = new OpMINUSContext(_localctx);
				enterOuterAlt(_localctx, 12);
				{
				setState(963);
				match(MINUS);
				}
				break;
			case 13:
				_localctx = new OpANDContext(_localctx);
				enterOuterAlt(_localctx, 13);
				{
				setState(964);
				match(AND);
				}
				break;
			case 14:
				_localctx = new OpORContext(_localctx);
				enterOuterAlt(_localctx, 14);
				{
				setState(965);
				match(OR);
				}
				break;
			case 15:
				_localctx = new OpMODContext(_localctx);
				enterOuterAlt(_localctx, 15);
				{
				setState(966);
				match(MOD);
				}
				break;
			case 16:
				_localctx = new OpPOWERContext(_localctx);
				enterOuterAlt(_localctx, 16);
				{
				setState(967);
				match(POWER);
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
	public static class NewInstanceContext extends ParserRuleContext {
		public TerminalNode NEW() { return getToken(RefLangParser.NEW, 0); }
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public TerminalNode OPEN_BRACKET() { return getToken(RefLangParser.OPEN_BRACKET, 0); }
		public TerminalNode CLOSE_BRACKET() { return getToken(RefLangParser.CLOSE_BRACKET, 0); }
		public ArgListContext argList() {
			return getRuleContext(ArgListContext.class,0);
		}
		public NewInstanceContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_newInstance; }
	}

	public final NewInstanceContext newInstance() throws RecognitionException {
		NewInstanceContext _localctx = new NewInstanceContext(_ctx, getState());
		enterRule(_localctx, 174, RULE_newInstance);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(970);
			match(NEW);
			setState(971);
			type();
			setState(972);
			match(OPEN_BRACKET);
			setState(974);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 8052436134812197120L) != 0) || ((((_la - 65)) & ~0x3f) == 0 && ((1L << (_la - 65)) & 2187213164801L) != 0)) {
				{
				setState(973);
				argList();
				}
			}

			setState(976);
			match(CLOSE_BRACKET);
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
	public static class ParamDefContext extends ParserRuleContext {
		public IdentifierDefContext identifierDef() {
			return getRuleContext(IdentifierDefContext.class,0);
		}
		public TerminalNode AS() { return getToken(RefLangParser.AS, 0); }
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public ParamDefContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_paramDef; }
	}

	public final ParamDefContext paramDef() throws RecognitionException {
		ParamDefContext _localctx = new ParamDefContext(_ctx, getState());
		enterRule(_localctx, 176, RULE_paramDef);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(978);
			identifierDef();
			setState(979);
			match(AS);
			setState(980);
			type();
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
	public static class TypeGenericContext extends ParserRuleContext {
		public TypeNameContext typeName() {
			return getRuleContext(TypeNameContext.class,0);
		}
		public TerminalNode LT() { return getToken(RefLangParser.LT, 0); }
		public TerminalNode OF() { return getToken(RefLangParser.OF, 0); }
		public List<TypeContext> type() {
			return getRuleContexts(TypeContext.class);
		}
		public TypeContext type(int i) {
			return getRuleContext(TypeContext.class,i);
		}
		public TerminalNode GT() { return getToken(RefLangParser.GT, 0); }
		public List<TerminalNode> COMMA() { return getTokens(RefLangParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(RefLangParser.COMMA, i);
		}
		public TypeGenericContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_typeGeneric; }
	}

	public final TypeGenericContext typeGeneric() throws RecognitionException {
		TypeGenericContext _localctx = new TypeGenericContext(_ctx, getState());
		enterRule(_localctx, 178, RULE_typeGeneric);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(982);
			typeName();
			setState(983);
			match(LT);
			setState(984);
			match(OF);
			setState(985);
			type();
			setState(990);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(986);
				match(COMMA);
				setState(987);
				type();
				}
				}
				setState(992);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(993);
			match(GT);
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
	public static class TypeFuncContext extends ParserRuleContext {
		public TerminalNode FUNC_NAME() { return getToken(RefLangParser.FUNC_NAME, 0); }
		public TerminalNode LT() { return getToken(RefLangParser.LT, 0); }
		public TerminalNode OF() { return getToken(RefLangParser.OF, 0); }
		public List<TypeContext> type() {
			return getRuleContexts(TypeContext.class);
		}
		public TypeContext type(int i) {
			return getRuleContext(TypeContext.class,i);
		}
		public TerminalNode ARROW() { return getToken(RefLangParser.ARROW, 0); }
		public TerminalNode GT() { return getToken(RefLangParser.GT, 0); }
		public List<TerminalNode> COMMA() { return getTokens(RefLangParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(RefLangParser.COMMA, i);
		}
		public TypeFuncContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_typeFunc; }
	}

	public final TypeFuncContext typeFunc() throws RecognitionException {
		TypeFuncContext _localctx = new TypeFuncContext(_ctx, getState());
		enterRule(_localctx, 180, RULE_typeFunc);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(995);
			match(FUNC_NAME);
			setState(996);
			match(LT);
			setState(997);
			match(OF);
			setState(998);
			type();
			setState(1003);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(999);
				match(COMMA);
				setState(1000);
				type();
				}
				}
				setState(1005);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(1006);
			match(ARROW);
			setState(1007);
			type();
			setState(1008);
			match(GT);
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
	public static class TypeTupleContext extends ParserRuleContext {
		public TerminalNode OPEN_BRACKET() { return getToken(RefLangParser.OPEN_BRACKET, 0); }
		public List<TypeContext> type() {
			return getRuleContexts(TypeContext.class);
		}
		public TypeContext type(int i) {
			return getRuleContext(TypeContext.class,i);
		}
		public TerminalNode CLOSE_BRACKET() { return getToken(RefLangParser.CLOSE_BRACKET, 0); }
		public List<TerminalNode> COMMA() { return getTokens(RefLangParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(RefLangParser.COMMA, i);
		}
		public TypeTupleContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_typeTuple; }
	}

	public final TypeTupleContext typeTuple() throws RecognitionException {
		TypeTupleContext _localctx = new TypeTupleContext(_ctx, getState());
		enterRule(_localctx, 182, RULE_typeTuple);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1010);
			match(OPEN_BRACKET);
			setState(1011);
			type();
			setState(1014); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(1012);
				match(COMMA);
				setState(1013);
				type();
				}
				}
				setState(1016); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==COMMA );
			setState(1018);
			match(CLOSE_BRACKET);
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
	public static class LambdaContext extends ParserRuleContext {
		public TerminalNode LAMBDA() { return getToken(RefLangParser.LAMBDA, 0); }
		public IdentifierListContext identifierList() {
			return getRuleContext(IdentifierListContext.class,0);
		}
		public TerminalNode ARROW() { return getToken(RefLangParser.ARROW, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public LambdaContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_lambda; }
	}

	public final LambdaContext lambda() throws RecognitionException {
		LambdaContext _localctx = new LambdaContext(_ctx, getState());
		enterRule(_localctx, 184, RULE_lambda);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1020);
			match(LAMBDA);
			setState(1021);
			identifierList();
			setState(1022);
			match(ARROW);
			setState(1023);
			expression();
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
		case 46:
			return assignable_sempred((AssignableContext)_localctx, predIndex);
		case 72:
			return term_sempred((TermContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean assignable_sempred(AssignableContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return precpred(_ctx, 1);
		}
		return true;
	}
	private boolean term_sempred(TermContext _localctx, int predIndex) {
		switch (predIndex) {
		case 1:
			return precpred(_ctx, 2);
		case 2:
			return precpred(_ctx, 1);
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u0001\u007f\u0402\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001"+
		"\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004"+
		"\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007"+
		"\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b"+
		"\u0002\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007"+
		"\u000f\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007"+
		"\u0012\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0002\u0015\u0007"+
		"\u0015\u0002\u0016\u0007\u0016\u0002\u0017\u0007\u0017\u0002\u0018\u0007"+
		"\u0018\u0002\u0019\u0007\u0019\u0002\u001a\u0007\u001a\u0002\u001b\u0007"+
		"\u001b\u0002\u001c\u0007\u001c\u0002\u001d\u0007\u001d\u0002\u001e\u0007"+
		"\u001e\u0002\u001f\u0007\u001f\u0002 \u0007 \u0002!\u0007!\u0002\"\u0007"+
		"\"\u0002#\u0007#\u0002$\u0007$\u0002%\u0007%\u0002&\u0007&\u0002\'\u0007"+
		"\'\u0002(\u0007(\u0002)\u0007)\u0002*\u0007*\u0002+\u0007+\u0002,\u0007"+
		",\u0002-\u0007-\u0002.\u0007.\u0002/\u0007/\u00020\u00070\u00021\u0007"+
		"1\u00022\u00072\u00023\u00073\u00024\u00074\u00025\u00075\u00026\u0007"+
		"6\u00027\u00077\u00028\u00078\u00029\u00079\u0002:\u0007:\u0002;\u0007"+
		";\u0002<\u0007<\u0002=\u0007=\u0002>\u0007>\u0002?\u0007?\u0002@\u0007"+
		"@\u0002A\u0007A\u0002B\u0007B\u0002C\u0007C\u0002D\u0007D\u0002E\u0007"+
		"E\u0002F\u0007F\u0002G\u0007G\u0002H\u0007H\u0002I\u0007I\u0002J\u0007"+
		"J\u0002K\u0007K\u0002L\u0007L\u0002M\u0007M\u0002N\u0007N\u0002O\u0007"+
		"O\u0002P\u0007P\u0002Q\u0007Q\u0002R\u0007R\u0002S\u0007S\u0002T\u0007"+
		"T\u0002U\u0007U\u0002V\u0007V\u0002W\u0007W\u0002X\u0007X\u0002Y\u0007"+
		"Y\u0002Z\u0007Z\u0002[\u0007[\u0002\\\u0007\\\u0001\u0000\u0005\u0000"+
		"\u00bc\b\u0000\n\u0000\f\u0000\u00bf\t\u0000\u0001\u0000\u0005\u0000\u00c2"+
		"\b\u0000\n\u0000\f\u0000\u00c5\t\u0000\u0001\u0000\u0001\u0000\u0001\u0001"+
		"\u0004\u0001\u00ca\b\u0001\u000b\u0001\f\u0001\u00cb\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0003\u0002\u00d7\b\u0002\u0001\u0003\u0003\u0003\u00da"+
		"\b\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0005\u0003\u00df\b\u0003"+
		"\n\u0003\f\u0003\u00e2\t\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001"+
		"\u0003\u0001\u0004\u0003\u0004\u00e9\b\u0004\u0001\u0004\u0001\u0004\u0001"+
		"\u0004\u0001\u0004\u0003\u0004\u00ef\b\u0004\u0001\u0004\u0001\u0004\u0001"+
		"\u0004\u0001\u0004\u0001\u0004\u0005\u0004\u00f6\b\u0004\n\u0004\f\u0004"+
		"\u00f9\t\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0005\u0003\u0005\u0101\b\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0005\u0005\u0107\b\u0005\n\u0005\f\u0005\u010a\t\u0005\u0001"+
		"\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0003\u0006\u0113\b\u0006\u0001\u0007\u0003\u0007\u0116\b\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0003\u0007\u011c\b\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0005\u0007\u0121\b\u0007\n\u0007"+
		"\f\u0007\u0124\t\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\b\u0003\b\u012b\b\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001"+
		"\b\u0001\b\u0001\t\u0003\t\u0135\b\t\u0001\t\u0001\t\u0001\t\u0001\t\u0005"+
		"\t\u013b\b\t\n\t\f\t\u013e\t\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\n"+
		"\u0003\n\u0145\b\n\u0001\n\u0001\n\u0001\n\u0001\n\u0003\n\u014b\b\n\u0001"+
		"\n\u0001\n\u0001\n\u0005\n\u0150\b\n\n\n\f\n\u0153\t\n\u0001\n\u0001\n"+
		"\u0001\n\u0001\n\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0003"+
		"\u000b\u015d\b\u000b\u0001\f\u0003\f\u0160\b\f\u0001\f\u0001\f\u0001\f"+
		"\u0001\f\u0001\f\u0003\f\u0167\b\f\u0001\f\u0001\f\u0005\f\u016b\b\f\n"+
		"\f\f\f\u016e\t\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\r\u0001\r\u0001"+
		"\r\u0001\r\u0001\r\u0001\r\u0003\r\u017a\b\r\u0001\u000e\u0003\u000e\u017d"+
		"\b\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000f\u0001\u000f\u0001"+
		"\u0010\u0004\u0010\u0185\b\u0010\u000b\u0010\f\u0010\u0186\u0001\u0011"+
		"\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011"+
		"\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011"+
		"\u0003\u0011\u0196\b\u0011\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012"+
		"\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0003\u0012"+
		"\u01a1\b\u0012\u0001\u0013\u0003\u0013\u01a4\b\u0013\u0001\u0013\u0001"+
		"\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001"+
		"\u0014\u0003\u0014\u01ae\b\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001"+
		"\u0014\u0001\u0014\u0001\u0014\u0001\u0015\u0003\u0015\u01b7\b\u0015\u0001"+
		"\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0005"+
		"\u0015\u01bf\b\u0015\n\u0015\f\u0015\u01c2\t\u0015\u0001\u0015\u0003\u0015"+
		"\u01c5\b\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0016"+
		"\u0005\u0016\u01cc\b\u0016\n\u0016\f\u0016\u01cf\t\u0016\u0001\u0017\u0003"+
		"\u0017\u01d2\b\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001"+
		"\u0017\u0005\u0017\u01d9\b\u0017\n\u0017\f\u0017\u01dc\t\u0017\u0001\u0018"+
		"\u0003\u0018\u01df\b\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0005\u0018"+
		"\u01e4\b\u0018\n\u0018\f\u0018\u01e7\t\u0018\u0001\u0019\u0003\u0019\u01ea"+
		"\b\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0005\u0019\u01f0"+
		"\b\u0019\n\u0019\f\u0019\u01f3\t\u0019\u0001\u0019\u0001\u0019\u0001\u0019"+
		"\u0001\u0019\u0001\u001a\u0003\u001a\u01fa\b\u001a\u0001\u001a\u0001\u001a"+
		"\u0001\u001a\u0001\u001a\u0001\u001a\u0001\u001a\u0005\u001a\u0202\b\u001a"+
		"\n\u001a\f\u001a\u0205\t\u001a\u0001\u001a\u0001\u001a\u0001\u001a\u0001"+
		"\u001a\u0001\u001b\u0003\u001b\u020c\b\u001b\u0001\u001b\u0001\u001b\u0001"+
		"\u001b\u0001\u001b\u0001\u001c\u0003\u001c\u0213\b\u001c\u0001\u001c\u0001"+
		"\u001c\u0001\u001c\u0001\u001c\u0004\u001c\u0219\b\u001c\u000b\u001c\f"+
		"\u001c\u021a\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001d"+
		"\u0005\u001d\u0222\b\u001d\n\u001d\f\u001d\u0225\t\u001d\u0001\u001e\u0003"+
		"\u001e\u0228\b\u001e\u0001\u001e\u0001\u001e\u0001\u001e\u0001\u001e\u0001"+
		"\u001e\u0001\u001e\u0005\u001e\u0230\b\u001e\n\u001e\f\u001e\u0233\t\u001e"+
		"\u0001\u001f\u0003\u001f\u0236\b\u001f\u0001\u001f\u0001\u001f\u0001\u001f"+
		"\u0001\u001f\u0001\u001f\u0001 \u0001 \u0001 \u0003 \u0240\b \u0001!\u0003"+
		"!\u0243\b!\u0001!\u0001!\u0001!\u0001!\u0001!\u0001!\u0001!\u0001\"\u0001"+
		"\"\u0001\"\u0001\"\u0001#\u0004#\u0251\b#\u000b#\f#\u0252\u0001$\u0001"+
		"$\u0001$\u0001$\u0001$\u0003$\u025a\b$\u0001%\u0003%\u025d\b%\u0001%\u0001"+
		"%\u0001%\u0003%\u0262\b%\u0001%\u0001%\u0001%\u0005%\u0267\b%\n%\f%\u026a"+
		"\t%\u0001%\u0001%\u0001%\u0001%\u0001&\u0003&\u0271\b&\u0001&\u0003&\u0274"+
		"\b&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0003&\u027d\b&\u0001"+
		"&\u0001&\u0001\'\u0003\'\u0282\b\'\u0001\'\u0003\'\u0285\b\'\u0001\'\u0001"+
		"\'\u0001\'\u0001\'\u0003\'\u028b\b\'\u0001\'\u0001\'\u0001\'\u0001\'\u0001"+
		"\'\u0005\'\u0292\b\'\n\'\f\'\u0295\t\'\u0001\'\u0001\'\u0001\'\u0001\'"+
		"\u0001\'\u0001(\u0003(\u029d\b(\u0001(\u0003(\u02a0\b(\u0001(\u0001(\u0001"+
		"(\u0001(\u0003(\u02a6\b(\u0001(\u0001(\u0001(\u0005(\u02ab\b(\n(\f(\u02ae"+
		"\t(\u0001(\u0001(\u0001(\u0001(\u0001)\u0003)\u02b5\b)\u0001)\u0001)\u0001"+
		")\u0001)\u0001)\u0003)\u02bc\b)\u0001)\u0001)\u0001)\u0001)\u0001)\u0001"+
		"*\u0003*\u02c4\b*\u0001*\u0001*\u0001*\u0001*\u0001*\u0003*\u02cb\b*\u0001"+
		"*\u0001*\u0001*\u0001+\u0001+\u0001,\u0001,\u0001-\u0001-\u0001.\u0001"+
		".\u0001.\u0001.\u0001.\u0003.\u02db\b.\u0001.\u0001.\u0005.\u02df\b.\n"+
		".\f.\u02e2\t.\u0001/\u0003/\u02e5\b/\u0001/\u0001/\u0001/\u00010\u0001"+
		"0\u00011\u00011\u00012\u00012\u00012\u00012\u00012\u00012\u00012\u0003"+
		"2\u02f5\b2\u00013\u00013\u00013\u00013\u00033\u02fb\b3\u00014\u00014\u0001"+
		"4\u00054\u0300\b4\n4\f4\u0303\t4\u00015\u00015\u00035\u0307\b5\u00016"+
		"\u00016\u00016\u00056\u030c\b6\n6\f6\u030f\t6\u00017\u00017\u00017\u0005"+
		"7\u0314\b7\n7\f7\u0317\t7\u00018\u00018\u00018\u00058\u031c\b8\n8\f8\u031f"+
		"\t8\u00019\u00019\u00019\u00019\u00039\u0325\b9\u0001:\u0001:\u0001;\u0001"+
		";\u0001<\u0001<\u0001<\u0001<\u0001<\u0001<\u0003<\u0331\b<\u0001=\u0001"+
		"=\u0003=\u0335\b=\u0001>\u0001>\u0001>\u0003>\u033a\b>\u0001?\u0001?\u0001"+
		"@\u0001@\u0001A\u0001A\u0005A\u0342\bA\nA\fA\u0345\tA\u0001A\u0001A\u0001"+
		"B\u0001B\u0003B\u034b\bB\u0001C\u0004C\u034e\bC\u000bC\fC\u034f\u0001"+
		"D\u0001D\u0001D\u0001D\u0001E\u0001E\u0001E\u0001E\u0001F\u0001F\u0001"+
		"F\u0001F\u0001G\u0001G\u0001G\u0001G\u0001G\u0001G\u0001G\u0001G\u0001"+
		"G\u0001G\u0001G\u0001G\u0003G\u036a\bG\u0001H\u0001H\u0001H\u0001H\u0001"+
		"H\u0001H\u0001H\u0001H\u0001H\u0001H\u0003H\u0376\bH\u0001H\u0001H\u0001"+
		"H\u0001H\u0001H\u0005H\u037d\bH\nH\fH\u0380\tH\u0001I\u0001I\u0003I\u0384"+
		"\bI\u0001J\u0001J\u0001K\u0001K\u0001K\u0001K\u0001L\u0001L\u0003L\u038e"+
		"\bL\u0001M\u0001M\u0001M\u0001N\u0001N\u0001N\u0001O\u0001O\u0001O\u0001"+
		"O\u0001P\u0001P\u0001P\u0001P\u0001Q\u0001Q\u0001Q\u0001Q\u0001R\u0001"+
		"R\u0001R\u0001R\u0001S\u0001S\u0001S\u0005S\u03a9\bS\nS\fS\u03ac\tS\u0001"+
		"T\u0001T\u0001T\u0001T\u0001U\u0001U\u0001U\u0003U\u03b5\bU\u0001U\u0001"+
		"U\u0001V\u0001V\u0001V\u0001V\u0001V\u0001V\u0001V\u0001V\u0001V\u0001"+
		"V\u0001V\u0001V\u0001V\u0001V\u0001V\u0001V\u0003V\u03c9\bV\u0001W\u0001"+
		"W\u0001W\u0001W\u0003W\u03cf\bW\u0001W\u0001W\u0001X\u0001X\u0001X\u0001"+
		"X\u0001Y\u0001Y\u0001Y\u0001Y\u0001Y\u0001Y\u0005Y\u03dd\bY\nY\fY\u03e0"+
		"\tY\u0001Y\u0001Y\u0001Z\u0001Z\u0001Z\u0001Z\u0001Z\u0001Z\u0005Z\u03ea"+
		"\bZ\nZ\fZ\u03ed\tZ\u0001Z\u0001Z\u0001Z\u0001Z\u0001[\u0001[\u0001[\u0001"+
		"[\u0004[\u03f7\b[\u000b[\f[\u03f8\u0001[\u0001[\u0001\\\u0001\\\u0001"+
		"\\\u0001\\\u0001\\\u0001\\\u0000\u0002\\\u0090]\u0000\u0002\u0004\u0006"+
		"\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018\u001a\u001c\u001e \"$&(*,."+
		"02468:<>@BDFHJLNPRTVXZ\\^`bdfhjlnprtvxz|~\u0080\u0082\u0084\u0086\u0088"+
		"\u008a\u008c\u008e\u0090\u0092\u0094\u0096\u0098\u009a\u009c\u009e\u00a0"+
		"\u00a2\u00a4\u00a6\u00a8\u00aa\u00ac\u00ae\u00b0\u00b2\u00b4\u00b6\u00b8"+
		"\u0000\u0001\u0002\u0000__aa\u0454\u0000\u00bd\u0001\u0000\u0000\u0000"+
		"\u0002\u00c9\u0001\u0000\u0000\u0000\u0004\u00d6\u0001\u0000\u0000\u0000"+
		"\u0006\u00d9\u0001\u0000\u0000\u0000\b\u00e8\u0001\u0000\u0000\u0000\n"+
		"\u0100\u0001\u0000\u0000\u0000\f\u0112\u0001\u0000\u0000\u0000\u000e\u0115"+
		"\u0001\u0000\u0000\u0000\u0010\u012a\u0001\u0000\u0000\u0000\u0012\u0134"+
		"\u0001\u0000\u0000\u0000\u0014\u0144\u0001\u0000\u0000\u0000\u0016\u015c"+
		"\u0001\u0000\u0000\u0000\u0018\u015f\u0001\u0000\u0000\u0000\u001a\u0179"+
		"\u0001\u0000\u0000\u0000\u001c\u017c\u0001\u0000\u0000\u0000\u001e\u0181"+
		"\u0001\u0000\u0000\u0000 \u0184\u0001\u0000\u0000\u0000\"\u0195\u0001"+
		"\u0000\u0000\u0000$\u01a0\u0001\u0000\u0000\u0000&\u01a3\u0001\u0000\u0000"+
		"\u0000(\u01ad\u0001\u0000\u0000\u0000*\u01b6\u0001\u0000\u0000\u0000,"+
		"\u01cd\u0001\u0000\u0000\u0000.\u01d1\u0001\u0000\u0000\u00000\u01de\u0001"+
		"\u0000\u0000\u00002\u01e9\u0001\u0000\u0000\u00004\u01f9\u0001\u0000\u0000"+
		"\u00006\u020b\u0001\u0000\u0000\u00008\u0212\u0001\u0000\u0000\u0000:"+
		"\u0223\u0001\u0000\u0000\u0000<\u0227\u0001\u0000\u0000\u0000>\u0235\u0001"+
		"\u0000\u0000\u0000@\u023f\u0001\u0000\u0000\u0000B\u0242\u0001\u0000\u0000"+
		"\u0000D\u024b\u0001\u0000\u0000\u0000F\u0250\u0001\u0000\u0000\u0000H"+
		"\u0259\u0001\u0000\u0000\u0000J\u025c\u0001\u0000\u0000\u0000L\u0270\u0001"+
		"\u0000\u0000\u0000N\u0281\u0001\u0000\u0000\u0000P\u029c\u0001\u0000\u0000"+
		"\u0000R\u02b4\u0001\u0000\u0000\u0000T\u02c3\u0001\u0000\u0000\u0000V"+
		"\u02cf\u0001\u0000\u0000\u0000X\u02d1\u0001\u0000\u0000\u0000Z\u02d3\u0001"+
		"\u0000\u0000\u0000\\\u02da\u0001\u0000\u0000\u0000^\u02e4\u0001\u0000"+
		"\u0000\u0000`\u02e9\u0001\u0000\u0000\u0000b\u02eb\u0001\u0000\u0000\u0000"+
		"d\u02f4\u0001\u0000\u0000\u0000f\u02fa\u0001\u0000\u0000\u0000h\u02fc"+
		"\u0001\u0000\u0000\u0000j\u0306\u0001\u0000\u0000\u0000l\u0308\u0001\u0000"+
		"\u0000\u0000n\u0310\u0001\u0000\u0000\u0000p\u0318\u0001\u0000\u0000\u0000"+
		"r\u0324\u0001\u0000\u0000\u0000t\u0326\u0001\u0000\u0000\u0000v\u0328"+
		"\u0001\u0000\u0000\u0000x\u0330\u0001\u0000\u0000\u0000z\u0334\u0001\u0000"+
		"\u0000\u0000|\u0339\u0001\u0000\u0000\u0000~\u033b\u0001\u0000\u0000\u0000"+
		"\u0080\u033d\u0001\u0000\u0000\u0000\u0082\u033f\u0001\u0000\u0000\u0000"+
		"\u0084\u034a\u0001\u0000\u0000\u0000\u0086\u034d\u0001\u0000\u0000\u0000"+
		"\u0088\u0351\u0001\u0000\u0000\u0000\u008a\u0355\u0001\u0000\u0000\u0000"+
		"\u008c\u0359\u0001\u0000\u0000\u0000\u008e\u0369\u0001\u0000\u0000\u0000"+
		"\u0090\u0375\u0001\u0000\u0000\u0000\u0092\u0383\u0001\u0000\u0000\u0000"+
		"\u0094\u0385\u0001\u0000\u0000\u0000\u0096\u0387\u0001\u0000\u0000\u0000"+
		"\u0098\u038d\u0001\u0000\u0000\u0000\u009a\u038f\u0001\u0000\u0000\u0000"+
		"\u009c\u0392\u0001\u0000\u0000\u0000\u009e\u0395\u0001\u0000\u0000\u0000"+
		"\u00a0\u0399\u0001\u0000\u0000\u0000\u00a2\u039d\u0001\u0000\u0000\u0000"+
		"\u00a4\u03a1\u0001\u0000\u0000\u0000\u00a6\u03a5\u0001\u0000\u0000\u0000"+
		"\u00a8\u03ad\u0001\u0000\u0000\u0000\u00aa\u03b1\u0001\u0000\u0000\u0000"+
		"\u00ac\u03c8\u0001\u0000\u0000\u0000\u00ae\u03ca\u0001\u0000\u0000\u0000"+
		"\u00b0\u03d2\u0001\u0000\u0000\u0000\u00b2\u03d6\u0001\u0000\u0000\u0000"+
		"\u00b4\u03e3\u0001\u0000\u0000\u0000\u00b6\u03f2\u0001\u0000\u0000\u0000"+
		"\u00b8\u03fc\u0001\u0000\u0000\u0000\u00ba\u00bc\u0003\u0004\u0002\u0000"+
		"\u00bb\u00ba\u0001\u0000\u0000\u0000\u00bc\u00bf\u0001\u0000\u0000\u0000"+
		"\u00bd\u00bb\u0001\u0000\u0000\u0000\u00bd\u00be\u0001\u0000\u0000\u0000"+
		"\u00be\u00c3\u0001\u0000\u0000\u0000\u00bf\u00bd\u0001\u0000\u0000\u0000"+
		"\u00c0\u00c2\u0005^\u0000\u0000\u00c1\u00c0\u0001\u0000\u0000\u0000\u00c2"+
		"\u00c5\u0001\u0000\u0000\u0000\u00c3\u00c1\u0001\u0000\u0000\u0000\u00c3"+
		"\u00c4\u0001\u0000\u0000\u0000\u00c4\u00c6\u0001\u0000\u0000\u0000\u00c5"+
		"\u00c3\u0001\u0000\u0000\u0000\u00c6\u00c7\u0005\u0000\u0000\u0001\u00c7"+
		"\u0001\u0001\u0000\u0000\u0000\u00c8\u00ca\u0003\u0004\u0002\u0000\u00c9"+
		"\u00c8\u0001\u0000\u0000\u0000\u00ca\u00cb\u0001\u0000\u0000\u0000\u00cb"+
		"\u00c9\u0001\u0000\u0000\u0000\u00cb\u00cc\u0001\u0000\u0000\u0000\u00cc"+
		"\u0003\u0001\u0000\u0000\u0000\u00cd\u00d7\u0003\u0006\u0003\u0000\u00ce"+
		"\u00d7\u0003\b\u0004\u0000\u00cf\u00d7\u0003\n\u0005\u0000\u00d0\u00d7"+
		"\u0003\u000e\u0007\u0000\u00d1\u00d7\u0003\u0010\b\u0000\u00d2\u00d7\u0003"+
		"\u0012\t\u0000\u00d3\u00d7\u0003\u0014\n\u0000\u00d4\u00d7\u0003\u0018"+
		"\f\u0000\u00d5\u00d7\u0003\u001c\u000e\u0000\u00d6\u00cd\u0001\u0000\u0000"+
		"\u0000\u00d6\u00ce\u0001\u0000\u0000\u0000\u00d6\u00cf\u0001\u0000\u0000"+
		"\u0000\u00d6\u00d0\u0001\u0000\u0000\u0000\u00d6\u00d1\u0001\u0000\u0000"+
		"\u0000\u00d6\u00d2\u0001\u0000\u0000\u0000\u00d6\u00d3\u0001\u0000\u0000"+
		"\u0000\u00d6\u00d4\u0001\u0000\u0000\u0000\u00d6\u00d5\u0001\u0000\u0000"+
		"\u0000\u00d7\u0005\u0001\u0000\u0000\u0000\u00d8\u00da\u0005l\u0000\u0000"+
		"\u00d9\u00d8\u0001\u0000\u0000\u0000\u00d9\u00da\u0001\u0000\u0000\u0000"+
		"\u00da\u00db\u0001\u0000\u0000\u0000\u00db\u00dc\u0005\t\u0000\u0000\u00dc"+
		"\u00e0\u0005^\u0000\u0000\u00dd\u00df\u0003$\u0012\u0000\u00de\u00dd\u0001"+
		"\u0000\u0000\u0000\u00df\u00e2\u0001\u0000\u0000\u0000\u00e0\u00de\u0001"+
		"\u0000\u0000\u0000\u00e0\u00e1\u0001\u0000\u0000\u0000\u00e1\u00e3\u0001"+
		"\u0000\u0000\u0000\u00e2\u00e0\u0001\u0000\u0000\u0000\u00e3\u00e4\u0005"+
		"\u0018\u0000\u0000\u00e4\u00e5\u0005\t\u0000\u0000\u00e5\u00e6\u0005^"+
		"\u0000\u0000\u00e6\u0007\u0001\u0000\u0000\u0000\u00e7\u00e9\u0005l\u0000"+
		"\u0000\u00e8\u00e7\u0001\u0000\u0000\u0000\u00e8\u00e9\u0001\u0000\u0000"+
		"\u0000\u00e9\u00ea\u0001\u0000\u0000\u0000\u00ea\u00eb\u0005\u001b\u0000"+
		"\u0000\u00eb\u00ec\u0003`0\u0000\u00ec\u00ee\u0005O\u0000\u0000\u00ed"+
		"\u00ef\u0003l6\u0000\u00ee\u00ed\u0001\u0000\u0000\u0000\u00ee\u00ef\u0001"+
		"\u0000\u0000\u0000\u00ef\u00f0\u0001\u0000\u0000\u0000\u00f0\u00f1\u0005"+
		"P\u0000\u0000\u00f1\u00f2\u0005#\u0000\u0000\u00f2\u00f3\u0003r9\u0000"+
		"\u00f3\u00f7\u0005^\u0000\u0000\u00f4\u00f6\u0003$\u0012\u0000\u00f5\u00f4"+
		"\u0001\u0000\u0000\u0000\u00f6\u00f9\u0001\u0000\u0000\u0000\u00f7\u00f5"+
		"\u0001\u0000\u0000\u0000\u00f7\u00f8\u0001\u0000\u0000\u0000\u00f8\u00fa"+
		"\u0001\u0000\u0000\u0000\u00f9\u00f7\u0001\u0000\u0000\u0000\u00fa\u00fb"+
		"\u0003D\"\u0000\u00fb\u00fc\u0005\u0018\u0000\u0000\u00fc\u00fd\u0005"+
		"\u001b\u0000\u0000\u00fd\u00fe\u0005^\u0000\u0000\u00fe\t\u0001\u0000"+
		"\u0000\u0000\u00ff\u0101\u0005l\u0000\u0000\u0100\u00ff\u0001\u0000\u0000"+
		"\u0000\u0100\u0101\u0001\u0000\u0000\u0000\u0101\u0102\u0001\u0000\u0000"+
		"\u0000\u0102\u0103\u0005&\u0000\u0000\u0103\u0104\u0003b1\u0000\u0104"+
		"\u0108\u0005^\u0000\u0000\u0105\u0107\u0003\f\u0006\u0000\u0106\u0105"+
		"\u0001\u0000\u0000\u0000\u0107\u010a\u0001\u0000\u0000\u0000\u0108\u0106"+
		"\u0001\u0000\u0000\u0000\u0108\u0109\u0001\u0000\u0000\u0000\u0109\u010b"+
		"\u0001\u0000\u0000\u0000\u010a\u0108\u0001\u0000\u0000\u0000\u010b\u010c"+
		"\u0005\u0018\u0000\u0000\u010c\u010d\u0005&\u0000\u0000\u010d\u010e\u0005"+
		"^\u0000\u0000\u010e\u000b\u0001\u0000\u0000\u0000\u010f\u0113\u0003B!"+
		"\u0000\u0110\u0113\u0003&\u0013\u0000\u0111\u0113\u0003\u001c\u000e\u0000"+
		"\u0112\u010f\u0001\u0000\u0000\u0000\u0112\u0110\u0001\u0000\u0000\u0000"+
		"\u0112\u0111\u0001\u0000\u0000\u0000\u0113\r\u0001\u0000\u0000\u0000\u0114"+
		"\u0116\u0005l\u0000\u0000\u0115\u0114\u0001\u0000\u0000\u0000\u0115\u0116"+
		"\u0001\u0000\u0000\u0000\u0116\u0117\u0001\u0000\u0000\u0000\u0117\u0118"+
		"\u0005!\u0000\u0000\u0118\u0119\u0003`0\u0000\u0119\u011b\u0005O\u0000"+
		"\u0000\u011a\u011c\u0003l6\u0000\u011b\u011a\u0001\u0000\u0000\u0000\u011b"+
		"\u011c\u0001\u0000\u0000\u0000\u011c\u011d\u0001\u0000\u0000\u0000\u011d"+
		"\u011e\u0005P\u0000\u0000\u011e\u0122\u0005^\u0000\u0000\u011f\u0121\u0003"+
		"$\u0012\u0000\u0120\u011f\u0001\u0000\u0000\u0000\u0121\u0124\u0001\u0000"+
		"\u0000\u0000\u0122\u0120\u0001\u0000\u0000\u0000\u0122\u0123\u0001\u0000"+
		"\u0000\u0000\u0123\u0125\u0001\u0000\u0000\u0000\u0124\u0122\u0001\u0000"+
		"\u0000\u0000\u0125\u0126\u0005\u0018\u0000\u0000\u0126\u0127\u0005!\u0000"+
		"\u0000\u0127\u0128\u0005^\u0000\u0000\u0128\u000f\u0001\u0000\u0000\u0000"+
		"\u0129\u012b\u0005l\u0000\u0000\u012a\u0129\u0001\u0000\u0000\u0000\u012a"+
		"\u012b\u0001\u0000\u0000\u0000\u012b\u012c\u0001\u0000\u0000\u0000\u012c"+
		"\u012d\u0005\u0014\u0000\u0000\u012d\u012e\u0003X,\u0000\u012e\u012f\u0005"+
		"$\u0000\u0000\u012f\u0130\u0005)\u0000\u0000\u0130\u0131\u0003f3\u0000"+
		"\u0131\u0132\u0005^\u0000\u0000\u0132\u0011\u0001\u0000\u0000\u0000\u0133"+
		"\u0135\u0005l\u0000\u0000\u0134\u0133\u0001\u0000\u0000\u0000\u0134\u0135"+
		"\u0001\u0000\u0000\u0000\u0135\u0136\u0001\u0000\u0000\u0000\u0136\u0137"+
		"\u0005\u0004\u0000\u0000\u0137\u0138\u0003d2\u0000\u0138\u013c\u0005^"+
		"\u0000\u0000\u0139\u013b\u0003^/\u0000\u013a\u0139\u0001\u0000\u0000\u0000"+
		"\u013b\u013e\u0001\u0000\u0000\u0000\u013c\u013a\u0001\u0000\u0000\u0000"+
		"\u013c\u013d\u0001\u0000\u0000\u0000\u013d\u013f\u0001\u0000\u0000\u0000"+
		"\u013e\u013c\u0001\u0000\u0000\u0000\u013f\u0140\u0005\u0018\u0000\u0000"+
		"\u0140\u0141\u0005\u0004\u0000\u0000\u0141\u0142\u0005^\u0000\u0000\u0142"+
		"\u0013\u0001\u0000\u0000\u0000\u0143\u0145\u0005l\u0000\u0000\u0144\u0143"+
		"\u0001\u0000\u0000\u0000\u0144\u0145\u0001\u0000\u0000\u0000\u0145\u0146"+
		"\u0001\u0000\u0000\u0000\u0146\u0147\u0005\u0001\u0000\u0000\u0147\u014a"+
		"\u0003d2\u0000\u0148\u0149\u0005\u001c\u0000\u0000\u0149\u014b\u0003d"+
		"2\u0000\u014a\u0148\u0001\u0000\u0000\u0000\u014a\u014b\u0001\u0000\u0000"+
		"\u0000\u014b\u014c\u0001\u0000\u0000\u0000\u014c\u014d\u0005^\u0000\u0000"+
		"\u014d\u0151\u0003J%\u0000\u014e\u0150\u0003\u0016\u000b\u0000\u014f\u014e"+
		"\u0001\u0000\u0000\u0000\u0150\u0153\u0001\u0000\u0000\u0000\u0151\u014f"+
		"\u0001\u0000\u0000\u0000\u0151\u0152\u0001\u0000\u0000\u0000\u0152\u0154"+
		"\u0001\u0000\u0000\u0000\u0153\u0151\u0001\u0000\u0000\u0000\u0154\u0155"+
		"\u0005\u0018\u0000\u0000\u0155\u0156\u0005\u0001\u0000\u0000\u0156\u0157"+
		"\u0005^\u0000\u0000\u0157\u0015\u0001\u0000\u0000\u0000\u0158\u015d\u0003"+
		"L&\u0000\u0159\u015d\u0003N\'\u0000\u015a\u015d\u0003P(\u0000\u015b\u015d"+
		"\u0003\u001c\u000e\u0000\u015c\u0158\u0001\u0000\u0000\u0000\u015c\u0159"+
		"\u0001\u0000\u0000\u0000\u015c\u015a\u0001\u0000\u0000\u0000\u015c\u015b"+
		"\u0001\u0000\u0000\u0000\u015d\u0017\u0001\u0000\u0000\u0000\u015e\u0160"+
		"\u0005l\u0000\u0000\u015f\u015e\u0001\u0000\u0000\u0000\u015f\u0160\u0001"+
		"\u0000\u0000\u0000\u0160\u0161\u0001\u0000\u0000\u0000\u0161\u0162\u0005"+
		"\u000e\u0000\u0000\u0162\u0163\u0005\u0001\u0000\u0000\u0163\u0166\u0003"+
		"d2\u0000\u0164\u0165\u0005\u001c\u0000\u0000\u0165\u0167\u0003d2\u0000"+
		"\u0166\u0164\u0001\u0000\u0000\u0000\u0166\u0167\u0001\u0000\u0000\u0000"+
		"\u0167\u0168\u0001\u0000\u0000\u0000\u0168\u016c\u0005^\u0000\u0000\u0169"+
		"\u016b\u0003\u001a\r\u0000\u016a\u0169\u0001\u0000\u0000\u0000\u016b\u016e"+
		"\u0001\u0000\u0000\u0000\u016c\u016a\u0001\u0000\u0000\u0000\u016c\u016d"+
		"\u0001\u0000\u0000\u0000\u016d\u016f\u0001\u0000\u0000\u0000\u016e\u016c"+
		"\u0001\u0000\u0000\u0000\u016f\u0170\u0005\u0018\u0000\u0000\u0170\u0171"+
		"\u0005\u0001\u0000\u0000\u0171\u0172\u0005^\u0000\u0000\u0172\u0019\u0001"+
		"\u0000\u0000\u0000\u0173\u017a\u0003L&\u0000\u0174\u017a\u0003N\'\u0000"+
		"\u0175\u017a\u0003P(\u0000\u0176\u017a\u0003R)\u0000\u0177\u017a\u0003"+
		"T*\u0000\u0178\u017a\u0003\u001c\u000e\u0000\u0179\u0173\u0001\u0000\u0000"+
		"\u0000\u0179\u0174\u0001\u0000\u0000\u0000\u0179\u0175\u0001\u0000\u0000"+
		"\u0000\u0179\u0176\u0001\u0000\u0000\u0000\u0179\u0177\u0001\u0000\u0000"+
		"\u0000\u0179\u0178\u0001\u0000\u0000\u0000\u017a\u001b\u0001\u0000\u0000"+
		"\u0000\u017b\u017d\u0005l\u0000\u0000\u017c\u017b\u0001\u0000\u0000\u0000"+
		"\u017c\u017d\u0001\u0000\u0000\u0000\u017d\u017e\u0001\u0000\u0000\u0000"+
		"\u017e\u017f\u0003\u001e\u000f\u0000\u017f\u0180\u0005^\u0000\u0000\u0180"+
		"\u001d\u0001\u0000\u0000\u0000\u0181\u0182\u0005|\u0000\u0000\u0182\u001f"+
		"\u0001\u0000\u0000\u0000\u0183\u0185\u0003\"\u0011\u0000\u0184\u0183\u0001"+
		"\u0000\u0000\u0000\u0185\u0186\u0001\u0000\u0000\u0000\u0186\u0184\u0001"+
		"\u0000\u0000\u0000\u0186\u0187\u0001\u0000\u0000\u0000\u0187!\u0001\u0000"+
		"\u0000\u0000\u0188\u0196\u0003&\u0013\u0000\u0189\u0196\u0003B!\u0000"+
		"\u018a\u0196\u0003(\u0014\u0000\u018b\u0196\u0003*\u0015\u0000\u018c\u0196"+
		"\u0003.\u0017\u0000\u018d\u0196\u00030\u0018\u0000\u018e\u0196\u00032"+
		"\u0019\u0000\u018f\u0196\u00034\u001a\u0000\u0190\u0196\u00036\u001b\u0000"+
		"\u0191\u0196\u00038\u001c\u0000\u0192\u0196\u0003<\u001e\u0000\u0193\u0196"+
		"\u0003>\u001f\u0000\u0194\u0196\u0003\u001c\u000e\u0000\u0195\u0188\u0001"+
		"\u0000\u0000\u0000\u0195\u0189\u0001\u0000\u0000\u0000\u0195\u018a\u0001"+
		"\u0000\u0000\u0000\u0195\u018b\u0001\u0000\u0000\u0000\u0195\u018c\u0001"+
		"\u0000\u0000\u0000\u0195\u018d\u0001\u0000\u0000\u0000\u0195\u018e\u0001"+
		"\u0000\u0000\u0000\u0195\u018f\u0001\u0000\u0000\u0000\u0195\u0190\u0001"+
		"\u0000\u0000\u0000\u0195\u0191\u0001\u0000\u0000\u0000\u0195\u0192\u0001"+
		"\u0000\u0000\u0000\u0195\u0193\u0001\u0000\u0000\u0000\u0195\u0194\u0001"+
		"\u0000\u0000\u0000\u0196#\u0001\u0000\u0000\u0000\u0197\u01a1\u0003&\u0013"+
		"\u0000\u0198\u01a1\u0003(\u0014\u0000\u0199\u01a1\u0003*\u0015\u0000\u019a"+
		"\u01a1\u00032\u0019\u0000\u019b\u01a1\u00034\u001a\u0000\u019c\u01a1\u0003"+
		"6\u001b\u0000\u019d\u01a1\u00038\u001c\u0000\u019e\u01a1\u0003>\u001f"+
		"\u0000\u019f\u01a1\u0003\u001c\u000e\u0000\u01a0\u0197\u0001\u0000\u0000"+
		"\u0000\u01a0\u0198\u0001\u0000\u0000\u0000\u01a0\u0199\u0001\u0000\u0000"+
		"\u0000\u01a0\u019a\u0001\u0000\u0000\u0000\u01a0\u019b\u0001\u0000\u0000"+
		"\u0000\u01a0\u019c\u0001\u0000\u0000\u0000\u01a0\u019d\u0001\u0000\u0000"+
		"\u0000\u01a0\u019e\u0001\u0000\u0000\u0000\u01a0\u019f\u0001\u0000\u0000"+
		"\u0000\u01a1%\u0001\u0000\u0000\u0000\u01a2\u01a4\u0005l\u0000\u0000\u01a3"+
		"\u01a2\u0001\u0000\u0000\u0000\u01a3\u01a4\u0001\u0000\u0000\u0000\u01a4"+
		"\u01a5\u0001\u0000\u0000\u0000\u01a5\u01a6\u0005*\u0000\u0000\u01a6\u01a7"+
		"\u0003X,\u0000\u01a7\u01a8\u0005$\u0000\u0000\u01a8\u01a9\u0005)\u0000"+
		"\u0000\u01a9\u01aa\u0003\u008eG\u0000\u01aa\u01ab\u0005^\u0000\u0000\u01ab"+
		"\'\u0001\u0000\u0000\u0000\u01ac\u01ae\u0005l\u0000\u0000\u01ad\u01ac"+
		"\u0001\u0000\u0000\u0000\u01ad\u01ae\u0001\u0000\u0000\u0000\u01ae\u01af"+
		"\u0001\u0000\u0000\u0000\u01af\u01b0\u0005\u0010\u0000\u0000\u01b0\u01b1"+
		"\u0003\\.\u0000\u01b1\u01b2\u0005)\u0000\u0000\u01b2\u01b3\u0003\u008e"+
		"G\u0000\u01b3\u01b4\u0005^\u0000\u0000\u01b4)\u0001\u0000\u0000\u0000"+
		"\u01b5\u01b7\u0005l\u0000\u0000\u01b6\u01b5\u0001\u0000\u0000\u0000\u01b6"+
		"\u01b7\u0001\u0000\u0000\u0000\u01b7\u01b8\u0001\u0000\u0000\u0000\u01b8"+
		"\u01b9\u0005\u0006\u0000\u0000\u01b9\u01ba\u0003\u008eG\u0000\u01ba\u01bb"+
		"\u0005\'\u0000\u0000\u01bb\u01bc\u0005^\u0000\u0000\u01bc\u01c0\u0003"+
		",\u0016\u0000\u01bd\u01bf\u0003.\u0017\u0000\u01be\u01bd\u0001\u0000\u0000"+
		"\u0000\u01bf\u01c2\u0001\u0000\u0000\u0000\u01c0\u01be\u0001\u0000\u0000"+
		"\u0000\u01c0\u01c1\u0001\u0000\u0000\u0000\u01c1\u01c4\u0001\u0000\u0000"+
		"\u0000\u01c2\u01c0\u0001\u0000\u0000\u0000\u01c3\u01c5\u00030\u0018\u0000"+
		"\u01c4\u01c3\u0001\u0000\u0000\u0000\u01c4\u01c5\u0001\u0000\u0000\u0000"+
		"\u01c5\u01c6\u0001\u0000\u0000\u0000\u01c6\u01c7\u0005\u0018\u0000\u0000"+
		"\u01c7\u01c8\u0005\u0006\u0000\u0000\u01c8\u01c9\u0005^\u0000\u0000\u01c9"+
		"+\u0001\u0000\u0000\u0000\u01ca\u01cc\u0003$\u0012\u0000\u01cb\u01ca\u0001"+
		"\u0000\u0000\u0000\u01cc\u01cf\u0001\u0000\u0000\u0000\u01cd\u01cb\u0001"+
		"\u0000\u0000\u0000\u01cd\u01ce\u0001\u0000\u0000\u0000\u01ce-\u0001\u0000"+
		"\u0000\u0000\u01cf\u01cd\u0001\u0000\u0000\u0000\u01d0\u01d2\u0005l\u0000"+
		"\u0000\u01d1\u01d0\u0001\u0000\u0000\u0000\u01d1\u01d2\u0001\u0000\u0000"+
		"\u0000\u01d2\u01d3\u0001\u0000\u0000\u0000\u01d3\u01d4\u0005\u0002\u0000"+
		"\u0000\u01d4\u01d5\u0003\u008eG\u0000\u01d5\u01d6\u0005\'\u0000\u0000"+
		"\u01d6\u01da\u0005^\u0000\u0000\u01d7\u01d9\u0003$\u0012\u0000\u01d8\u01d7"+
		"\u0001\u0000\u0000\u0000\u01d9\u01dc\u0001\u0000\u0000\u0000\u01da\u01d8"+
		"\u0001\u0000\u0000\u0000\u01da\u01db\u0001\u0000\u0000\u0000\u01db/\u0001"+
		"\u0000\u0000\u0000\u01dc\u01da\u0001\u0000\u0000\u0000\u01dd\u01df\u0005"+
		"l\u0000\u0000\u01de\u01dd\u0001\u0000\u0000\u0000\u01de\u01df\u0001\u0000"+
		"\u0000\u0000\u01df\u01e0\u0001\u0000\u0000\u0000\u01e0\u01e1\u0005\u0003"+
		"\u0000\u0000\u01e1\u01e5\u0005^\u0000\u0000\u01e2\u01e4\u0003$\u0012\u0000"+
		"\u01e3\u01e2\u0001\u0000\u0000\u0000\u01e4\u01e7\u0001\u0000\u0000\u0000"+
		"\u01e5\u01e3\u0001\u0000\u0000\u0000\u01e5\u01e6\u0001\u0000\u0000\u0000"+
		"\u01e61\u0001\u0000\u0000\u0000\u01e7\u01e5\u0001\u0000\u0000\u0000\u01e8"+
		"\u01ea\u0005l\u0000\u0000\u01e9\u01e8\u0001\u0000\u0000\u0000\u01e9\u01ea"+
		"\u0001\u0000\u0000\u0000\u01ea\u01eb\u0001\u0000\u0000\u0000\u01eb\u01ec"+
		"\u0005\f\u0000\u0000\u01ec\u01ed\u0003\u008eG\u0000\u01ed\u01f1\u0005"+
		"^\u0000\u0000\u01ee\u01f0\u0003$\u0012\u0000\u01ef\u01ee\u0001\u0000\u0000"+
		"\u0000\u01f0\u01f3\u0001\u0000\u0000\u0000\u01f1\u01ef\u0001\u0000\u0000"+
		"\u0000\u01f1\u01f2\u0001\u0000\u0000\u0000\u01f2\u01f4\u0001\u0000\u0000"+
		"\u0000\u01f3\u01f1\u0001\u0000\u0000\u0000\u01f4\u01f5\u0005\u0018\u0000"+
		"\u0000\u01f5\u01f6\u0005\f\u0000\u0000\u01f6\u01f7\u0005^\u0000\u0000"+
		"\u01f73\u0001\u0000\u0000\u0000\u01f8\u01fa\u0005l\u0000\u0000\u01f9\u01f8"+
		"\u0001\u0000\u0000\u0000\u01f9\u01fa\u0001\u0000\u0000\u0000\u01fa\u01fb"+
		"\u0001\u0000\u0000\u0000\u01fb\u01fc\u0005\u0005\u0000\u0000\u01fc\u01fd"+
		"\u0003X,\u0000\u01fd\u01fe\u0005\u0007\u0000\u0000\u01fe\u01ff\u0003\u008e"+
		"G\u0000\u01ff\u0203\u0005^\u0000\u0000\u0200\u0202\u0003$\u0012\u0000"+
		"\u0201\u0200\u0001\u0000\u0000\u0000\u0202\u0205\u0001\u0000\u0000\u0000"+
		"\u0203\u0201\u0001\u0000\u0000\u0000\u0203\u0204\u0001\u0000\u0000\u0000"+
		"\u0204\u0206\u0001\u0000\u0000\u0000\u0205\u0203\u0001\u0000\u0000\u0000"+
		"\u0206\u0207\u0005\u0018\u0000\u0000\u0207\u0208\u0005\u0005\u0000\u0000"+
		"\u0208\u0209\u0005^\u0000\u0000\u02095\u0001\u0000\u0000\u0000\u020a\u020c"+
		"\u0005l\u0000\u0000\u020b\u020a\u0001\u0000\u0000\u0000\u020b\u020c\u0001"+
		"\u0000\u0000\u0000\u020c\u020d\u0001\u0000\u0000\u0000\u020d\u020e\u0005"+
		"\u0012\u0000\u0000\u020e\u020f\u0003\u0090H\u0000\u020f\u0210\u0005^\u0000"+
		"\u0000\u02107\u0001\u0000\u0000\u0000\u0211\u0213\u0005l\u0000\u0000\u0212"+
		"\u0211\u0001\u0000\u0000\u0000\u0212\u0213\u0001\u0000\u0000\u0000\u0213"+
		"\u0214\u0001\u0000\u0000\u0000\u0214\u0215\u0005\u000b\u0000\u0000\u0215"+
		"\u0216\u0005^\u0000\u0000\u0216\u0218\u0003:\u001d\u0000\u0217\u0219\u0003"+
		"<\u001e\u0000\u0218\u0217\u0001\u0000\u0000\u0000\u0219\u021a\u0001\u0000"+
		"\u0000\u0000\u021a\u0218\u0001\u0000\u0000\u0000\u021a\u021b\u0001\u0000"+
		"\u0000\u0000\u021b\u021c\u0001\u0000\u0000\u0000\u021c\u021d\u0005\u0018"+
		"\u0000\u0000\u021d\u021e\u0005\u000b\u0000\u0000\u021e\u021f\u0005^\u0000"+
		"\u0000\u021f9\u0001\u0000\u0000\u0000\u0220\u0222\u0003$\u0012\u0000\u0221"+
		"\u0220\u0001\u0000\u0000\u0000\u0222\u0225\u0001\u0000\u0000\u0000\u0223"+
		"\u0221\u0001\u0000\u0000\u0000\u0223\u0224\u0001\u0000\u0000\u0000\u0224"+
		";\u0001\u0000\u0000\u0000\u0225\u0223\u0001\u0000\u0000\u0000\u0226\u0228"+
		"\u0005l\u0000\u0000\u0227\u0226\u0001\u0000\u0000\u0000\u0227\u0228\u0001"+
		"\u0000\u0000\u0000\u0228\u0229\u0001\u0000\u0000\u0000\u0229\u022a\u0005"+
		"\u0013\u0000\u0000\u022a\u022b\u0003X,\u0000\u022b\u022c\u0005-\u0000"+
		"\u0000\u022c\u022d\u0003d2\u0000\u022d\u0231\u0005^\u0000\u0000\u022e"+
		"\u0230\u0003$\u0012\u0000\u022f\u022e\u0001\u0000\u0000\u0000\u0230\u0233"+
		"\u0001\u0000\u0000\u0000\u0231\u022f\u0001\u0000\u0000\u0000\u0231\u0232"+
		"\u0001\u0000\u0000\u0000\u0232=\u0001\u0000\u0000\u0000\u0233\u0231\u0001"+
		"\u0000\u0000\u0000\u0234\u0236\u0005l\u0000\u0000\u0235\u0234\u0001\u0000"+
		"\u0000\u0000\u0235\u0236\u0001\u0000\u0000\u0000\u0236\u0237\u0001\u0000"+
		"\u0000\u0000\u0237\u0238\u0005(\u0000\u0000\u0238\u0239\u0003d2\u0000"+
		"\u0239\u023a\u0003@ \u0000\u023a\u023b\u0005^\u0000\u0000\u023b?\u0001"+
		"\u0000\u0000\u0000\u023c\u0240\u0003\u0080@\u0000\u023d\u0240\u0003\u0082"+
		"A\u0000\u023e\u0240\u0003Z-\u0000\u023f\u023c\u0001\u0000\u0000\u0000"+
		"\u023f\u023d\u0001\u0000\u0000\u0000\u023f\u023e\u0001\u0000\u0000\u0000"+
		"\u0240A\u0001\u0000\u0000\u0000\u0241\u0243\u0005l\u0000\u0000\u0242\u0241"+
		"\u0001\u0000\u0000\u0000\u0242\u0243\u0001\u0000\u0000\u0000\u0243\u0244"+
		"\u0001\u0000\u0000\u0000\u0244\u0245\u0005\u000f\u0000\u0000\u0245\u0246"+
		"\u0003t:\u0000\u0246\u0247\u0005\u0019\u0000\u0000\u0247\u0248\u0005)"+
		"\u0000\u0000\u0248\u0249\u0003v;\u0000\u0249\u024a\u0005^\u0000\u0000"+
		"\u024aC\u0001\u0000\u0000\u0000\u024b\u024c\u0005\n\u0000\u0000\u024c"+
		"\u024d\u0003\u008eG\u0000\u024d\u024e\u0005^\u0000\u0000\u024eE\u0001"+
		"\u0000\u0000\u0000\u024f\u0251\u0003H$\u0000\u0250\u024f\u0001\u0000\u0000"+
		"\u0000\u0251\u0252\u0001\u0000\u0000\u0000\u0252\u0250\u0001\u0000\u0000"+
		"\u0000\u0252\u0253\u0001\u0000\u0000\u0000\u0253G\u0001\u0000\u0000\u0000"+
		"\u0254\u025a\u0003L&\u0000\u0255\u025a\u0003N\'\u0000\u0256\u025a\u0003"+
		"P(\u0000\u0257\u025a\u0003R)\u0000\u0258\u025a\u0003T*\u0000\u0259\u0254"+
		"\u0001\u0000\u0000\u0000\u0259\u0255\u0001\u0000\u0000\u0000\u0259\u0256"+
		"\u0001\u0000\u0000\u0000\u0259\u0257\u0001\u0000\u0000\u0000\u0259\u0258"+
		"\u0001\u0000\u0000\u0000\u025aI\u0001\u0000\u0000\u0000\u025b\u025d\u0005"+
		"l\u0000\u0000\u025c\u025b\u0001\u0000\u0000\u0000\u025c\u025d\u0001\u0000"+
		"\u0000\u0000\u025d\u025e\u0001\u0000\u0000\u0000\u025e\u025f\u0005\u0015"+
		"\u0000\u0000\u025f\u0261\u0005O\u0000\u0000\u0260\u0262\u0003l6\u0000"+
		"\u0261\u0260\u0001\u0000\u0000\u0000\u0261\u0262\u0001\u0000\u0000\u0000"+
		"\u0262\u0263\u0001\u0000\u0000\u0000\u0263\u0264\u0005P\u0000\u0000\u0264"+
		"\u0268\u0005^\u0000\u0000\u0265\u0267\u0003$\u0012\u0000\u0266\u0265\u0001"+
		"\u0000\u0000\u0000\u0267\u026a\u0001\u0000\u0000\u0000\u0268\u0266\u0001"+
		"\u0000\u0000\u0000\u0268\u0269\u0001\u0000\u0000\u0000\u0269\u026b\u0001"+
		"\u0000\u0000\u0000\u026a\u0268\u0001\u0000\u0000\u0000\u026b\u026c\u0005"+
		"\u0018\u0000\u0000\u026c\u026d\u0005\u0015\u0000\u0000\u026d\u026e\u0005"+
		"^\u0000\u0000\u026eK\u0001\u0000\u0000\u0000\u026f\u0271\u0005l\u0000"+
		"\u0000\u0270\u026f\u0001\u0000\u0000\u0000\u0270\u0271\u0001\u0000\u0000"+
		"\u0000\u0271\u0273\u0001\u0000\u0000\u0000\u0272\u0274\u0005 \u0000\u0000"+
		"\u0273\u0272\u0001\u0000\u0000\u0000\u0273\u0274\u0001\u0000\u0000\u0000"+
		"\u0274\u0275\u0001\u0000\u0000\u0000\u0275\u0276\u0005\"\u0000\u0000\u0276"+
		"\u0277\u0003X,\u0000\u0277\u0278\u0005-\u0000\u0000\u0278\u027c\u0003"+
		"r9\u0000\u0279\u027a\u0005$\u0000\u0000\u027a\u027b\u0005)\u0000\u0000"+
		"\u027b\u027d\u0003f3\u0000\u027c\u0279\u0001\u0000\u0000\u0000\u027c\u027d"+
		"\u0001\u0000\u0000\u0000\u027d\u027e\u0001\u0000\u0000\u0000\u027e\u027f"+
		"\u0005^\u0000\u0000\u027fM\u0001\u0000\u0000\u0000\u0280\u0282\u0005l"+
		"\u0000\u0000\u0281\u0280\u0001\u0000\u0000\u0000\u0281\u0282\u0001\u0000"+
		"\u0000\u0000\u0282\u0284\u0001\u0000\u0000\u0000\u0283\u0285\u0005 \u0000"+
		"\u0000\u0284\u0283\u0001\u0000\u0000\u0000\u0284\u0285\u0001\u0000\u0000"+
		"\u0000\u0285\u0286\u0001\u0000\u0000\u0000\u0286\u0287\u0005\u001b\u0000"+
		"\u0000\u0287\u0288\u0003`0\u0000\u0288\u028a\u0005O\u0000\u0000\u0289"+
		"\u028b\u0003l6\u0000\u028a\u0289\u0001\u0000\u0000\u0000\u028a\u028b\u0001"+
		"\u0000\u0000\u0000\u028b\u028c\u0001\u0000\u0000\u0000\u028c\u028d\u0005"+
		"P\u0000\u0000\u028d\u028e\u0005#\u0000\u0000\u028e\u028f\u0003r9\u0000"+
		"\u028f\u0293\u0005^\u0000\u0000\u0290\u0292\u0003$\u0012\u0000\u0291\u0290"+
		"\u0001\u0000\u0000\u0000\u0292\u0295\u0001\u0000\u0000\u0000\u0293\u0291"+
		"\u0001\u0000\u0000\u0000\u0293\u0294\u0001\u0000\u0000\u0000\u0294\u0296"+
		"\u0001\u0000\u0000\u0000\u0295\u0293\u0001\u0000\u0000\u0000\u0296\u0297"+
		"\u0003D\"\u0000\u0297\u0298\u0005\u0018\u0000\u0000\u0298\u0299\u0005"+
		"\u001b\u0000\u0000\u0299\u029a\u0005^\u0000\u0000\u029aO\u0001\u0000\u0000"+
		"\u0000\u029b\u029d\u0005l\u0000\u0000\u029c\u029b\u0001\u0000\u0000\u0000"+
		"\u029c\u029d\u0001\u0000\u0000\u0000\u029d\u029f\u0001\u0000\u0000\u0000"+
		"\u029e\u02a0\u0005 \u0000\u0000\u029f\u029e\u0001\u0000\u0000\u0000\u029f"+
		"\u02a0\u0001\u0000\u0000\u0000\u02a0\u02a1\u0001\u0000\u0000\u0000\u02a1"+
		"\u02a2\u0005!\u0000\u0000\u02a2\u02a3\u0003`0\u0000\u02a3\u02a5\u0005"+
		"O\u0000\u0000\u02a4\u02a6\u0003l6\u0000\u02a5\u02a4\u0001\u0000\u0000"+
		"\u0000\u02a5\u02a6\u0001\u0000\u0000\u0000\u02a6\u02a7\u0001\u0000\u0000"+
		"\u0000\u02a7\u02a8\u0005P\u0000\u0000\u02a8\u02ac\u0005^\u0000\u0000\u02a9"+
		"\u02ab\u0003$\u0012\u0000\u02aa\u02a9\u0001\u0000\u0000\u0000\u02ab\u02ae"+
		"\u0001\u0000\u0000\u0000\u02ac\u02aa\u0001\u0000\u0000\u0000\u02ac\u02ad"+
		"\u0001\u0000\u0000\u0000\u02ad\u02af\u0001\u0000\u0000\u0000\u02ae\u02ac"+
		"\u0001\u0000\u0000\u0000\u02af\u02b0\u0005\u0018\u0000\u0000\u02b0\u02b1"+
		"\u0005!\u0000\u0000\u02b1\u02b2\u0005^\u0000\u0000\u02b2Q\u0001\u0000"+
		"\u0000\u0000\u02b3\u02b5\u0005l\u0000\u0000\u02b4\u02b3\u0001\u0000\u0000"+
		"\u0000\u02b4\u02b5\u0001\u0000\u0000\u0000\u02b5\u02b6\u0001\u0000\u0000"+
		"\u0000\u02b6\u02b7\u0005\u000e\u0000\u0000\u02b7\u02b8\u0005\u001b\u0000"+
		"\u0000\u02b8\u02b9\u0003`0\u0000\u02b9\u02bb\u0005O\u0000\u0000\u02ba"+
		"\u02bc\u0003l6\u0000\u02bb\u02ba\u0001\u0000\u0000\u0000\u02bb\u02bc\u0001"+
		"\u0000\u0000\u0000\u02bc\u02bd\u0001\u0000\u0000\u0000\u02bd\u02be\u0005"+
		"P\u0000\u0000\u02be\u02bf\u0005#\u0000\u0000\u02bf\u02c0\u0003r9\u0000"+
		"\u02c0\u02c1\u0005^\u0000\u0000\u02c1S\u0001\u0000\u0000\u0000\u02c2\u02c4"+
		"\u0005l\u0000\u0000\u02c3\u02c2\u0001\u0000\u0000\u0000\u02c3\u02c4\u0001"+
		"\u0000\u0000\u0000\u02c4\u02c5\u0001\u0000\u0000\u0000\u02c5\u02c6\u0005"+
		"\u000e\u0000\u0000\u02c6\u02c7\u0005!\u0000\u0000\u02c7\u02c8\u0003`0"+
		"\u0000\u02c8\u02ca\u0005O\u0000\u0000\u02c9\u02cb\u0003l6\u0000\u02ca"+
		"\u02c9\u0001\u0000\u0000\u0000\u02ca\u02cb\u0001\u0000\u0000\u0000\u02cb"+
		"\u02cc\u0001\u0000\u0000\u0000\u02cc\u02cd\u0005P\u0000\u0000\u02cd\u02ce"+
		"\u0005^\u0000\u0000\u02ceU\u0001\u0000\u0000\u0000\u02cf\u02d0\u0007\u0000"+
		"\u0000\u0000\u02d0W\u0001\u0000\u0000\u0000\u02d1\u02d2\u0003V+\u0000"+
		"\u02d2Y\u0001\u0000\u0000\u0000\u02d3\u02d4\u0003V+\u0000\u02d4[\u0001"+
		"\u0000\u0000\u0000\u02d5\u02d6\u0006.\uffff\uffff\u0000\u02d6\u02db\u0003"+
		"Z-\u0000\u02d7\u02d8\u0005I\u0000\u0000\u02d8\u02d9\u0005Q\u0000\u0000"+
		"\u02d9\u02db\u0003Z-\u0000\u02da\u02d5\u0001\u0000\u0000\u0000\u02da\u02d7"+
		"\u0001\u0000\u0000\u0000\u02db\u02e0\u0001\u0000\u0000\u0000\u02dc\u02dd"+
		"\n\u0001\u0000\u0000\u02dd\u02df\u0003\u008cF\u0000\u02de\u02dc\u0001"+
		"\u0000\u0000\u0000\u02df\u02e2\u0001\u0000\u0000\u0000\u02e0\u02de\u0001"+
		"\u0000\u0000\u0000\u02e0\u02e1\u0001\u0000\u0000\u0000\u02e1]\u0001\u0000"+
		"\u0000\u0000\u02e2\u02e0\u0001\u0000\u0000\u0000\u02e3\u02e5\u0005l\u0000"+
		"\u0000\u02e4\u02e3\u0001\u0000\u0000\u0000\u02e4\u02e5\u0001\u0000\u0000"+
		"\u0000\u02e5\u02e6\u0001\u0000\u0000\u0000\u02e6\u02e7\u0003V+\u0000\u02e7"+
		"\u02e8\u0005^\u0000\u0000\u02e8_\u0001\u0000\u0000\u0000\u02e9\u02ea\u0003"+
		"V+\u0000\u02eaa\u0001\u0000\u0000\u0000\u02eb\u02ec\u0005`\u0000\u0000"+
		"\u02ecc\u0001\u0000\u0000\u0000\u02ed\u02f5\u00056\u0000\u0000\u02ee\u02f5"+
		"\u00057\u0000\u0000\u02ef\u02f5\u00058\u0000\u0000\u02f0\u02f5\u00059"+
		"\u0000\u0000\u02f1\u02f5\u0005:\u0000\u0000\u02f2\u02f5\u0005;\u0000\u0000"+
		"\u02f3\u02f5\u0005c\u0000\u0000\u02f4\u02ed\u0001\u0000\u0000\u0000\u02f4"+
		"\u02ee\u0001\u0000\u0000\u0000\u02f4\u02ef\u0001\u0000\u0000\u0000\u02f4"+
		"\u02f0\u0001\u0000\u0000\u0000\u02f4\u02f1\u0001\u0000\u0000\u0000\u02f4"+
		"\u02f2\u0001\u0000\u0000\u0000\u02f4\u02f3\u0001\u0000\u0000\u0000\u02f5"+
		"e\u0001\u0000\u0000\u0000\u02f6\u02fb\u0003z=\u0000\u02f7\u02fb\u0003"+
		"|>\u0000\u02f8\u02fb\u0003~?\u0000\u02f9\u02fb\u0003\u0080@\u0000\u02fa"+
		"\u02f6\u0001\u0000\u0000\u0000\u02fa\u02f7\u0001\u0000\u0000\u0000\u02fa"+
		"\u02f8\u0001\u0000\u0000\u0000\u02fa\u02f9\u0001\u0000\u0000\u0000\u02fb"+
		"g\u0001\u0000\u0000\u0000\u02fc\u0301\u0003j5\u0000\u02fd\u02fe\u0005"+
		"R\u0000\u0000\u02fe\u0300\u0003j5\u0000\u02ff\u02fd\u0001\u0000\u0000"+
		"\u0000\u0300\u0303\u0001\u0000\u0000\u0000\u0301\u02ff\u0001\u0000\u0000"+
		"\u0000\u0301\u0302\u0001\u0000\u0000\u0000\u0302i\u0001\u0000\u0000\u0000"+
		"\u0303\u0301\u0001\u0000\u0000\u0000\u0304\u0307\u0003\u00b8\\\u0000\u0305"+
		"\u0307\u0003\u008eG\u0000\u0306\u0304\u0001\u0000\u0000\u0000\u0306\u0305"+
		"\u0001\u0000\u0000\u0000\u0307k\u0001\u0000\u0000\u0000\u0308\u030d\u0003"+
		"\u00b0X\u0000\u0309\u030a\u0005R\u0000\u0000\u030a\u030c\u0003\u00b0X"+
		"\u0000\u030b\u0309\u0001\u0000\u0000\u0000\u030c\u030f\u0001\u0000\u0000"+
		"\u0000\u030d\u030b\u0001\u0000\u0000\u0000\u030d\u030e\u0001\u0000\u0000"+
		"\u0000\u030em\u0001\u0000\u0000\u0000\u030f\u030d\u0001\u0000\u0000\u0000"+
		"\u0310\u0315\u0003X,\u0000\u0311\u0312\u0005R\u0000\u0000\u0312\u0314"+
		"\u0003X,\u0000\u0313\u0311\u0001\u0000\u0000\u0000\u0314\u0317\u0001\u0000"+
		"\u0000\u0000\u0315\u0313\u0001\u0000\u0000\u0000\u0315\u0316\u0001\u0000"+
		"\u0000\u0000\u0316o\u0001\u0000\u0000\u0000\u0317\u0315\u0001\u0000\u0000"+
		"\u0000\u0318\u031d\u0003\u008eG\u0000\u0319\u031a\u0005R\u0000\u0000\u031a"+
		"\u031c\u0003\u008eG\u0000\u031b\u0319\u0001\u0000\u0000\u0000\u031c\u031f"+
		"\u0001\u0000\u0000\u0000\u031d\u031b\u0001\u0000\u0000\u0000\u031d\u031e"+
		"\u0001\u0000\u0000\u0000\u031eq\u0001\u0000\u0000\u0000\u031f\u031d\u0001"+
		"\u0000\u0000\u0000\u0320\u0325\u0003\u00b6[\u0000\u0321\u0325\u0003d2"+
		"\u0000\u0322\u0325\u0003\u00b2Y\u0000\u0323\u0325\u0003\u00b4Z\u0000\u0324"+
		"\u0320\u0001\u0000\u0000\u0000\u0324\u0321\u0001\u0000\u0000\u0000\u0324"+
		"\u0322\u0001\u0000\u0000\u0000\u0324\u0323\u0001\u0000\u0000\u0000\u0325"+
		"s\u0001\u0000\u0000\u0000\u0326\u0327\u0003\u008eG\u0000\u0327u\u0001"+
		"\u0000\u0000\u0000\u0328\u0329\u0003\u008eG\u0000\u0329w\u0001\u0000\u0000"+
		"\u0000\u032a\u0331\u0003z=\u0000\u032b\u0331\u0003|>\u0000\u032c\u0331"+
		"\u0003~?\u0000\u032d\u0331\u0003\u0080@\u0000\u032e\u0331\u0003\u0082"+
		"A\u0000\u032f\u0331\u0003\u008aE\u0000\u0330\u032a\u0001\u0000\u0000\u0000"+
		"\u0330\u032b\u0001\u0000\u0000\u0000\u0330\u032c\u0001\u0000\u0000\u0000"+
		"\u0330\u032d\u0001\u0000\u0000\u0000\u0330\u032e\u0001\u0000\u0000\u0000"+
		"\u0330\u032f\u0001\u0000\u0000\u0000\u0331y\u0001\u0000\u0000\u0000\u0332"+
		"\u0335\u0005=\u0000\u0000\u0333\u0335\u0005>\u0000\u0000\u0334\u0332\u0001"+
		"\u0000\u0000\u0000\u0334\u0333\u0001\u0000\u0000\u0000\u0335{\u0001\u0000"+
		"\u0000\u0000\u0336\u033a\u0005f\u0000\u0000\u0337\u033a\u0005d\u0000\u0000"+
		"\u0338\u033a\u0005e\u0000\u0000\u0339\u0336\u0001\u0000\u0000\u0000\u0339"+
		"\u0337\u0001\u0000\u0000\u0000\u0339\u0338\u0001\u0000\u0000\u0000\u033a"+
		"}\u0001\u0000\u0000\u0000\u033b\u033c\u0005g\u0000\u0000\u033c\u007f\u0001"+
		"\u0000\u0000\u0000\u033d\u033e\u0005i\u0000\u0000\u033e\u0081\u0001\u0000"+
		"\u0000\u0000\u033f\u0343\u0005h\u0000\u0000\u0340\u0342\u0003\u0084B\u0000"+
		"\u0341\u0340\u0001\u0000\u0000\u0000\u0342\u0345\u0001\u0000\u0000\u0000"+
		"\u0343\u0341\u0001\u0000\u0000\u0000\u0343\u0344\u0001\u0000\u0000\u0000"+
		"\u0344\u0346\u0001\u0000\u0000\u0000\u0345\u0343\u0001\u0000\u0000\u0000"+
		"\u0346\u0347\u0005\\\u0000\u0000\u0347\u0083\u0001\u0000\u0000\u0000\u0348"+
		"\u034b\u0003\u0086C\u0000\u0349\u034b\u0003\u0088D\u0000\u034a\u0348\u0001"+
		"\u0000\u0000\u0000\u034a\u0349\u0001\u0000\u0000\u0000\u034b\u0085\u0001"+
		"\u0000\u0000\u0000\u034c\u034e\u0005}\u0000\u0000\u034d\u034c\u0001\u0000"+
		"\u0000\u0000\u034e\u034f\u0001\u0000\u0000\u0000\u034f\u034d\u0001\u0000"+
		"\u0000\u0000\u034f\u0350\u0001\u0000\u0000\u0000\u0350\u0087\u0001\u0000"+
		"\u0000\u0000\u0351\u0352\u0005K\u0000\u0000\u0352\u0353\u0003\u008eG\u0000"+
		"\u0353\u0354\u0005L\u0000\u0000\u0354\u0089\u0001\u0000\u0000\u0000\u0355"+
		"\u0356\u0003d2\u0000\u0356\u0357\u0005Q\u0000\u0000\u0357\u0358\u0003"+
		"Z-\u0000\u0358\u008b\u0001\u0000\u0000\u0000\u0359\u035a\u0005M\u0000"+
		"\u0000\u035a\u035b\u0003\u008eG\u0000\u035b\u035c\u0005N\u0000\u0000\u035c"+
		"\u008d\u0001\u0000\u0000\u0000\u035d\u036a\u0003\u00aeW\u0000\u035e\u036a"+
		"\u0003\u0090H\u0000\u035f\u036a\u0003\u009eO\u0000\u0360\u0361\u0005\r"+
		"\u0000\u0000\u0361\u0362\u0005O\u0000\u0000\u0362\u0363\u0003\u008eG\u0000"+
		"\u0363\u0364\u0005R\u0000\u0000\u0364\u0365\u0003\u008eG\u0000\u0365\u0366"+
		"\u0005R\u0000\u0000\u0366\u0367\u0003\u008eG\u0000\u0367\u0368\u0005P"+
		"\u0000\u0000\u0368\u036a\u0001\u0000\u0000\u0000\u0369\u035d\u0001\u0000"+
		"\u0000\u0000\u0369\u035e\u0001\u0000\u0000\u0000\u0369\u035f\u0001\u0000"+
		"\u0000\u0000\u0369\u0360\u0001\u0000\u0000\u0000\u036a\u008f\u0001\u0000"+
		"\u0000\u0000\u036b\u036c\u0006H\uffff\uffff\u0000\u036c\u0376\u0003\u0094"+
		"J\u0000\u036d\u0376\u0003\u0096K\u0000\u036e\u0376\u0003\u0098L\u0000"+
		"\u036f\u0376\u0003x<\u0000\u0370\u0376\u0003\u00a0P\u0000\u0371\u0376"+
		"\u0003\u00a4R\u0000\u0372\u0376\u0003\u00a2Q\u0000\u0373\u0376\u0003Z"+
		"-\u0000\u0374\u0376\u0003\u00aaU\u0000\u0375\u036b\u0001\u0000\u0000\u0000"+
		"\u0375\u036d\u0001\u0000\u0000\u0000\u0375\u036e\u0001\u0000\u0000\u0000"+
		"\u0375\u036f\u0001\u0000\u0000\u0000\u0375\u0370\u0001\u0000\u0000\u0000"+
		"\u0375\u0371\u0001\u0000\u0000\u0000\u0375\u0372\u0001\u0000\u0000\u0000"+
		"\u0375\u0373\u0001\u0000\u0000\u0000\u0375\u0374\u0001\u0000\u0000\u0000"+
		"\u0376\u037e\u0001\u0000\u0000\u0000\u0377\u0378\n\u0002\u0000\u0000\u0378"+
		"\u037d\u0003\u008cF\u0000\u0379\u037a\n\u0001\u0000\u0000\u037a\u037b"+
		"\u0005Q\u0000\u0000\u037b\u037d\u0003\u0092I\u0000\u037c\u0377\u0001\u0000"+
		"\u0000\u0000\u037c\u0379\u0001\u0000\u0000\u0000\u037d\u0380\u0001\u0000"+
		"\u0000\u0000\u037e\u037c\u0001\u0000\u0000\u0000\u037e\u037f\u0001\u0000"+
		"\u0000\u0000\u037f\u0091\u0001\u0000\u0000\u0000\u0380\u037e\u0001\u0000"+
		"\u0000\u0000\u0381\u0384\u0003Z-\u0000\u0382\u0384\u0003\u00aaU\u0000"+
		"\u0383\u0381\u0001\u0000\u0000\u0000\u0383\u0382\u0001\u0000\u0000\u0000"+
		"\u0384\u0093\u0001\u0000\u0000\u0000\u0385\u0386\u0005I\u0000\u0000\u0386"+
		"\u0095\u0001\u0000\u0000\u0000\u0387\u0388\u0005O\u0000\u0000\u0388\u0389"+
		"\u0003\u008eG\u0000\u0389\u038a\u0005P\u0000\u0000\u038a\u0097\u0001\u0000"+
		"\u0000\u0000\u038b\u038e\u0003\u009aM\u0000\u038c\u038e\u0003\u009cN\u0000"+
		"\u038d\u038b\u0001\u0000\u0000\u0000\u038d\u038c\u0001\u0000\u0000\u0000"+
		"\u038e\u0099\u0001\u0000\u0000\u0000\u038f\u0390\u0005U\u0000\u0000\u0390"+
		"\u0391\u0003\u0090H\u0000\u0391\u009b\u0001\u0000\u0000\u0000\u0392\u0393"+
		"\u0005A\u0000\u0000\u0393\u0394\u0003\u0090H\u0000\u0394\u009d\u0001\u0000"+
		"\u0000\u0000\u0395\u0396\u0003\u0090H\u0000\u0396\u0397\u0003\u00acV\u0000"+
		"\u0397\u0398\u0003\u008eG\u0000\u0398\u009f\u0001\u0000\u0000\u0000\u0399"+
		"\u039a\u0005M\u0000\u0000\u039a\u039b\u0003p8\u0000\u039b\u039c\u0005"+
		"N\u0000\u0000\u039c\u00a1\u0001\u0000\u0000\u0000\u039d\u039e\u0005O\u0000"+
		"\u0000\u039e\u039f\u0003p8\u0000\u039f\u03a0\u0005P\u0000\u0000\u03a0"+
		"\u00a3\u0001\u0000\u0000\u0000\u03a1\u03a2\u0005M\u0000\u0000\u03a2\u03a3"+
		"\u0003\u00a6S\u0000\u03a3\u03a4\u0005N\u0000\u0000\u03a4\u00a5\u0001\u0000"+
		"\u0000\u0000\u03a5\u03aa\u0003\u00a8T\u0000\u03a6\u03a7\u0005R\u0000\u0000"+
		"\u03a7\u03a9\u0003\u00a8T\u0000\u03a8\u03a6\u0001\u0000\u0000\u0000\u03a9"+
		"\u03ac\u0001\u0000\u0000\u0000\u03aa\u03a8\u0001\u0000\u0000\u0000\u03aa"+
		"\u03ab\u0001\u0000\u0000\u0000\u03ab\u00a7\u0001\u0000\u0000\u0000\u03ac"+
		"\u03aa\u0001\u0000\u0000\u0000\u03ad\u03ae\u0003\u008eG\u0000\u03ae\u03af"+
		"\u0005S\u0000\u0000\u03af\u03b0\u0003\u008eG\u0000\u03b0\u00a9\u0001\u0000"+
		"\u0000\u0000\u03b1\u03b2\u0003`0\u0000\u03b2\u03b4\u0005O\u0000\u0000"+
		"\u03b3\u03b5\u0003h4\u0000\u03b4\u03b3\u0001\u0000\u0000\u0000\u03b4\u03b5"+
		"\u0001\u0000\u0000\u0000\u03b5\u03b6\u0001\u0000\u0000\u0000\u03b6\u03b7"+
		"\u0005P\u0000\u0000\u03b7\u00ab\u0001\u0000\u0000\u0000\u03b8\u03c9\u0005"+
		"B\u0000\u0000\u03b9\u03c9\u0005C\u0000\u0000\u03ba\u03c9\u0005B\u0000"+
		"\u0000\u03bb\u03c9\u0005C\u0000\u0000\u03bc\u03c9\u0005Y\u0000\u0000\u03bd"+
		"\u03c9\u0005X\u0000\u0000\u03be\u03c9\u0005[\u0000\u0000\u03bf\u03c9\u0005"+
		"Z\u0000\u0000\u03c0\u03c9\u0005V\u0000\u0000\u03c1\u03c9\u0005W\u0000"+
		"\u0000\u03c2\u03c9\u0005T\u0000\u0000\u03c3\u03c9\u0005U\u0000\u0000\u03c4"+
		"\u03c9\u0005?\u0000\u0000\u03c5\u03c9\u0005@\u0000\u0000\u03c6\u03c9\u0005"+
		"D\u0000\u0000\u03c7\u03c9\u0005F\u0000\u0000\u03c8\u03b8\u0001\u0000\u0000"+
		"\u0000\u03c8\u03b9\u0001\u0000\u0000\u0000\u03c8\u03ba\u0001\u0000\u0000"+
		"\u0000\u03c8\u03bb\u0001\u0000\u0000\u0000\u03c8\u03bc\u0001\u0000\u0000"+
		"\u0000\u03c8\u03bd\u0001\u0000\u0000\u0000\u03c8\u03be\u0001\u0000\u0000"+
		"\u0000\u03c8\u03bf\u0001\u0000\u0000\u0000\u03c8\u03c0\u0001\u0000\u0000"+
		"\u0000\u03c8\u03c1\u0001\u0000\u0000\u0000\u03c8\u03c2\u0001\u0000\u0000"+
		"\u0000\u03c8\u03c3\u0001\u0000\u0000\u0000\u03c8\u03c4\u0001\u0000\u0000"+
		"\u0000\u03c8\u03c5\u0001\u0000\u0000\u0000\u03c8\u03c6\u0001\u0000\u0000"+
		"\u0000\u03c8\u03c7\u0001\u0000\u0000\u0000\u03c9\u00ad\u0001\u0000\u0000"+
		"\u0000\u03ca\u03cb\u0005\u001e\u0000\u0000\u03cb\u03cc\u0003r9\u0000\u03cc"+
		"\u03ce\u0005O\u0000\u0000\u03cd\u03cf\u0003h4\u0000\u03ce\u03cd\u0001"+
		"\u0000\u0000\u0000\u03ce\u03cf\u0001\u0000\u0000\u0000\u03cf\u03d0\u0001"+
		"\u0000\u0000\u0000\u03d0\u03d1\u0005P\u0000\u0000\u03d1\u00af\u0001\u0000"+
		"\u0000\u0000\u03d2\u03d3\u0003X,\u0000\u03d3\u03d4\u0005-\u0000\u0000"+
		"\u03d4\u03d5\u0003r9\u0000\u03d5\u00b1\u0001\u0000\u0000\u0000\u03d6\u03d7"+
		"\u0003d2\u0000\u03d7\u03d8\u0005X\u0000\u0000\u03d8\u03d9\u0005\u001f"+
		"\u0000\u0000\u03d9\u03de\u0003r9\u0000\u03da\u03db\u0005R\u0000\u0000"+
		"\u03db\u03dd\u0003r9\u0000\u03dc\u03da\u0001\u0000\u0000\u0000\u03dd\u03e0"+
		"\u0001\u0000\u0000\u0000\u03de\u03dc\u0001\u0000\u0000\u0000\u03de\u03df"+
		"\u0001\u0000\u0000\u0000\u03df\u03e1\u0001\u0000\u0000\u0000\u03e0\u03de"+
		"\u0001\u0000\u0000\u0000\u03e1\u03e2\u0005Y\u0000\u0000\u03e2\u00b3\u0001"+
		"\u0000\u0000\u0000\u03e3\u03e4\u0005<\u0000\u0000\u03e4\u03e5\u0005X\u0000"+
		"\u0000\u03e5\u03e6\u0005\u001f\u0000\u0000\u03e6\u03eb\u0003r9\u0000\u03e7"+
		"\u03e8\u0005R\u0000\u0000\u03e8\u03ea\u0003r9\u0000\u03e9\u03e7\u0001"+
		"\u0000\u0000\u0000\u03ea\u03ed\u0001\u0000\u0000\u0000\u03eb\u03e9\u0001"+
		"\u0000\u0000\u0000\u03eb\u03ec\u0001\u0000\u0000\u0000\u03ec\u03ee\u0001"+
		"\u0000\u0000\u0000\u03ed\u03eb\u0001\u0000\u0000\u0000\u03ee\u03ef\u0005"+
		"E\u0000\u0000\u03ef\u03f0\u0003r9\u0000\u03f0\u03f1\u0005Y\u0000\u0000"+
		"\u03f1\u00b5\u0001\u0000\u0000\u0000\u03f2\u03f3\u0005O\u0000\u0000\u03f3"+
		"\u03f6\u0003r9\u0000\u03f4\u03f5\u0005R\u0000\u0000\u03f5\u03f7\u0003"+
		"r9\u0000\u03f6\u03f4\u0001\u0000\u0000\u0000\u03f7\u03f8\u0001\u0000\u0000"+
		"\u0000\u03f8\u03f6\u0001\u0000\u0000\u0000\u03f8\u03f9\u0001\u0000\u0000"+
		"\u0000\u03f9\u03fa\u0001\u0000\u0000\u0000\u03fa\u03fb\u0005P\u0000\u0000"+
		"\u03fb\u00b7\u0001\u0000\u0000\u0000\u03fc\u03fd\u0005\b\u0000\u0000\u03fd"+
		"\u03fe\u0003n7\u0000\u03fe\u03ff\u0005E\u0000\u0000\u03ff\u0400\u0003"+
		"\u008eG\u0000\u0400\u00b9\u0001\u0000\u0000\u0000g\u00bd\u00c3\u00cb\u00d6"+
		"\u00d9\u00e0\u00e8\u00ee\u00f7\u0100\u0108\u0112\u0115\u011b\u0122\u012a"+
		"\u0134\u013c\u0144\u014a\u0151\u015c\u015f\u0166\u016c\u0179\u017c\u0186"+
		"\u0195\u01a0\u01a3\u01ad\u01b6\u01c0\u01c4\u01cd\u01d1\u01da\u01de\u01e5"+
		"\u01e9\u01f1\u01f9\u0203\u020b\u0212\u021a\u0223\u0227\u0231\u0235\u023f"+
		"\u0242\u0252\u0259\u025c\u0261\u0268\u0270\u0273\u027c\u0281\u0284\u028a"+
		"\u0293\u029c\u029f\u02a5\u02ac\u02b4\u02bb\u02c3\u02ca\u02da\u02e0\u02e4"+
		"\u02f4\u02fa\u0301\u0306\u030d\u0315\u031d\u0324\u0330\u0334\u0339\u0343"+
		"\u034a\u034f\u0369\u0375\u037c\u037e\u0383\u038d\u03aa\u03b4\u03c8\u03ce"+
		"\u03de\u03eb\u03f8";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}