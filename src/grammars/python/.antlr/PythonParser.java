// Generated from c:/elan-language/LanguageAndIDE/src/grammars/python/Python.g4 by ANTLR 4.13.1
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue"})
public class PythonParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.1", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		CLASS=1, ELIF=2, ELSE=3, FOR=4, IF=5, IN=6, LAMBDA=7, MAIN=8, RETURN=9, 
		TRY=10, WHILE=11, IF_=12, ABSTRACT=13, ASSERT=14, ASSIGN=15, BE=16, CALL=17, 
		CATCH=18, CONSTANT=19, CONSTRUCTOR=20, COPY=21, DIV=22, END=23, EVALUATES=24, 
		FROM=25, FUNCTION=26, INHERITS=27, LET=28, NEW=29, PROCEDURE=30, PROPERTY=31, 
		RETURNS=32, SET=33, STEP=34, TEST=35, THEN=36, THROW=37, TO=38, VARIABLE=39, 
		ASSERT_EQUAL=40, AS=41, DEF=42, EXCEPT=43, INIT=44, NONE=45, PASS=46, 
		RAISE=47, ABC=48, ENUM=49, TESTCASE=50, TUPLE=51, INT_NAME=52, FLOAT_NAME=53, 
		BOOL_NAME=54, STRING_NAME=55, LIST_NAME=56, DICT_NAME=57, FUNC_NAME=58, 
		TRUE=59, FALSE=60, AND=61, OR=62, NOT=63, EQUAL=64, NOT_EQUAL=65, REF_EQUAL=66, 
		REF_NOT_EQUAL=67, MOD=68, ARROW=69, POWER=70, BINARY_PREFIX=71, HEX_PREFIX=72, 
		THIS_INSTANCE=73, SINGLE_EQUALS=74, OPEN_BRACE=75, CLOSE_BRACE=76, OPEN_SQ_BRACKET=77, 
		CLOSE_SQ_BRACKET=78, OPEN_BRACKET=79, CLOSE_BRACKET=80, DOT=81, COMMA=82, 
		COLON=83, PLUS=84, MINUS=85, MULT=86, DIVIDE=87, LT=88, GT=89, LE=90, 
		GE=91, DOUBLE_QUOTES=92, WS=93, NL=94, NAME_STARTING_UNDERSCORE=95, NAME_STARTING_TEST_=96, 
		NAME_STARTING_LC=97, NAME_ALL_CAPS=98, NAME_STARTING_UC=99, LITERAL_BINARY=100, 
		LITERAL_HEX=101, LITERAL_INTEGER=102, LITERAL_FLOAT=103, START_INTERPOLATED_STRING=104, 
		LITERAL_STRING=105, WHITESPACES=106, TEXT=107, GHOSTED_LINE=108, GHOSTED_BLOCK_START=109, 
		GHOSTED_BLOCK_END=110, END_MAIN=111, END_FUNCTION=112, END_TEST=113, END_PROCEDURE=114, 
		END_ENUM=115, END_CLASS=116, END_IF=117, END_WHILE=118, END_FOR=119, END_TRY=120, 
		END_CONSTRUCTOR=121, END_FUNCTION_METHOD=122, END_PROCEDURE_METHOD=123, 
		ASSIGNMENT_ANNOTATION=124, VARIABLE_DEFINITION_ANNOTATION=125, PRIVATE_ANNOTATION=126, 
		ABSTRACT_METHOD=127, COMMENT=128, Grapheme=129, EscapedLeftBrace=130, 
		EscapedDoubleQuotes=131;
	public static final int
		RULE_file = 0, RULE_pasteableGlobals = 1, RULE_global = 2, RULE_main = 3, 
		RULE_mainCall = 4, RULE_function = 5, RULE_test = 6, RULE_testStatement = 7, 
		RULE_procedure = 8, RULE_constant = 9, RULE_enum = 10, RULE_concreteClass = 11, 
		RULE_concreteClassMember = 12, RULE_abstractClass = 13, RULE_abstractClassMember = 14, 
		RULE_comment = 15, RULE_commentText = 16, RULE_pasteableStatements = 17, 
		RULE_selectableStatement = 18, RULE_ordinaryStatement = 19, RULE_variableDefinition = 20, 
		RULE_assignment = 21, RULE_ifStatement = 22, RULE_thenClause = 23, RULE_elseIfClause = 24, 
		RULE_elseClause = 25, RULE_whileLoop = 26, RULE_forLoop = 27, RULE_procedureCall = 28, 
		RULE_tryStatement = 29, RULE_tryClause = 30, RULE_catchClause = 31, RULE_throwStatement = 32, 
		RULE_errorMessage = 33, RULE_assert = 34, RULE_returnStatement = 35, RULE_pasteableMembers = 36, 
		RULE_selectableMember = 37, RULE_constructorMember = 38, RULE_property = 39, 
		RULE_functionMethod = 40, RULE_procedureMethod = 41, RULE_abstractFunction = 42, 
		RULE_abstractProcedure = 43, RULE_standardName = 44, RULE_identifierDef = 45, 
		RULE_identifierUse = 46, RULE_assignable = 47, RULE_methodName = 48, RULE_testName = 49, 
		RULE_testClassName = 50, RULE_typeName = 51, RULE_constantValue = 52, 
		RULE_argList = 53, RULE_argument = 54, RULE_paramList = 55, RULE_memberParamList = 56, 
		RULE_identifierList = 57, RULE_expressionList = 58, RULE_enumMemberDef = 59, 
		RULE_enumMemberName = 60, RULE_type = 61, RULE_assertActual = 62, RULE_assertExpected = 63, 
		RULE_litValue = 64, RULE_litBoolean = 65, RULE_litInt = 66, RULE_litFloat = 67, 
		RULE_litString = 68, RULE_interpolatedString = 69, RULE_segment = 70, 
		RULE_interpolatedStringText = 71, RULE_interpolatedStringExpression = 72, 
		RULE_enumMemberUse = 73, RULE_index = 74, RULE_expression = 75, RULE_opPOWER = 76, 
		RULE_opMULT = 77, RULE_opMOD = 78, RULE_opDIVIDE = 79, RULE_opPLUS = 80, 
		RULE_opMINUS = 81, RULE_opEQUAL = 82, RULE_opNOT_EQUAL = 83, RULE_opGT = 84, 
		RULE_opLT = 85, RULE_opGE = 86, RULE_opLE = 87, RULE_opAND = 88, RULE_opOR = 89, 
		RULE_binaryOperator = 90, RULE_term = 91, RULE_chainable = 92, RULE_thisInstance = 93, 
		RULE_bracketedExpression = 94, RULE_unaryExpression = 95, RULE_negateNumeric = 96, 
		RULE_negateLogical = 97, RULE_binaryExpression = 98, RULE_list = 99, RULE_tuple = 100, 
		RULE_dictionary = 101, RULE_kvpList = 102, RULE_kvp = 103, RULE_methodCall = 104, 
		RULE_newInstance = 105, RULE_paramDef = 106, RULE_typeGeneric = 107, RULE_typeFunc = 108, 
		RULE_typeTuple = 109, RULE_lambda = 110, RULE_keyWords = 111;
	private static String[] makeRuleNames() {
		return new String[] {
			"file", "pasteableGlobals", "global", "main", "mainCall", "function", 
			"test", "testStatement", "procedure", "constant", "enum", "concreteClass", 
			"concreteClassMember", "abstractClass", "abstractClassMember", "comment", 
			"commentText", "pasteableStatements", "selectableStatement", "ordinaryStatement", 
			"variableDefinition", "assignment", "ifStatement", "thenClause", "elseIfClause", 
			"elseClause", "whileLoop", "forLoop", "procedureCall", "tryStatement", 
			"tryClause", "catchClause", "throwStatement", "errorMessage", "assert", 
			"returnStatement", "pasteableMembers", "selectableMember", "constructorMember", 
			"property", "functionMethod", "procedureMethod", "abstractFunction", 
			"abstractProcedure", "standardName", "identifierDef", "identifierUse", 
			"assignable", "methodName", "testName", "testClassName", "typeName", 
			"constantValue", "argList", "argument", "paramList", "memberParamList", 
			"identifierList", "expressionList", "enumMemberDef", "enumMemberName", 
			"type", "assertActual", "assertExpected", "litValue", "litBoolean", "litInt", 
			"litFloat", "litString", "interpolatedString", "segment", "interpolatedStringText", 
			"interpolatedStringExpression", "enumMemberUse", "index", "expression", 
			"opPOWER", "opMULT", "opMOD", "opDIVIDE", "opPLUS", "opMINUS", "opEQUAL", 
			"opNOT_EQUAL", "opGT", "opLT", "opGE", "opLE", "opAND", "opOR", "binaryOperator", 
			"term", "chainable", "thisInstance", "bracketedExpression", "unaryExpression", 
			"negateNumeric", "negateLogical", "binaryExpression", "list", "tuple", 
			"dictionary", "kvpList", "kvp", "methodCall", "newInstance", "paramDef", 
			"typeGeneric", "typeFunc", "typeTuple", "lambda", "keyWords"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'class'", "'elif'", "'else'", "'for'", "'if'", "'in'", "'lambda'", 
			"'main'", "'return'", "'try'", "'while'", "'if_'", "'abstract'", "'assert'", 
			"'assign'", "'be'", "'call'", "'catch'", "'constant'", "'constructor'", 
			"'copy'", "'div'", "'end'", "'evaluates'", "'from'", "'function'", "'inherits'", 
			"'let'", "'new'", "'procedure'", "'property'", "'returns'", "'set'", 
			"'step'", "'test'", "'then'", "'throw'", "'to'", "'variable'", "'assertEqual'", 
			"'as'", "'def'", "'except'", "'__init__'", "'None'", "'pass'", "'raise'", 
			"'ABC'", "'Enum'", "'unittest.TestCase'", "'tuple'", "'int'", "'float'", 
			"'bool'", "'str'", "'list'", "'dict'", "'Callable'", "'True'", "'False'", 
			"'and'", "'or'", "'not'", "'=='", "'!='", "'is'", "'not is'", "'%'", 
			"'->'", "'**'", "'0b'", "'0x'", "'self'", "'='", "'{'", null, "'['", 
			"']'", "'('", "')'", "'.'", "','", "':'", "'+'", "'-'", "'*'", "'/'", 
			"'<'", "'>'", "'<='", "'>='", null, null, null, null, null, null, null, 
			null, null, null, null, null, "'f\"'", null, null, null, "'#[ghosted] '", 
			"''''[ghosted] '", null, "'# end main'", "'# end function'", "'# end test'", 
			"'# end procedure'", "'# end enum'", "'# end class'", "'# end if'", "'# end while'", 
			"'# end for'", "'# end try'", "'# end constructor'", "'# end function method'", 
			"'# end procedure method'", "'# assignment'", "'# variable definition'", 
			"'# private'", "'@abstractmethod'", null, null, "'\\{'", "'\\\"'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "CLASS", "ELIF", "ELSE", "FOR", "IF", "IN", "LAMBDA", "MAIN", "RETURN", 
			"TRY", "WHILE", "IF_", "ABSTRACT", "ASSERT", "ASSIGN", "BE", "CALL", 
			"CATCH", "CONSTANT", "CONSTRUCTOR", "COPY", "DIV", "END", "EVALUATES", 
			"FROM", "FUNCTION", "INHERITS", "LET", "NEW", "PROCEDURE", "PROPERTY", 
			"RETURNS", "SET", "STEP", "TEST", "THEN", "THROW", "TO", "VARIABLE", 
			"ASSERT_EQUAL", "AS", "DEF", "EXCEPT", "INIT", "NONE", "PASS", "RAISE", 
			"ABC", "ENUM", "TESTCASE", "TUPLE", "INT_NAME", "FLOAT_NAME", "BOOL_NAME", 
			"STRING_NAME", "LIST_NAME", "DICT_NAME", "FUNC_NAME", "TRUE", "FALSE", 
			"AND", "OR", "NOT", "EQUAL", "NOT_EQUAL", "REF_EQUAL", "REF_NOT_EQUAL", 
			"MOD", "ARROW", "POWER", "BINARY_PREFIX", "HEX_PREFIX", "THIS_INSTANCE", 
			"SINGLE_EQUALS", "OPEN_BRACE", "CLOSE_BRACE", "OPEN_SQ_BRACKET", "CLOSE_SQ_BRACKET", 
			"OPEN_BRACKET", "CLOSE_BRACKET", "DOT", "COMMA", "COLON", "PLUS", "MINUS", 
			"MULT", "DIVIDE", "LT", "GT", "LE", "GE", "DOUBLE_QUOTES", "WS", "NL", 
			"NAME_STARTING_UNDERSCORE", "NAME_STARTING_TEST_", "NAME_STARTING_LC", 
			"NAME_ALL_CAPS", "NAME_STARTING_UC", "LITERAL_BINARY", "LITERAL_HEX", 
			"LITERAL_INTEGER", "LITERAL_FLOAT", "START_INTERPOLATED_STRING", "LITERAL_STRING", 
			"WHITESPACES", "TEXT", "GHOSTED_LINE", "GHOSTED_BLOCK_START", "GHOSTED_BLOCK_END", 
			"END_MAIN", "END_FUNCTION", "END_TEST", "END_PROCEDURE", "END_ENUM", 
			"END_CLASS", "END_IF", "END_WHILE", "END_FOR", "END_TRY", "END_CONSTRUCTOR", 
			"END_FUNCTION_METHOD", "END_PROCEDURE_METHOD", "ASSIGNMENT_ANNOTATION", 
			"VARIABLE_DEFINITION_ANNOTATION", "PRIVATE_ANNOTATION", "ABSTRACT_METHOD", 
			"COMMENT", "Grapheme", "EscapedLeftBrace", "EscapedDoubleQuotes"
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
	public String getGrammarFileName() { return "Python.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public PythonParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FileContext extends ParserRuleContext {
		public TerminalNode EOF() { return getToken(PythonParser.EOF, 0); }
		public List<GlobalContext> global() {
			return getRuleContexts(GlobalContext.class);
		}
		public GlobalContext global(int i) {
			return getRuleContext(GlobalContext.class,i);
		}
		public MainCallContext mainCall() {
			return getRuleContext(MainCallContext.class,0);
		}
		public List<TerminalNode> NL() { return getTokens(PythonParser.NL); }
		public TerminalNode NL(int i) {
			return getToken(PythonParser.NL, i);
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
			setState(227);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==CLASS || _la==DEF || ((((_la - 95)) & ~0x3f) == 0 && ((1L << (_la - 95)) & 8589959173L) != 0)) {
				{
				{
				setState(224);
				global();
				}
				}
				setState(229);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(231);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==MAIN) {
				{
				setState(230);
				mainCall();
				}
			}

			setState(236);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==NL) {
				{
				{
				setState(233);
				match(NL);
				}
				}
				setState(238);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(239);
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
			setState(242); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(241);
				global();
				}
				}
				setState(244); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==CLASS || _la==DEF || ((((_la - 95)) & ~0x3f) == 0 && ((1L << (_la - 95)) & 8589959173L) != 0) );
			}
		}
		catch (RecognitionException re) {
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
			setState(255);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,4,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(246);
				main();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(247);
				function();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(248);
				test();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(249);
				procedure();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(250);
				constant();
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(251);
				enum_();
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(252);
				concreteClass();
				}
				break;
			case 8:
				enterOuterAlt(_localctx, 8);
				{
				setState(253);
				abstractClass();
				}
				break;
			case 9:
				enterOuterAlt(_localctx, 9);
				{
				setState(254);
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
		public TerminalNode DEF() { return getToken(PythonParser.DEF, 0); }
		public TerminalNode MAIN() { return getToken(PythonParser.MAIN, 0); }
		public TerminalNode OPEN_BRACKET() { return getToken(PythonParser.OPEN_BRACKET, 0); }
		public TerminalNode CLOSE_BRACKET() { return getToken(PythonParser.CLOSE_BRACKET, 0); }
		public TerminalNode ARROW() { return getToken(PythonParser.ARROW, 0); }
		public TerminalNode NONE() { return getToken(PythonParser.NONE, 0); }
		public TerminalNode COLON() { return getToken(PythonParser.COLON, 0); }
		public List<TerminalNode> NL() { return getTokens(PythonParser.NL); }
		public TerminalNode NL(int i) {
			return getToken(PythonParser.NL, i);
		}
		public TerminalNode END_MAIN() { return getToken(PythonParser.END_MAIN, 0); }
		public TerminalNode GHOSTED_BLOCK_START() { return getToken(PythonParser.GHOSTED_BLOCK_START, 0); }
		public List<OrdinaryStatementContext> ordinaryStatement() {
			return getRuleContexts(OrdinaryStatementContext.class);
		}
		public OrdinaryStatementContext ordinaryStatement(int i) {
			return getRuleContext(OrdinaryStatementContext.class,i);
		}
		public TerminalNode GHOSTED_BLOCK_END() { return getToken(PythonParser.GHOSTED_BLOCK_END, 0); }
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
			setState(258);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_START) {
				{
				setState(257);
				match(GHOSTED_BLOCK_START);
				}
			}

			setState(260);
			match(DEF);
			setState(261);
			match(MAIN);
			setState(262);
			match(OPEN_BRACKET);
			setState(263);
			match(CLOSE_BRACKET);
			setState(264);
			match(ARROW);
			setState(265);
			match(NONE);
			setState(266);
			match(COLON);
			setState(267);
			match(NL);
			setState(271);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & -7210122265931805648L) != 0) || ((((_la - 73)) & ~0x3f) == 0 && ((1L << (_la - 73)) & 36028908641980501L) != 0)) {
				{
				{
				setState(268);
				ordinaryStatement();
				}
				}
				setState(273);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(274);
			match(END_MAIN);
			setState(276);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_END) {
				{
				setState(275);
				match(GHOSTED_BLOCK_END);
				}
			}

			setState(278);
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
	public static class MainCallContext extends ParserRuleContext {
		public TerminalNode MAIN() { return getToken(PythonParser.MAIN, 0); }
		public TerminalNode OPEN_BRACKET() { return getToken(PythonParser.OPEN_BRACKET, 0); }
		public TerminalNode CLOSE_BRACKET() { return getToken(PythonParser.CLOSE_BRACKET, 0); }
		public MainCallContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_mainCall; }
	}

	public final MainCallContext mainCall() throws RecognitionException {
		MainCallContext _localctx = new MainCallContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_mainCall);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(280);
			match(MAIN);
			setState(281);
			match(OPEN_BRACKET);
			setState(282);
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
	public static class FunctionContext extends ParserRuleContext {
		public TerminalNode DEF() { return getToken(PythonParser.DEF, 0); }
		public MethodNameContext methodName() {
			return getRuleContext(MethodNameContext.class,0);
		}
		public TerminalNode OPEN_BRACKET() { return getToken(PythonParser.OPEN_BRACKET, 0); }
		public TerminalNode CLOSE_BRACKET() { return getToken(PythonParser.CLOSE_BRACKET, 0); }
		public TerminalNode ARROW() { return getToken(PythonParser.ARROW, 0); }
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public TerminalNode COLON() { return getToken(PythonParser.COLON, 0); }
		public List<TerminalNode> NL() { return getTokens(PythonParser.NL); }
		public TerminalNode NL(int i) {
			return getToken(PythonParser.NL, i);
		}
		public ReturnStatementContext returnStatement() {
			return getRuleContext(ReturnStatementContext.class,0);
		}
		public TerminalNode END_FUNCTION() { return getToken(PythonParser.END_FUNCTION, 0); }
		public TerminalNode GHOSTED_BLOCK_START() { return getToken(PythonParser.GHOSTED_BLOCK_START, 0); }
		public ParamListContext paramList() {
			return getRuleContext(ParamListContext.class,0);
		}
		public CommentTextContext commentText() {
			return getRuleContext(CommentTextContext.class,0);
		}
		public List<OrdinaryStatementContext> ordinaryStatement() {
			return getRuleContexts(OrdinaryStatementContext.class);
		}
		public OrdinaryStatementContext ordinaryStatement(int i) {
			return getRuleContext(OrdinaryStatementContext.class,i);
		}
		public TerminalNode GHOSTED_BLOCK_END() { return getToken(PythonParser.GHOSTED_BLOCK_END, 0); }
		public FunctionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_function; }
	}

	public final FunctionContext function() throws RecognitionException {
		FunctionContext _localctx = new FunctionContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_function);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(285);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_START) {
				{
				setState(284);
				match(GHOSTED_BLOCK_START);
				}
			}

			setState(287);
			match(DEF);
			setState(288);
			methodName();
			setState(289);
			match(OPEN_BRACKET);
			setState(291);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (((((_la - 73)) & ~0x3f) == 0 && ((1L << (_la - 73)) & 20971521L) != 0)) {
				{
				setState(290);
				paramList();
				}
			}

			setState(293);
			match(CLOSE_BRACKET);
			setState(294);
			match(ARROW);
			setState(295);
			type();
			setState(296);
			match(COLON);
			setState(298);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMENT) {
				{
				setState(297);
				commentText();
				}
			}

			setState(300);
			match(NL);
			setState(304);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & -7210122265931805648L) != 0) || ((((_la - 73)) & ~0x3f) == 0 && ((1L << (_la - 73)) & 36028908641980501L) != 0)) {
				{
				{
				setState(301);
				ordinaryStatement();
				}
				}
				setState(306);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(307);
			returnStatement();
			setState(308);
			match(END_FUNCTION);
			setState(310);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_END) {
				{
				setState(309);
				match(GHOSTED_BLOCK_END);
				}
			}

			setState(312);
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
		public TerminalNode CLASS() { return getToken(PythonParser.CLASS, 0); }
		public List<TestClassNameContext> testClassName() {
			return getRuleContexts(TestClassNameContext.class);
		}
		public TestClassNameContext testClassName(int i) {
			return getRuleContext(TestClassNameContext.class,i);
		}
		public List<TerminalNode> OPEN_BRACKET() { return getTokens(PythonParser.OPEN_BRACKET); }
		public TerminalNode OPEN_BRACKET(int i) {
			return getToken(PythonParser.OPEN_BRACKET, i);
		}
		public TerminalNode TESTCASE() { return getToken(PythonParser.TESTCASE, 0); }
		public List<TerminalNode> CLOSE_BRACKET() { return getTokens(PythonParser.CLOSE_BRACKET); }
		public TerminalNode CLOSE_BRACKET(int i) {
			return getToken(PythonParser.CLOSE_BRACKET, i);
		}
		public List<TerminalNode> COLON() { return getTokens(PythonParser.COLON); }
		public TerminalNode COLON(int i) {
			return getToken(PythonParser.COLON, i);
		}
		public List<TerminalNode> NL() { return getTokens(PythonParser.NL); }
		public TerminalNode NL(int i) {
			return getToken(PythonParser.NL, i);
		}
		public TerminalNode DEF() { return getToken(PythonParser.DEF, 0); }
		public TestNameContext testName() {
			return getRuleContext(TestNameContext.class,0);
		}
		public TerminalNode THIS_INSTANCE() { return getToken(PythonParser.THIS_INSTANCE, 0); }
		public TerminalNode ARROW() { return getToken(PythonParser.ARROW, 0); }
		public TerminalNode NONE() { return getToken(PythonParser.NONE, 0); }
		public TerminalNode END_TEST() { return getToken(PythonParser.END_TEST, 0); }
		public TerminalNode GHOSTED_BLOCK_START() { return getToken(PythonParser.GHOSTED_BLOCK_START, 0); }
		public CommentTextContext commentText() {
			return getRuleContext(CommentTextContext.class,0);
		}
		public List<TestStatementContext> testStatement() {
			return getRuleContexts(TestStatementContext.class);
		}
		public TestStatementContext testStatement(int i) {
			return getRuleContext(TestStatementContext.class,i);
		}
		public TerminalNode GHOSTED_BLOCK_END() { return getToken(PythonParser.GHOSTED_BLOCK_END, 0); }
		public TestContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_test; }
	}

	public final TestContext test() throws RecognitionException {
		TestContext _localctx = new TestContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_test);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(315);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_START) {
				{
				setState(314);
				match(GHOSTED_BLOCK_START);
				}
			}

			setState(317);
			match(CLASS);
			setState(318);
			testClassName();
			setState(319);
			match(OPEN_BRACKET);
			setState(320);
			match(TESTCASE);
			setState(321);
			match(CLOSE_BRACKET);
			setState(322);
			match(COLON);
			setState(323);
			match(NL);
			setState(324);
			match(DEF);
			setState(325);
			testName();
			setState(326);
			match(OPEN_BRACKET);
			setState(327);
			match(THIS_INSTANCE);
			setState(328);
			match(COLON);
			setState(329);
			testClassName();
			setState(330);
			match(CLOSE_BRACKET);
			setState(331);
			match(ARROW);
			setState(332);
			match(NONE);
			setState(333);
			match(COLON);
			setState(335);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMENT) {
				{
				setState(334);
				commentText();
				}
			}

			setState(337);
			match(NL);
			setState(341);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (((((_la - 73)) & ~0x3f) == 0 && ((1L << (_la - 73)) & 36028831399673857L) != 0)) {
				{
				{
				setState(338);
				testStatement();
				}
				}
				setState(343);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(344);
			match(END_TEST);
			setState(346);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_END) {
				{
				setState(345);
				match(GHOSTED_BLOCK_END);
				}
			}

			setState(348);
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
		enterRule(_localctx, 14, RULE_testStatement);
		try {
			setState(353);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,17,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(350);
				assert_();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(351);
				variableDefinition();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(352);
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
		public TerminalNode DEF() { return getToken(PythonParser.DEF, 0); }
		public MethodNameContext methodName() {
			return getRuleContext(MethodNameContext.class,0);
		}
		public TerminalNode OPEN_BRACKET() { return getToken(PythonParser.OPEN_BRACKET, 0); }
		public TerminalNode CLOSE_BRACKET() { return getToken(PythonParser.CLOSE_BRACKET, 0); }
		public TerminalNode ARROW() { return getToken(PythonParser.ARROW, 0); }
		public TerminalNode NONE() { return getToken(PythonParser.NONE, 0); }
		public TerminalNode COLON() { return getToken(PythonParser.COLON, 0); }
		public List<TerminalNode> NL() { return getTokens(PythonParser.NL); }
		public TerminalNode NL(int i) {
			return getToken(PythonParser.NL, i);
		}
		public TerminalNode END_PROCEDURE() { return getToken(PythonParser.END_PROCEDURE, 0); }
		public TerminalNode GHOSTED_BLOCK_START() { return getToken(PythonParser.GHOSTED_BLOCK_START, 0); }
		public ParamListContext paramList() {
			return getRuleContext(ParamListContext.class,0);
		}
		public CommentTextContext commentText() {
			return getRuleContext(CommentTextContext.class,0);
		}
		public List<OrdinaryStatementContext> ordinaryStatement() {
			return getRuleContexts(OrdinaryStatementContext.class);
		}
		public OrdinaryStatementContext ordinaryStatement(int i) {
			return getRuleContext(OrdinaryStatementContext.class,i);
		}
		public TerminalNode GHOSTED_BLOCK_END() { return getToken(PythonParser.GHOSTED_BLOCK_END, 0); }
		public ProcedureContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_procedure; }
	}

	public final ProcedureContext procedure() throws RecognitionException {
		ProcedureContext _localctx = new ProcedureContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_procedure);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(356);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_START) {
				{
				setState(355);
				match(GHOSTED_BLOCK_START);
				}
			}

			setState(358);
			match(DEF);
			setState(359);
			methodName();
			setState(360);
			match(OPEN_BRACKET);
			setState(362);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (((((_la - 73)) & ~0x3f) == 0 && ((1L << (_la - 73)) & 20971521L) != 0)) {
				{
				setState(361);
				paramList();
				}
			}

			setState(364);
			match(CLOSE_BRACKET);
			setState(365);
			match(ARROW);
			setState(366);
			match(NONE);
			setState(367);
			match(COLON);
			setState(369);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMENT) {
				{
				setState(368);
				commentText();
				}
			}

			setState(371);
			match(NL);
			setState(375);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & -7210122265931805648L) != 0) || ((((_la - 73)) & ~0x3f) == 0 && ((1L << (_la - 73)) & 36028908641980501L) != 0)) {
				{
				{
				setState(372);
				ordinaryStatement();
				}
				}
				setState(377);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(378);
			match(END_PROCEDURE);
			setState(380);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_END) {
				{
				setState(379);
				match(GHOSTED_BLOCK_END);
				}
			}

			setState(382);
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
		public IdentifierDefContext identifierDef() {
			return getRuleContext(IdentifierDefContext.class,0);
		}
		public TerminalNode SINGLE_EQUALS() { return getToken(PythonParser.SINGLE_EQUALS, 0); }
		public ConstantValueContext constantValue() {
			return getRuleContext(ConstantValueContext.class,0);
		}
		public TerminalNode NL() { return getToken(PythonParser.NL, 0); }
		public TerminalNode GHOSTED_LINE() { return getToken(PythonParser.GHOSTED_LINE, 0); }
		public CommentTextContext commentText() {
			return getRuleContext(CommentTextContext.class,0);
		}
		public ConstantContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_constant; }
	}

	public final ConstantContext constant() throws RecognitionException {
		ConstantContext _localctx = new ConstantContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_constant);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(385);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_LINE) {
				{
				setState(384);
				match(GHOSTED_LINE);
				}
			}

			setState(387);
			identifierDef();
			setState(388);
			match(SINGLE_EQUALS);
			setState(389);
			constantValue();
			setState(391);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMENT) {
				{
				setState(390);
				commentText();
				}
			}

			setState(393);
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
		public TerminalNode CLASS() { return getToken(PythonParser.CLASS, 0); }
		public TypeNameContext typeName() {
			return getRuleContext(TypeNameContext.class,0);
		}
		public TerminalNode OPEN_BRACKET() { return getToken(PythonParser.OPEN_BRACKET, 0); }
		public TerminalNode ENUM() { return getToken(PythonParser.ENUM, 0); }
		public TerminalNode CLOSE_BRACKET() { return getToken(PythonParser.CLOSE_BRACKET, 0); }
		public TerminalNode COLON() { return getToken(PythonParser.COLON, 0); }
		public List<TerminalNode> NL() { return getTokens(PythonParser.NL); }
		public TerminalNode NL(int i) {
			return getToken(PythonParser.NL, i);
		}
		public TerminalNode END_ENUM() { return getToken(PythonParser.END_ENUM, 0); }
		public TerminalNode GHOSTED_BLOCK_START() { return getToken(PythonParser.GHOSTED_BLOCK_START, 0); }
		public CommentTextContext commentText() {
			return getRuleContext(CommentTextContext.class,0);
		}
		public List<EnumMemberDefContext> enumMemberDef() {
			return getRuleContexts(EnumMemberDefContext.class);
		}
		public EnumMemberDefContext enumMemberDef(int i) {
			return getRuleContext(EnumMemberDefContext.class,i);
		}
		public TerminalNode GHOSTED_BLOCK_END() { return getToken(PythonParser.GHOSTED_BLOCK_END, 0); }
		public EnumContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_enum; }
	}

	public final EnumContext enum_() throws RecognitionException {
		EnumContext _localctx = new EnumContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_enum);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(396);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_START) {
				{
				setState(395);
				match(GHOSTED_BLOCK_START);
				}
			}

			setState(398);
			match(CLASS);
			setState(399);
			typeName();
			setState(400);
			match(OPEN_BRACKET);
			setState(401);
			match(ENUM);
			setState(402);
			match(CLOSE_BRACKET);
			setState(403);
			match(COLON);
			setState(405);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMENT) {
				{
				setState(404);
				commentText();
				}
			}

			setState(407);
			match(NL);
			setState(411);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (((((_la - 97)) & ~0x3f) == 0 && ((1L << (_la - 97)) & 2051L) != 0)) {
				{
				{
				setState(408);
				enumMemberDef();
				}
				}
				setState(413);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(414);
			match(END_ENUM);
			setState(416);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_END) {
				{
				setState(415);
				match(GHOSTED_BLOCK_END);
				}
			}

			setState(418);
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
		public TerminalNode CLASS() { return getToken(PythonParser.CLASS, 0); }
		public TerminalNode COLON() { return getToken(PythonParser.COLON, 0); }
		public List<TerminalNode> NL() { return getTokens(PythonParser.NL); }
		public TerminalNode NL(int i) {
			return getToken(PythonParser.NL, i);
		}
		public ConstructorMemberContext constructorMember() {
			return getRuleContext(ConstructorMemberContext.class,0);
		}
		public TerminalNode END_CLASS() { return getToken(PythonParser.END_CLASS, 0); }
		public List<TypeNameContext> typeName() {
			return getRuleContexts(TypeNameContext.class);
		}
		public TypeNameContext typeName(int i) {
			return getRuleContext(TypeNameContext.class,i);
		}
		public TerminalNode GHOSTED_BLOCK_START() { return getToken(PythonParser.GHOSTED_BLOCK_START, 0); }
		public TerminalNode OPEN_BRACKET() { return getToken(PythonParser.OPEN_BRACKET, 0); }
		public TerminalNode CLOSE_BRACKET() { return getToken(PythonParser.CLOSE_BRACKET, 0); }
		public CommentTextContext commentText() {
			return getRuleContext(CommentTextContext.class,0);
		}
		public List<ConcreteClassMemberContext> concreteClassMember() {
			return getRuleContexts(ConcreteClassMemberContext.class);
		}
		public ConcreteClassMemberContext concreteClassMember(int i) {
			return getRuleContext(ConcreteClassMemberContext.class,i);
		}
		public TerminalNode GHOSTED_BLOCK_END() { return getToken(PythonParser.GHOSTED_BLOCK_END, 0); }
		public ConcreteClassContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_concreteClass; }
	}

	public final ConcreteClassContext concreteClass() throws RecognitionException {
		ConcreteClassContext _localctx = new ConcreteClassContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_concreteClass);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(421);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_START) {
				{
				setState(420);
				match(GHOSTED_BLOCK_START);
				}
			}

			setState(423);
			match(CLASS);
			setState(424);
			((ConcreteClassContext)_localctx).classTypeName = typeName();
			setState(429);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==OPEN_BRACKET) {
				{
				setState(425);
				match(OPEN_BRACKET);
				setState(426);
				((ConcreteClassContext)_localctx).inheritsTypeName = typeName();
				setState(427);
				match(CLOSE_BRACKET);
				}
			}

			setState(431);
			match(COLON);
			setState(433);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMENT) {
				{
				setState(432);
				commentText();
				}
			}

			setState(435);
			match(NL);
			setState(436);
			constructorMember();
			setState(440);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==DEF || ((((_la - 95)) & ~0x3f) == 0 && ((1L << (_la - 95)) & 8589959173L) != 0)) {
				{
				{
				setState(437);
				concreteClassMember();
				}
				}
				setState(442);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(443);
			match(END_CLASS);
			setState(445);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_END) {
				{
				setState(444);
				match(GHOSTED_BLOCK_END);
				}
			}

			setState(447);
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
		enterRule(_localctx, 24, RULE_concreteClassMember);
		try {
			setState(453);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,34,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(449);
				property();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(450);
				functionMethod();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(451);
				procedureMethod();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(452);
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
		public TerminalNode CLASS() { return getToken(PythonParser.CLASS, 0); }
		public TerminalNode COLON() { return getToken(PythonParser.COLON, 0); }
		public List<TerminalNode> NL() { return getTokens(PythonParser.NL); }
		public TerminalNode NL(int i) {
			return getToken(PythonParser.NL, i);
		}
		public TerminalNode END_CLASS() { return getToken(PythonParser.END_CLASS, 0); }
		public List<TypeNameContext> typeName() {
			return getRuleContexts(TypeNameContext.class);
		}
		public TypeNameContext typeName(int i) {
			return getRuleContext(TypeNameContext.class,i);
		}
		public TerminalNode OPEN_BRACKET() { return getToken(PythonParser.OPEN_BRACKET, 0); }
		public TerminalNode CLOSE_BRACKET() { return getToken(PythonParser.CLOSE_BRACKET, 0); }
		public TerminalNode GHOSTED_BLOCK_START() { return getToken(PythonParser.GHOSTED_BLOCK_START, 0); }
		public CommentTextContext commentText() {
			return getRuleContext(CommentTextContext.class,0);
		}
		public List<AbstractClassMemberContext> abstractClassMember() {
			return getRuleContexts(AbstractClassMemberContext.class);
		}
		public AbstractClassMemberContext abstractClassMember(int i) {
			return getRuleContext(AbstractClassMemberContext.class,i);
		}
		public TerminalNode GHOSTED_BLOCK_END() { return getToken(PythonParser.GHOSTED_BLOCK_END, 0); }
		public TerminalNode ABC() { return getToken(PythonParser.ABC, 0); }
		public AbstractClassContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_abstractClass; }
	}

	public final AbstractClassContext abstractClass() throws RecognitionException {
		AbstractClassContext _localctx = new AbstractClassContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_abstractClass);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(456);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_START) {
				{
				setState(455);
				match(GHOSTED_BLOCK_START);
				}
			}

			setState(458);
			match(CLASS);
			setState(459);
			((AbstractClassContext)_localctx).classTypeName = typeName();
			{
			setState(460);
			match(OPEN_BRACKET);
			setState(463);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case INT_NAME:
			case FLOAT_NAME:
			case BOOL_NAME:
			case STRING_NAME:
			case LIST_NAME:
			case DICT_NAME:
			case NAME_STARTING_UC:
				{
				setState(461);
				((AbstractClassContext)_localctx).inheritsTypeName = typeName();
				}
				break;
			case ABC:
				{
				setState(462);
				match(ABC);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(465);
			match(CLOSE_BRACKET);
			}
			setState(467);
			match(COLON);
			setState(469);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMENT) {
				{
				setState(468);
				commentText();
				}
			}

			setState(471);
			match(NL);
			setState(475);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==DEF || ((((_la - 95)) & ~0x3f) == 0 && ((1L << (_la - 95)) & 12884926469L) != 0)) {
				{
				{
				setState(472);
				abstractClassMember();
				}
				}
				setState(477);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(478);
			match(END_CLASS);
			setState(480);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_END) {
				{
				setState(479);
				match(GHOSTED_BLOCK_END);
				}
			}

			setState(482);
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
		enterRule(_localctx, 28, RULE_abstractClassMember);
		try {
			setState(490);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,40,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(484);
				property();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(485);
				functionMethod();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(486);
				procedureMethod();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(487);
				abstractFunction();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(488);
				abstractProcedure();
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(489);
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
		public TerminalNode NL() { return getToken(PythonParser.NL, 0); }
		public TerminalNode GHOSTED_LINE() { return getToken(PythonParser.GHOSTED_LINE, 0); }
		public CommentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_comment; }
	}

	public final CommentContext comment() throws RecognitionException {
		CommentContext _localctx = new CommentContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_comment);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(493);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_LINE) {
				{
				setState(492);
				match(GHOSTED_LINE);
				}
			}

			setState(495);
			commentText();
			setState(496);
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
		public TerminalNode COMMENT() { return getToken(PythonParser.COMMENT, 0); }
		public CommentTextContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_commentText; }
	}

	public final CommentTextContext commentText() throws RecognitionException {
		CommentTextContext _localctx = new CommentTextContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_commentText);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(498);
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
		enterRule(_localctx, 34, RULE_pasteableStatements);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(501); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(500);
				selectableStatement();
				}
				}
				setState(503); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & -7210113469838783428L) != 0) || ((((_la - 73)) & ~0x3f) == 0 && ((1L << (_la - 73)) & 36028908641980501L) != 0) );
			}
		}
		catch (RecognitionException re) {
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
		enterRule(_localctx, 36, RULE_selectableStatement);
		try {
			setState(518);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,43,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(505);
				variableDefinition();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(506);
				assert_();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(507);
				assignment();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(508);
				ifStatement();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(509);
				elseIfClause();
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(510);
				elseClause();
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(511);
				whileLoop();
				}
				break;
			case 8:
				enterOuterAlt(_localctx, 8);
				{
				setState(512);
				forLoop();
				}
				break;
			case 9:
				enterOuterAlt(_localctx, 9);
				{
				setState(513);
				procedureCall();
				}
				break;
			case 10:
				enterOuterAlt(_localctx, 10);
				{
				setState(514);
				tryStatement();
				}
				break;
			case 11:
				enterOuterAlt(_localctx, 11);
				{
				setState(515);
				catchClause();
				}
				break;
			case 12:
				enterOuterAlt(_localctx, 12);
				{
				setState(516);
				throwStatement();
				}
				break;
			case 13:
				enterOuterAlt(_localctx, 13);
				{
				setState(517);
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
		enterRule(_localctx, 38, RULE_ordinaryStatement);
		try {
			setState(529);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,44,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(520);
				variableDefinition();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(521);
				assignment();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(522);
				ifStatement();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(523);
				whileLoop();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(524);
				forLoop();
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(525);
				procedureCall();
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(526);
				tryStatement();
				}
				break;
			case 8:
				enterOuterAlt(_localctx, 8);
				{
				setState(527);
				throwStatement();
				}
				break;
			case 9:
				enterOuterAlt(_localctx, 9);
				{
				setState(528);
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
		public IdentifierDefContext identifierDef() {
			return getRuleContext(IdentifierDefContext.class,0);
		}
		public TerminalNode SINGLE_EQUALS() { return getToken(PythonParser.SINGLE_EQUALS, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode VARIABLE_DEFINITION_ANNOTATION() { return getToken(PythonParser.VARIABLE_DEFINITION_ANNOTATION, 0); }
		public TerminalNode NL() { return getToken(PythonParser.NL, 0); }
		public TerminalNode GHOSTED_LINE() { return getToken(PythonParser.GHOSTED_LINE, 0); }
		public VariableDefinitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variableDefinition; }
	}

	public final VariableDefinitionContext variableDefinition() throws RecognitionException {
		VariableDefinitionContext _localctx = new VariableDefinitionContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_variableDefinition);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(532);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_LINE) {
				{
				setState(531);
				match(GHOSTED_LINE);
				}
			}

			setState(534);
			identifierDef();
			setState(535);
			match(SINGLE_EQUALS);
			setState(536);
			expression(0);
			setState(537);
			match(VARIABLE_DEFINITION_ANNOTATION);
			setState(538);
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
		public AssignableContext assignable() {
			return getRuleContext(AssignableContext.class,0);
		}
		public TerminalNode SINGLE_EQUALS() { return getToken(PythonParser.SINGLE_EQUALS, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode ASSIGNMENT_ANNOTATION() { return getToken(PythonParser.ASSIGNMENT_ANNOTATION, 0); }
		public TerminalNode NL() { return getToken(PythonParser.NL, 0); }
		public TerminalNode GHOSTED_LINE() { return getToken(PythonParser.GHOSTED_LINE, 0); }
		public AssignmentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_assignment; }
	}

	public final AssignmentContext assignment() throws RecognitionException {
		AssignmentContext _localctx = new AssignmentContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_assignment);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(541);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_LINE) {
				{
				setState(540);
				match(GHOSTED_LINE);
				}
			}

			setState(543);
			assignable(0);
			setState(544);
			match(SINGLE_EQUALS);
			setState(545);
			expression(0);
			setState(546);
			match(ASSIGNMENT_ANNOTATION);
			setState(547);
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
		public TerminalNode IF() { return getToken(PythonParser.IF, 0); }
		public TerminalNode COLON() { return getToken(PythonParser.COLON, 0); }
		public List<TerminalNode> NL() { return getTokens(PythonParser.NL); }
		public TerminalNode NL(int i) {
			return getToken(PythonParser.NL, i);
		}
		public ThenClauseContext thenClause() {
			return getRuleContext(ThenClauseContext.class,0);
		}
		public TerminalNode END_IF() { return getToken(PythonParser.END_IF, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode GHOSTED_BLOCK_START() { return getToken(PythonParser.GHOSTED_BLOCK_START, 0); }
		public CommentTextContext commentText() {
			return getRuleContext(CommentTextContext.class,0);
		}
		public List<ElseIfClauseContext> elseIfClause() {
			return getRuleContexts(ElseIfClauseContext.class);
		}
		public ElseIfClauseContext elseIfClause(int i) {
			return getRuleContext(ElseIfClauseContext.class,i);
		}
		public ElseClauseContext elseClause() {
			return getRuleContext(ElseClauseContext.class,0);
		}
		public TerminalNode GHOSTED_BLOCK_END() { return getToken(PythonParser.GHOSTED_BLOCK_END, 0); }
		public IfStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ifStatement; }
	}

	public final IfStatementContext ifStatement() throws RecognitionException {
		IfStatementContext _localctx = new IfStatementContext(_ctx, getState());
		enterRule(_localctx, 44, RULE_ifStatement);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(550);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_START) {
				{
				setState(549);
				match(GHOSTED_BLOCK_START);
				}
			}

			setState(552);
			match(IF);
			setState(553);
			((IfStatementContext)_localctx).condition = expression(0);
			setState(554);
			match(COLON);
			setState(556);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMENT) {
				{
				setState(555);
				commentText();
				}
			}

			setState(558);
			match(NL);
			setState(559);
			thenClause();
			setState(563);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,49,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(560);
					elseIfClause();
					}
					} 
				}
				setState(565);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,49,_ctx);
			}
			setState(567);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ELSE || _la==GHOSTED_BLOCK_START) {
				{
				setState(566);
				elseClause();
				}
			}

			setState(569);
			match(END_IF);
			setState(571);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_END) {
				{
				setState(570);
				match(GHOSTED_BLOCK_END);
				}
			}

			setState(573);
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
		enterRule(_localctx, 46, RULE_thenClause);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(578);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,52,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(575);
					ordinaryStatement();
					}
					} 
				}
				setState(580);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,52,_ctx);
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
		public TerminalNode ELIF() { return getToken(PythonParser.ELIF, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode COLON() { return getToken(PythonParser.COLON, 0); }
		public TerminalNode NL() { return getToken(PythonParser.NL, 0); }
		public TerminalNode GHOSTED_BLOCK_START() { return getToken(PythonParser.GHOSTED_BLOCK_START, 0); }
		public CommentTextContext commentText() {
			return getRuleContext(CommentTextContext.class,0);
		}
		public List<OrdinaryStatementContext> ordinaryStatement() {
			return getRuleContexts(OrdinaryStatementContext.class);
		}
		public OrdinaryStatementContext ordinaryStatement(int i) {
			return getRuleContext(OrdinaryStatementContext.class,i);
		}
		public TerminalNode GHOSTED_BLOCK_END() { return getToken(PythonParser.GHOSTED_BLOCK_END, 0); }
		public ElseIfClauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_elseIfClause; }
	}

	public final ElseIfClauseContext elseIfClause() throws RecognitionException {
		ElseIfClauseContext _localctx = new ElseIfClauseContext(_ctx, getState());
		enterRule(_localctx, 48, RULE_elseIfClause);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(582);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_START) {
				{
				setState(581);
				match(GHOSTED_BLOCK_START);
				}
			}

			setState(584);
			match(ELIF);
			setState(585);
			expression(0);
			setState(586);
			match(COLON);
			setState(588);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMENT) {
				{
				setState(587);
				commentText();
				}
			}

			setState(590);
			match(NL);
			setState(594);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,55,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(591);
					ordinaryStatement();
					}
					} 
				}
				setState(596);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,55,_ctx);
			}
			setState(598);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_END) {
				{
				setState(597);
				match(GHOSTED_BLOCK_END);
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
	public static class ElseClauseContext extends ParserRuleContext {
		public TerminalNode ELSE() { return getToken(PythonParser.ELSE, 0); }
		public TerminalNode COLON() { return getToken(PythonParser.COLON, 0); }
		public TerminalNode NL() { return getToken(PythonParser.NL, 0); }
		public TerminalNode GHOSTED_BLOCK_START() { return getToken(PythonParser.GHOSTED_BLOCK_START, 0); }
		public CommentTextContext commentText() {
			return getRuleContext(CommentTextContext.class,0);
		}
		public List<OrdinaryStatementContext> ordinaryStatement() {
			return getRuleContexts(OrdinaryStatementContext.class);
		}
		public OrdinaryStatementContext ordinaryStatement(int i) {
			return getRuleContext(OrdinaryStatementContext.class,i);
		}
		public TerminalNode GHOSTED_BLOCK_END() { return getToken(PythonParser.GHOSTED_BLOCK_END, 0); }
		public ElseClauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_elseClause; }
	}

	public final ElseClauseContext elseClause() throws RecognitionException {
		ElseClauseContext _localctx = new ElseClauseContext(_ctx, getState());
		enterRule(_localctx, 50, RULE_elseClause);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(601);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_START) {
				{
				setState(600);
				match(GHOSTED_BLOCK_START);
				}
			}

			setState(603);
			match(ELSE);
			setState(604);
			match(COLON);
			setState(606);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMENT) {
				{
				setState(605);
				commentText();
				}
			}

			setState(608);
			match(NL);
			setState(612);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,59,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(609);
					ordinaryStatement();
					}
					} 
				}
				setState(614);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,59,_ctx);
			}
			setState(616);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_END) {
				{
				setState(615);
				match(GHOSTED_BLOCK_END);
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
	public static class WhileLoopContext extends ParserRuleContext {
		public TerminalNode WHILE() { return getToken(PythonParser.WHILE, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode COLON() { return getToken(PythonParser.COLON, 0); }
		public List<TerminalNode> NL() { return getTokens(PythonParser.NL); }
		public TerminalNode NL(int i) {
			return getToken(PythonParser.NL, i);
		}
		public TerminalNode END_WHILE() { return getToken(PythonParser.END_WHILE, 0); }
		public TerminalNode GHOSTED_BLOCK_START() { return getToken(PythonParser.GHOSTED_BLOCK_START, 0); }
		public CommentTextContext commentText() {
			return getRuleContext(CommentTextContext.class,0);
		}
		public List<OrdinaryStatementContext> ordinaryStatement() {
			return getRuleContexts(OrdinaryStatementContext.class);
		}
		public OrdinaryStatementContext ordinaryStatement(int i) {
			return getRuleContext(OrdinaryStatementContext.class,i);
		}
		public TerminalNode GHOSTED_BLOCK_END() { return getToken(PythonParser.GHOSTED_BLOCK_END, 0); }
		public WhileLoopContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_whileLoop; }
	}

	public final WhileLoopContext whileLoop() throws RecognitionException {
		WhileLoopContext _localctx = new WhileLoopContext(_ctx, getState());
		enterRule(_localctx, 52, RULE_whileLoop);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(619);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_START) {
				{
				setState(618);
				match(GHOSTED_BLOCK_START);
				}
			}

			setState(621);
			match(WHILE);
			setState(622);
			expression(0);
			setState(623);
			match(COLON);
			setState(625);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMENT) {
				{
				setState(624);
				commentText();
				}
			}

			setState(627);
			match(NL);
			setState(631);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & -7210122265931805648L) != 0) || ((((_la - 73)) & ~0x3f) == 0 && ((1L << (_la - 73)) & 36028908641980501L) != 0)) {
				{
				{
				setState(628);
				ordinaryStatement();
				}
				}
				setState(633);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(634);
			match(END_WHILE);
			setState(636);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_END) {
				{
				setState(635);
				match(GHOSTED_BLOCK_END);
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
	public static class ForLoopContext extends ParserRuleContext {
		public TerminalNode FOR() { return getToken(PythonParser.FOR, 0); }
		public IdentifierDefContext identifierDef() {
			return getRuleContext(IdentifierDefContext.class,0);
		}
		public TerminalNode IN() { return getToken(PythonParser.IN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode COLON() { return getToken(PythonParser.COLON, 0); }
		public List<TerminalNode> NL() { return getTokens(PythonParser.NL); }
		public TerminalNode NL(int i) {
			return getToken(PythonParser.NL, i);
		}
		public TerminalNode END_FOR() { return getToken(PythonParser.END_FOR, 0); }
		public TerminalNode GHOSTED_BLOCK_START() { return getToken(PythonParser.GHOSTED_BLOCK_START, 0); }
		public CommentTextContext commentText() {
			return getRuleContext(CommentTextContext.class,0);
		}
		public List<OrdinaryStatementContext> ordinaryStatement() {
			return getRuleContexts(OrdinaryStatementContext.class);
		}
		public OrdinaryStatementContext ordinaryStatement(int i) {
			return getRuleContext(OrdinaryStatementContext.class,i);
		}
		public TerminalNode GHOSTED_BLOCK_END() { return getToken(PythonParser.GHOSTED_BLOCK_END, 0); }
		public ForLoopContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_forLoop; }
	}

	public final ForLoopContext forLoop() throws RecognitionException {
		ForLoopContext _localctx = new ForLoopContext(_ctx, getState());
		enterRule(_localctx, 54, RULE_forLoop);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(641);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_START) {
				{
				setState(640);
				match(GHOSTED_BLOCK_START);
				}
			}

			setState(643);
			match(FOR);
			setState(644);
			identifierDef();
			setState(645);
			match(IN);
			setState(646);
			expression(0);
			setState(647);
			match(COLON);
			setState(649);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMENT) {
				{
				setState(648);
				commentText();
				}
			}

			setState(651);
			match(NL);
			setState(655);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & -7210122265931805648L) != 0) || ((((_la - 73)) & ~0x3f) == 0 && ((1L << (_la - 73)) & 36028908641980501L) != 0)) {
				{
				{
				setState(652);
				ordinaryStatement();
				}
				}
				setState(657);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(658);
			match(END_FOR);
			setState(660);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_END) {
				{
				setState(659);
				match(GHOSTED_BLOCK_END);
				}
			}

			setState(662);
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
		public TermContext term() {
			return getRuleContext(TermContext.class,0);
		}
		public TerminalNode NL() { return getToken(PythonParser.NL, 0); }
		public TerminalNode GHOSTED_LINE() { return getToken(PythonParser.GHOSTED_LINE, 0); }
		public CommentTextContext commentText() {
			return getRuleContext(CommentTextContext.class,0);
		}
		public ProcedureCallContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_procedureCall; }
	}

	public final ProcedureCallContext procedureCall() throws RecognitionException {
		ProcedureCallContext _localctx = new ProcedureCallContext(_ctx, getState());
		enterRule(_localctx, 56, RULE_procedureCall);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(665);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_LINE) {
				{
				setState(664);
				match(GHOSTED_LINE);
				}
			}

			setState(667);
			term(0);
			setState(669);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMENT) {
				{
				setState(668);
				commentText();
				}
			}

			setState(671);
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
		public TerminalNode TRY() { return getToken(PythonParser.TRY, 0); }
		public TerminalNode COLON() { return getToken(PythonParser.COLON, 0); }
		public List<TerminalNode> NL() { return getTokens(PythonParser.NL); }
		public TerminalNode NL(int i) {
			return getToken(PythonParser.NL, i);
		}
		public TryClauseContext tryClause() {
			return getRuleContext(TryClauseContext.class,0);
		}
		public TerminalNode END_TRY() { return getToken(PythonParser.END_TRY, 0); }
		public TerminalNode GHOSTED_BLOCK_START() { return getToken(PythonParser.GHOSTED_BLOCK_START, 0); }
		public CommentTextContext commentText() {
			return getRuleContext(CommentTextContext.class,0);
		}
		public List<CatchClauseContext> catchClause() {
			return getRuleContexts(CatchClauseContext.class);
		}
		public CatchClauseContext catchClause(int i) {
			return getRuleContext(CatchClauseContext.class,i);
		}
		public TerminalNode GHOSTED_BLOCK_END() { return getToken(PythonParser.GHOSTED_BLOCK_END, 0); }
		public TryStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_tryStatement; }
	}

	public final TryStatementContext tryStatement() throws RecognitionException {
		TryStatementContext _localctx = new TryStatementContext(_ctx, getState());
		enterRule(_localctx, 58, RULE_tryStatement);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(674);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_START) {
				{
				setState(673);
				match(GHOSTED_BLOCK_START);
				}
			}

			setState(676);
			match(TRY);
			setState(677);
			match(COLON);
			setState(679);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMENT) {
				{
				setState(678);
				commentText();
				}
			}

			setState(681);
			match(NL);
			setState(682);
			tryClause();
			setState(684); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(683);
				catchClause();
				}
				}
				setState(686); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==EXCEPT || _la==GHOSTED_BLOCK_START );
			setState(688);
			match(END_TRY);
			setState(690);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_END) {
				{
				setState(689);
				match(GHOSTED_BLOCK_END);
				}
			}

			setState(692);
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
		enterRule(_localctx, 60, RULE_tryClause);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(697);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,75,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(694);
					ordinaryStatement();
					}
					} 
				}
				setState(699);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,75,_ctx);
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
		public TerminalNode EXCEPT() { return getToken(PythonParser.EXCEPT, 0); }
		public TypeNameContext typeName() {
			return getRuleContext(TypeNameContext.class,0);
		}
		public TerminalNode AS() { return getToken(PythonParser.AS, 0); }
		public IdentifierDefContext identifierDef() {
			return getRuleContext(IdentifierDefContext.class,0);
		}
		public TerminalNode COLON() { return getToken(PythonParser.COLON, 0); }
		public TerminalNode NL() { return getToken(PythonParser.NL, 0); }
		public TerminalNode GHOSTED_BLOCK_START() { return getToken(PythonParser.GHOSTED_BLOCK_START, 0); }
		public CommentTextContext commentText() {
			return getRuleContext(CommentTextContext.class,0);
		}
		public List<OrdinaryStatementContext> ordinaryStatement() {
			return getRuleContexts(OrdinaryStatementContext.class);
		}
		public OrdinaryStatementContext ordinaryStatement(int i) {
			return getRuleContext(OrdinaryStatementContext.class,i);
		}
		public TerminalNode GHOSTED_BLOCK_END() { return getToken(PythonParser.GHOSTED_BLOCK_END, 0); }
		public CatchClauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_catchClause; }
	}

	public final CatchClauseContext catchClause() throws RecognitionException {
		CatchClauseContext _localctx = new CatchClauseContext(_ctx, getState());
		enterRule(_localctx, 62, RULE_catchClause);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(701);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_START) {
				{
				setState(700);
				match(GHOSTED_BLOCK_START);
				}
			}

			setState(703);
			match(EXCEPT);
			setState(704);
			typeName();
			setState(705);
			match(AS);
			setState(706);
			identifierDef();
			setState(707);
			match(COLON);
			setState(709);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMENT) {
				{
				setState(708);
				commentText();
				}
			}

			setState(711);
			match(NL);
			setState(715);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,78,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(712);
					ordinaryStatement();
					}
					} 
				}
				setState(717);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,78,_ctx);
			}
			setState(719);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_END) {
				{
				setState(718);
				match(GHOSTED_BLOCK_END);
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
	public static class ThrowStatementContext extends ParserRuleContext {
		public TerminalNode RAISE() { return getToken(PythonParser.RAISE, 0); }
		public TypeNameContext typeName() {
			return getRuleContext(TypeNameContext.class,0);
		}
		public TerminalNode OPEN_BRACKET() { return getToken(PythonParser.OPEN_BRACKET, 0); }
		public ErrorMessageContext errorMessage() {
			return getRuleContext(ErrorMessageContext.class,0);
		}
		public TerminalNode CLOSE_BRACKET() { return getToken(PythonParser.CLOSE_BRACKET, 0); }
		public TerminalNode NL() { return getToken(PythonParser.NL, 0); }
		public TerminalNode GHOSTED_LINE() { return getToken(PythonParser.GHOSTED_LINE, 0); }
		public CommentTextContext commentText() {
			return getRuleContext(CommentTextContext.class,0);
		}
		public ThrowStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_throwStatement; }
	}

	public final ThrowStatementContext throwStatement() throws RecognitionException {
		ThrowStatementContext _localctx = new ThrowStatementContext(_ctx, getState());
		enterRule(_localctx, 64, RULE_throwStatement);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(722);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_LINE) {
				{
				setState(721);
				match(GHOSTED_LINE);
				}
			}

			setState(724);
			match(RAISE);
			setState(725);
			typeName();
			setState(726);
			match(OPEN_BRACKET);
			setState(727);
			errorMessage();
			setState(728);
			match(CLOSE_BRACKET);
			setState(730);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMENT) {
				{
				setState(729);
				commentText();
				}
			}

			setState(732);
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
		enterRule(_localctx, 66, RULE_errorMessage);
		try {
			setState(737);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case LITERAL_STRING:
				enterOuterAlt(_localctx, 1);
				{
				setState(734);
				litString();
				}
				break;
			case START_INTERPOLATED_STRING:
				enterOuterAlt(_localctx, 2);
				{
				setState(735);
				interpolatedString();
				}
				break;
			case NAME_STARTING_UNDERSCORE:
			case NAME_STARTING_LC:
				enterOuterAlt(_localctx, 3);
				{
				setState(736);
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
		public TerminalNode THIS_INSTANCE() { return getToken(PythonParser.THIS_INSTANCE, 0); }
		public TerminalNode DOT() { return getToken(PythonParser.DOT, 0); }
		public TerminalNode ASSERT_EQUAL() { return getToken(PythonParser.ASSERT_EQUAL, 0); }
		public TerminalNode OPEN_BRACKET() { return getToken(PythonParser.OPEN_BRACKET, 0); }
		public AssertActualContext assertActual() {
			return getRuleContext(AssertActualContext.class,0);
		}
		public TerminalNode COMMA() { return getToken(PythonParser.COMMA, 0); }
		public AssertExpectedContext assertExpected() {
			return getRuleContext(AssertExpectedContext.class,0);
		}
		public TerminalNode CLOSE_BRACKET() { return getToken(PythonParser.CLOSE_BRACKET, 0); }
		public TerminalNode NL() { return getToken(PythonParser.NL, 0); }
		public TerminalNode GHOSTED_LINE() { return getToken(PythonParser.GHOSTED_LINE, 0); }
		public CommentTextContext commentText() {
			return getRuleContext(CommentTextContext.class,0);
		}
		public AssertContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_assert; }
	}

	public final AssertContext assert_() throws RecognitionException {
		AssertContext _localctx = new AssertContext(_ctx, getState());
		enterRule(_localctx, 68, RULE_assert);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(740);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_LINE) {
				{
				setState(739);
				match(GHOSTED_LINE);
				}
			}

			setState(742);
			match(THIS_INSTANCE);
			setState(743);
			match(DOT);
			setState(744);
			match(ASSERT_EQUAL);
			setState(745);
			match(OPEN_BRACKET);
			setState(746);
			assertActual();
			setState(747);
			match(COMMA);
			setState(748);
			assertExpected();
			setState(749);
			match(CLOSE_BRACKET);
			setState(751);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMENT) {
				{
				setState(750);
				commentText();
				}
			}

			setState(753);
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
		public TerminalNode RETURN() { return getToken(PythonParser.RETURN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode NL() { return getToken(PythonParser.NL, 0); }
		public CommentTextContext commentText() {
			return getRuleContext(CommentTextContext.class,0);
		}
		public ReturnStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_returnStatement; }
	}

	public final ReturnStatementContext returnStatement() throws RecognitionException {
		ReturnStatementContext _localctx = new ReturnStatementContext(_ctx, getState());
		enterRule(_localctx, 70, RULE_returnStatement);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(755);
			match(RETURN);
			setState(756);
			expression(0);
			setState(758);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMENT) {
				{
				setState(757);
				commentText();
				}
			}

			setState(760);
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
		enterRule(_localctx, 72, RULE_pasteableMembers);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(763); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(762);
				selectableMember();
				}
				}
				setState(765); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==DEF || ((((_la - 95)) & ~0x3f) == 0 && ((1L << (_la - 95)) & 4294991877L) != 0) );
			}
		}
		catch (RecognitionException re) {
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
		enterRule(_localctx, 74, RULE_selectableMember);
		try {
			setState(772);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,87,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(767);
				property();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(768);
				functionMethod();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(769);
				procedureMethod();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(770);
				abstractFunction();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(771);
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
		public TerminalNode DEF() { return getToken(PythonParser.DEF, 0); }
		public TerminalNode INIT() { return getToken(PythonParser.INIT, 0); }
		public TerminalNode OPEN_BRACKET() { return getToken(PythonParser.OPEN_BRACKET, 0); }
		public MemberParamListContext memberParamList() {
			return getRuleContext(MemberParamListContext.class,0);
		}
		public TerminalNode CLOSE_BRACKET() { return getToken(PythonParser.CLOSE_BRACKET, 0); }
		public TerminalNode ARROW() { return getToken(PythonParser.ARROW, 0); }
		public TerminalNode NONE() { return getToken(PythonParser.NONE, 0); }
		public TerminalNode COLON() { return getToken(PythonParser.COLON, 0); }
		public List<TerminalNode> NL() { return getTokens(PythonParser.NL); }
		public TerminalNode NL(int i) {
			return getToken(PythonParser.NL, i);
		}
		public TerminalNode END_CONSTRUCTOR() { return getToken(PythonParser.END_CONSTRUCTOR, 0); }
		public TerminalNode GHOSTED_BLOCK_START() { return getToken(PythonParser.GHOSTED_BLOCK_START, 0); }
		public CommentTextContext commentText() {
			return getRuleContext(CommentTextContext.class,0);
		}
		public TerminalNode GHOSTED_BLOCK_END() { return getToken(PythonParser.GHOSTED_BLOCK_END, 0); }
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
		enterRule(_localctx, 76, RULE_constructorMember);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(775);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_START) {
				{
				setState(774);
				match(GHOSTED_BLOCK_START);
				}
			}

			setState(777);
			match(DEF);
			setState(778);
			match(INIT);
			setState(779);
			match(OPEN_BRACKET);
			setState(780);
			memberParamList();
			setState(781);
			match(CLOSE_BRACKET);
			setState(782);
			match(ARROW);
			setState(783);
			match(NONE);
			setState(784);
			match(COLON);
			setState(786);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMENT) {
				{
				setState(785);
				commentText();
				}
			}

			setState(789);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_END) {
				{
				setState(788);
				match(GHOSTED_BLOCK_END);
				}
			}

			setState(791);
			match(NL);
			setState(795);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & -7210122265931805648L) != 0) || ((((_la - 73)) & ~0x3f) == 0 && ((1L << (_la - 73)) & 36028908641980501L) != 0)) {
				{
				{
				setState(792);
				ordinaryStatement();
				}
				}
				setState(797);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(798);
			match(END_CONSTRUCTOR);
			setState(799);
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
		public IdentifierDefContext identifierDef() {
			return getRuleContext(IdentifierDefContext.class,0);
		}
		public TerminalNode COLON() { return getToken(PythonParser.COLON, 0); }
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public TerminalNode NL() { return getToken(PythonParser.NL, 0); }
		public TerminalNode GHOSTED_LINE() { return getToken(PythonParser.GHOSTED_LINE, 0); }
		public TerminalNode SINGLE_EQUALS() { return getToken(PythonParser.SINGLE_EQUALS, 0); }
		public ConstantValueContext constantValue() {
			return getRuleContext(ConstantValueContext.class,0);
		}
		public TerminalNode PRIVATE_ANNOTATION() { return getToken(PythonParser.PRIVATE_ANNOTATION, 0); }
		public CommentTextContext commentText() {
			return getRuleContext(CommentTextContext.class,0);
		}
		public PropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_property; }
	}

	public final PropertyContext property() throws RecognitionException {
		PropertyContext _localctx = new PropertyContext(_ctx, getState());
		enterRule(_localctx, 78, RULE_property);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(802);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_LINE) {
				{
				setState(801);
				match(GHOSTED_LINE);
				}
			}

			setState(804);
			identifierDef();
			setState(805);
			match(COLON);
			setState(806);
			type();
			setState(809);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==SINGLE_EQUALS) {
				{
				setState(807);
				match(SINGLE_EQUALS);
				setState(808);
				constantValue();
				}
			}

			setState(812);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==PRIVATE_ANNOTATION) {
				{
				setState(811);
				match(PRIVATE_ANNOTATION);
				}
			}

			setState(815);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMENT) {
				{
				setState(814);
				commentText();
				}
			}

			setState(817);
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
		public TerminalNode DEF() { return getToken(PythonParser.DEF, 0); }
		public MethodNameContext methodName() {
			return getRuleContext(MethodNameContext.class,0);
		}
		public TerminalNode OPEN_BRACKET() { return getToken(PythonParser.OPEN_BRACKET, 0); }
		public MemberParamListContext memberParamList() {
			return getRuleContext(MemberParamListContext.class,0);
		}
		public TerminalNode CLOSE_BRACKET() { return getToken(PythonParser.CLOSE_BRACKET, 0); }
		public TerminalNode ARROW() { return getToken(PythonParser.ARROW, 0); }
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public TerminalNode COLON() { return getToken(PythonParser.COLON, 0); }
		public List<TerminalNode> NL() { return getTokens(PythonParser.NL); }
		public TerminalNode NL(int i) {
			return getToken(PythonParser.NL, i);
		}
		public ReturnStatementContext returnStatement() {
			return getRuleContext(ReturnStatementContext.class,0);
		}
		public TerminalNode END_FUNCTION() { return getToken(PythonParser.END_FUNCTION, 0); }
		public TerminalNode GHOSTED_BLOCK_START() { return getToken(PythonParser.GHOSTED_BLOCK_START, 0); }
		public TerminalNode PRIVATE_ANNOTATION() { return getToken(PythonParser.PRIVATE_ANNOTATION, 0); }
		public List<OrdinaryStatementContext> ordinaryStatement() {
			return getRuleContexts(OrdinaryStatementContext.class);
		}
		public OrdinaryStatementContext ordinaryStatement(int i) {
			return getRuleContext(OrdinaryStatementContext.class,i);
		}
		public TerminalNode GHOSTED_BLOCK_END() { return getToken(PythonParser.GHOSTED_BLOCK_END, 0); }
		public FunctionMethodContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_functionMethod; }
	}

	public final FunctionMethodContext functionMethod() throws RecognitionException {
		FunctionMethodContext _localctx = new FunctionMethodContext(_ctx, getState());
		enterRule(_localctx, 80, RULE_functionMethod);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(820);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_START) {
				{
				setState(819);
				match(GHOSTED_BLOCK_START);
				}
			}

			setState(822);
			match(DEF);
			setState(823);
			methodName();
			setState(824);
			match(OPEN_BRACKET);
			setState(825);
			memberParamList();
			setState(826);
			match(CLOSE_BRACKET);
			setState(827);
			match(ARROW);
			setState(828);
			type();
			setState(829);
			match(COLON);
			setState(831);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==PRIVATE_ANNOTATION) {
				{
				setState(830);
				match(PRIVATE_ANNOTATION);
				}
			}

			setState(833);
			match(NL);
			setState(837);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & -7210122265931805648L) != 0) || ((((_la - 73)) & ~0x3f) == 0 && ((1L << (_la - 73)) & 36028908641980501L) != 0)) {
				{
				{
				setState(834);
				ordinaryStatement();
				}
				}
				setState(839);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(840);
			returnStatement();
			setState(841);
			match(END_FUNCTION);
			setState(843);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_END) {
				{
				setState(842);
				match(GHOSTED_BLOCK_END);
				}
			}

			setState(845);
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
		public TerminalNode DEF() { return getToken(PythonParser.DEF, 0); }
		public MethodNameContext methodName() {
			return getRuleContext(MethodNameContext.class,0);
		}
		public TerminalNode OPEN_BRACKET() { return getToken(PythonParser.OPEN_BRACKET, 0); }
		public MemberParamListContext memberParamList() {
			return getRuleContext(MemberParamListContext.class,0);
		}
		public TerminalNode CLOSE_BRACKET() { return getToken(PythonParser.CLOSE_BRACKET, 0); }
		public TerminalNode ARROW() { return getToken(PythonParser.ARROW, 0); }
		public TerminalNode NONE() { return getToken(PythonParser.NONE, 0); }
		public TerminalNode COLON() { return getToken(PythonParser.COLON, 0); }
		public List<TerminalNode> NL() { return getTokens(PythonParser.NL); }
		public TerminalNode NL(int i) {
			return getToken(PythonParser.NL, i);
		}
		public TerminalNode END_PROCEDURE() { return getToken(PythonParser.END_PROCEDURE, 0); }
		public TerminalNode GHOSTED_BLOCK_START() { return getToken(PythonParser.GHOSTED_BLOCK_START, 0); }
		public TerminalNode PRIVATE_ANNOTATION() { return getToken(PythonParser.PRIVATE_ANNOTATION, 0); }
		public List<OrdinaryStatementContext> ordinaryStatement() {
			return getRuleContexts(OrdinaryStatementContext.class);
		}
		public OrdinaryStatementContext ordinaryStatement(int i) {
			return getRuleContext(OrdinaryStatementContext.class,i);
		}
		public TerminalNode GHOSTED_BLOCK_END() { return getToken(PythonParser.GHOSTED_BLOCK_END, 0); }
		public ProcedureMethodContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_procedureMethod; }
	}

	public final ProcedureMethodContext procedureMethod() throws RecognitionException {
		ProcedureMethodContext _localctx = new ProcedureMethodContext(_ctx, getState());
		enterRule(_localctx, 82, RULE_procedureMethod);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(848);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_START) {
				{
				setState(847);
				match(GHOSTED_BLOCK_START);
				}
			}

			setState(850);
			match(DEF);
			setState(851);
			methodName();
			setState(852);
			match(OPEN_BRACKET);
			setState(853);
			memberParamList();
			setState(854);
			match(CLOSE_BRACKET);
			setState(855);
			match(ARROW);
			setState(856);
			match(NONE);
			setState(857);
			match(COLON);
			setState(859);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==PRIVATE_ANNOTATION) {
				{
				setState(858);
				match(PRIVATE_ANNOTATION);
				}
			}

			setState(861);
			match(NL);
			setState(865);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & -7210122265931805648L) != 0) || ((((_la - 73)) & ~0x3f) == 0 && ((1L << (_la - 73)) & 36028908641980501L) != 0)) {
				{
				{
				setState(862);
				ordinaryStatement();
				}
				}
				setState(867);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(868);
			match(END_PROCEDURE);
			setState(870);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_END) {
				{
				setState(869);
				match(GHOSTED_BLOCK_END);
				}
			}

			setState(872);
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
		public TerminalNode ABSTRACT_METHOD() { return getToken(PythonParser.ABSTRACT_METHOD, 0); }
		public List<TerminalNode> NL() { return getTokens(PythonParser.NL); }
		public TerminalNode NL(int i) {
			return getToken(PythonParser.NL, i);
		}
		public TerminalNode DEF() { return getToken(PythonParser.DEF, 0); }
		public MethodNameContext methodName() {
			return getRuleContext(MethodNameContext.class,0);
		}
		public TerminalNode OPEN_BRACKET() { return getToken(PythonParser.OPEN_BRACKET, 0); }
		public MemberParamListContext memberParamList() {
			return getRuleContext(MemberParamListContext.class,0);
		}
		public TerminalNode CLOSE_BRACKET() { return getToken(PythonParser.CLOSE_BRACKET, 0); }
		public TerminalNode ARROW() { return getToken(PythonParser.ARROW, 0); }
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public TerminalNode COLON() { return getToken(PythonParser.COLON, 0); }
		public TerminalNode PASS() { return getToken(PythonParser.PASS, 0); }
		public TerminalNode GHOSTED_LINE() { return getToken(PythonParser.GHOSTED_LINE, 0); }
		public CommentTextContext commentText() {
			return getRuleContext(CommentTextContext.class,0);
		}
		public AbstractFunctionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_abstractFunction; }
	}

	public final AbstractFunctionContext abstractFunction() throws RecognitionException {
		AbstractFunctionContext _localctx = new AbstractFunctionContext(_ctx, getState());
		enterRule(_localctx, 84, RULE_abstractFunction);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(875);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_LINE) {
				{
				setState(874);
				match(GHOSTED_LINE);
				}
			}

			setState(877);
			match(ABSTRACT_METHOD);
			setState(878);
			match(NL);
			setState(879);
			match(DEF);
			setState(880);
			methodName();
			setState(881);
			match(OPEN_BRACKET);
			setState(882);
			memberParamList();
			setState(883);
			match(CLOSE_BRACKET);
			setState(884);
			match(ARROW);
			setState(885);
			type();
			setState(886);
			match(COLON);
			setState(887);
			match(NL);
			setState(888);
			match(PASS);
			setState(890);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMENT) {
				{
				setState(889);
				commentText();
				}
			}

			setState(892);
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
		public TerminalNode ABSTRACT_METHOD() { return getToken(PythonParser.ABSTRACT_METHOD, 0); }
		public List<TerminalNode> NL() { return getTokens(PythonParser.NL); }
		public TerminalNode NL(int i) {
			return getToken(PythonParser.NL, i);
		}
		public TerminalNode DEF() { return getToken(PythonParser.DEF, 0); }
		public MethodNameContext methodName() {
			return getRuleContext(MethodNameContext.class,0);
		}
		public TerminalNode OPEN_BRACKET() { return getToken(PythonParser.OPEN_BRACKET, 0); }
		public MemberParamListContext memberParamList() {
			return getRuleContext(MemberParamListContext.class,0);
		}
		public TerminalNode CLOSE_BRACKET() { return getToken(PythonParser.CLOSE_BRACKET, 0); }
		public TerminalNode ARROW() { return getToken(PythonParser.ARROW, 0); }
		public TerminalNode NONE() { return getToken(PythonParser.NONE, 0); }
		public TerminalNode COLON() { return getToken(PythonParser.COLON, 0); }
		public TerminalNode PASS() { return getToken(PythonParser.PASS, 0); }
		public TerminalNode GHOSTED_LINE() { return getToken(PythonParser.GHOSTED_LINE, 0); }
		public TerminalNode PRIVATE_ANNOTATION() { return getToken(PythonParser.PRIVATE_ANNOTATION, 0); }
		public CommentTextContext commentText() {
			return getRuleContext(CommentTextContext.class,0);
		}
		public AbstractProcedureContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_abstractProcedure; }
	}

	public final AbstractProcedureContext abstractProcedure() throws RecognitionException {
		AbstractProcedureContext _localctx = new AbstractProcedureContext(_ctx, getState());
		enterRule(_localctx, 86, RULE_abstractProcedure);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(895);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_LINE) {
				{
				setState(894);
				match(GHOSTED_LINE);
				}
			}

			setState(897);
			match(ABSTRACT_METHOD);
			setState(898);
			match(NL);
			setState(899);
			match(DEF);
			setState(900);
			methodName();
			setState(901);
			match(OPEN_BRACKET);
			setState(902);
			memberParamList();
			setState(903);
			match(CLOSE_BRACKET);
			setState(904);
			match(ARROW);
			setState(905);
			match(NONE);
			setState(906);
			match(COLON);
			setState(908);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==PRIVATE_ANNOTATION) {
				{
				setState(907);
				match(PRIVATE_ANNOTATION);
				}
			}

			setState(910);
			match(NL);
			setState(911);
			match(PASS);
			setState(913);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMENT) {
				{
				setState(912);
				commentText();
				}
			}

			setState(915);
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
		public TerminalNode NAME_STARTING_LC() { return getToken(PythonParser.NAME_STARTING_LC, 0); }
		public TerminalNode NAME_STARTING_UNDERSCORE() { return getToken(PythonParser.NAME_STARTING_UNDERSCORE, 0); }
		public StandardNameContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_standardName; }
	}

	public final StandardNameContext standardName() throws RecognitionException {
		StandardNameContext _localctx = new StandardNameContext(_ctx, getState());
		enterRule(_localctx, 88, RULE_standardName);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(917);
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
		enterRule(_localctx, 90, RULE_identifierDef);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(919);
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
		enterRule(_localctx, 92, RULE_identifierUse);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(921);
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
		public TerminalNode THIS_INSTANCE() { return getToken(PythonParser.THIS_INSTANCE, 0); }
		public TerminalNode DOT() { return getToken(PythonParser.DOT, 0); }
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
		int _startState = 94;
		enterRecursionRule(_localctx, 94, RULE_assignable, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(928);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case NAME_STARTING_UNDERSCORE:
			case NAME_STARTING_LC:
				{
				_localctx = new SimpleAssignableContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;

				setState(924);
				identifierUse();
				}
				break;
			case THIS_INSTANCE:
				{
				_localctx = new ThisAssignableContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(925);
				match(THIS_INSTANCE);
				setState(926);
				match(DOT);
				setState(927);
				identifierUse();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			_ctx.stop = _input.LT(-1);
			setState(934);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,110,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					{
					_localctx = new IndexedAssignableContext(new AssignableContext(_parentctx, _parentState));
					pushNewRecursionContext(_localctx, _startState, RULE_assignable);
					setState(930);
					if (!(precpred(_ctx, 1))) throw new FailedPredicateException(this, "precpred(_ctx, 1)");
					setState(931);
					index();
					}
					} 
				}
				setState(936);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,110,_ctx);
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
			setState(937);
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
		public TerminalNode NAME_STARTING_TEST_() { return getToken(PythonParser.NAME_STARTING_TEST_, 0); }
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
			setState(939);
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
	public static class TestClassNameContext extends ParserRuleContext {
		public TerminalNode NAME_STARTING_UC() { return getToken(PythonParser.NAME_STARTING_UC, 0); }
		public TestClassNameContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_testClassName; }
	}

	public final TestClassNameContext testClassName() throws RecognitionException {
		TestClassNameContext _localctx = new TestClassNameContext(_ctx, getState());
		enterRule(_localctx, 100, RULE_testClassName);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(941);
			match(NAME_STARTING_UC);
			}
		}
		catch (RecognitionException re) {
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
		public TerminalNode INT_NAME() { return getToken(PythonParser.INT_NAME, 0); }
		public IntTypeNameContext(TypeNameContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ListTypeNameContext extends TypeNameContext {
		public TerminalNode LIST_NAME() { return getToken(PythonParser.LIST_NAME, 0); }
		public ListTypeNameContext(TypeNameContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class UdtTypeNameContext extends TypeNameContext {
		public TerminalNode NAME_STARTING_UC() { return getToken(PythonParser.NAME_STARTING_UC, 0); }
		public UdtTypeNameContext(TypeNameContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BoolTypeNameContext extends TypeNameContext {
		public TerminalNode BOOL_NAME() { return getToken(PythonParser.BOOL_NAME, 0); }
		public BoolTypeNameContext(TypeNameContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class DictTypeNameContext extends TypeNameContext {
		public TerminalNode DICT_NAME() { return getToken(PythonParser.DICT_NAME, 0); }
		public DictTypeNameContext(TypeNameContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class FloatTypeNameContext extends TypeNameContext {
		public TerminalNode FLOAT_NAME() { return getToken(PythonParser.FLOAT_NAME, 0); }
		public FloatTypeNameContext(TypeNameContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class StringTypeNameContext extends TypeNameContext {
		public TerminalNode STRING_NAME() { return getToken(PythonParser.STRING_NAME, 0); }
		public StringTypeNameContext(TypeNameContext ctx) { copyFrom(ctx); }
	}

	public final TypeNameContext typeName() throws RecognitionException {
		TypeNameContext _localctx = new TypeNameContext(_ctx, getState());
		enterRule(_localctx, 102, RULE_typeName);
		try {
			setState(950);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case INT_NAME:
				_localctx = new IntTypeNameContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(943);
				match(INT_NAME);
				}
				break;
			case FLOAT_NAME:
				_localctx = new FloatTypeNameContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(944);
				match(FLOAT_NAME);
				}
				break;
			case BOOL_NAME:
				_localctx = new BoolTypeNameContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(945);
				match(BOOL_NAME);
				}
				break;
			case STRING_NAME:
				_localctx = new StringTypeNameContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(946);
				match(STRING_NAME);
				}
				break;
			case LIST_NAME:
				_localctx = new ListTypeNameContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(947);
				match(LIST_NAME);
				}
				break;
			case DICT_NAME:
				_localctx = new DictTypeNameContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(948);
				match(DICT_NAME);
				}
				break;
			case NAME_STARTING_UC:
				_localctx = new UdtTypeNameContext(_localctx);
				enterOuterAlt(_localctx, 7);
				{
				setState(949);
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
		enterRule(_localctx, 104, RULE_constantValue);
		try {
			setState(956);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case TRUE:
			case FALSE:
				enterOuterAlt(_localctx, 1);
				{
				setState(952);
				litBoolean();
				}
				break;
			case LITERAL_BINARY:
			case LITERAL_HEX:
			case LITERAL_INTEGER:
				enterOuterAlt(_localctx, 2);
				{
				setState(953);
				litInt();
				}
				break;
			case LITERAL_FLOAT:
				enterOuterAlt(_localctx, 3);
				{
				setState(954);
				litFloat();
				}
				break;
			case LITERAL_STRING:
				enterOuterAlt(_localctx, 4);
				{
				setState(955);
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
		public List<TerminalNode> COMMA() { return getTokens(PythonParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(PythonParser.COMMA, i);
		}
		public ArgListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_argList; }
	}

	public final ArgListContext argList() throws RecognitionException {
		ArgListContext _localctx = new ArgListContext(_ctx, getState());
		enterRule(_localctx, 106, RULE_argList);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(958);
			argument();
			setState(963);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(959);
				match(COMMA);
				setState(960);
				argument();
				}
				}
				setState(965);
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
		enterRule(_localctx, 108, RULE_argument);
		try {
			setState(968);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case LAMBDA:
				enterOuterAlt(_localctx, 1);
				{
				setState(966);
				lambda();
				}
				break;
			case TUPLE:
			case INT_NAME:
			case FLOAT_NAME:
			case BOOL_NAME:
			case STRING_NAME:
			case LIST_NAME:
			case DICT_NAME:
			case FUNC_NAME:
			case TRUE:
			case FALSE:
			case NOT:
			case THIS_INSTANCE:
			case OPEN_BRACE:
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
				setState(967);
				expression(0);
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
		public List<TerminalNode> COMMA() { return getTokens(PythonParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(PythonParser.COMMA, i);
		}
		public ParamListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_paramList; }
	}

	public final ParamListContext paramList() throws RecognitionException {
		ParamListContext _localctx = new ParamListContext(_ctx, getState());
		enterRule(_localctx, 110, RULE_paramList);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(970);
			paramDef();
			setState(975);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(971);
				match(COMMA);
				setState(972);
				paramDef();
				}
				}
				setState(977);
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
	public static class MemberParamListContext extends ParserRuleContext {
		public TerminalNode THIS_INSTANCE() { return getToken(PythonParser.THIS_INSTANCE, 0); }
		public TerminalNode COLON() { return getToken(PythonParser.COLON, 0); }
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public TerminalNode COMMA() { return getToken(PythonParser.COMMA, 0); }
		public ParamListContext paramList() {
			return getRuleContext(ParamListContext.class,0);
		}
		public MemberParamListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_memberParamList; }
	}

	public final MemberParamListContext memberParamList() throws RecognitionException {
		MemberParamListContext _localctx = new MemberParamListContext(_ctx, getState());
		enterRule(_localctx, 112, RULE_memberParamList);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(978);
			match(THIS_INSTANCE);
			setState(979);
			match(COLON);
			setState(980);
			type();
			setState(983);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMA) {
				{
				setState(981);
				match(COMMA);
				setState(982);
				paramList();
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
	public static class IdentifierListContext extends ParserRuleContext {
		public List<IdentifierDefContext> identifierDef() {
			return getRuleContexts(IdentifierDefContext.class);
		}
		public IdentifierDefContext identifierDef(int i) {
			return getRuleContext(IdentifierDefContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(PythonParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(PythonParser.COMMA, i);
		}
		public IdentifierListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_identifierList; }
	}

	public final IdentifierListContext identifierList() throws RecognitionException {
		IdentifierListContext _localctx = new IdentifierListContext(_ctx, getState());
		enterRule(_localctx, 114, RULE_identifierList);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(985);
			identifierDef();
			setState(990);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(986);
				match(COMMA);
				setState(987);
				identifierDef();
				}
				}
				setState(992);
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
		public List<TerminalNode> COMMA() { return getTokens(PythonParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(PythonParser.COMMA, i);
		}
		public ExpressionListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expressionList; }
	}

	public final ExpressionListContext expressionList() throws RecognitionException {
		ExpressionListContext _localctx = new ExpressionListContext(_ctx, getState());
		enterRule(_localctx, 116, RULE_expressionList);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(993);
			expression(0);
			setState(998);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(994);
				match(COMMA);
				setState(995);
				expression(0);
				}
				}
				setState(1000);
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
	public static class EnumMemberDefContext extends ParserRuleContext {
		public EnumMemberNameContext enumMemberName() {
			return getRuleContext(EnumMemberNameContext.class,0);
		}
		public TerminalNode SINGLE_EQUALS() { return getToken(PythonParser.SINGLE_EQUALS, 0); }
		public LitIntContext litInt() {
			return getRuleContext(LitIntContext.class,0);
		}
		public TerminalNode NL() { return getToken(PythonParser.NL, 0); }
		public TerminalNode GHOSTED_LINE() { return getToken(PythonParser.GHOSTED_LINE, 0); }
		public EnumMemberDefContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_enumMemberDef; }
	}

	public final EnumMemberDefContext enumMemberDef() throws RecognitionException {
		EnumMemberDefContext _localctx = new EnumMemberDefContext(_ctx, getState());
		enterRule(_localctx, 118, RULE_enumMemberDef);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1002);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_LINE) {
				{
				setState(1001);
				match(GHOSTED_LINE);
				}
			}

			setState(1004);
			enumMemberName();
			setState(1005);
			match(SINGLE_EQUALS);
			setState(1006);
			litInt();
			setState(1007);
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
	public static class EnumMemberNameContext extends ParserRuleContext {
		public TerminalNode NAME_STARTING_LC() { return getToken(PythonParser.NAME_STARTING_LC, 0); }
		public TerminalNode NAME_ALL_CAPS() { return getToken(PythonParser.NAME_ALL_CAPS, 0); }
		public EnumMemberNameContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_enumMemberName; }
	}

	public final EnumMemberNameContext enumMemberName() throws RecognitionException {
		EnumMemberNameContext _localctx = new EnumMemberNameContext(_ctx, getState());
		enterRule(_localctx, 120, RULE_enumMemberName);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1009);
			_la = _input.LA(1);
			if ( !(_la==NAME_STARTING_LC || _la==NAME_ALL_CAPS) ) {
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
		enterRule(_localctx, 122, RULE_type);
		try {
			setState(1015);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,120,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(1011);
				typeTuple();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(1012);
				typeName();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(1013);
				typeGeneric();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(1014);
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
		enterRule(_localctx, 124, RULE_assertActual);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1017);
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
		enterRule(_localctx, 126, RULE_assertExpected);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1019);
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
		enterRule(_localctx, 128, RULE_litValue);
		try {
			setState(1027);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case TRUE:
			case FALSE:
				enterOuterAlt(_localctx, 1);
				{
				setState(1021);
				litBoolean();
				}
				break;
			case LITERAL_BINARY:
			case LITERAL_HEX:
			case LITERAL_INTEGER:
				enterOuterAlt(_localctx, 2);
				{
				setState(1022);
				litInt();
				}
				break;
			case LITERAL_FLOAT:
				enterOuterAlt(_localctx, 3);
				{
				setState(1023);
				litFloat();
				}
				break;
			case LITERAL_STRING:
				enterOuterAlt(_localctx, 4);
				{
				setState(1024);
				litString();
				}
				break;
			case START_INTERPOLATED_STRING:
				enterOuterAlt(_localctx, 5);
				{
				setState(1025);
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
				setState(1026);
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
		public TerminalNode FALSE() { return getToken(PythonParser.FALSE, 0); }
		public LitBooleanFalseContext(LitBooleanContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LitBooleanTrueContext extends LitBooleanContext {
		public TerminalNode TRUE() { return getToken(PythonParser.TRUE, 0); }
		public LitBooleanTrueContext(LitBooleanContext ctx) { copyFrom(ctx); }
	}

	public final LitBooleanContext litBoolean() throws RecognitionException {
		LitBooleanContext _localctx = new LitBooleanContext(_ctx, getState());
		enterRule(_localctx, 130, RULE_litBoolean);
		try {
			setState(1031);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case TRUE:
				_localctx = new LitBooleanTrueContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(1029);
				match(TRUE);
				}
				break;
			case FALSE:
				_localctx = new LitBooleanFalseContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(1030);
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
		public TerminalNode LITERAL_BINARY() { return getToken(PythonParser.LITERAL_BINARY, 0); }
		public LitBinaryContext(LitIntContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LitIntegerContext extends LitIntContext {
		public TerminalNode LITERAL_INTEGER() { return getToken(PythonParser.LITERAL_INTEGER, 0); }
		public LitIntegerContext(LitIntContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LitHexContext extends LitIntContext {
		public TerminalNode LITERAL_HEX() { return getToken(PythonParser.LITERAL_HEX, 0); }
		public LitHexContext(LitIntContext ctx) { copyFrom(ctx); }
	}

	public final LitIntContext litInt() throws RecognitionException {
		LitIntContext _localctx = new LitIntContext(_ctx, getState());
		enterRule(_localctx, 132, RULE_litInt);
		try {
			setState(1036);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case LITERAL_INTEGER:
				_localctx = new LitIntegerContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(1033);
				match(LITERAL_INTEGER);
				}
				break;
			case LITERAL_BINARY:
				_localctx = new LitBinaryContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(1034);
				match(LITERAL_BINARY);
				}
				break;
			case LITERAL_HEX:
				_localctx = new LitHexContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(1035);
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
		public TerminalNode LITERAL_FLOAT() { return getToken(PythonParser.LITERAL_FLOAT, 0); }
		public LitFloatContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_litFloat; }
	}

	public final LitFloatContext litFloat() throws RecognitionException {
		LitFloatContext _localctx = new LitFloatContext(_ctx, getState());
		enterRule(_localctx, 134, RULE_litFloat);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1038);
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
		public TerminalNode LITERAL_STRING() { return getToken(PythonParser.LITERAL_STRING, 0); }
		public LitStringContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_litString; }
	}

	public final LitStringContext litString() throws RecognitionException {
		LitStringContext _localctx = new LitStringContext(_ctx, getState());
		enterRule(_localctx, 136, RULE_litString);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1040);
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
		public TerminalNode START_INTERPOLATED_STRING() { return getToken(PythonParser.START_INTERPOLATED_STRING, 0); }
		public TerminalNode DOUBLE_QUOTES() { return getToken(PythonParser.DOUBLE_QUOTES, 0); }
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
		enterRule(_localctx, 138, RULE_interpolatedString);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1042);
			match(START_INTERPOLATED_STRING);
			setState(1046);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==OPEN_BRACE || _la==Grapheme) {
				{
				{
				setState(1043);
				segment();
				}
				}
				setState(1048);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(1049);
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
		enterRule(_localctx, 140, RULE_segment);
		try {
			setState(1053);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case Grapheme:
				enterOuterAlt(_localctx, 1);
				{
				setState(1051);
				interpolatedStringText();
				}
				break;
			case OPEN_BRACE:
				enterOuterAlt(_localctx, 2);
				{
				setState(1052);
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
		public List<TerminalNode> Grapheme() { return getTokens(PythonParser.Grapheme); }
		public TerminalNode Grapheme(int i) {
			return getToken(PythonParser.Grapheme, i);
		}
		public InterpolatedStringTextContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_interpolatedStringText; }
	}

	public final InterpolatedStringTextContext interpolatedStringText() throws RecognitionException {
		InterpolatedStringTextContext _localctx = new InterpolatedStringTextContext(_ctx, getState());
		enterRule(_localctx, 142, RULE_interpolatedStringText);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(1056); 
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					{
					setState(1055);
					match(Grapheme);
					}
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(1058); 
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,126,_ctx);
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
		public TerminalNode OPEN_BRACE() { return getToken(PythonParser.OPEN_BRACE, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode CLOSE_BRACE() { return getToken(PythonParser.CLOSE_BRACE, 0); }
		public InterpolatedStringExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_interpolatedStringExpression; }
	}

	public final InterpolatedStringExpressionContext interpolatedStringExpression() throws RecognitionException {
		InterpolatedStringExpressionContext _localctx = new InterpolatedStringExpressionContext(_ctx, getState());
		enterRule(_localctx, 144, RULE_interpolatedStringExpression);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1060);
			match(OPEN_BRACE);
			setState(1061);
			expression(0);
			setState(1062);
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
		public TerminalNode DOT() { return getToken(PythonParser.DOT, 0); }
		public EnumMemberNameContext enumMemberName() {
			return getRuleContext(EnumMemberNameContext.class,0);
		}
		public EnumMemberUseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_enumMemberUse; }
	}

	public final EnumMemberUseContext enumMemberUse() throws RecognitionException {
		EnumMemberUseContext _localctx = new EnumMemberUseContext(_ctx, getState());
		enterRule(_localctx, 146, RULE_enumMemberUse);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1064);
			typeName();
			setState(1065);
			match(DOT);
			setState(1066);
			enumMemberName();
			}
		}
		catch (RecognitionException re) {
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
		public TerminalNode OPEN_SQ_BRACKET() { return getToken(PythonParser.OPEN_SQ_BRACKET, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode CLOSE_SQ_BRACKET() { return getToken(PythonParser.CLOSE_SQ_BRACKET, 0); }
		public IndexContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_index; }
	}

	public final IndexContext index() throws RecognitionException {
		IndexContext _localctx = new IndexContext(_ctx, getState());
		enterRule(_localctx, 148, RULE_index);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1068);
			match(OPEN_SQ_BRACKET);
			setState(1069);
			expression(0);
			setState(1070);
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
	public static class OrExpressionContext extends ExpressionContext {
		public ExpressionContext left;
		public ExpressionContext right;
		public OpORContext opOR() {
			return getRuleContext(OpORContext.class,0);
		}
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public OrExpressionContext(ExpressionContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PowerExpressionContext extends ExpressionContext {
		public ExpressionContext left;
		public ExpressionContext right;
		public OpPOWERContext opPOWER() {
			return getRuleContext(OpPOWERContext.class,0);
		}
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public PowerExpressionContext(ExpressionContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class AndExpressionContext extends ExpressionContext {
		public ExpressionContext left;
		public ExpressionContext right;
		public OpANDContext opAND() {
			return getRuleContext(OpANDContext.class,0);
		}
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public AndExpressionContext(ExpressionContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BinaryExpressionLabelContext extends ExpressionContext {
		public BinaryExpressionContext binaryExpression() {
			return getRuleContext(BinaryExpressionContext.class,0);
		}
		public BinaryExpressionLabelContext(ExpressionContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class AddSubtractExpressionContext extends ExpressionContext {
		public ExpressionContext left;
		public ExpressionContext right;
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public OpPLUSContext opPLUS() {
			return getRuleContext(OpPLUSContext.class,0);
		}
		public OpMINUSContext opMINUS() {
			return getRuleContext(OpMINUSContext.class,0);
		}
		public AddSubtractExpressionContext(ExpressionContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ComparisonExpressionContext extends ExpressionContext {
		public ExpressionContext left;
		public ExpressionContext right;
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public OpEQUALContext opEQUAL() {
			return getRuleContext(OpEQUALContext.class,0);
		}
		public OpNOT_EQUALContext opNOT_EQUAL() {
			return getRuleContext(OpNOT_EQUALContext.class,0);
		}
		public OpGTContext opGT() {
			return getRuleContext(OpGTContext.class,0);
		}
		public OpLTContext opLT() {
			return getRuleContext(OpLTContext.class,0);
		}
		public OpGEContext opGE() {
			return getRuleContext(OpGEContext.class,0);
		}
		public OpLEContext opLE() {
			return getRuleContext(OpLEContext.class,0);
		}
		public ComparisonExpressionContext(ExpressionContext ctx) { copyFrom(ctx); }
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
		public ExpressionContext trueExpr;
		public ExpressionContext condition;
		public ExpressionContext elifCondition;
		public ExpressionContext falseExpr;
		public TerminalNode IF() { return getToken(PythonParser.IF, 0); }
		public TerminalNode ELSE() { return getToken(PythonParser.ELSE, 0); }
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public List<TerminalNode> ELIF() { return getTokens(PythonParser.ELIF); }
		public TerminalNode ELIF(int i) {
			return getToken(PythonParser.ELIF, i);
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
	@SuppressWarnings("CheckReturnValue")
	public static class MultDivModExpressionContext extends ExpressionContext {
		public ExpressionContext left;
		public ExpressionContext right;
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public OpMULTContext opMULT() {
			return getRuleContext(OpMULTContext.class,0);
		}
		public OpDIVIDEContext opDIVIDE() {
			return getRuleContext(OpDIVIDEContext.class,0);
		}
		public OpMODContext opMOD() {
			return getRuleContext(OpMODContext.class,0);
		}
		public MultDivModExpressionContext(ExpressionContext ctx) { copyFrom(ctx); }
	}

	public final ExpressionContext expression() throws RecognitionException {
		return expression(0);
	}

	private ExpressionContext expression(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		ExpressionContext _localctx = new ExpressionContext(_ctx, _parentState);
		ExpressionContext _prevctx = _localctx;
		int _startState = 150;
		enterRecursionRule(_localctx, 150, RULE_expression, _p);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(1076);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,127,_ctx) ) {
			case 1:
				{
				_localctx = new NewInstanceExpressionContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;

				setState(1073);
				newInstance();
				}
				break;
			case 2:
				{
				_localctx = new TermExpressionContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(1074);
				term(0);
				}
				break;
			case 3:
				{
				_localctx = new BinaryExpressionLabelContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(1075);
				binaryExpression();
				}
				break;
			}
			_ctx.stop = _input.LT(-1);
			setState(1131);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,133,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(1129);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,132,_ctx) ) {
					case 1:
						{
						_localctx = new PowerExpressionContext(new ExpressionContext(_parentctx, _parentState));
						((PowerExpressionContext)_localctx).left = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(1078);
						if (!(precpred(_ctx, 8))) throw new FailedPredicateException(this, "precpred(_ctx, 8)");
						setState(1079);
						opPOWER();
						setState(1080);
						((PowerExpressionContext)_localctx).right = expression(9);
						}
						break;
					case 2:
						{
						_localctx = new MultDivModExpressionContext(new ExpressionContext(_parentctx, _parentState));
						((MultDivModExpressionContext)_localctx).left = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(1082);
						if (!(precpred(_ctx, 7))) throw new FailedPredicateException(this, "precpred(_ctx, 7)");
						setState(1086);
						_errHandler.sync(this);
						switch (_input.LA(1)) {
						case MULT:
							{
							setState(1083);
							opMULT();
							}
							break;
						case DIVIDE:
							{
							setState(1084);
							opDIVIDE();
							}
							break;
						case MOD:
							{
							setState(1085);
							opMOD();
							}
							break;
						default:
							throw new NoViableAltException(this);
						}
						setState(1088);
						((MultDivModExpressionContext)_localctx).right = expression(8);
						}
						break;
					case 3:
						{
						_localctx = new AddSubtractExpressionContext(new ExpressionContext(_parentctx, _parentState));
						((AddSubtractExpressionContext)_localctx).left = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(1090);
						if (!(precpred(_ctx, 6))) throw new FailedPredicateException(this, "precpred(_ctx, 6)");
						setState(1093);
						_errHandler.sync(this);
						switch (_input.LA(1)) {
						case PLUS:
							{
							setState(1091);
							opPLUS();
							}
							break;
						case MINUS:
							{
							setState(1092);
							opMINUS();
							}
							break;
						default:
							throw new NoViableAltException(this);
						}
						setState(1095);
						((AddSubtractExpressionContext)_localctx).right = expression(7);
						}
						break;
					case 4:
						{
						_localctx = new ComparisonExpressionContext(new ExpressionContext(_parentctx, _parentState));
						((ComparisonExpressionContext)_localctx).left = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(1097);
						if (!(precpred(_ctx, 5))) throw new FailedPredicateException(this, "precpred(_ctx, 5)");
						setState(1104);
						_errHandler.sync(this);
						switch (_input.LA(1)) {
						case EQUAL:
							{
							setState(1098);
							opEQUAL();
							}
							break;
						case NOT_EQUAL:
							{
							setState(1099);
							opNOT_EQUAL();
							}
							break;
						case GT:
							{
							setState(1100);
							opGT();
							}
							break;
						case LT:
							{
							setState(1101);
							opLT();
							}
							break;
						case GE:
							{
							setState(1102);
							opGE();
							}
							break;
						case LE:
							{
							setState(1103);
							opLE();
							}
							break;
						default:
							throw new NoViableAltException(this);
						}
						setState(1106);
						((ComparisonExpressionContext)_localctx).right = expression(6);
						}
						break;
					case 5:
						{
						_localctx = new AndExpressionContext(new ExpressionContext(_parentctx, _parentState));
						((AndExpressionContext)_localctx).left = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(1108);
						if (!(precpred(_ctx, 4))) throw new FailedPredicateException(this, "precpred(_ctx, 4)");
						setState(1109);
						opAND();
						setState(1110);
						((AndExpressionContext)_localctx).right = expression(5);
						}
						break;
					case 6:
						{
						_localctx = new OrExpressionContext(new ExpressionContext(_parentctx, _parentState));
						((OrExpressionContext)_localctx).left = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(1112);
						if (!(precpred(_ctx, 3))) throw new FailedPredicateException(this, "precpred(_ctx, 3)");
						setState(1113);
						opOR();
						setState(1114);
						((OrExpressionContext)_localctx).right = expression(4);
						}
						break;
					case 7:
						{
						_localctx = new IfExpressionContext(new ExpressionContext(_parentctx, _parentState));
						((IfExpressionContext)_localctx).trueExpr = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(1116);
						if (!(precpred(_ctx, 1))) throw new FailedPredicateException(this, "precpred(_ctx, 1)");
						setState(1117);
						match(IF);
						setState(1118);
						((IfExpressionContext)_localctx).condition = expression(0);
						setState(1123);
						_errHandler.sync(this);
						_la = _input.LA(1);
						while (_la==ELIF) {
							{
							{
							setState(1119);
							match(ELIF);
							setState(1120);
							((IfExpressionContext)_localctx).elifCondition = expression(0);
							}
							}
							setState(1125);
							_errHandler.sync(this);
							_la = _input.LA(1);
						}
						setState(1126);
						match(ELSE);
						setState(1127);
						((IfExpressionContext)_localctx).falseExpr = expression(2);
						}
						break;
					}
					} 
				}
				setState(1133);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,133,_ctx);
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
	public static class OpPOWERContext extends ParserRuleContext {
		public TerminalNode POWER() { return getToken(PythonParser.POWER, 0); }
		public OpPOWERContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_opPOWER; }
	}

	public final OpPOWERContext opPOWER() throws RecognitionException {
		OpPOWERContext _localctx = new OpPOWERContext(_ctx, getState());
		enterRule(_localctx, 152, RULE_opPOWER);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1134);
			match(POWER);
			}
		}
		catch (RecognitionException re) {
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
	public static class OpMULTContext extends ParserRuleContext {
		public TerminalNode MULT() { return getToken(PythonParser.MULT, 0); }
		public OpMULTContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_opMULT; }
	}

	public final OpMULTContext opMULT() throws RecognitionException {
		OpMULTContext _localctx = new OpMULTContext(_ctx, getState());
		enterRule(_localctx, 154, RULE_opMULT);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1136);
			match(MULT);
			}
		}
		catch (RecognitionException re) {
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
	public static class OpMODContext extends ParserRuleContext {
		public TerminalNode MOD() { return getToken(PythonParser.MOD, 0); }
		public OpMODContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_opMOD; }
	}

	public final OpMODContext opMOD() throws RecognitionException {
		OpMODContext _localctx = new OpMODContext(_ctx, getState());
		enterRule(_localctx, 156, RULE_opMOD);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1138);
			match(MOD);
			}
		}
		catch (RecognitionException re) {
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
	public static class OpDIVIDEContext extends ParserRuleContext {
		public TerminalNode DIVIDE() { return getToken(PythonParser.DIVIDE, 0); }
		public OpDIVIDEContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_opDIVIDE; }
	}

	public final OpDIVIDEContext opDIVIDE() throws RecognitionException {
		OpDIVIDEContext _localctx = new OpDIVIDEContext(_ctx, getState());
		enterRule(_localctx, 158, RULE_opDIVIDE);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1140);
			match(DIVIDE);
			}
		}
		catch (RecognitionException re) {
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
	public static class OpPLUSContext extends ParserRuleContext {
		public TerminalNode PLUS() { return getToken(PythonParser.PLUS, 0); }
		public OpPLUSContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_opPLUS; }
	}

	public final OpPLUSContext opPLUS() throws RecognitionException {
		OpPLUSContext _localctx = new OpPLUSContext(_ctx, getState());
		enterRule(_localctx, 160, RULE_opPLUS);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1142);
			match(PLUS);
			}
		}
		catch (RecognitionException re) {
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
	public static class OpMINUSContext extends ParserRuleContext {
		public TerminalNode MINUS() { return getToken(PythonParser.MINUS, 0); }
		public OpMINUSContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_opMINUS; }
	}

	public final OpMINUSContext opMINUS() throws RecognitionException {
		OpMINUSContext _localctx = new OpMINUSContext(_ctx, getState());
		enterRule(_localctx, 162, RULE_opMINUS);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1144);
			match(MINUS);
			}
		}
		catch (RecognitionException re) {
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
	public static class OpEQUALContext extends ParserRuleContext {
		public TerminalNode EQUAL() { return getToken(PythonParser.EQUAL, 0); }
		public OpEQUALContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_opEQUAL; }
	}

	public final OpEQUALContext opEQUAL() throws RecognitionException {
		OpEQUALContext _localctx = new OpEQUALContext(_ctx, getState());
		enterRule(_localctx, 164, RULE_opEQUAL);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1146);
			match(EQUAL);
			}
		}
		catch (RecognitionException re) {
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
	public static class OpNOT_EQUALContext extends ParserRuleContext {
		public TerminalNode NOT_EQUAL() { return getToken(PythonParser.NOT_EQUAL, 0); }
		public OpNOT_EQUALContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_opNOT_EQUAL; }
	}

	public final OpNOT_EQUALContext opNOT_EQUAL() throws RecognitionException {
		OpNOT_EQUALContext _localctx = new OpNOT_EQUALContext(_ctx, getState());
		enterRule(_localctx, 166, RULE_opNOT_EQUAL);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1148);
			match(NOT_EQUAL);
			}
		}
		catch (RecognitionException re) {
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
	public static class OpGTContext extends ParserRuleContext {
		public TerminalNode GT() { return getToken(PythonParser.GT, 0); }
		public OpGTContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_opGT; }
	}

	public final OpGTContext opGT() throws RecognitionException {
		OpGTContext _localctx = new OpGTContext(_ctx, getState());
		enterRule(_localctx, 168, RULE_opGT);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1150);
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
	public static class OpLTContext extends ParserRuleContext {
		public TerminalNode LT() { return getToken(PythonParser.LT, 0); }
		public OpLTContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_opLT; }
	}

	public final OpLTContext opLT() throws RecognitionException {
		OpLTContext _localctx = new OpLTContext(_ctx, getState());
		enterRule(_localctx, 170, RULE_opLT);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1152);
			match(LT);
			}
		}
		catch (RecognitionException re) {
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
	public static class OpGEContext extends ParserRuleContext {
		public TerminalNode GE() { return getToken(PythonParser.GE, 0); }
		public OpGEContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_opGE; }
	}

	public final OpGEContext opGE() throws RecognitionException {
		OpGEContext _localctx = new OpGEContext(_ctx, getState());
		enterRule(_localctx, 172, RULE_opGE);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1154);
			match(GE);
			}
		}
		catch (RecognitionException re) {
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
	public static class OpLEContext extends ParserRuleContext {
		public TerminalNode LE() { return getToken(PythonParser.LE, 0); }
		public OpLEContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_opLE; }
	}

	public final OpLEContext opLE() throws RecognitionException {
		OpLEContext _localctx = new OpLEContext(_ctx, getState());
		enterRule(_localctx, 174, RULE_opLE);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1156);
			match(LE);
			}
		}
		catch (RecognitionException re) {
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
	public static class OpANDContext extends ParserRuleContext {
		public TerminalNode AND() { return getToken(PythonParser.AND, 0); }
		public OpANDContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_opAND; }
	}

	public final OpANDContext opAND() throws RecognitionException {
		OpANDContext _localctx = new OpANDContext(_ctx, getState());
		enterRule(_localctx, 176, RULE_opAND);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1158);
			match(AND);
			}
		}
		catch (RecognitionException re) {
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
	public static class OpORContext extends ParserRuleContext {
		public TerminalNode OR() { return getToken(PythonParser.OR, 0); }
		public OpORContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_opOR; }
	}

	public final OpORContext opOR() throws RecognitionException {
		OpORContext _localctx = new OpORContext(_ctx, getState());
		enterRule(_localctx, 178, RULE_opOR);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1160);
			match(OR);
			}
		}
		catch (RecognitionException re) {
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
	public static class OpREF_NOT_EQUALContext extends BinaryOperatorContext {
		public TerminalNode REF_NOT_EQUAL() { return getToken(PythonParser.REF_NOT_EQUAL, 0); }
		public OpREF_NOT_EQUALContext(BinaryOperatorContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class OpREF_EQUALContext extends BinaryOperatorContext {
		public TerminalNode REF_EQUAL() { return getToken(PythonParser.REF_EQUAL, 0); }
		public OpREF_EQUALContext(BinaryOperatorContext ctx) { copyFrom(ctx); }
	}

	public final BinaryOperatorContext binaryOperator() throws RecognitionException {
		BinaryOperatorContext _localctx = new BinaryOperatorContext(_ctx, getState());
		enterRule(_localctx, 180, RULE_binaryOperator);
		try {
			setState(1164);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case REF_EQUAL:
				_localctx = new OpREF_EQUALContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(1162);
				match(REF_EQUAL);
				}
				break;
			case REF_NOT_EQUAL:
				_localctx = new OpREF_NOT_EQUALContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(1163);
				match(REF_NOT_EQUAL);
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
		public TerminalNode DOT() { return getToken(PythonParser.DOT, 0); }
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
		int _startState = 182;
		enterRecursionRule(_localctx, 182, RULE_term, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(1176);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,135,_ctx) ) {
			case 1:
				{
				_localctx = new ThisInstanceTermContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;

				setState(1167);
				thisInstance();
				}
				break;
			case 2:
				{
				_localctx = new BracketedExpressionTermContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(1168);
				bracketedExpression();
				}
				break;
			case 3:
				{
				_localctx = new UnaryExpressionTermContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(1169);
				unaryExpression();
				}
				break;
			case 4:
				{
				_localctx = new LitValueTermContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(1170);
				litValue();
				}
				break;
			case 5:
				{
				_localctx = new ListTermContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(1171);
				list();
				}
				break;
			case 6:
				{
				_localctx = new DictionaryTermContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(1172);
				dictionary();
				}
				break;
			case 7:
				{
				_localctx = new TupleTermContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(1173);
				tuple();
				}
				break;
			case 8:
				{
				_localctx = new IdentifierUseTermContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(1174);
				identifierUse();
				}
				break;
			case 9:
				{
				_localctx = new MethodCallTermContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(1175);
				methodCall();
				}
				break;
			}
			_ctx.stop = _input.LT(-1);
			setState(1185);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,137,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(1183);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,136,_ctx) ) {
					case 1:
						{
						_localctx = new IndexedTermContext(new TermContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_term);
						setState(1178);
						if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
						setState(1179);
						index();
						}
						break;
					case 2:
						{
						_localctx = new ChainableTermContext(new TermContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_term);
						setState(1180);
						if (!(precpred(_ctx, 1))) throw new FailedPredicateException(this, "precpred(_ctx, 1)");
						setState(1181);
						match(DOT);
						setState(1182);
						chainable();
						}
						break;
					}
					} 
				}
				setState(1187);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,137,_ctx);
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
		enterRule(_localctx, 184, RULE_chainable);
		try {
			setState(1190);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,138,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(1188);
				identifierUse();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(1189);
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
		public TerminalNode THIS_INSTANCE() { return getToken(PythonParser.THIS_INSTANCE, 0); }
		public ThisInstanceContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_thisInstance; }
	}

	public final ThisInstanceContext thisInstance() throws RecognitionException {
		ThisInstanceContext _localctx = new ThisInstanceContext(_ctx, getState());
		enterRule(_localctx, 186, RULE_thisInstance);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1192);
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
		public TerminalNode OPEN_BRACKET() { return getToken(PythonParser.OPEN_BRACKET, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode CLOSE_BRACKET() { return getToken(PythonParser.CLOSE_BRACKET, 0); }
		public BracketedExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_bracketedExpression; }
	}

	public final BracketedExpressionContext bracketedExpression() throws RecognitionException {
		BracketedExpressionContext _localctx = new BracketedExpressionContext(_ctx, getState());
		enterRule(_localctx, 188, RULE_bracketedExpression);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1194);
			match(OPEN_BRACKET);
			setState(1195);
			expression(0);
			setState(1196);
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
		enterRule(_localctx, 190, RULE_unaryExpression);
		try {
			setState(1200);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case MINUS:
				enterOuterAlt(_localctx, 1);
				{
				setState(1198);
				negateNumeric();
				}
				break;
			case NOT:
				enterOuterAlt(_localctx, 2);
				{
				setState(1199);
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
		public TerminalNode MINUS() { return getToken(PythonParser.MINUS, 0); }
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
		enterRule(_localctx, 192, RULE_negateNumeric);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1202);
			match(MINUS);
			setState(1203);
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
		public TerminalNode NOT() { return getToken(PythonParser.NOT, 0); }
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
		enterRule(_localctx, 194, RULE_negateLogical);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1205);
			match(NOT);
			setState(1206);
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
		enterRule(_localctx, 196, RULE_binaryExpression);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1208);
			((BinaryExpressionContext)_localctx).left = term(0);
			setState(1209);
			binaryOperator();
			setState(1210);
			((BinaryExpressionContext)_localctx).right = expression(0);
			}
		}
		catch (RecognitionException re) {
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
		public TerminalNode OPEN_SQ_BRACKET() { return getToken(PythonParser.OPEN_SQ_BRACKET, 0); }
		public ExpressionListContext expressionList() {
			return getRuleContext(ExpressionListContext.class,0);
		}
		public TerminalNode CLOSE_SQ_BRACKET() { return getToken(PythonParser.CLOSE_SQ_BRACKET, 0); }
		public ListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_list; }
	}

	public final ListContext list() throws RecognitionException {
		ListContext _localctx = new ListContext(_ctx, getState());
		enterRule(_localctx, 198, RULE_list);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1212);
			match(OPEN_SQ_BRACKET);
			setState(1213);
			expressionList();
			setState(1214);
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
		public TerminalNode OPEN_BRACKET() { return getToken(PythonParser.OPEN_BRACKET, 0); }
		public ExpressionListContext expressionList() {
			return getRuleContext(ExpressionListContext.class,0);
		}
		public TerminalNode CLOSE_BRACKET() { return getToken(PythonParser.CLOSE_BRACKET, 0); }
		public TupleContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_tuple; }
	}

	public final TupleContext tuple() throws RecognitionException {
		TupleContext _localctx = new TupleContext(_ctx, getState());
		enterRule(_localctx, 200, RULE_tuple);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1216);
			match(OPEN_BRACKET);
			setState(1217);
			expressionList();
			setState(1218);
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
		public TerminalNode OPEN_BRACE() { return getToken(PythonParser.OPEN_BRACE, 0); }
		public KvpListContext kvpList() {
			return getRuleContext(KvpListContext.class,0);
		}
		public TerminalNode CLOSE_BRACE() { return getToken(PythonParser.CLOSE_BRACE, 0); }
		public DictionaryContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_dictionary; }
	}

	public final DictionaryContext dictionary() throws RecognitionException {
		DictionaryContext _localctx = new DictionaryContext(_ctx, getState());
		enterRule(_localctx, 202, RULE_dictionary);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1220);
			match(OPEN_BRACE);
			setState(1221);
			kvpList();
			setState(1222);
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
	public static class KvpListContext extends ParserRuleContext {
		public List<KvpContext> kvp() {
			return getRuleContexts(KvpContext.class);
		}
		public KvpContext kvp(int i) {
			return getRuleContext(KvpContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(PythonParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(PythonParser.COMMA, i);
		}
		public KvpListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_kvpList; }
	}

	public final KvpListContext kvpList() throws RecognitionException {
		KvpListContext _localctx = new KvpListContext(_ctx, getState());
		enterRule(_localctx, 204, RULE_kvpList);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1224);
			kvp();
			setState(1229);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(1225);
				match(COMMA);
				setState(1226);
				kvp();
				}
				}
				setState(1231);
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
		public TerminalNode COLON() { return getToken(PythonParser.COLON, 0); }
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
		enterRule(_localctx, 206, RULE_kvp);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1232);
			((KvpContext)_localctx).key = expression(0);
			setState(1233);
			match(COLON);
			setState(1234);
			((KvpContext)_localctx).value = expression(0);
			}
		}
		catch (RecognitionException re) {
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
		public TerminalNode OPEN_BRACKET() { return getToken(PythonParser.OPEN_BRACKET, 0); }
		public TerminalNode CLOSE_BRACKET() { return getToken(PythonParser.CLOSE_BRACKET, 0); }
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
		enterRule(_localctx, 208, RULE_methodCall);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1236);
			methodName();
			setState(1237);
			match(OPEN_BRACKET);
			setState(1239);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & -6919780827454766976L) != 0) || ((((_la - 73)) & ~0x3f) == 0 && ((1L << (_la - 73)) & 8543801429L) != 0)) {
				{
				setState(1238);
				argList();
				}
			}

			setState(1241);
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
	public static class NewInstanceContext extends ParserRuleContext {
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public TerminalNode OPEN_BRACKET() { return getToken(PythonParser.OPEN_BRACKET, 0); }
		public TerminalNode CLOSE_BRACKET() { return getToken(PythonParser.CLOSE_BRACKET, 0); }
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
		enterRule(_localctx, 210, RULE_newInstance);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1243);
			type();
			setState(1244);
			match(OPEN_BRACKET);
			setState(1246);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & -6919780827454766976L) != 0) || ((((_la - 73)) & ~0x3f) == 0 && ((1L << (_la - 73)) & 8543801429L) != 0)) {
				{
				setState(1245);
				argList();
				}
			}

			setState(1248);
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
		public TerminalNode COLON() { return getToken(PythonParser.COLON, 0); }
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public IdentifierDefContext identifierDef() {
			return getRuleContext(IdentifierDefContext.class,0);
		}
		public TerminalNode THIS_INSTANCE() { return getToken(PythonParser.THIS_INSTANCE, 0); }
		public ParamDefContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_paramDef; }
	}

	public final ParamDefContext paramDef() throws RecognitionException {
		ParamDefContext _localctx = new ParamDefContext(_ctx, getState());
		enterRule(_localctx, 212, RULE_paramDef);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1252);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case NAME_STARTING_UNDERSCORE:
			case NAME_STARTING_LC:
				{
				setState(1250);
				identifierDef();
				}
				break;
			case THIS_INSTANCE:
				{
				setState(1251);
				match(THIS_INSTANCE);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(1254);
			match(COLON);
			setState(1255);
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
		public TerminalNode OPEN_SQ_BRACKET() { return getToken(PythonParser.OPEN_SQ_BRACKET, 0); }
		public List<TypeContext> type() {
			return getRuleContexts(TypeContext.class);
		}
		public TypeContext type(int i) {
			return getRuleContext(TypeContext.class,i);
		}
		public TerminalNode CLOSE_SQ_BRACKET() { return getToken(PythonParser.CLOSE_SQ_BRACKET, 0); }
		public List<TerminalNode> COMMA() { return getTokens(PythonParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(PythonParser.COMMA, i);
		}
		public TypeGenericContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_typeGeneric; }
	}

	public final TypeGenericContext typeGeneric() throws RecognitionException {
		TypeGenericContext _localctx = new TypeGenericContext(_ctx, getState());
		enterRule(_localctx, 214, RULE_typeGeneric);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1257);
			typeName();
			setState(1258);
			match(OPEN_SQ_BRACKET);
			setState(1259);
			type();
			setState(1264);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(1260);
				match(COMMA);
				setState(1261);
				type();
				}
				}
				setState(1266);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(1267);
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
	public static class TypeFuncContext extends ParserRuleContext {
		public TerminalNode FUNC_NAME() { return getToken(PythonParser.FUNC_NAME, 0); }
		public List<TerminalNode> OPEN_SQ_BRACKET() { return getTokens(PythonParser.OPEN_SQ_BRACKET); }
		public TerminalNode OPEN_SQ_BRACKET(int i) {
			return getToken(PythonParser.OPEN_SQ_BRACKET, i);
		}
		public List<TypeContext> type() {
			return getRuleContexts(TypeContext.class);
		}
		public TypeContext type(int i) {
			return getRuleContext(TypeContext.class,i);
		}
		public List<TerminalNode> CLOSE_SQ_BRACKET() { return getTokens(PythonParser.CLOSE_SQ_BRACKET); }
		public TerminalNode CLOSE_SQ_BRACKET(int i) {
			return getToken(PythonParser.CLOSE_SQ_BRACKET, i);
		}
		public List<TerminalNode> COMMA() { return getTokens(PythonParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(PythonParser.COMMA, i);
		}
		public TypeFuncContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_typeFunc; }
	}

	public final TypeFuncContext typeFunc() throws RecognitionException {
		TypeFuncContext _localctx = new TypeFuncContext(_ctx, getState());
		enterRule(_localctx, 216, RULE_typeFunc);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1269);
			match(FUNC_NAME);
			setState(1270);
			match(OPEN_SQ_BRACKET);
			setState(1271);
			match(OPEN_SQ_BRACKET);
			setState(1272);
			type();
			setState(1277);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(1273);
				match(COMMA);
				setState(1274);
				type();
				}
				}
				setState(1279);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(1280);
			match(CLOSE_SQ_BRACKET);
			setState(1281);
			match(COMMA);
			setState(1282);
			type();
			setState(1283);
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
	public static class TypeTupleContext extends ParserRuleContext {
		public TerminalNode TUPLE() { return getToken(PythonParser.TUPLE, 0); }
		public TerminalNode OPEN_SQ_BRACKET() { return getToken(PythonParser.OPEN_SQ_BRACKET, 0); }
		public List<TypeContext> type() {
			return getRuleContexts(TypeContext.class);
		}
		public TypeContext type(int i) {
			return getRuleContext(TypeContext.class,i);
		}
		public TerminalNode CLOSE_SQ_BRACKET() { return getToken(PythonParser.CLOSE_SQ_BRACKET, 0); }
		public List<TerminalNode> COMMA() { return getTokens(PythonParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(PythonParser.COMMA, i);
		}
		public TypeTupleContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_typeTuple; }
	}

	public final TypeTupleContext typeTuple() throws RecognitionException {
		TypeTupleContext _localctx = new TypeTupleContext(_ctx, getState());
		enterRule(_localctx, 218, RULE_typeTuple);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1285);
			match(TUPLE);
			setState(1286);
			match(OPEN_SQ_BRACKET);
			setState(1287);
			type();
			setState(1290); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(1288);
				match(COMMA);
				setState(1289);
				type();
				}
				}
				setState(1292); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==COMMA );
			setState(1294);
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
	public static class LambdaContext extends ParserRuleContext {
		public TerminalNode LAMBDA() { return getToken(PythonParser.LAMBDA, 0); }
		public IdentifierListContext identifierList() {
			return getRuleContext(IdentifierListContext.class,0);
		}
		public TerminalNode COLON() { return getToken(PythonParser.COLON, 0); }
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
		enterRule(_localctx, 220, RULE_lambda);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1296);
			match(LAMBDA);
			setState(1297);
			identifierList();
			setState(1298);
			match(COLON);
			setState(1299);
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
	public static class KeyWordsContext extends ParserRuleContext {
		public TerminalNode AS() { return getToken(PythonParser.AS, 0); }
		public TerminalNode DEF() { return getToken(PythonParser.DEF, 0); }
		public TerminalNode EXCEPT() { return getToken(PythonParser.EXCEPT, 0); }
		public TerminalNode INIT() { return getToken(PythonParser.INIT, 0); }
		public TerminalNode NONE() { return getToken(PythonParser.NONE, 0); }
		public TerminalNode PASS() { return getToken(PythonParser.PASS, 0); }
		public TerminalNode RAISE() { return getToken(PythonParser.RAISE, 0); }
		public TerminalNode ABC() { return getToken(PythonParser.ABC, 0); }
		public TerminalNode ENUM() { return getToken(PythonParser.ENUM, 0); }
		public TerminalNode TESTCASE() { return getToken(PythonParser.TESTCASE, 0); }
		public TerminalNode TUPLE() { return getToken(PythonParser.TUPLE, 0); }
		public KeyWordsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_keyWords; }
	}

	public final KeyWordsContext keyWords() throws RecognitionException {
		KeyWordsContext _localctx = new KeyWordsContext(_ctx, getState());
		enterRule(_localctx, 222, RULE_keyWords);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1301);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 4501400604114944L) != 0)) ) {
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
		case 47:
			return assignable_sempred((AssignableContext)_localctx, predIndex);
		case 75:
			return expression_sempred((ExpressionContext)_localctx, predIndex);
		case 91:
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
	private boolean expression_sempred(ExpressionContext _localctx, int predIndex) {
		switch (predIndex) {
		case 1:
			return precpred(_ctx, 8);
		case 2:
			return precpred(_ctx, 7);
		case 3:
			return precpred(_ctx, 6);
		case 4:
			return precpred(_ctx, 5);
		case 5:
			return precpred(_ctx, 4);
		case 6:
			return precpred(_ctx, 3);
		case 7:
			return precpred(_ctx, 1);
		}
		return true;
	}
	private boolean term_sempred(TermContext _localctx, int predIndex) {
		switch (predIndex) {
		case 8:
			return precpred(_ctx, 2);
		case 9:
			return precpred(_ctx, 1);
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u0001\u0083\u0518\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001"+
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
		"Y\u0002Z\u0007Z\u0002[\u0007[\u0002\\\u0007\\\u0002]\u0007]\u0002^\u0007"+
		"^\u0002_\u0007_\u0002`\u0007`\u0002a\u0007a\u0002b\u0007b\u0002c\u0007"+
		"c\u0002d\u0007d\u0002e\u0007e\u0002f\u0007f\u0002g\u0007g\u0002h\u0007"+
		"h\u0002i\u0007i\u0002j\u0007j\u0002k\u0007k\u0002l\u0007l\u0002m\u0007"+
		"m\u0002n\u0007n\u0002o\u0007o\u0001\u0000\u0005\u0000\u00e2\b\u0000\n"+
		"\u0000\f\u0000\u00e5\t\u0000\u0001\u0000\u0003\u0000\u00e8\b\u0000\u0001"+
		"\u0000\u0005\u0000\u00eb\b\u0000\n\u0000\f\u0000\u00ee\t\u0000\u0001\u0000"+
		"\u0001\u0000\u0001\u0001\u0004\u0001\u00f3\b\u0001\u000b\u0001\f\u0001"+
		"\u00f4\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0003\u0002\u0100\b\u0002\u0001"+
		"\u0003\u0003\u0003\u0103\b\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001"+
		"\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0005"+
		"\u0003\u010e\b\u0003\n\u0003\f\u0003\u0111\t\u0003\u0001\u0003\u0001\u0003"+
		"\u0003\u0003\u0115\b\u0003\u0001\u0003\u0001\u0003\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0004\u0001\u0005\u0003\u0005\u011e\b\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0003\u0005\u0124\b\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0003\u0005\u012b\b\u0005"+
		"\u0001\u0005\u0001\u0005\u0005\u0005\u012f\b\u0005\n\u0005\f\u0005\u0132"+
		"\t\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0003\u0005\u0137\b\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0006\u0003\u0006\u013c\b\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0003\u0006"+
		"\u0150\b\u0006\u0001\u0006\u0001\u0006\u0005\u0006\u0154\b\u0006\n\u0006"+
		"\f\u0006\u0157\t\u0006\u0001\u0006\u0001\u0006\u0003\u0006\u015b\b\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0007\u0001\u0007\u0001\u0007\u0003\u0007"+
		"\u0162\b\u0007\u0001\b\u0003\b\u0165\b\b\u0001\b\u0001\b\u0001\b\u0001"+
		"\b\u0003\b\u016b\b\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0003\b\u0172"+
		"\b\b\u0001\b\u0001\b\u0005\b\u0176\b\b\n\b\f\b\u0179\t\b\u0001\b\u0001"+
		"\b\u0003\b\u017d\b\b\u0001\b\u0001\b\u0001\t\u0003\t\u0182\b\t\u0001\t"+
		"\u0001\t\u0001\t\u0001\t\u0003\t\u0188\b\t\u0001\t\u0001\t\u0001\n\u0003"+
		"\n\u018d\b\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0003"+
		"\n\u0196\b\n\u0001\n\u0001\n\u0005\n\u019a\b\n\n\n\f\n\u019d\t\n\u0001"+
		"\n\u0001\n\u0003\n\u01a1\b\n\u0001\n\u0001\n\u0001\u000b\u0003\u000b\u01a6"+
		"\b\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001"+
		"\u000b\u0003\u000b\u01ae\b\u000b\u0001\u000b\u0001\u000b\u0003\u000b\u01b2"+
		"\b\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0005\u000b\u01b7\b\u000b"+
		"\n\u000b\f\u000b\u01ba\t\u000b\u0001\u000b\u0001\u000b\u0003\u000b\u01be"+
		"\b\u000b\u0001\u000b\u0001\u000b\u0001\f\u0001\f\u0001\f\u0001\f\u0003"+
		"\f\u01c6\b\f\u0001\r\u0003\r\u01c9\b\r\u0001\r\u0001\r\u0001\r\u0001\r"+
		"\u0001\r\u0003\r\u01d0\b\r\u0001\r\u0001\r\u0001\r\u0001\r\u0003\r\u01d6"+
		"\b\r\u0001\r\u0001\r\u0005\r\u01da\b\r\n\r\f\r\u01dd\t\r\u0001\r\u0001"+
		"\r\u0003\r\u01e1\b\r\u0001\r\u0001\r\u0001\u000e\u0001\u000e\u0001\u000e"+
		"\u0001\u000e\u0001\u000e\u0001\u000e\u0003\u000e\u01eb\b\u000e\u0001\u000f"+
		"\u0003\u000f\u01ee\b\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u0010"+
		"\u0001\u0010\u0001\u0011\u0004\u0011\u01f6\b\u0011\u000b\u0011\f\u0011"+
		"\u01f7\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001"+
		"\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001"+
		"\u0012\u0001\u0012\u0003\u0012\u0207\b\u0012\u0001\u0013\u0001\u0013\u0001"+
		"\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001"+
		"\u0013\u0003\u0013\u0212\b\u0013\u0001\u0014\u0003\u0014\u0215\b\u0014"+
		"\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014"+
		"\u0001\u0015\u0003\u0015\u021e\b\u0015\u0001\u0015\u0001\u0015\u0001\u0015"+
		"\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0016\u0003\u0016\u0227\b\u0016"+
		"\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0003\u0016\u022d\b\u0016"+
		"\u0001\u0016\u0001\u0016\u0001\u0016\u0005\u0016\u0232\b\u0016\n\u0016"+
		"\f\u0016\u0235\t\u0016\u0001\u0016\u0003\u0016\u0238\b\u0016\u0001\u0016"+
		"\u0001\u0016\u0003\u0016\u023c\b\u0016\u0001\u0016\u0001\u0016\u0001\u0017"+
		"\u0005\u0017\u0241\b\u0017\n\u0017\f\u0017\u0244\t\u0017\u0001\u0018\u0003"+
		"\u0018\u0247\b\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0003"+
		"\u0018\u024d\b\u0018\u0001\u0018\u0001\u0018\u0005\u0018\u0251\b\u0018"+
		"\n\u0018\f\u0018\u0254\t\u0018\u0001\u0018\u0003\u0018\u0257\b\u0018\u0001"+
		"\u0019\u0003\u0019\u025a\b\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0003"+
		"\u0019\u025f\b\u0019\u0001\u0019\u0001\u0019\u0005\u0019\u0263\b\u0019"+
		"\n\u0019\f\u0019\u0266\t\u0019\u0001\u0019\u0003\u0019\u0269\b\u0019\u0001"+
		"\u001a\u0003\u001a\u026c\b\u001a\u0001\u001a\u0001\u001a\u0001\u001a\u0001"+
		"\u001a\u0003\u001a\u0272\b\u001a\u0001\u001a\u0001\u001a\u0005\u001a\u0276"+
		"\b\u001a\n\u001a\f\u001a\u0279\t\u001a\u0001\u001a\u0001\u001a\u0003\u001a"+
		"\u027d\b\u001a\u0001\u001a\u0001\u001a\u0001\u001b\u0003\u001b\u0282\b"+
		"\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001"+
		"\u001b\u0003\u001b\u028a\b\u001b\u0001\u001b\u0001\u001b\u0005\u001b\u028e"+
		"\b\u001b\n\u001b\f\u001b\u0291\t\u001b\u0001\u001b\u0001\u001b\u0003\u001b"+
		"\u0295\b\u001b\u0001\u001b\u0001\u001b\u0001\u001c\u0003\u001c\u029a\b"+
		"\u001c\u0001\u001c\u0001\u001c\u0003\u001c\u029e\b\u001c\u0001\u001c\u0001"+
		"\u001c\u0001\u001d\u0003\u001d\u02a3\b\u001d\u0001\u001d\u0001\u001d\u0001"+
		"\u001d\u0003\u001d\u02a8\b\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0004"+
		"\u001d\u02ad\b\u001d\u000b\u001d\f\u001d\u02ae\u0001\u001d\u0001\u001d"+
		"\u0003\u001d\u02b3\b\u001d\u0001\u001d\u0001\u001d\u0001\u001e\u0005\u001e"+
		"\u02b8\b\u001e\n\u001e\f\u001e\u02bb\t\u001e\u0001\u001f\u0003\u001f\u02be"+
		"\b\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0001"+
		"\u001f\u0003\u001f\u02c6\b\u001f\u0001\u001f\u0001\u001f\u0005\u001f\u02ca"+
		"\b\u001f\n\u001f\f\u001f\u02cd\t\u001f\u0001\u001f\u0003\u001f\u02d0\b"+
		"\u001f\u0001 \u0003 \u02d3\b \u0001 \u0001 \u0001 \u0001 \u0001 \u0001"+
		" \u0003 \u02db\b \u0001 \u0001 \u0001!\u0001!\u0001!\u0003!\u02e2\b!\u0001"+
		"\"\u0003\"\u02e5\b\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001"+
		"\"\u0001\"\u0001\"\u0003\"\u02f0\b\"\u0001\"\u0001\"\u0001#\u0001#\u0001"+
		"#\u0003#\u02f7\b#\u0001#\u0001#\u0001$\u0004$\u02fc\b$\u000b$\f$\u02fd"+
		"\u0001%\u0001%\u0001%\u0001%\u0001%\u0003%\u0305\b%\u0001&\u0003&\u0308"+
		"\b&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0003"+
		"&\u0313\b&\u0001&\u0003&\u0316\b&\u0001&\u0001&\u0005&\u031a\b&\n&\f&"+
		"\u031d\t&\u0001&\u0001&\u0001&\u0001\'\u0003\'\u0323\b\'\u0001\'\u0001"+
		"\'\u0001\'\u0001\'\u0001\'\u0003\'\u032a\b\'\u0001\'\u0003\'\u032d\b\'"+
		"\u0001\'\u0003\'\u0330\b\'\u0001\'\u0001\'\u0001(\u0003(\u0335\b(\u0001"+
		"(\u0001(\u0001(\u0001(\u0001(\u0001(\u0001(\u0001(\u0001(\u0003(\u0340"+
		"\b(\u0001(\u0001(\u0005(\u0344\b(\n(\f(\u0347\t(\u0001(\u0001(\u0001("+
		"\u0003(\u034c\b(\u0001(\u0001(\u0001)\u0003)\u0351\b)\u0001)\u0001)\u0001"+
		")\u0001)\u0001)\u0001)\u0001)\u0001)\u0001)\u0003)\u035c\b)\u0001)\u0001"+
		")\u0005)\u0360\b)\n)\f)\u0363\t)\u0001)\u0001)\u0003)\u0367\b)\u0001)"+
		"\u0001)\u0001*\u0003*\u036c\b*\u0001*\u0001*\u0001*\u0001*\u0001*\u0001"+
		"*\u0001*\u0001*\u0001*\u0001*\u0001*\u0001*\u0001*\u0003*\u037b\b*\u0001"+
		"*\u0001*\u0001+\u0003+\u0380\b+\u0001+\u0001+\u0001+\u0001+\u0001+\u0001"+
		"+\u0001+\u0001+\u0001+\u0001+\u0001+\u0003+\u038d\b+\u0001+\u0001+\u0001"+
		"+\u0003+\u0392\b+\u0001+\u0001+\u0001,\u0001,\u0001-\u0001-\u0001.\u0001"+
		".\u0001/\u0001/\u0001/\u0001/\u0001/\u0003/\u03a1\b/\u0001/\u0001/\u0005"+
		"/\u03a5\b/\n/\f/\u03a8\t/\u00010\u00010\u00011\u00011\u00012\u00012\u0001"+
		"3\u00013\u00013\u00013\u00013\u00013\u00013\u00033\u03b7\b3\u00014\u0001"+
		"4\u00014\u00014\u00034\u03bd\b4\u00015\u00015\u00015\u00055\u03c2\b5\n"+
		"5\f5\u03c5\t5\u00016\u00016\u00036\u03c9\b6\u00017\u00017\u00017\u0005"+
		"7\u03ce\b7\n7\f7\u03d1\t7\u00018\u00018\u00018\u00018\u00018\u00038\u03d8"+
		"\b8\u00019\u00019\u00019\u00059\u03dd\b9\n9\f9\u03e0\t9\u0001:\u0001:"+
		"\u0001:\u0005:\u03e5\b:\n:\f:\u03e8\t:\u0001;\u0003;\u03eb\b;\u0001;\u0001"+
		";\u0001;\u0001;\u0001;\u0001<\u0001<\u0001=\u0001=\u0001=\u0001=\u0003"+
		"=\u03f8\b=\u0001>\u0001>\u0001?\u0001?\u0001@\u0001@\u0001@\u0001@\u0001"+
		"@\u0001@\u0003@\u0404\b@\u0001A\u0001A\u0003A\u0408\bA\u0001B\u0001B\u0001"+
		"B\u0003B\u040d\bB\u0001C\u0001C\u0001D\u0001D\u0001E\u0001E\u0005E\u0415"+
		"\bE\nE\fE\u0418\tE\u0001E\u0001E\u0001F\u0001F\u0003F\u041e\bF\u0001G"+
		"\u0004G\u0421\bG\u000bG\fG\u0422\u0001H\u0001H\u0001H\u0001H\u0001I\u0001"+
		"I\u0001I\u0001I\u0001J\u0001J\u0001J\u0001J\u0001K\u0001K\u0001K\u0001"+
		"K\u0003K\u0435\bK\u0001K\u0001K\u0001K\u0001K\u0001K\u0001K\u0001K\u0001"+
		"K\u0003K\u043f\bK\u0001K\u0001K\u0001K\u0001K\u0001K\u0003K\u0446\bK\u0001"+
		"K\u0001K\u0001K\u0001K\u0001K\u0001K\u0001K\u0001K\u0001K\u0003K\u0451"+
		"\bK\u0001K\u0001K\u0001K\u0001K\u0001K\u0001K\u0001K\u0001K\u0001K\u0001"+
		"K\u0001K\u0001K\u0001K\u0001K\u0001K\u0005K\u0462\bK\nK\fK\u0465\tK\u0001"+
		"K\u0001K\u0001K\u0005K\u046a\bK\nK\fK\u046d\tK\u0001L\u0001L\u0001M\u0001"+
		"M\u0001N\u0001N\u0001O\u0001O\u0001P\u0001P\u0001Q\u0001Q\u0001R\u0001"+
		"R\u0001S\u0001S\u0001T\u0001T\u0001U\u0001U\u0001V\u0001V\u0001W\u0001"+
		"W\u0001X\u0001X\u0001Y\u0001Y\u0001Z\u0001Z\u0003Z\u048d\bZ\u0001[\u0001"+
		"[\u0001[\u0001[\u0001[\u0001[\u0001[\u0001[\u0001[\u0001[\u0003[\u0499"+
		"\b[\u0001[\u0001[\u0001[\u0001[\u0001[\u0005[\u04a0\b[\n[\f[\u04a3\t["+
		"\u0001\\\u0001\\\u0003\\\u04a7\b\\\u0001]\u0001]\u0001^\u0001^\u0001^"+
		"\u0001^\u0001_\u0001_\u0003_\u04b1\b_\u0001`\u0001`\u0001`\u0001a\u0001"+
		"a\u0001a\u0001b\u0001b\u0001b\u0001b\u0001c\u0001c\u0001c\u0001c\u0001"+
		"d\u0001d\u0001d\u0001d\u0001e\u0001e\u0001e\u0001e\u0001f\u0001f\u0001"+
		"f\u0005f\u04cc\bf\nf\ff\u04cf\tf\u0001g\u0001g\u0001g\u0001g\u0001h\u0001"+
		"h\u0001h\u0003h\u04d8\bh\u0001h\u0001h\u0001i\u0001i\u0001i\u0003i\u04df"+
		"\bi\u0001i\u0001i\u0001j\u0001j\u0003j\u04e5\bj\u0001j\u0001j\u0001j\u0001"+
		"k\u0001k\u0001k\u0001k\u0001k\u0005k\u04ef\bk\nk\fk\u04f2\tk\u0001k\u0001"+
		"k\u0001l\u0001l\u0001l\u0001l\u0001l\u0001l\u0005l\u04fc\bl\nl\fl\u04ff"+
		"\tl\u0001l\u0001l\u0001l\u0001l\u0001l\u0001m\u0001m\u0001m\u0001m\u0001"+
		"m\u0004m\u050b\bm\u000bm\fm\u050c\u0001m\u0001m\u0001n\u0001n\u0001n\u0001"+
		"n\u0001n\u0001o\u0001o\u0001o\u0000\u0003^\u0096\u00b6p\u0000\u0002\u0004"+
		"\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018\u001a\u001c\u001e \""+
		"$&(*,.02468:<>@BDFHJLNPRTVXZ\\^`bdfhjlnprtvxz|~\u0080\u0082\u0084\u0086"+
		"\u0088\u008a\u008c\u008e\u0090\u0092\u0094\u0096\u0098\u009a\u009c\u009e"+
		"\u00a0\u00a2\u00a4\u00a6\u00a8\u00aa\u00ac\u00ae\u00b0\u00b2\u00b4\u00b6"+
		"\u00b8\u00ba\u00bc\u00be\u00c0\u00c2\u00c4\u00c6\u00c8\u00ca\u00cc\u00ce"+
		"\u00d0\u00d2\u00d4\u00d6\u00d8\u00da\u00dc\u00de\u0000\u0003\u0002\u0000"+
		"__aa\u0001\u0000ab\u0001\u0000)3\u057e\u0000\u00e3\u0001\u0000\u0000\u0000"+
		"\u0002\u00f2\u0001\u0000\u0000\u0000\u0004\u00ff\u0001\u0000\u0000\u0000"+
		"\u0006\u0102\u0001\u0000\u0000\u0000\b\u0118\u0001\u0000\u0000\u0000\n"+
		"\u011d\u0001\u0000\u0000\u0000\f\u013b\u0001\u0000\u0000\u0000\u000e\u0161"+
		"\u0001\u0000\u0000\u0000\u0010\u0164\u0001\u0000\u0000\u0000\u0012\u0181"+
		"\u0001\u0000\u0000\u0000\u0014\u018c\u0001\u0000\u0000\u0000\u0016\u01a5"+
		"\u0001\u0000\u0000\u0000\u0018\u01c5\u0001\u0000\u0000\u0000\u001a\u01c8"+
		"\u0001\u0000\u0000\u0000\u001c\u01ea\u0001\u0000\u0000\u0000\u001e\u01ed"+
		"\u0001\u0000\u0000\u0000 \u01f2\u0001\u0000\u0000\u0000\"\u01f5\u0001"+
		"\u0000\u0000\u0000$\u0206\u0001\u0000\u0000\u0000&\u0211\u0001\u0000\u0000"+
		"\u0000(\u0214\u0001\u0000\u0000\u0000*\u021d\u0001\u0000\u0000\u0000,"+
		"\u0226\u0001\u0000\u0000\u0000.\u0242\u0001\u0000\u0000\u00000\u0246\u0001"+
		"\u0000\u0000\u00002\u0259\u0001\u0000\u0000\u00004\u026b\u0001\u0000\u0000"+
		"\u00006\u0281\u0001\u0000\u0000\u00008\u0299\u0001\u0000\u0000\u0000:"+
		"\u02a2\u0001\u0000\u0000\u0000<\u02b9\u0001\u0000\u0000\u0000>\u02bd\u0001"+
		"\u0000\u0000\u0000@\u02d2\u0001\u0000\u0000\u0000B\u02e1\u0001\u0000\u0000"+
		"\u0000D\u02e4\u0001\u0000\u0000\u0000F\u02f3\u0001\u0000\u0000\u0000H"+
		"\u02fb\u0001\u0000\u0000\u0000J\u0304\u0001\u0000\u0000\u0000L\u0307\u0001"+
		"\u0000\u0000\u0000N\u0322\u0001\u0000\u0000\u0000P\u0334\u0001\u0000\u0000"+
		"\u0000R\u0350\u0001\u0000\u0000\u0000T\u036b\u0001\u0000\u0000\u0000V"+
		"\u037f\u0001\u0000\u0000\u0000X\u0395\u0001\u0000\u0000\u0000Z\u0397\u0001"+
		"\u0000\u0000\u0000\\\u0399\u0001\u0000\u0000\u0000^\u03a0\u0001\u0000"+
		"\u0000\u0000`\u03a9\u0001\u0000\u0000\u0000b\u03ab\u0001\u0000\u0000\u0000"+
		"d\u03ad\u0001\u0000\u0000\u0000f\u03b6\u0001\u0000\u0000\u0000h\u03bc"+
		"\u0001\u0000\u0000\u0000j\u03be\u0001\u0000\u0000\u0000l\u03c8\u0001\u0000"+
		"\u0000\u0000n\u03ca\u0001\u0000\u0000\u0000p\u03d2\u0001\u0000\u0000\u0000"+
		"r\u03d9\u0001\u0000\u0000\u0000t\u03e1\u0001\u0000\u0000\u0000v\u03ea"+
		"\u0001\u0000\u0000\u0000x\u03f1\u0001\u0000\u0000\u0000z\u03f7\u0001\u0000"+
		"\u0000\u0000|\u03f9\u0001\u0000\u0000\u0000~\u03fb\u0001\u0000\u0000\u0000"+
		"\u0080\u0403\u0001\u0000\u0000\u0000\u0082\u0407\u0001\u0000\u0000\u0000"+
		"\u0084\u040c\u0001\u0000\u0000\u0000\u0086\u040e\u0001\u0000\u0000\u0000"+
		"\u0088\u0410\u0001\u0000\u0000\u0000\u008a\u0412\u0001\u0000\u0000\u0000"+
		"\u008c\u041d\u0001\u0000\u0000\u0000\u008e\u0420\u0001\u0000\u0000\u0000"+
		"\u0090\u0424\u0001\u0000\u0000\u0000\u0092\u0428\u0001\u0000\u0000\u0000"+
		"\u0094\u042c\u0001\u0000\u0000\u0000\u0096\u0434\u0001\u0000\u0000\u0000"+
		"\u0098\u046e\u0001\u0000\u0000\u0000\u009a\u0470\u0001\u0000\u0000\u0000"+
		"\u009c\u0472\u0001\u0000\u0000\u0000\u009e\u0474\u0001\u0000\u0000\u0000"+
		"\u00a0\u0476\u0001\u0000\u0000\u0000\u00a2\u0478\u0001\u0000\u0000\u0000"+
		"\u00a4\u047a\u0001\u0000\u0000\u0000\u00a6\u047c\u0001\u0000\u0000\u0000"+
		"\u00a8\u047e\u0001\u0000\u0000\u0000\u00aa\u0480\u0001\u0000\u0000\u0000"+
		"\u00ac\u0482\u0001\u0000\u0000\u0000\u00ae\u0484\u0001\u0000\u0000\u0000"+
		"\u00b0\u0486\u0001\u0000\u0000\u0000\u00b2\u0488\u0001\u0000\u0000\u0000"+
		"\u00b4\u048c\u0001\u0000\u0000\u0000\u00b6\u0498\u0001\u0000\u0000\u0000"+
		"\u00b8\u04a6\u0001\u0000\u0000\u0000\u00ba\u04a8\u0001\u0000\u0000\u0000"+
		"\u00bc\u04aa\u0001\u0000\u0000\u0000\u00be\u04b0\u0001\u0000\u0000\u0000"+
		"\u00c0\u04b2\u0001\u0000\u0000\u0000\u00c2\u04b5\u0001\u0000\u0000\u0000"+
		"\u00c4\u04b8\u0001\u0000\u0000\u0000\u00c6\u04bc\u0001\u0000\u0000\u0000"+
		"\u00c8\u04c0\u0001\u0000\u0000\u0000\u00ca\u04c4\u0001\u0000\u0000\u0000"+
		"\u00cc\u04c8\u0001\u0000\u0000\u0000\u00ce\u04d0\u0001\u0000\u0000\u0000"+
		"\u00d0\u04d4\u0001\u0000\u0000\u0000\u00d2\u04db\u0001\u0000\u0000\u0000"+
		"\u00d4\u04e4\u0001\u0000\u0000\u0000\u00d6\u04e9\u0001\u0000\u0000\u0000"+
		"\u00d8\u04f5\u0001\u0000\u0000\u0000\u00da\u0505\u0001\u0000\u0000\u0000"+
		"\u00dc\u0510\u0001\u0000\u0000\u0000\u00de\u0515\u0001\u0000\u0000\u0000"+
		"\u00e0\u00e2\u0003\u0004\u0002\u0000\u00e1\u00e0\u0001\u0000\u0000\u0000"+
		"\u00e2\u00e5\u0001\u0000\u0000\u0000\u00e3\u00e1\u0001\u0000\u0000\u0000"+
		"\u00e3\u00e4\u0001\u0000\u0000\u0000\u00e4\u00e7\u0001\u0000\u0000\u0000"+
		"\u00e5\u00e3\u0001\u0000\u0000\u0000\u00e6\u00e8\u0003\b\u0004\u0000\u00e7"+
		"\u00e6\u0001\u0000\u0000\u0000\u00e7\u00e8\u0001\u0000\u0000\u0000\u00e8"+
		"\u00ec\u0001\u0000\u0000\u0000\u00e9\u00eb\u0005^\u0000\u0000\u00ea\u00e9"+
		"\u0001\u0000\u0000\u0000\u00eb\u00ee\u0001\u0000\u0000\u0000\u00ec\u00ea"+
		"\u0001\u0000\u0000\u0000\u00ec\u00ed\u0001\u0000\u0000\u0000\u00ed\u00ef"+
		"\u0001\u0000\u0000\u0000\u00ee\u00ec\u0001\u0000\u0000\u0000\u00ef\u00f0"+
		"\u0005\u0000\u0000\u0001\u00f0\u0001\u0001\u0000\u0000\u0000\u00f1\u00f3"+
		"\u0003\u0004\u0002\u0000\u00f2\u00f1\u0001\u0000\u0000\u0000\u00f3\u00f4"+
		"\u0001\u0000\u0000\u0000\u00f4\u00f2\u0001\u0000\u0000\u0000\u00f4\u00f5"+
		"\u0001\u0000\u0000\u0000\u00f5\u0003\u0001\u0000\u0000\u0000\u00f6\u0100"+
		"\u0003\u0006\u0003\u0000\u00f7\u0100\u0003\n\u0005\u0000\u00f8\u0100\u0003"+
		"\f\u0006\u0000\u00f9\u0100\u0003\u0010\b\u0000\u00fa\u0100\u0003\u0012"+
		"\t\u0000\u00fb\u0100\u0003\u0014\n\u0000\u00fc\u0100\u0003\u0016\u000b"+
		"\u0000\u00fd\u0100\u0003\u001a\r\u0000\u00fe\u0100\u0003\u001e\u000f\u0000"+
		"\u00ff\u00f6\u0001\u0000\u0000\u0000\u00ff\u00f7\u0001\u0000\u0000\u0000"+
		"\u00ff\u00f8\u0001\u0000\u0000\u0000\u00ff\u00f9\u0001\u0000\u0000\u0000"+
		"\u00ff\u00fa\u0001\u0000\u0000\u0000\u00ff\u00fb\u0001\u0000\u0000\u0000"+
		"\u00ff\u00fc\u0001\u0000\u0000\u0000\u00ff\u00fd\u0001\u0000\u0000\u0000"+
		"\u00ff\u00fe\u0001\u0000\u0000\u0000\u0100\u0005\u0001\u0000\u0000\u0000"+
		"\u0101\u0103\u0005m\u0000\u0000\u0102\u0101\u0001\u0000\u0000\u0000\u0102"+
		"\u0103\u0001\u0000\u0000\u0000\u0103\u0104\u0001\u0000\u0000\u0000\u0104"+
		"\u0105\u0005*\u0000\u0000\u0105\u0106\u0005\b\u0000\u0000\u0106\u0107"+
		"\u0005O\u0000\u0000\u0107\u0108\u0005P\u0000\u0000\u0108\u0109\u0005E"+
		"\u0000\u0000\u0109\u010a\u0005-\u0000\u0000\u010a\u010b\u0005S\u0000\u0000"+
		"\u010b\u010f\u0005^\u0000\u0000\u010c\u010e\u0003&\u0013\u0000\u010d\u010c"+
		"\u0001\u0000\u0000\u0000\u010e\u0111\u0001\u0000\u0000\u0000\u010f\u010d"+
		"\u0001\u0000\u0000\u0000\u010f\u0110\u0001\u0000\u0000\u0000\u0110\u0112"+
		"\u0001\u0000\u0000\u0000\u0111\u010f\u0001\u0000\u0000\u0000\u0112\u0114"+
		"\u0005o\u0000\u0000\u0113\u0115\u0005n\u0000\u0000\u0114\u0113\u0001\u0000"+
		"\u0000\u0000\u0114\u0115\u0001\u0000\u0000\u0000\u0115\u0116\u0001\u0000"+
		"\u0000\u0000\u0116\u0117\u0005^\u0000\u0000\u0117\u0007\u0001\u0000\u0000"+
		"\u0000\u0118\u0119\u0005\b\u0000\u0000\u0119\u011a\u0005O\u0000\u0000"+
		"\u011a\u011b\u0005P\u0000\u0000\u011b\t\u0001\u0000\u0000\u0000\u011c"+
		"\u011e\u0005m\u0000\u0000\u011d\u011c\u0001\u0000\u0000\u0000\u011d\u011e"+
		"\u0001\u0000\u0000\u0000\u011e\u011f\u0001\u0000\u0000\u0000\u011f\u0120"+
		"\u0005*\u0000\u0000\u0120\u0121\u0003`0\u0000\u0121\u0123\u0005O\u0000"+
		"\u0000\u0122\u0124\u0003n7\u0000\u0123\u0122\u0001\u0000\u0000\u0000\u0123"+
		"\u0124\u0001\u0000\u0000\u0000\u0124\u0125\u0001\u0000\u0000\u0000\u0125"+
		"\u0126\u0005P\u0000\u0000\u0126\u0127\u0005E\u0000\u0000\u0127\u0128\u0003"+
		"z=\u0000\u0128\u012a\u0005S\u0000\u0000\u0129\u012b\u0003 \u0010\u0000"+
		"\u012a\u0129\u0001\u0000\u0000\u0000\u012a\u012b\u0001\u0000\u0000\u0000"+
		"\u012b\u012c\u0001\u0000\u0000\u0000\u012c\u0130\u0005^\u0000\u0000\u012d"+
		"\u012f\u0003&\u0013\u0000\u012e\u012d\u0001\u0000\u0000\u0000\u012f\u0132"+
		"\u0001\u0000\u0000\u0000\u0130\u012e\u0001\u0000\u0000\u0000\u0130\u0131"+
		"\u0001\u0000\u0000\u0000\u0131\u0133\u0001\u0000\u0000\u0000\u0132\u0130"+
		"\u0001\u0000\u0000\u0000\u0133\u0134\u0003F#\u0000\u0134\u0136\u0005p"+
		"\u0000\u0000\u0135\u0137\u0005n\u0000\u0000\u0136\u0135\u0001\u0000\u0000"+
		"\u0000\u0136\u0137\u0001\u0000\u0000\u0000\u0137\u0138\u0001\u0000\u0000"+
		"\u0000\u0138\u0139\u0005^\u0000\u0000\u0139\u000b\u0001\u0000\u0000\u0000"+
		"\u013a\u013c\u0005m\u0000\u0000\u013b\u013a\u0001\u0000\u0000\u0000\u013b"+
		"\u013c\u0001\u0000\u0000\u0000\u013c\u013d\u0001\u0000\u0000\u0000\u013d"+
		"\u013e\u0005\u0001\u0000\u0000\u013e\u013f\u0003d2\u0000\u013f\u0140\u0005"+
		"O\u0000\u0000\u0140\u0141\u00052\u0000\u0000\u0141\u0142\u0005P\u0000"+
		"\u0000\u0142\u0143\u0005S\u0000\u0000\u0143\u0144\u0005^\u0000\u0000\u0144"+
		"\u0145\u0005*\u0000\u0000\u0145\u0146\u0003b1\u0000\u0146\u0147\u0005"+
		"O\u0000\u0000\u0147\u0148\u0005I\u0000\u0000\u0148\u0149\u0005S\u0000"+
		"\u0000\u0149\u014a\u0003d2\u0000\u014a\u014b\u0005P\u0000\u0000\u014b"+
		"\u014c\u0005E\u0000\u0000\u014c\u014d\u0005-\u0000\u0000\u014d\u014f\u0005"+
		"S\u0000\u0000\u014e\u0150\u0003 \u0010\u0000\u014f\u014e\u0001\u0000\u0000"+
		"\u0000\u014f\u0150\u0001\u0000\u0000\u0000\u0150\u0151\u0001\u0000\u0000"+
		"\u0000\u0151\u0155\u0005^\u0000\u0000\u0152\u0154\u0003\u000e\u0007\u0000"+
		"\u0153\u0152\u0001\u0000\u0000\u0000\u0154\u0157\u0001\u0000\u0000\u0000"+
		"\u0155\u0153\u0001\u0000\u0000\u0000\u0155\u0156\u0001\u0000\u0000\u0000"+
		"\u0156\u0158\u0001\u0000\u0000\u0000\u0157\u0155\u0001\u0000\u0000\u0000"+
		"\u0158\u015a\u0005q\u0000\u0000\u0159\u015b\u0005n\u0000\u0000\u015a\u0159"+
		"\u0001\u0000\u0000\u0000\u015a\u015b\u0001\u0000\u0000\u0000\u015b\u015c"+
		"\u0001\u0000\u0000\u0000\u015c\u015d\u0005^\u0000\u0000\u015d\r\u0001"+
		"\u0000\u0000\u0000\u015e\u0162\u0003D\"\u0000\u015f\u0162\u0003(\u0014"+
		"\u0000\u0160\u0162\u0003\u001e\u000f\u0000\u0161\u015e\u0001\u0000\u0000"+
		"\u0000\u0161\u015f\u0001\u0000\u0000\u0000\u0161\u0160\u0001\u0000\u0000"+
		"\u0000\u0162\u000f\u0001\u0000\u0000\u0000\u0163\u0165\u0005m\u0000\u0000"+
		"\u0164\u0163\u0001\u0000\u0000\u0000\u0164\u0165\u0001\u0000\u0000\u0000"+
		"\u0165\u0166\u0001\u0000\u0000\u0000\u0166\u0167\u0005*\u0000\u0000\u0167"+
		"\u0168\u0003`0\u0000\u0168\u016a\u0005O\u0000\u0000\u0169\u016b\u0003"+
		"n7\u0000\u016a\u0169\u0001\u0000\u0000\u0000\u016a\u016b\u0001\u0000\u0000"+
		"\u0000\u016b\u016c\u0001\u0000\u0000\u0000\u016c\u016d\u0005P\u0000\u0000"+
		"\u016d\u016e\u0005E\u0000\u0000\u016e\u016f\u0005-\u0000\u0000\u016f\u0171"+
		"\u0005S\u0000\u0000\u0170\u0172\u0003 \u0010\u0000\u0171\u0170\u0001\u0000"+
		"\u0000\u0000\u0171\u0172\u0001\u0000\u0000\u0000\u0172\u0173\u0001\u0000"+
		"\u0000\u0000\u0173\u0177\u0005^\u0000\u0000\u0174\u0176\u0003&\u0013\u0000"+
		"\u0175\u0174\u0001\u0000\u0000\u0000\u0176\u0179\u0001\u0000\u0000\u0000"+
		"\u0177\u0175\u0001\u0000\u0000\u0000\u0177\u0178\u0001\u0000\u0000\u0000"+
		"\u0178\u017a\u0001\u0000\u0000\u0000\u0179\u0177\u0001\u0000\u0000\u0000"+
		"\u017a\u017c\u0005r\u0000\u0000\u017b\u017d\u0005n\u0000\u0000\u017c\u017b"+
		"\u0001\u0000\u0000\u0000\u017c\u017d\u0001\u0000\u0000\u0000\u017d\u017e"+
		"\u0001\u0000\u0000\u0000\u017e\u017f\u0005^\u0000\u0000\u017f\u0011\u0001"+
		"\u0000\u0000\u0000\u0180\u0182\u0005l\u0000\u0000\u0181\u0180\u0001\u0000"+
		"\u0000\u0000\u0181\u0182\u0001\u0000\u0000\u0000\u0182\u0183\u0001\u0000"+
		"\u0000\u0000\u0183\u0184\u0003Z-\u0000\u0184\u0185\u0005J\u0000\u0000"+
		"\u0185\u0187\u0003h4\u0000\u0186\u0188\u0003 \u0010\u0000\u0187\u0186"+
		"\u0001\u0000\u0000\u0000\u0187\u0188\u0001\u0000\u0000\u0000\u0188\u0189"+
		"\u0001\u0000\u0000\u0000\u0189\u018a\u0005^\u0000\u0000\u018a\u0013\u0001"+
		"\u0000\u0000\u0000\u018b\u018d\u0005m\u0000\u0000\u018c\u018b\u0001\u0000"+
		"\u0000\u0000\u018c\u018d\u0001\u0000\u0000\u0000\u018d\u018e\u0001\u0000"+
		"\u0000\u0000\u018e\u018f\u0005\u0001\u0000\u0000\u018f\u0190\u0003f3\u0000"+
		"\u0190\u0191\u0005O\u0000\u0000\u0191\u0192\u00051\u0000\u0000\u0192\u0193"+
		"\u0005P\u0000\u0000\u0193\u0195\u0005S\u0000\u0000\u0194\u0196\u0003 "+
		"\u0010\u0000\u0195\u0194\u0001\u0000\u0000\u0000\u0195\u0196\u0001\u0000"+
		"\u0000\u0000\u0196\u0197\u0001\u0000\u0000\u0000\u0197\u019b\u0005^\u0000"+
		"\u0000\u0198\u019a\u0003v;\u0000\u0199\u0198\u0001\u0000\u0000\u0000\u019a"+
		"\u019d\u0001\u0000\u0000\u0000\u019b\u0199\u0001\u0000\u0000\u0000\u019b"+
		"\u019c\u0001\u0000\u0000\u0000\u019c\u019e\u0001\u0000\u0000\u0000\u019d"+
		"\u019b\u0001\u0000\u0000\u0000\u019e\u01a0\u0005s\u0000\u0000\u019f\u01a1"+
		"\u0005n\u0000\u0000\u01a0\u019f\u0001\u0000\u0000\u0000\u01a0\u01a1\u0001"+
		"\u0000\u0000\u0000\u01a1\u01a2\u0001\u0000\u0000\u0000\u01a2\u01a3\u0005"+
		"^\u0000\u0000\u01a3\u0015\u0001\u0000\u0000\u0000\u01a4\u01a6\u0005m\u0000"+
		"\u0000\u01a5\u01a4\u0001\u0000\u0000\u0000\u01a5\u01a6\u0001\u0000\u0000"+
		"\u0000\u01a6\u01a7\u0001\u0000\u0000\u0000\u01a7\u01a8\u0005\u0001\u0000"+
		"\u0000\u01a8\u01ad\u0003f3\u0000\u01a9\u01aa\u0005O\u0000\u0000\u01aa"+
		"\u01ab\u0003f3\u0000\u01ab\u01ac\u0005P\u0000\u0000\u01ac\u01ae\u0001"+
		"\u0000\u0000\u0000\u01ad\u01a9\u0001\u0000\u0000\u0000\u01ad\u01ae\u0001"+
		"\u0000\u0000\u0000\u01ae\u01af\u0001\u0000\u0000\u0000\u01af\u01b1\u0005"+
		"S\u0000\u0000\u01b0\u01b2\u0003 \u0010\u0000\u01b1\u01b0\u0001\u0000\u0000"+
		"\u0000\u01b1\u01b2\u0001\u0000\u0000\u0000\u01b2\u01b3\u0001\u0000\u0000"+
		"\u0000\u01b3\u01b4\u0005^\u0000\u0000\u01b4\u01b8\u0003L&\u0000\u01b5"+
		"\u01b7\u0003\u0018\f\u0000\u01b6\u01b5\u0001\u0000\u0000\u0000\u01b7\u01ba"+
		"\u0001\u0000\u0000\u0000\u01b8\u01b6\u0001\u0000\u0000\u0000\u01b8\u01b9"+
		"\u0001\u0000\u0000\u0000\u01b9\u01bb\u0001\u0000\u0000\u0000\u01ba\u01b8"+
		"\u0001\u0000\u0000\u0000\u01bb\u01bd\u0005t\u0000\u0000\u01bc\u01be\u0005"+
		"n\u0000\u0000\u01bd\u01bc\u0001\u0000\u0000\u0000\u01bd\u01be\u0001\u0000"+
		"\u0000\u0000\u01be\u01bf\u0001\u0000\u0000\u0000\u01bf\u01c0\u0005^\u0000"+
		"\u0000\u01c0\u0017\u0001\u0000\u0000\u0000\u01c1\u01c6\u0003N\'\u0000"+
		"\u01c2\u01c6\u0003P(\u0000\u01c3\u01c6\u0003R)\u0000\u01c4\u01c6\u0003"+
		"\u001e\u000f\u0000\u01c5\u01c1\u0001\u0000\u0000\u0000\u01c5\u01c2\u0001"+
		"\u0000\u0000\u0000\u01c5\u01c3\u0001\u0000\u0000\u0000\u01c5\u01c4\u0001"+
		"\u0000\u0000\u0000\u01c6\u0019\u0001\u0000\u0000\u0000\u01c7\u01c9\u0005"+
		"m\u0000\u0000\u01c8\u01c7\u0001\u0000\u0000\u0000\u01c8\u01c9\u0001\u0000"+
		"\u0000\u0000\u01c9\u01ca\u0001\u0000\u0000\u0000\u01ca\u01cb\u0005\u0001"+
		"\u0000\u0000\u01cb\u01cc\u0003f3\u0000\u01cc\u01cf\u0005O\u0000\u0000"+
		"\u01cd\u01d0\u0003f3\u0000\u01ce\u01d0\u00050\u0000\u0000\u01cf\u01cd"+
		"\u0001\u0000\u0000\u0000\u01cf\u01ce\u0001\u0000\u0000\u0000\u01d0\u01d1"+
		"\u0001\u0000\u0000\u0000\u01d1\u01d2\u0005P\u0000\u0000\u01d2\u01d3\u0001"+
		"\u0000\u0000\u0000\u01d3\u01d5\u0005S\u0000\u0000\u01d4\u01d6\u0003 \u0010"+
		"\u0000\u01d5\u01d4\u0001\u0000\u0000\u0000\u01d5\u01d6\u0001\u0000\u0000"+
		"\u0000\u01d6\u01d7\u0001\u0000\u0000\u0000\u01d7\u01db\u0005^\u0000\u0000"+
		"\u01d8\u01da\u0003\u001c\u000e\u0000\u01d9\u01d8\u0001\u0000\u0000\u0000"+
		"\u01da\u01dd\u0001\u0000\u0000\u0000\u01db\u01d9\u0001\u0000\u0000\u0000"+
		"\u01db\u01dc\u0001\u0000\u0000\u0000\u01dc\u01de\u0001\u0000\u0000\u0000"+
		"\u01dd\u01db\u0001\u0000\u0000\u0000\u01de\u01e0\u0005t\u0000\u0000\u01df"+
		"\u01e1\u0005n\u0000\u0000\u01e0\u01df\u0001\u0000\u0000\u0000\u01e0\u01e1"+
		"\u0001\u0000\u0000\u0000\u01e1\u01e2\u0001\u0000\u0000\u0000\u01e2\u01e3"+
		"\u0005^\u0000\u0000\u01e3\u001b\u0001\u0000\u0000\u0000\u01e4\u01eb\u0003"+
		"N\'\u0000\u01e5\u01eb\u0003P(\u0000\u01e6\u01eb\u0003R)\u0000\u01e7\u01eb"+
		"\u0003T*\u0000\u01e8\u01eb\u0003V+\u0000\u01e9\u01eb\u0003\u001e\u000f"+
		"\u0000\u01ea\u01e4\u0001\u0000\u0000\u0000\u01ea\u01e5\u0001\u0000\u0000"+
		"\u0000\u01ea\u01e6\u0001\u0000\u0000\u0000\u01ea\u01e7\u0001\u0000\u0000"+
		"\u0000\u01ea\u01e8\u0001\u0000\u0000\u0000\u01ea\u01e9\u0001\u0000\u0000"+
		"\u0000\u01eb\u001d\u0001\u0000\u0000\u0000\u01ec\u01ee\u0005l\u0000\u0000"+
		"\u01ed\u01ec\u0001\u0000\u0000\u0000\u01ed\u01ee\u0001\u0000\u0000\u0000"+
		"\u01ee\u01ef\u0001\u0000\u0000\u0000\u01ef\u01f0\u0003 \u0010\u0000\u01f0"+
		"\u01f1\u0005^\u0000\u0000\u01f1\u001f\u0001\u0000\u0000\u0000\u01f2\u01f3"+
		"\u0005\u0080\u0000\u0000\u01f3!\u0001\u0000\u0000\u0000\u01f4\u01f6\u0003"+
		"$\u0012\u0000\u01f5\u01f4\u0001\u0000\u0000\u0000\u01f6\u01f7\u0001\u0000"+
		"\u0000\u0000\u01f7\u01f5\u0001\u0000\u0000\u0000\u01f7\u01f8\u0001\u0000"+
		"\u0000\u0000\u01f8#\u0001\u0000\u0000\u0000\u01f9\u0207\u0003(\u0014\u0000"+
		"\u01fa\u0207\u0003D\"\u0000\u01fb\u0207\u0003*\u0015\u0000\u01fc\u0207"+
		"\u0003,\u0016\u0000\u01fd\u0207\u00030\u0018\u0000\u01fe\u0207\u00032"+
		"\u0019\u0000\u01ff\u0207\u00034\u001a\u0000\u0200\u0207\u00036\u001b\u0000"+
		"\u0201\u0207\u00038\u001c\u0000\u0202\u0207\u0003:\u001d\u0000\u0203\u0207"+
		"\u0003>\u001f\u0000\u0204\u0207\u0003@ \u0000\u0205\u0207\u0003\u001e"+
		"\u000f\u0000\u0206\u01f9\u0001\u0000\u0000\u0000\u0206\u01fa\u0001\u0000"+
		"\u0000\u0000\u0206\u01fb\u0001\u0000\u0000\u0000\u0206\u01fc\u0001\u0000"+
		"\u0000\u0000\u0206\u01fd\u0001\u0000\u0000\u0000\u0206\u01fe\u0001\u0000"+
		"\u0000\u0000\u0206\u01ff\u0001\u0000\u0000\u0000\u0206\u0200\u0001\u0000"+
		"\u0000\u0000\u0206\u0201\u0001\u0000\u0000\u0000\u0206\u0202\u0001\u0000"+
		"\u0000\u0000\u0206\u0203\u0001\u0000\u0000\u0000\u0206\u0204\u0001\u0000"+
		"\u0000\u0000\u0206\u0205\u0001\u0000\u0000\u0000\u0207%\u0001\u0000\u0000"+
		"\u0000\u0208\u0212\u0003(\u0014\u0000\u0209\u0212\u0003*\u0015\u0000\u020a"+
		"\u0212\u0003,\u0016\u0000\u020b\u0212\u00034\u001a\u0000\u020c\u0212\u0003"+
		"6\u001b\u0000\u020d\u0212\u00038\u001c\u0000\u020e\u0212\u0003:\u001d"+
		"\u0000\u020f\u0212\u0003@ \u0000\u0210\u0212\u0003\u001e\u000f\u0000\u0211"+
		"\u0208\u0001\u0000\u0000\u0000\u0211\u0209\u0001\u0000\u0000\u0000\u0211"+
		"\u020a\u0001\u0000\u0000\u0000\u0211\u020b\u0001\u0000\u0000\u0000\u0211"+
		"\u020c\u0001\u0000\u0000\u0000\u0211\u020d\u0001\u0000\u0000\u0000\u0211"+
		"\u020e\u0001\u0000\u0000\u0000\u0211\u020f\u0001\u0000\u0000\u0000\u0211"+
		"\u0210\u0001\u0000\u0000\u0000\u0212\'\u0001\u0000\u0000\u0000\u0213\u0215"+
		"\u0005l\u0000\u0000\u0214\u0213\u0001\u0000\u0000\u0000\u0214\u0215\u0001"+
		"\u0000\u0000\u0000\u0215\u0216\u0001\u0000\u0000\u0000\u0216\u0217\u0003"+
		"Z-\u0000\u0217\u0218\u0005J\u0000\u0000\u0218\u0219\u0003\u0096K\u0000"+
		"\u0219\u021a\u0005}\u0000\u0000\u021a\u021b\u0005^\u0000\u0000\u021b)"+
		"\u0001\u0000\u0000\u0000\u021c\u021e\u0005l\u0000\u0000\u021d\u021c\u0001"+
		"\u0000\u0000\u0000\u021d\u021e\u0001\u0000\u0000\u0000\u021e\u021f\u0001"+
		"\u0000\u0000\u0000\u021f\u0220\u0003^/\u0000\u0220\u0221\u0005J\u0000"+
		"\u0000\u0221\u0222\u0003\u0096K\u0000\u0222\u0223\u0005|\u0000\u0000\u0223"+
		"\u0224\u0005^\u0000\u0000\u0224+\u0001\u0000\u0000\u0000\u0225\u0227\u0005"+
		"m\u0000\u0000\u0226\u0225\u0001\u0000\u0000\u0000\u0226\u0227\u0001\u0000"+
		"\u0000\u0000\u0227\u0228\u0001\u0000\u0000\u0000\u0228\u0229\u0005\u0005"+
		"\u0000\u0000\u0229\u022a\u0003\u0096K\u0000\u022a\u022c\u0005S\u0000\u0000"+
		"\u022b\u022d\u0003 \u0010\u0000\u022c\u022b\u0001\u0000\u0000\u0000\u022c"+
		"\u022d\u0001\u0000\u0000\u0000\u022d\u022e\u0001\u0000\u0000\u0000\u022e"+
		"\u022f\u0005^\u0000\u0000\u022f\u0233\u0003.\u0017\u0000\u0230\u0232\u0003"+
		"0\u0018\u0000\u0231\u0230\u0001\u0000\u0000\u0000\u0232\u0235\u0001\u0000"+
		"\u0000\u0000\u0233\u0231\u0001\u0000\u0000\u0000\u0233\u0234\u0001\u0000"+
		"\u0000\u0000\u0234\u0237\u0001\u0000\u0000\u0000\u0235\u0233\u0001\u0000"+
		"\u0000\u0000\u0236\u0238\u00032\u0019\u0000\u0237\u0236\u0001\u0000\u0000"+
		"\u0000\u0237\u0238\u0001\u0000\u0000\u0000\u0238\u0239\u0001\u0000\u0000"+
		"\u0000\u0239\u023b\u0005u\u0000\u0000\u023a\u023c\u0005n\u0000\u0000\u023b"+
		"\u023a\u0001\u0000\u0000\u0000\u023b\u023c\u0001\u0000\u0000\u0000\u023c"+
		"\u023d\u0001\u0000\u0000\u0000\u023d\u023e\u0005^\u0000\u0000\u023e-\u0001"+
		"\u0000\u0000\u0000\u023f\u0241\u0003&\u0013\u0000\u0240\u023f\u0001\u0000"+
		"\u0000\u0000\u0241\u0244\u0001\u0000\u0000\u0000\u0242\u0240\u0001\u0000"+
		"\u0000\u0000\u0242\u0243\u0001\u0000\u0000\u0000\u0243/\u0001\u0000\u0000"+
		"\u0000\u0244\u0242\u0001\u0000\u0000\u0000\u0245\u0247\u0005m\u0000\u0000"+
		"\u0246\u0245\u0001\u0000\u0000\u0000\u0246\u0247\u0001\u0000\u0000\u0000"+
		"\u0247\u0248\u0001\u0000\u0000\u0000\u0248\u0249\u0005\u0002\u0000\u0000"+
		"\u0249\u024a\u0003\u0096K\u0000\u024a\u024c\u0005S\u0000\u0000\u024b\u024d"+
		"\u0003 \u0010\u0000\u024c\u024b\u0001\u0000\u0000\u0000\u024c\u024d\u0001"+
		"\u0000\u0000\u0000\u024d\u024e\u0001\u0000\u0000\u0000\u024e\u0252\u0005"+
		"^\u0000\u0000\u024f\u0251\u0003&\u0013\u0000\u0250\u024f\u0001\u0000\u0000"+
		"\u0000\u0251\u0254\u0001\u0000\u0000\u0000\u0252\u0250\u0001\u0000\u0000"+
		"\u0000\u0252\u0253\u0001\u0000\u0000\u0000\u0253\u0256\u0001\u0000\u0000"+
		"\u0000\u0254\u0252\u0001\u0000\u0000\u0000\u0255\u0257\u0005n\u0000\u0000"+
		"\u0256\u0255\u0001\u0000\u0000\u0000\u0256\u0257\u0001\u0000\u0000\u0000"+
		"\u02571\u0001\u0000\u0000\u0000\u0258\u025a\u0005m\u0000\u0000\u0259\u0258"+
		"\u0001\u0000\u0000\u0000\u0259\u025a\u0001\u0000\u0000\u0000\u025a\u025b"+
		"\u0001\u0000\u0000\u0000\u025b\u025c\u0005\u0003\u0000\u0000\u025c\u025e"+
		"\u0005S\u0000\u0000\u025d\u025f\u0003 \u0010\u0000\u025e\u025d\u0001\u0000"+
		"\u0000\u0000\u025e\u025f\u0001\u0000\u0000\u0000\u025f\u0260\u0001\u0000"+
		"\u0000\u0000\u0260\u0264\u0005^\u0000\u0000\u0261\u0263\u0003&\u0013\u0000"+
		"\u0262\u0261\u0001\u0000\u0000\u0000\u0263\u0266\u0001\u0000\u0000\u0000"+
		"\u0264\u0262\u0001\u0000\u0000\u0000\u0264\u0265\u0001\u0000\u0000\u0000"+
		"\u0265\u0268\u0001\u0000\u0000\u0000\u0266\u0264\u0001\u0000\u0000\u0000"+
		"\u0267\u0269\u0005n\u0000\u0000\u0268\u0267\u0001\u0000\u0000\u0000\u0268"+
		"\u0269\u0001\u0000\u0000\u0000\u02693\u0001\u0000\u0000\u0000\u026a\u026c"+
		"\u0005m\u0000\u0000\u026b\u026a\u0001\u0000\u0000\u0000\u026b\u026c\u0001"+
		"\u0000\u0000\u0000\u026c\u026d\u0001\u0000\u0000\u0000\u026d\u026e\u0005"+
		"\u000b\u0000\u0000\u026e\u026f\u0003\u0096K\u0000\u026f\u0271\u0005S\u0000"+
		"\u0000\u0270\u0272\u0003 \u0010\u0000\u0271\u0270\u0001\u0000\u0000\u0000"+
		"\u0271\u0272\u0001\u0000\u0000\u0000\u0272\u0273\u0001\u0000\u0000\u0000"+
		"\u0273\u0277\u0005^\u0000\u0000\u0274\u0276\u0003&\u0013\u0000\u0275\u0274"+
		"\u0001\u0000\u0000\u0000\u0276\u0279\u0001\u0000\u0000\u0000\u0277\u0275"+
		"\u0001\u0000\u0000\u0000\u0277\u0278\u0001\u0000\u0000\u0000\u0278\u027a"+
		"\u0001\u0000\u0000\u0000\u0279\u0277\u0001\u0000\u0000\u0000\u027a\u027c"+
		"\u0005v\u0000\u0000\u027b\u027d\u0005n\u0000\u0000\u027c\u027b\u0001\u0000"+
		"\u0000\u0000\u027c\u027d\u0001\u0000\u0000\u0000\u027d\u027e\u0001\u0000"+
		"\u0000\u0000\u027e\u027f\u0005^\u0000\u0000\u027f5\u0001\u0000\u0000\u0000"+
		"\u0280\u0282\u0005m\u0000\u0000\u0281\u0280\u0001\u0000\u0000\u0000\u0281"+
		"\u0282\u0001\u0000\u0000\u0000\u0282\u0283\u0001\u0000\u0000\u0000\u0283"+
		"\u0284\u0005\u0004\u0000\u0000\u0284\u0285\u0003Z-\u0000\u0285\u0286\u0005"+
		"\u0006\u0000\u0000\u0286\u0287\u0003\u0096K\u0000\u0287\u0289\u0005S\u0000"+
		"\u0000\u0288\u028a\u0003 \u0010\u0000\u0289\u0288\u0001\u0000\u0000\u0000"+
		"\u0289\u028a\u0001\u0000\u0000\u0000\u028a\u028b\u0001\u0000\u0000\u0000"+
		"\u028b\u028f\u0005^\u0000\u0000\u028c\u028e\u0003&\u0013\u0000\u028d\u028c"+
		"\u0001\u0000\u0000\u0000\u028e\u0291\u0001\u0000\u0000\u0000\u028f\u028d"+
		"\u0001\u0000\u0000\u0000\u028f\u0290\u0001\u0000\u0000\u0000\u0290\u0292"+
		"\u0001\u0000\u0000\u0000\u0291\u028f\u0001\u0000\u0000\u0000\u0292\u0294"+
		"\u0005w\u0000\u0000\u0293\u0295\u0005n\u0000\u0000\u0294\u0293\u0001\u0000"+
		"\u0000\u0000\u0294\u0295\u0001\u0000\u0000\u0000\u0295\u0296\u0001\u0000"+
		"\u0000\u0000\u0296\u0297\u0005^\u0000\u0000\u02977\u0001\u0000\u0000\u0000"+
		"\u0298\u029a\u0005l\u0000\u0000\u0299\u0298\u0001\u0000\u0000\u0000\u0299"+
		"\u029a\u0001\u0000\u0000\u0000\u029a\u029b\u0001\u0000\u0000\u0000\u029b"+
		"\u029d\u0003\u00b6[\u0000\u029c\u029e\u0003 \u0010\u0000\u029d\u029c\u0001"+
		"\u0000\u0000\u0000\u029d\u029e\u0001\u0000\u0000\u0000\u029e\u029f\u0001"+
		"\u0000\u0000\u0000\u029f\u02a0\u0005^\u0000\u0000\u02a09\u0001\u0000\u0000"+
		"\u0000\u02a1\u02a3\u0005m\u0000\u0000\u02a2\u02a1\u0001\u0000\u0000\u0000"+
		"\u02a2\u02a3\u0001\u0000\u0000\u0000\u02a3\u02a4\u0001\u0000\u0000\u0000"+
		"\u02a4\u02a5\u0005\n\u0000\u0000\u02a5\u02a7\u0005S\u0000\u0000\u02a6"+
		"\u02a8\u0003 \u0010\u0000\u02a7\u02a6\u0001\u0000\u0000\u0000\u02a7\u02a8"+
		"\u0001\u0000\u0000\u0000\u02a8\u02a9\u0001\u0000\u0000\u0000\u02a9\u02aa"+
		"\u0005^\u0000\u0000\u02aa\u02ac\u0003<\u001e\u0000\u02ab\u02ad\u0003>"+
		"\u001f\u0000\u02ac\u02ab\u0001\u0000\u0000\u0000\u02ad\u02ae\u0001\u0000"+
		"\u0000\u0000\u02ae\u02ac\u0001\u0000\u0000\u0000\u02ae\u02af\u0001\u0000"+
		"\u0000\u0000\u02af\u02b0\u0001\u0000\u0000\u0000\u02b0\u02b2\u0005x\u0000"+
		"\u0000\u02b1\u02b3\u0005n\u0000\u0000\u02b2\u02b1\u0001\u0000\u0000\u0000"+
		"\u02b2\u02b3\u0001\u0000\u0000\u0000\u02b3\u02b4\u0001\u0000\u0000\u0000"+
		"\u02b4\u02b5\u0005^\u0000\u0000\u02b5;\u0001\u0000\u0000\u0000\u02b6\u02b8"+
		"\u0003&\u0013\u0000\u02b7\u02b6\u0001\u0000\u0000\u0000\u02b8\u02bb\u0001"+
		"\u0000\u0000\u0000\u02b9\u02b7\u0001\u0000\u0000\u0000\u02b9\u02ba\u0001"+
		"\u0000\u0000\u0000\u02ba=\u0001\u0000\u0000\u0000\u02bb\u02b9\u0001\u0000"+
		"\u0000\u0000\u02bc\u02be\u0005m\u0000\u0000\u02bd\u02bc\u0001\u0000\u0000"+
		"\u0000\u02bd\u02be\u0001\u0000\u0000\u0000\u02be\u02bf\u0001\u0000\u0000"+
		"\u0000\u02bf\u02c0\u0005+\u0000\u0000\u02c0\u02c1\u0003f3\u0000\u02c1"+
		"\u02c2\u0005)\u0000\u0000\u02c2\u02c3\u0003Z-\u0000\u02c3\u02c5\u0005"+
		"S\u0000\u0000\u02c4\u02c6\u0003 \u0010\u0000\u02c5\u02c4\u0001\u0000\u0000"+
		"\u0000\u02c5\u02c6\u0001\u0000\u0000\u0000\u02c6\u02c7\u0001\u0000\u0000"+
		"\u0000\u02c7\u02cb\u0005^\u0000\u0000\u02c8\u02ca\u0003&\u0013\u0000\u02c9"+
		"\u02c8\u0001\u0000\u0000\u0000\u02ca\u02cd\u0001\u0000\u0000\u0000\u02cb"+
		"\u02c9\u0001\u0000\u0000\u0000\u02cb\u02cc\u0001\u0000\u0000\u0000\u02cc"+
		"\u02cf\u0001\u0000\u0000\u0000\u02cd\u02cb\u0001\u0000\u0000\u0000\u02ce"+
		"\u02d0\u0005n\u0000\u0000\u02cf\u02ce\u0001\u0000\u0000\u0000\u02cf\u02d0"+
		"\u0001\u0000\u0000\u0000\u02d0?\u0001\u0000\u0000\u0000\u02d1\u02d3\u0005"+
		"l\u0000\u0000\u02d2\u02d1\u0001\u0000\u0000\u0000\u02d2\u02d3\u0001\u0000"+
		"\u0000\u0000\u02d3\u02d4\u0001\u0000\u0000\u0000\u02d4\u02d5\u0005/\u0000"+
		"\u0000\u02d5\u02d6\u0003f3\u0000\u02d6\u02d7\u0005O\u0000\u0000\u02d7"+
		"\u02d8\u0003B!\u0000\u02d8\u02da\u0005P\u0000\u0000\u02d9\u02db\u0003"+
		" \u0010\u0000\u02da\u02d9\u0001\u0000\u0000\u0000\u02da\u02db\u0001\u0000"+
		"\u0000\u0000\u02db\u02dc\u0001\u0000\u0000\u0000\u02dc\u02dd\u0005^\u0000"+
		"\u0000\u02ddA\u0001\u0000\u0000\u0000\u02de\u02e2\u0003\u0088D\u0000\u02df"+
		"\u02e2\u0003\u008aE\u0000\u02e0\u02e2\u0003\\.\u0000\u02e1\u02de\u0001"+
		"\u0000\u0000\u0000\u02e1\u02df\u0001\u0000\u0000\u0000\u02e1\u02e0\u0001"+
		"\u0000\u0000\u0000\u02e2C\u0001\u0000\u0000\u0000\u02e3\u02e5\u0005l\u0000"+
		"\u0000\u02e4\u02e3\u0001\u0000\u0000\u0000\u02e4\u02e5\u0001\u0000\u0000"+
		"\u0000\u02e5\u02e6\u0001\u0000\u0000\u0000\u02e6\u02e7\u0005I\u0000\u0000"+
		"\u02e7\u02e8\u0005Q\u0000\u0000\u02e8\u02e9\u0005(\u0000\u0000\u02e9\u02ea"+
		"\u0005O\u0000\u0000\u02ea\u02eb\u0003|>\u0000\u02eb\u02ec\u0005R\u0000"+
		"\u0000\u02ec\u02ed\u0003~?\u0000\u02ed\u02ef\u0005P\u0000\u0000\u02ee"+
		"\u02f0\u0003 \u0010\u0000\u02ef\u02ee\u0001\u0000\u0000\u0000\u02ef\u02f0"+
		"\u0001\u0000\u0000\u0000\u02f0\u02f1\u0001\u0000\u0000\u0000\u02f1\u02f2"+
		"\u0005^\u0000\u0000\u02f2E\u0001\u0000\u0000\u0000\u02f3\u02f4\u0005\t"+
		"\u0000\u0000\u02f4\u02f6\u0003\u0096K\u0000\u02f5\u02f7\u0003 \u0010\u0000"+
		"\u02f6\u02f5\u0001\u0000\u0000\u0000\u02f6\u02f7\u0001\u0000\u0000\u0000"+
		"\u02f7\u02f8\u0001\u0000\u0000\u0000\u02f8\u02f9\u0005^\u0000\u0000\u02f9"+
		"G\u0001\u0000\u0000\u0000\u02fa\u02fc\u0003J%\u0000\u02fb\u02fa\u0001"+
		"\u0000\u0000\u0000\u02fc\u02fd\u0001\u0000\u0000\u0000\u02fd\u02fb\u0001"+
		"\u0000\u0000\u0000\u02fd\u02fe\u0001\u0000\u0000\u0000\u02feI\u0001\u0000"+
		"\u0000\u0000\u02ff\u0305\u0003N\'\u0000\u0300\u0305\u0003P(\u0000\u0301"+
		"\u0305\u0003R)\u0000\u0302\u0305\u0003T*\u0000\u0303\u0305\u0003V+\u0000"+
		"\u0304\u02ff\u0001\u0000\u0000\u0000\u0304\u0300\u0001\u0000\u0000\u0000"+
		"\u0304\u0301\u0001\u0000\u0000\u0000\u0304\u0302\u0001\u0000\u0000\u0000"+
		"\u0304\u0303\u0001\u0000\u0000\u0000\u0305K\u0001\u0000\u0000\u0000\u0306"+
		"\u0308\u0005m\u0000\u0000\u0307\u0306\u0001\u0000\u0000\u0000\u0307\u0308"+
		"\u0001\u0000\u0000\u0000\u0308\u0309\u0001\u0000\u0000\u0000\u0309\u030a"+
		"\u0005*\u0000\u0000\u030a\u030b\u0005,\u0000\u0000\u030b\u030c\u0005O"+
		"\u0000\u0000\u030c\u030d\u0003p8\u0000\u030d\u030e\u0005P\u0000\u0000"+
		"\u030e\u030f\u0005E\u0000\u0000\u030f\u0310\u0005-\u0000\u0000\u0310\u0312"+
		"\u0005S\u0000\u0000\u0311\u0313\u0003 \u0010\u0000\u0312\u0311\u0001\u0000"+
		"\u0000\u0000\u0312\u0313\u0001\u0000\u0000\u0000\u0313\u0315\u0001\u0000"+
		"\u0000\u0000\u0314\u0316\u0005n\u0000\u0000\u0315\u0314\u0001\u0000\u0000"+
		"\u0000\u0315\u0316\u0001\u0000\u0000\u0000\u0316\u0317\u0001\u0000\u0000"+
		"\u0000\u0317\u031b\u0005^\u0000\u0000\u0318\u031a\u0003&\u0013\u0000\u0319"+
		"\u0318\u0001\u0000\u0000\u0000\u031a\u031d\u0001\u0000\u0000\u0000\u031b"+
		"\u0319\u0001\u0000\u0000\u0000\u031b\u031c\u0001\u0000\u0000\u0000\u031c"+
		"\u031e\u0001\u0000\u0000\u0000\u031d\u031b\u0001\u0000\u0000\u0000\u031e"+
		"\u031f\u0005y\u0000\u0000\u031f\u0320\u0005^\u0000\u0000\u0320M\u0001"+
		"\u0000\u0000\u0000\u0321\u0323\u0005l\u0000\u0000\u0322\u0321\u0001\u0000"+
		"\u0000\u0000\u0322\u0323\u0001\u0000\u0000\u0000\u0323\u0324\u0001\u0000"+
		"\u0000\u0000\u0324\u0325\u0003Z-\u0000\u0325\u0326\u0005S\u0000\u0000"+
		"\u0326\u0329\u0003z=\u0000\u0327\u0328\u0005J\u0000\u0000\u0328\u032a"+
		"\u0003h4\u0000\u0329\u0327\u0001\u0000\u0000\u0000\u0329\u032a\u0001\u0000"+
		"\u0000\u0000\u032a\u032c\u0001\u0000\u0000\u0000\u032b\u032d\u0005~\u0000"+
		"\u0000\u032c\u032b\u0001\u0000\u0000\u0000\u032c\u032d\u0001\u0000\u0000"+
		"\u0000\u032d\u032f\u0001\u0000\u0000\u0000\u032e\u0330\u0003 \u0010\u0000"+
		"\u032f\u032e\u0001\u0000\u0000\u0000\u032f\u0330\u0001\u0000\u0000\u0000"+
		"\u0330\u0331\u0001\u0000\u0000\u0000\u0331\u0332\u0005^\u0000\u0000\u0332"+
		"O\u0001\u0000\u0000\u0000\u0333\u0335\u0005m\u0000\u0000\u0334\u0333\u0001"+
		"\u0000\u0000\u0000\u0334\u0335\u0001\u0000\u0000\u0000\u0335\u0336\u0001"+
		"\u0000\u0000\u0000\u0336\u0337\u0005*\u0000\u0000\u0337\u0338\u0003`0"+
		"\u0000\u0338\u0339\u0005O\u0000\u0000\u0339\u033a\u0003p8\u0000\u033a"+
		"\u033b\u0005P\u0000\u0000\u033b\u033c\u0005E\u0000\u0000\u033c\u033d\u0003"+
		"z=\u0000\u033d\u033f\u0005S\u0000\u0000\u033e\u0340\u0005~\u0000\u0000"+
		"\u033f\u033e\u0001\u0000\u0000\u0000\u033f\u0340\u0001\u0000\u0000\u0000"+
		"\u0340\u0341\u0001\u0000\u0000\u0000\u0341\u0345\u0005^\u0000\u0000\u0342"+
		"\u0344\u0003&\u0013\u0000\u0343\u0342\u0001\u0000\u0000\u0000\u0344\u0347"+
		"\u0001\u0000\u0000\u0000\u0345\u0343\u0001\u0000\u0000\u0000\u0345\u0346"+
		"\u0001\u0000\u0000\u0000\u0346\u0348\u0001\u0000\u0000\u0000\u0347\u0345"+
		"\u0001\u0000\u0000\u0000\u0348\u0349\u0003F#\u0000\u0349\u034b\u0005p"+
		"\u0000\u0000\u034a\u034c\u0005n\u0000\u0000\u034b\u034a\u0001\u0000\u0000"+
		"\u0000\u034b\u034c\u0001\u0000\u0000\u0000\u034c\u034d\u0001\u0000\u0000"+
		"\u0000\u034d\u034e\u0005^\u0000\u0000\u034eQ\u0001\u0000\u0000\u0000\u034f"+
		"\u0351\u0005m\u0000\u0000\u0350\u034f\u0001\u0000\u0000\u0000\u0350\u0351"+
		"\u0001\u0000\u0000\u0000\u0351\u0352\u0001\u0000\u0000\u0000\u0352\u0353"+
		"\u0005*\u0000\u0000\u0353\u0354\u0003`0\u0000\u0354\u0355\u0005O\u0000"+
		"\u0000\u0355\u0356\u0003p8\u0000\u0356\u0357\u0005P\u0000\u0000\u0357"+
		"\u0358\u0005E\u0000\u0000\u0358\u0359\u0005-\u0000\u0000\u0359\u035b\u0005"+
		"S\u0000\u0000\u035a\u035c\u0005~\u0000\u0000\u035b\u035a\u0001\u0000\u0000"+
		"\u0000\u035b\u035c\u0001\u0000\u0000\u0000\u035c\u035d\u0001\u0000\u0000"+
		"\u0000\u035d\u0361\u0005^\u0000\u0000\u035e\u0360\u0003&\u0013\u0000\u035f"+
		"\u035e\u0001\u0000\u0000\u0000\u0360\u0363\u0001\u0000\u0000\u0000\u0361"+
		"\u035f\u0001\u0000\u0000\u0000\u0361\u0362\u0001\u0000\u0000\u0000\u0362"+
		"\u0364\u0001\u0000\u0000\u0000\u0363\u0361\u0001\u0000\u0000\u0000\u0364"+
		"\u0366\u0005r\u0000\u0000\u0365\u0367\u0005n\u0000\u0000\u0366\u0365\u0001"+
		"\u0000\u0000\u0000\u0366\u0367\u0001\u0000\u0000\u0000\u0367\u0368\u0001"+
		"\u0000\u0000\u0000\u0368\u0369\u0005^\u0000\u0000\u0369S\u0001\u0000\u0000"+
		"\u0000\u036a\u036c\u0005l\u0000\u0000\u036b\u036a\u0001\u0000\u0000\u0000"+
		"\u036b\u036c\u0001\u0000\u0000\u0000\u036c\u036d\u0001\u0000\u0000\u0000"+
		"\u036d\u036e\u0005\u007f\u0000\u0000\u036e\u036f\u0005^\u0000\u0000\u036f"+
		"\u0370\u0005*\u0000\u0000\u0370\u0371\u0003`0\u0000\u0371\u0372\u0005"+
		"O\u0000\u0000\u0372\u0373\u0003p8\u0000\u0373\u0374\u0005P\u0000\u0000"+
		"\u0374\u0375\u0005E\u0000\u0000\u0375\u0376\u0003z=\u0000\u0376\u0377"+
		"\u0005S\u0000\u0000\u0377\u0378\u0005^\u0000\u0000\u0378\u037a\u0005."+
		"\u0000\u0000\u0379\u037b\u0003 \u0010\u0000\u037a\u0379\u0001\u0000\u0000"+
		"\u0000\u037a\u037b\u0001\u0000\u0000\u0000\u037b\u037c\u0001\u0000\u0000"+
		"\u0000\u037c\u037d\u0005^\u0000\u0000\u037dU\u0001\u0000\u0000\u0000\u037e"+
		"\u0380\u0005l\u0000\u0000\u037f\u037e\u0001\u0000\u0000\u0000\u037f\u0380"+
		"\u0001\u0000\u0000\u0000\u0380\u0381\u0001\u0000\u0000\u0000\u0381\u0382"+
		"\u0005\u007f\u0000\u0000\u0382\u0383\u0005^\u0000\u0000\u0383\u0384\u0005"+
		"*\u0000\u0000\u0384\u0385\u0003`0\u0000\u0385\u0386\u0005O\u0000\u0000"+
		"\u0386\u0387\u0003p8\u0000\u0387\u0388\u0005P\u0000\u0000\u0388\u0389"+
		"\u0005E\u0000\u0000\u0389\u038a\u0005-\u0000\u0000\u038a\u038c\u0005S"+
		"\u0000\u0000\u038b\u038d\u0005~\u0000\u0000\u038c\u038b\u0001\u0000\u0000"+
		"\u0000\u038c\u038d\u0001\u0000\u0000\u0000\u038d\u038e\u0001\u0000\u0000"+
		"\u0000\u038e\u038f\u0005^\u0000\u0000\u038f\u0391\u0005.\u0000\u0000\u0390"+
		"\u0392\u0003 \u0010\u0000\u0391\u0390\u0001\u0000\u0000\u0000\u0391\u0392"+
		"\u0001\u0000\u0000\u0000\u0392\u0393\u0001\u0000\u0000\u0000\u0393\u0394"+
		"\u0005^\u0000\u0000\u0394W\u0001\u0000\u0000\u0000\u0395\u0396\u0007\u0000"+
		"\u0000\u0000\u0396Y\u0001\u0000\u0000\u0000\u0397\u0398\u0003X,\u0000"+
		"\u0398[\u0001\u0000\u0000\u0000\u0399\u039a\u0003X,\u0000\u039a]\u0001"+
		"\u0000\u0000\u0000\u039b\u039c\u0006/\uffff\uffff\u0000\u039c\u03a1\u0003"+
		"\\.\u0000\u039d\u039e\u0005I\u0000\u0000\u039e\u039f\u0005Q\u0000\u0000"+
		"\u039f\u03a1\u0003\\.\u0000\u03a0\u039b\u0001\u0000\u0000\u0000\u03a0"+
		"\u039d\u0001\u0000\u0000\u0000\u03a1\u03a6\u0001\u0000\u0000\u0000\u03a2"+
		"\u03a3\n\u0001\u0000\u0000\u03a3\u03a5\u0003\u0094J\u0000\u03a4\u03a2"+
		"\u0001\u0000\u0000\u0000\u03a5\u03a8\u0001\u0000\u0000\u0000\u03a6\u03a4"+
		"\u0001\u0000\u0000\u0000\u03a6\u03a7\u0001\u0000\u0000\u0000\u03a7_\u0001"+
		"\u0000\u0000\u0000\u03a8\u03a6\u0001\u0000\u0000\u0000\u03a9\u03aa\u0003"+
		"X,\u0000\u03aaa\u0001\u0000\u0000\u0000\u03ab\u03ac\u0005`\u0000\u0000"+
		"\u03acc\u0001\u0000\u0000\u0000\u03ad\u03ae\u0005c\u0000\u0000\u03aee"+
		"\u0001\u0000\u0000\u0000\u03af\u03b7\u00054\u0000\u0000\u03b0\u03b7\u0005"+
		"5\u0000\u0000\u03b1\u03b7\u00056\u0000\u0000\u03b2\u03b7\u00057\u0000"+
		"\u0000\u03b3\u03b7\u00058\u0000\u0000\u03b4\u03b7\u00059\u0000\u0000\u03b5"+
		"\u03b7\u0005c\u0000\u0000\u03b6\u03af\u0001\u0000\u0000\u0000\u03b6\u03b0"+
		"\u0001\u0000\u0000\u0000\u03b6\u03b1\u0001\u0000\u0000\u0000\u03b6\u03b2"+
		"\u0001\u0000\u0000\u0000\u03b6\u03b3\u0001\u0000\u0000\u0000\u03b6\u03b4"+
		"\u0001\u0000\u0000\u0000\u03b6\u03b5\u0001\u0000\u0000\u0000\u03b7g\u0001"+
		"\u0000\u0000\u0000\u03b8\u03bd\u0003\u0082A\u0000\u03b9\u03bd\u0003\u0084"+
		"B\u0000\u03ba\u03bd\u0003\u0086C\u0000\u03bb\u03bd\u0003\u0088D\u0000"+
		"\u03bc\u03b8\u0001\u0000\u0000\u0000\u03bc\u03b9\u0001\u0000\u0000\u0000"+
		"\u03bc\u03ba\u0001\u0000\u0000\u0000\u03bc\u03bb\u0001\u0000\u0000\u0000"+
		"\u03bdi\u0001\u0000\u0000\u0000\u03be\u03c3\u0003l6\u0000\u03bf\u03c0"+
		"\u0005R\u0000\u0000\u03c0\u03c2\u0003l6\u0000\u03c1\u03bf\u0001\u0000"+
		"\u0000\u0000\u03c2\u03c5\u0001\u0000\u0000\u0000\u03c3\u03c1\u0001\u0000"+
		"\u0000\u0000\u03c3\u03c4\u0001\u0000\u0000\u0000\u03c4k\u0001\u0000\u0000"+
		"\u0000\u03c5\u03c3\u0001\u0000\u0000\u0000\u03c6\u03c9\u0003\u00dcn\u0000"+
		"\u03c7\u03c9\u0003\u0096K\u0000\u03c8\u03c6\u0001\u0000\u0000\u0000\u03c8"+
		"\u03c7\u0001\u0000\u0000\u0000\u03c9m\u0001\u0000\u0000\u0000\u03ca\u03cf"+
		"\u0003\u00d4j\u0000\u03cb\u03cc\u0005R\u0000\u0000\u03cc\u03ce\u0003\u00d4"+
		"j\u0000\u03cd\u03cb\u0001\u0000\u0000\u0000\u03ce\u03d1\u0001\u0000\u0000"+
		"\u0000\u03cf\u03cd\u0001\u0000\u0000\u0000\u03cf\u03d0\u0001\u0000\u0000"+
		"\u0000\u03d0o\u0001\u0000\u0000\u0000\u03d1\u03cf\u0001\u0000\u0000\u0000"+
		"\u03d2\u03d3\u0005I\u0000\u0000\u03d3\u03d4\u0005S\u0000\u0000\u03d4\u03d7"+
		"\u0003z=\u0000\u03d5\u03d6\u0005R\u0000\u0000\u03d6\u03d8\u0003n7\u0000"+
		"\u03d7\u03d5\u0001\u0000\u0000\u0000\u03d7\u03d8\u0001\u0000\u0000\u0000"+
		"\u03d8q\u0001\u0000\u0000\u0000\u03d9\u03de\u0003Z-\u0000\u03da\u03db"+
		"\u0005R\u0000\u0000\u03db\u03dd\u0003Z-\u0000\u03dc\u03da\u0001\u0000"+
		"\u0000\u0000\u03dd\u03e0\u0001\u0000\u0000\u0000\u03de\u03dc\u0001\u0000"+
		"\u0000\u0000\u03de\u03df\u0001\u0000\u0000\u0000\u03dfs\u0001\u0000\u0000"+
		"\u0000\u03e0\u03de\u0001\u0000\u0000\u0000\u03e1\u03e6\u0003\u0096K\u0000"+
		"\u03e2\u03e3\u0005R\u0000\u0000\u03e3\u03e5\u0003\u0096K\u0000\u03e4\u03e2"+
		"\u0001\u0000\u0000\u0000\u03e5\u03e8\u0001\u0000\u0000\u0000\u03e6\u03e4"+
		"\u0001\u0000\u0000\u0000\u03e6\u03e7\u0001\u0000\u0000\u0000\u03e7u\u0001"+
		"\u0000\u0000\u0000\u03e8\u03e6\u0001\u0000\u0000\u0000\u03e9\u03eb\u0005"+
		"l\u0000\u0000\u03ea\u03e9\u0001\u0000\u0000\u0000\u03ea\u03eb\u0001\u0000"+
		"\u0000\u0000\u03eb\u03ec\u0001\u0000\u0000\u0000\u03ec\u03ed\u0003x<\u0000"+
		"\u03ed\u03ee\u0005J\u0000\u0000\u03ee\u03ef\u0003\u0084B\u0000\u03ef\u03f0"+
		"\u0005^\u0000\u0000\u03f0w\u0001\u0000\u0000\u0000\u03f1\u03f2\u0007\u0001"+
		"\u0000\u0000\u03f2y\u0001\u0000\u0000\u0000\u03f3\u03f8\u0003\u00dam\u0000"+
		"\u03f4\u03f8\u0003f3\u0000\u03f5\u03f8\u0003\u00d6k\u0000\u03f6\u03f8"+
		"\u0003\u00d8l\u0000\u03f7\u03f3\u0001\u0000\u0000\u0000\u03f7\u03f4\u0001"+
		"\u0000\u0000\u0000\u03f7\u03f5\u0001\u0000\u0000\u0000\u03f7\u03f6\u0001"+
		"\u0000\u0000\u0000\u03f8{\u0001\u0000\u0000\u0000\u03f9\u03fa\u0003\u0096"+
		"K\u0000\u03fa}\u0001\u0000\u0000\u0000\u03fb\u03fc\u0003\u0096K\u0000"+
		"\u03fc\u007f\u0001\u0000\u0000\u0000\u03fd\u0404\u0003\u0082A\u0000\u03fe"+
		"\u0404\u0003\u0084B\u0000\u03ff\u0404\u0003\u0086C\u0000\u0400\u0404\u0003"+
		"\u0088D\u0000\u0401\u0404\u0003\u008aE\u0000\u0402\u0404\u0003\u0092I"+
		"\u0000\u0403\u03fd\u0001\u0000\u0000\u0000\u0403\u03fe\u0001\u0000\u0000"+
		"\u0000\u0403\u03ff\u0001\u0000\u0000\u0000\u0403\u0400\u0001\u0000\u0000"+
		"\u0000\u0403\u0401\u0001\u0000\u0000\u0000\u0403\u0402\u0001\u0000\u0000"+
		"\u0000\u0404\u0081\u0001\u0000\u0000\u0000\u0405\u0408\u0005;\u0000\u0000"+
		"\u0406\u0408\u0005<\u0000\u0000\u0407\u0405\u0001\u0000\u0000\u0000\u0407"+
		"\u0406\u0001\u0000\u0000\u0000\u0408\u0083\u0001\u0000\u0000\u0000\u0409"+
		"\u040d\u0005f\u0000\u0000\u040a\u040d\u0005d\u0000\u0000\u040b\u040d\u0005"+
		"e\u0000\u0000\u040c\u0409\u0001\u0000\u0000\u0000\u040c\u040a\u0001\u0000"+
		"\u0000\u0000\u040c\u040b\u0001\u0000\u0000\u0000\u040d\u0085\u0001\u0000"+
		"\u0000\u0000\u040e\u040f\u0005g\u0000\u0000\u040f\u0087\u0001\u0000\u0000"+
		"\u0000\u0410\u0411\u0005i\u0000\u0000\u0411\u0089\u0001\u0000\u0000\u0000"+
		"\u0412\u0416\u0005h\u0000\u0000\u0413\u0415\u0003\u008cF\u0000\u0414\u0413"+
		"\u0001\u0000\u0000\u0000\u0415\u0418\u0001\u0000\u0000\u0000\u0416\u0414"+
		"\u0001\u0000\u0000\u0000\u0416\u0417\u0001\u0000\u0000\u0000\u0417\u0419"+
		"\u0001\u0000\u0000\u0000\u0418\u0416\u0001\u0000\u0000\u0000\u0419\u041a"+
		"\u0005\\\u0000\u0000\u041a\u008b\u0001\u0000\u0000\u0000\u041b\u041e\u0003"+
		"\u008eG\u0000\u041c\u041e\u0003\u0090H\u0000\u041d\u041b\u0001\u0000\u0000"+
		"\u0000\u041d\u041c\u0001\u0000\u0000\u0000\u041e\u008d\u0001\u0000\u0000"+
		"\u0000\u041f\u0421\u0005\u0081\u0000\u0000\u0420\u041f\u0001\u0000\u0000"+
		"\u0000\u0421\u0422\u0001\u0000\u0000\u0000\u0422\u0420\u0001\u0000\u0000"+
		"\u0000\u0422\u0423\u0001\u0000\u0000\u0000\u0423\u008f\u0001\u0000\u0000"+
		"\u0000\u0424\u0425\u0005K\u0000\u0000\u0425\u0426\u0003\u0096K\u0000\u0426"+
		"\u0427\u0005L\u0000\u0000\u0427\u0091\u0001\u0000\u0000\u0000\u0428\u0429"+
		"\u0003f3\u0000\u0429\u042a\u0005Q\u0000\u0000\u042a\u042b\u0003x<\u0000"+
		"\u042b\u0093\u0001\u0000\u0000\u0000\u042c\u042d\u0005M\u0000\u0000\u042d"+
		"\u042e\u0003\u0096K\u0000\u042e\u042f\u0005N\u0000\u0000\u042f\u0095\u0001"+
		"\u0000\u0000\u0000\u0430\u0431\u0006K\uffff\uffff\u0000\u0431\u0435\u0003"+
		"\u00d2i\u0000\u0432\u0435\u0003\u00b6[\u0000\u0433\u0435\u0003\u00c4b"+
		"\u0000\u0434\u0430\u0001\u0000\u0000\u0000\u0434\u0432\u0001\u0000\u0000"+
		"\u0000\u0434\u0433\u0001\u0000\u0000\u0000\u0435\u046b\u0001\u0000\u0000"+
		"\u0000\u0436\u0437\n\b\u0000\u0000\u0437\u0438\u0003\u0098L\u0000\u0438"+
		"\u0439\u0003\u0096K\t\u0439\u046a\u0001\u0000\u0000\u0000\u043a\u043e"+
		"\n\u0007\u0000\u0000\u043b\u043f\u0003\u009aM\u0000\u043c\u043f\u0003"+
		"\u009eO\u0000\u043d\u043f\u0003\u009cN\u0000\u043e\u043b\u0001\u0000\u0000"+
		"\u0000\u043e\u043c\u0001\u0000\u0000\u0000\u043e\u043d\u0001\u0000\u0000"+
		"\u0000\u043f\u0440\u0001\u0000\u0000\u0000\u0440\u0441\u0003\u0096K\b"+
		"\u0441\u046a\u0001\u0000\u0000\u0000\u0442\u0445\n\u0006\u0000\u0000\u0443"+
		"\u0446\u0003\u00a0P\u0000\u0444\u0446\u0003\u00a2Q\u0000\u0445\u0443\u0001"+
		"\u0000\u0000\u0000\u0445\u0444\u0001\u0000\u0000\u0000\u0446\u0447\u0001"+
		"\u0000\u0000\u0000\u0447\u0448\u0003\u0096K\u0007\u0448\u046a\u0001\u0000"+
		"\u0000\u0000\u0449\u0450\n\u0005\u0000\u0000\u044a\u0451\u0003\u00a4R"+
		"\u0000\u044b\u0451\u0003\u00a6S\u0000\u044c\u0451\u0003\u00a8T\u0000\u044d"+
		"\u0451\u0003\u00aaU\u0000\u044e\u0451\u0003\u00acV\u0000\u044f\u0451\u0003"+
		"\u00aeW\u0000\u0450\u044a\u0001\u0000\u0000\u0000\u0450\u044b\u0001\u0000"+
		"\u0000\u0000\u0450\u044c\u0001\u0000\u0000\u0000\u0450\u044d\u0001\u0000"+
		"\u0000\u0000\u0450\u044e\u0001\u0000\u0000\u0000\u0450\u044f\u0001\u0000"+
		"\u0000\u0000\u0451\u0452\u0001\u0000\u0000\u0000\u0452\u0453\u0003\u0096"+
		"K\u0006\u0453\u046a\u0001\u0000\u0000\u0000\u0454\u0455\n\u0004\u0000"+
		"\u0000\u0455\u0456\u0003\u00b0X\u0000\u0456\u0457\u0003\u0096K\u0005\u0457"+
		"\u046a\u0001\u0000\u0000\u0000\u0458\u0459\n\u0003\u0000\u0000\u0459\u045a"+
		"\u0003\u00b2Y\u0000\u045a\u045b\u0003\u0096K\u0004\u045b\u046a\u0001\u0000"+
		"\u0000\u0000\u045c\u045d\n\u0001\u0000\u0000\u045d\u045e\u0005\u0005\u0000"+
		"\u0000\u045e\u0463\u0003\u0096K\u0000\u045f\u0460\u0005\u0002\u0000\u0000"+
		"\u0460\u0462\u0003\u0096K\u0000\u0461\u045f\u0001\u0000\u0000\u0000\u0462"+
		"\u0465\u0001\u0000\u0000\u0000\u0463\u0461\u0001\u0000\u0000\u0000\u0463"+
		"\u0464\u0001\u0000\u0000\u0000\u0464\u0466\u0001\u0000\u0000\u0000\u0465"+
		"\u0463\u0001\u0000\u0000\u0000\u0466\u0467\u0005\u0003\u0000\u0000\u0467"+
		"\u0468\u0003\u0096K\u0002\u0468\u046a\u0001\u0000\u0000\u0000\u0469\u0436"+
		"\u0001\u0000\u0000\u0000\u0469\u043a\u0001\u0000\u0000\u0000\u0469\u0442"+
		"\u0001\u0000\u0000\u0000\u0469\u0449\u0001\u0000\u0000\u0000\u0469\u0454"+
		"\u0001\u0000\u0000\u0000\u0469\u0458\u0001\u0000\u0000\u0000\u0469\u045c"+
		"\u0001\u0000\u0000\u0000\u046a\u046d\u0001\u0000\u0000\u0000\u046b\u0469"+
		"\u0001\u0000\u0000\u0000\u046b\u046c\u0001\u0000\u0000\u0000\u046c\u0097"+
		"\u0001\u0000\u0000\u0000\u046d\u046b\u0001\u0000\u0000\u0000\u046e\u046f"+
		"\u0005F\u0000\u0000\u046f\u0099\u0001\u0000\u0000\u0000\u0470\u0471\u0005"+
		"V\u0000\u0000\u0471\u009b\u0001\u0000\u0000\u0000\u0472\u0473\u0005D\u0000"+
		"\u0000\u0473\u009d\u0001\u0000\u0000\u0000\u0474\u0475\u0005W\u0000\u0000"+
		"\u0475\u009f\u0001\u0000\u0000\u0000\u0476\u0477\u0005T\u0000\u0000\u0477"+
		"\u00a1\u0001\u0000\u0000\u0000\u0478\u0479\u0005U\u0000\u0000\u0479\u00a3"+
		"\u0001\u0000\u0000\u0000\u047a\u047b\u0005@\u0000\u0000\u047b\u00a5\u0001"+
		"\u0000\u0000\u0000\u047c\u047d\u0005A\u0000\u0000\u047d\u00a7\u0001\u0000"+
		"\u0000\u0000\u047e\u047f\u0005Y\u0000\u0000\u047f\u00a9\u0001\u0000\u0000"+
		"\u0000\u0480\u0481\u0005X\u0000\u0000\u0481\u00ab\u0001\u0000\u0000\u0000"+
		"\u0482\u0483\u0005[\u0000\u0000\u0483\u00ad\u0001\u0000\u0000\u0000\u0484"+
		"\u0485\u0005Z\u0000\u0000\u0485\u00af\u0001\u0000\u0000\u0000\u0486\u0487"+
		"\u0005=\u0000\u0000\u0487\u00b1\u0001\u0000\u0000\u0000\u0488\u0489\u0005"+
		">\u0000\u0000\u0489\u00b3\u0001\u0000\u0000\u0000\u048a\u048d\u0005B\u0000"+
		"\u0000\u048b\u048d\u0005C\u0000\u0000\u048c\u048a\u0001\u0000\u0000\u0000"+
		"\u048c\u048b\u0001\u0000\u0000\u0000\u048d\u00b5\u0001\u0000\u0000\u0000"+
		"\u048e\u048f\u0006[\uffff\uffff\u0000\u048f\u0499\u0003\u00ba]\u0000\u0490"+
		"\u0499\u0003\u00bc^\u0000\u0491\u0499\u0003\u00be_\u0000\u0492\u0499\u0003"+
		"\u0080@\u0000\u0493\u0499\u0003\u00c6c\u0000\u0494\u0499\u0003\u00cae"+
		"\u0000\u0495\u0499\u0003\u00c8d\u0000\u0496\u0499\u0003\\.\u0000\u0497"+
		"\u0499\u0003\u00d0h\u0000\u0498\u048e\u0001\u0000\u0000\u0000\u0498\u0490"+
		"\u0001\u0000\u0000\u0000\u0498\u0491\u0001\u0000\u0000\u0000\u0498\u0492"+
		"\u0001\u0000\u0000\u0000\u0498\u0493\u0001\u0000\u0000\u0000\u0498\u0494"+
		"\u0001\u0000\u0000\u0000\u0498\u0495\u0001\u0000\u0000\u0000\u0498\u0496"+
		"\u0001\u0000\u0000\u0000\u0498\u0497\u0001\u0000\u0000\u0000\u0499\u04a1"+
		"\u0001\u0000\u0000\u0000\u049a\u049b\n\u0002\u0000\u0000\u049b\u04a0\u0003"+
		"\u0094J\u0000\u049c\u049d\n\u0001\u0000\u0000\u049d\u049e\u0005Q\u0000"+
		"\u0000\u049e\u04a0\u0003\u00b8\\\u0000\u049f\u049a\u0001\u0000\u0000\u0000"+
		"\u049f\u049c\u0001\u0000\u0000\u0000\u04a0\u04a3\u0001\u0000\u0000\u0000"+
		"\u04a1\u049f\u0001\u0000\u0000\u0000\u04a1\u04a2\u0001\u0000\u0000\u0000"+
		"\u04a2\u00b7\u0001\u0000\u0000\u0000\u04a3\u04a1\u0001\u0000\u0000\u0000"+
		"\u04a4\u04a7\u0003\\.\u0000\u04a5\u04a7\u0003\u00d0h\u0000\u04a6\u04a4"+
		"\u0001\u0000\u0000\u0000\u04a6\u04a5\u0001\u0000\u0000\u0000\u04a7\u00b9"+
		"\u0001\u0000\u0000\u0000\u04a8\u04a9\u0005I\u0000\u0000\u04a9\u00bb\u0001"+
		"\u0000\u0000\u0000\u04aa\u04ab\u0005O\u0000\u0000\u04ab\u04ac\u0003\u0096"+
		"K\u0000\u04ac\u04ad\u0005P\u0000\u0000\u04ad\u00bd\u0001\u0000\u0000\u0000"+
		"\u04ae\u04b1\u0003\u00c0`\u0000\u04af\u04b1\u0003\u00c2a\u0000\u04b0\u04ae"+
		"\u0001\u0000\u0000\u0000\u04b0\u04af\u0001\u0000\u0000\u0000\u04b1\u00bf"+
		"\u0001\u0000\u0000\u0000\u04b2\u04b3\u0005U\u0000\u0000\u04b3\u04b4\u0003"+
		"\u00b6[\u0000\u04b4\u00c1\u0001\u0000\u0000\u0000\u04b5\u04b6\u0005?\u0000"+
		"\u0000\u04b6\u04b7\u0003\u00b6[\u0000\u04b7\u00c3\u0001\u0000\u0000\u0000"+
		"\u04b8\u04b9\u0003\u00b6[\u0000\u04b9\u04ba\u0003\u00b4Z\u0000\u04ba\u04bb"+
		"\u0003\u0096K\u0000\u04bb\u00c5\u0001\u0000\u0000\u0000\u04bc\u04bd\u0005"+
		"M\u0000\u0000\u04bd\u04be\u0003t:\u0000\u04be\u04bf\u0005N\u0000\u0000"+
		"\u04bf\u00c7\u0001\u0000\u0000\u0000\u04c0\u04c1\u0005O\u0000\u0000\u04c1"+
		"\u04c2\u0003t:\u0000\u04c2\u04c3\u0005P\u0000\u0000\u04c3\u00c9\u0001"+
		"\u0000\u0000\u0000\u04c4\u04c5\u0005K\u0000\u0000\u04c5\u04c6\u0003\u00cc"+
		"f\u0000\u04c6\u04c7\u0005L\u0000\u0000\u04c7\u00cb\u0001\u0000\u0000\u0000"+
		"\u04c8\u04cd\u0003\u00ceg\u0000\u04c9\u04ca\u0005R\u0000\u0000\u04ca\u04cc"+
		"\u0003\u00ceg\u0000\u04cb\u04c9\u0001\u0000\u0000\u0000\u04cc\u04cf\u0001"+
		"\u0000\u0000\u0000\u04cd\u04cb\u0001\u0000\u0000\u0000\u04cd\u04ce\u0001"+
		"\u0000\u0000\u0000\u04ce\u00cd\u0001\u0000\u0000\u0000\u04cf\u04cd\u0001"+
		"\u0000\u0000\u0000\u04d0\u04d1\u0003\u0096K\u0000\u04d1\u04d2\u0005S\u0000"+
		"\u0000\u04d2\u04d3\u0003\u0096K\u0000\u04d3\u00cf\u0001\u0000\u0000\u0000"+
		"\u04d4\u04d5\u0003`0\u0000\u04d5\u04d7\u0005O\u0000\u0000\u04d6\u04d8"+
		"\u0003j5\u0000\u04d7\u04d6\u0001\u0000\u0000\u0000\u04d7\u04d8\u0001\u0000"+
		"\u0000\u0000\u04d8\u04d9\u0001\u0000\u0000\u0000\u04d9\u04da\u0005P\u0000"+
		"\u0000\u04da\u00d1\u0001\u0000\u0000\u0000\u04db\u04dc\u0003z=\u0000\u04dc"+
		"\u04de\u0005O\u0000\u0000\u04dd\u04df\u0003j5\u0000\u04de\u04dd\u0001"+
		"\u0000\u0000\u0000\u04de\u04df\u0001\u0000\u0000\u0000\u04df\u04e0\u0001"+
		"\u0000\u0000\u0000\u04e0\u04e1\u0005P\u0000\u0000\u04e1\u00d3\u0001\u0000"+
		"\u0000\u0000\u04e2\u04e5\u0003Z-\u0000\u04e3\u04e5\u0005I\u0000\u0000"+
		"\u04e4\u04e2\u0001\u0000\u0000\u0000\u04e4\u04e3\u0001\u0000\u0000\u0000"+
		"\u04e5\u04e6\u0001\u0000\u0000\u0000\u04e6\u04e7\u0005S\u0000\u0000\u04e7"+
		"\u04e8\u0003z=\u0000\u04e8\u00d5\u0001\u0000\u0000\u0000\u04e9\u04ea\u0003"+
		"f3\u0000\u04ea\u04eb\u0005M\u0000\u0000\u04eb\u04f0\u0003z=\u0000\u04ec"+
		"\u04ed\u0005R\u0000\u0000\u04ed\u04ef\u0003z=\u0000\u04ee\u04ec\u0001"+
		"\u0000\u0000\u0000\u04ef\u04f2\u0001\u0000\u0000\u0000\u04f0\u04ee\u0001"+
		"\u0000\u0000\u0000\u04f0\u04f1\u0001\u0000\u0000\u0000\u04f1\u04f3\u0001"+
		"\u0000\u0000\u0000\u04f2\u04f0\u0001\u0000\u0000\u0000\u04f3\u04f4\u0005"+
		"N\u0000\u0000\u04f4\u00d7\u0001\u0000\u0000\u0000\u04f5\u04f6\u0005:\u0000"+
		"\u0000\u04f6\u04f7\u0005M\u0000\u0000\u04f7\u04f8\u0005M\u0000\u0000\u04f8"+
		"\u04fd\u0003z=\u0000\u04f9\u04fa\u0005R\u0000\u0000\u04fa\u04fc\u0003"+
		"z=\u0000\u04fb\u04f9\u0001\u0000\u0000\u0000\u04fc\u04ff\u0001\u0000\u0000"+
		"\u0000\u04fd\u04fb\u0001\u0000\u0000\u0000\u04fd\u04fe\u0001\u0000\u0000"+
		"\u0000\u04fe\u0500\u0001\u0000\u0000\u0000\u04ff\u04fd\u0001\u0000\u0000"+
		"\u0000\u0500\u0501\u0005N\u0000\u0000\u0501\u0502\u0005R\u0000\u0000\u0502"+
		"\u0503\u0003z=\u0000\u0503\u0504\u0005N\u0000\u0000\u0504\u00d9\u0001"+
		"\u0000\u0000\u0000\u0505\u0506\u00053\u0000\u0000\u0506\u0507\u0005M\u0000"+
		"\u0000\u0507\u050a\u0003z=\u0000\u0508\u0509\u0005R\u0000\u0000\u0509"+
		"\u050b\u0003z=\u0000\u050a\u0508\u0001\u0000\u0000\u0000\u050b\u050c\u0001"+
		"\u0000\u0000\u0000\u050c\u050a\u0001\u0000\u0000\u0000\u050c\u050d\u0001"+
		"\u0000\u0000\u0000\u050d\u050e\u0001\u0000\u0000\u0000\u050e\u050f\u0005"+
		"N\u0000\u0000\u050f\u00db\u0001\u0000\u0000\u0000\u0510\u0511\u0005\u0007"+
		"\u0000\u0000\u0511\u0512\u0003r9\u0000\u0512\u0513\u0005S\u0000\u0000"+
		"\u0513\u0514\u0003\u0096K\u0000\u0514\u00dd\u0001\u0000\u0000\u0000\u0515"+
		"\u0516\u0007\u0002\u0000\u0000\u0516\u00df\u0001\u0000\u0000\u0000\u0093"+
		"\u00e3\u00e7\u00ec\u00f4\u00ff\u0102\u010f\u0114\u011d\u0123\u012a\u0130"+
		"\u0136\u013b\u014f\u0155\u015a\u0161\u0164\u016a\u0171\u0177\u017c\u0181"+
		"\u0187\u018c\u0195\u019b\u01a0\u01a5\u01ad\u01b1\u01b8\u01bd\u01c5\u01c8"+
		"\u01cf\u01d5\u01db\u01e0\u01ea\u01ed\u01f7\u0206\u0211\u0214\u021d\u0226"+
		"\u022c\u0233\u0237\u023b\u0242\u0246\u024c\u0252\u0256\u0259\u025e\u0264"+
		"\u0268\u026b\u0271\u0277\u027c\u0281\u0289\u028f\u0294\u0299\u029d\u02a2"+
		"\u02a7\u02ae\u02b2\u02b9\u02bd\u02c5\u02cb\u02cf\u02d2\u02da\u02e1\u02e4"+
		"\u02ef\u02f6\u02fd\u0304\u0307\u0312\u0315\u031b\u0322\u0329\u032c\u032f"+
		"\u0334\u033f\u0345\u034b\u0350\u035b\u0361\u0366\u036b\u037a\u037f\u038c"+
		"\u0391\u03a0\u03a6\u03b6\u03bc\u03c3\u03c8\u03cf\u03d7\u03de\u03e6\u03ea"+
		"\u03f7\u0403\u0407\u040c\u0416\u041d\u0422\u0434\u043e\u0445\u0450\u0463"+
		"\u0469\u046b\u048c\u0498\u049f\u04a1\u04a6\u04b0\u04cd\u04d7\u04de\u04e4"+
		"\u04f0\u04fd\u050c";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}