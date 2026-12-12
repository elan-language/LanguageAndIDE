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
		RULE_enumMemberUse = 73, RULE_index = 74, RULE_expression = 75, RULE_term = 76, 
		RULE_chainable = 77, RULE_thisInstance = 78, RULE_opPOWER = 79, RULE_opMULT = 80, 
		RULE_opMOD = 81, RULE_opDIVIDE = 82, RULE_opPLUS = 83, RULE_opMINUS = 84, 
		RULE_opEQUAL = 85, RULE_opNOT_EQUAL = 86, RULE_opGT = 87, RULE_opLT = 88, 
		RULE_opGE = 89, RULE_opLE = 90, RULE_opAND = 91, RULE_opOR = 92, RULE_binaryOperator = 93, 
		RULE_list = 94, RULE_tuple = 95, RULE_dictionary = 96, RULE_kvpList = 97, 
		RULE_kvp = 98, RULE_methodCall = 99, RULE_newInstance = 100, RULE_paramDef = 101, 
		RULE_typeGeneric = 102, RULE_typeFunc = 103, RULE_typeTuple = 104, RULE_lambda = 105, 
		RULE_keyWords = 106;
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
			"term", "chainable", "thisInstance", "opPOWER", "opMULT", "opMOD", "opDIVIDE", 
			"opPLUS", "opMINUS", "opEQUAL", "opNOT_EQUAL", "opGT", "opLT", "opGE", 
			"opLE", "opAND", "opOR", "binaryOperator", "list", "tuple", "dictionary", 
			"kvpList", "kvp", "methodCall", "newInstance", "paramDef", "typeGeneric", 
			"typeFunc", "typeTuple", "lambda", "keyWords"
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
			setState(217);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==CLASS || _la==DEF || ((((_la - 95)) & ~0x3f) == 0 && ((1L << (_la - 95)) & 8589959173L) != 0)) {
				{
				{
				setState(214);
				global();
				}
				}
				setState(219);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(221);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==MAIN) {
				{
				setState(220);
				mainCall();
				}
			}

			setState(226);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==NL) {
				{
				{
				setState(223);
				match(NL);
				}
				}
				setState(228);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(229);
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
			setState(232); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(231);
				global();
				}
				}
				setState(234); 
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
			setState(245);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,4,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(236);
				main();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(237);
				function();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(238);
				test();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(239);
				procedure();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(240);
				constant();
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(241);
				enum_();
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(242);
				concreteClass();
				}
				break;
			case 8:
				enterOuterAlt(_localctx, 8);
				{
				setState(243);
				abstractClass();
				}
				break;
			case 9:
				enterOuterAlt(_localctx, 9);
				{
				setState(244);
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
			setState(248);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_START) {
				{
				setState(247);
				match(GHOSTED_BLOCK_START);
				}
			}

			setState(250);
			match(DEF);
			setState(251);
			match(MAIN);
			setState(252);
			match(OPEN_BRACKET);
			setState(253);
			match(CLOSE_BRACKET);
			setState(254);
			match(ARROW);
			setState(255);
			match(NONE);
			setState(256);
			match(COLON);
			setState(257);
			match(NL);
			setState(261);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & -6919640089966408656L) != 0) || ((((_la - 73)) & ~0x3f) == 0 && ((1L << (_la - 73)) & 36028908641980501L) != 0)) {
				{
				{
				setState(258);
				ordinaryStatement();
				}
				}
				setState(263);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(264);
			match(END_MAIN);
			setState(266);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_END) {
				{
				setState(265);
				match(GHOSTED_BLOCK_END);
				}
			}

			setState(268);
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
			setState(270);
			match(MAIN);
			setState(271);
			match(OPEN_BRACKET);
			setState(272);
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
			setState(275);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_START) {
				{
				setState(274);
				match(GHOSTED_BLOCK_START);
				}
			}

			setState(277);
			match(DEF);
			setState(278);
			methodName();
			setState(279);
			match(OPEN_BRACKET);
			setState(281);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (((((_la - 73)) & ~0x3f) == 0 && ((1L << (_la - 73)) & 20971521L) != 0)) {
				{
				setState(280);
				paramList();
				}
			}

			setState(283);
			match(CLOSE_BRACKET);
			setState(284);
			match(ARROW);
			setState(285);
			type();
			setState(286);
			match(COLON);
			setState(288);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMENT) {
				{
				setState(287);
				commentText();
				}
			}

			setState(290);
			match(NL);
			setState(294);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & -6919640089966408656L) != 0) || ((((_la - 73)) & ~0x3f) == 0 && ((1L << (_la - 73)) & 36028908641980501L) != 0)) {
				{
				{
				setState(291);
				ordinaryStatement();
				}
				}
				setState(296);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(297);
			returnStatement();
			setState(298);
			match(END_FUNCTION);
			setState(300);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_END) {
				{
				setState(299);
				match(GHOSTED_BLOCK_END);
				}
			}

			setState(302);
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
			setState(305);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_START) {
				{
				setState(304);
				match(GHOSTED_BLOCK_START);
				}
			}

			setState(307);
			match(CLASS);
			setState(308);
			testClassName();
			setState(309);
			match(OPEN_BRACKET);
			setState(310);
			match(TESTCASE);
			setState(311);
			match(CLOSE_BRACKET);
			setState(312);
			match(COLON);
			setState(313);
			match(NL);
			setState(314);
			match(DEF);
			setState(315);
			testName();
			setState(316);
			match(OPEN_BRACKET);
			setState(317);
			match(THIS_INSTANCE);
			setState(318);
			match(COLON);
			setState(319);
			testClassName();
			setState(320);
			match(CLOSE_BRACKET);
			setState(321);
			match(ARROW);
			setState(322);
			match(NONE);
			setState(323);
			match(COLON);
			setState(325);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMENT) {
				{
				setState(324);
				commentText();
				}
			}

			setState(327);
			match(NL);
			setState(331);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (((((_la - 73)) & ~0x3f) == 0 && ((1L << (_la - 73)) & 36028831399673857L) != 0)) {
				{
				{
				setState(328);
				testStatement();
				}
				}
				setState(333);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(334);
			match(END_TEST);
			setState(336);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_END) {
				{
				setState(335);
				match(GHOSTED_BLOCK_END);
				}
			}

			setState(338);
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
			setState(343);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,17,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(340);
				assert_();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(341);
				variableDefinition();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(342);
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
			setState(346);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_START) {
				{
				setState(345);
				match(GHOSTED_BLOCK_START);
				}
			}

			setState(348);
			match(DEF);
			setState(349);
			methodName();
			setState(350);
			match(OPEN_BRACKET);
			setState(352);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (((((_la - 73)) & ~0x3f) == 0 && ((1L << (_la - 73)) & 20971521L) != 0)) {
				{
				setState(351);
				paramList();
				}
			}

			setState(354);
			match(CLOSE_BRACKET);
			setState(355);
			match(ARROW);
			setState(356);
			match(NONE);
			setState(357);
			match(COLON);
			setState(359);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMENT) {
				{
				setState(358);
				commentText();
				}
			}

			setState(361);
			match(NL);
			setState(365);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & -6919640089966408656L) != 0) || ((((_la - 73)) & ~0x3f) == 0 && ((1L << (_la - 73)) & 36028908641980501L) != 0)) {
				{
				{
				setState(362);
				ordinaryStatement();
				}
				}
				setState(367);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(368);
			match(END_PROCEDURE);
			setState(370);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_END) {
				{
				setState(369);
				match(GHOSTED_BLOCK_END);
				}
			}

			setState(372);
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
			setState(375);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_LINE) {
				{
				setState(374);
				match(GHOSTED_LINE);
				}
			}

			setState(377);
			identifierDef();
			setState(378);
			match(SINGLE_EQUALS);
			setState(379);
			constantValue();
			setState(381);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMENT) {
				{
				setState(380);
				commentText();
				}
			}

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
			setState(386);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_START) {
				{
				setState(385);
				match(GHOSTED_BLOCK_START);
				}
			}

			setState(388);
			match(CLASS);
			setState(389);
			typeName();
			setState(390);
			match(OPEN_BRACKET);
			setState(391);
			match(ENUM);
			setState(392);
			match(CLOSE_BRACKET);
			setState(393);
			match(COLON);
			setState(395);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMENT) {
				{
				setState(394);
				commentText();
				}
			}

			setState(397);
			match(NL);
			setState(401);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (((((_la - 97)) & ~0x3f) == 0 && ((1L << (_la - 97)) & 2051L) != 0)) {
				{
				{
				setState(398);
				enumMemberDef();
				}
				}
				setState(403);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(404);
			match(END_ENUM);
			setState(406);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_END) {
				{
				setState(405);
				match(GHOSTED_BLOCK_END);
				}
			}

			setState(408);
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
			setState(411);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_START) {
				{
				setState(410);
				match(GHOSTED_BLOCK_START);
				}
			}

			setState(413);
			match(CLASS);
			setState(414);
			((ConcreteClassContext)_localctx).classTypeName = typeName();
			setState(419);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==OPEN_BRACKET) {
				{
				setState(415);
				match(OPEN_BRACKET);
				setState(416);
				((ConcreteClassContext)_localctx).inheritsTypeName = typeName();
				setState(417);
				match(CLOSE_BRACKET);
				}
			}

			setState(421);
			match(COLON);
			setState(423);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMENT) {
				{
				setState(422);
				commentText();
				}
			}

			setState(425);
			match(NL);
			setState(426);
			constructorMember();
			setState(430);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==DEF || ((((_la - 95)) & ~0x3f) == 0 && ((1L << (_la - 95)) & 8589959173L) != 0)) {
				{
				{
				setState(427);
				concreteClassMember();
				}
				}
				setState(432);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(433);
			match(END_CLASS);
			setState(435);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_END) {
				{
				setState(434);
				match(GHOSTED_BLOCK_END);
				}
			}

			setState(437);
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
			setState(443);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,34,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(439);
				property();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(440);
				functionMethod();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(441);
				procedureMethod();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(442);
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
			setState(446);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_START) {
				{
				setState(445);
				match(GHOSTED_BLOCK_START);
				}
			}

			setState(448);
			match(CLASS);
			setState(449);
			((AbstractClassContext)_localctx).classTypeName = typeName();
			{
			setState(450);
			match(OPEN_BRACKET);
			setState(453);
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
				setState(451);
				((AbstractClassContext)_localctx).inheritsTypeName = typeName();
				}
				break;
			case ABC:
				{
				setState(452);
				match(ABC);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(455);
			match(CLOSE_BRACKET);
			}
			setState(457);
			match(COLON);
			setState(459);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMENT) {
				{
				setState(458);
				commentText();
				}
			}

			setState(461);
			match(NL);
			setState(465);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==DEF || ((((_la - 95)) & ~0x3f) == 0 && ((1L << (_la - 95)) & 12884926469L) != 0)) {
				{
				{
				setState(462);
				abstractClassMember();
				}
				}
				setState(467);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(468);
			match(END_CLASS);
			setState(470);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_END) {
				{
				setState(469);
				match(GHOSTED_BLOCK_END);
				}
			}

			setState(472);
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
			setState(480);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,40,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(474);
				property();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(475);
				functionMethod();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(476);
				procedureMethod();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(477);
				abstractFunction();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(478);
				abstractProcedure();
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(479);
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
			setState(483);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_LINE) {
				{
				setState(482);
				match(GHOSTED_LINE);
				}
			}

			setState(485);
			commentText();
			setState(486);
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
			setState(488);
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
			setState(491); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(490);
				selectableStatement();
				}
				}
				setState(493); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & -6919631293873386436L) != 0) || ((((_la - 73)) & ~0x3f) == 0 && ((1L << (_la - 73)) & 36028908641980501L) != 0) );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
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
			setState(508);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,43,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(495);
				variableDefinition();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(496);
				assert_();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(497);
				assignment();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(498);
				ifStatement();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(499);
				elseIfClause();
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(500);
				elseClause();
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(501);
				whileLoop();
				}
				break;
			case 8:
				enterOuterAlt(_localctx, 8);
				{
				setState(502);
				forLoop();
				}
				break;
			case 9:
				enterOuterAlt(_localctx, 9);
				{
				setState(503);
				procedureCall();
				}
				break;
			case 10:
				enterOuterAlt(_localctx, 10);
				{
				setState(504);
				tryStatement();
				}
				break;
			case 11:
				enterOuterAlt(_localctx, 11);
				{
				setState(505);
				catchClause();
				}
				break;
			case 12:
				enterOuterAlt(_localctx, 12);
				{
				setState(506);
				throwStatement();
				}
				break;
			case 13:
				enterOuterAlt(_localctx, 13);
				{
				setState(507);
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
			setState(519);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,44,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(510);
				variableDefinition();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(511);
				assignment();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(512);
				ifStatement();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(513);
				whileLoop();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(514);
				forLoop();
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(515);
				procedureCall();
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(516);
				tryStatement();
				}
				break;
			case 8:
				enterOuterAlt(_localctx, 8);
				{
				setState(517);
				throwStatement();
				}
				break;
			case 9:
				enterOuterAlt(_localctx, 9);
				{
				setState(518);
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
			setState(522);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_LINE) {
				{
				setState(521);
				match(GHOSTED_LINE);
				}
			}

			setState(524);
			identifierDef();
			setState(525);
			match(SINGLE_EQUALS);
			setState(526);
			expression(0);
			setState(527);
			match(VARIABLE_DEFINITION_ANNOTATION);
			setState(528);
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
			setState(531);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_LINE) {
				{
				setState(530);
				match(GHOSTED_LINE);
				}
			}

			setState(533);
			assignable(0);
			setState(534);
			match(SINGLE_EQUALS);
			setState(535);
			expression(0);
			setState(536);
			match(ASSIGNMENT_ANNOTATION);
			setState(537);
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
			setState(540);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_START) {
				{
				setState(539);
				match(GHOSTED_BLOCK_START);
				}
			}

			setState(542);
			match(IF);
			setState(543);
			((IfStatementContext)_localctx).condition = expression(0);
			setState(544);
			match(COLON);
			setState(546);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMENT) {
				{
				setState(545);
				commentText();
				}
			}

			setState(548);
			match(NL);
			setState(549);
			thenClause();
			setState(553);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,49,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(550);
					elseIfClause();
					}
					} 
				}
				setState(555);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,49,_ctx);
			}
			setState(557);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ELSE || _la==GHOSTED_BLOCK_START) {
				{
				setState(556);
				elseClause();
				}
			}

			setState(559);
			match(END_IF);
			setState(561);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_END) {
				{
				setState(560);
				match(GHOSTED_BLOCK_END);
				}
			}

			setState(563);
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
			setState(568);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,52,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(565);
					ordinaryStatement();
					}
					} 
				}
				setState(570);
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
			setState(572);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_START) {
				{
				setState(571);
				match(GHOSTED_BLOCK_START);
				}
			}

			setState(574);
			match(ELIF);
			setState(575);
			expression(0);
			setState(576);
			match(COLON);
			setState(578);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMENT) {
				{
				setState(577);
				commentText();
				}
			}

			setState(580);
			match(NL);
			setState(584);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,55,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(581);
					ordinaryStatement();
					}
					} 
				}
				setState(586);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,55,_ctx);
			}
			setState(588);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_END) {
				{
				setState(587);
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
			setState(591);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_START) {
				{
				setState(590);
				match(GHOSTED_BLOCK_START);
				}
			}

			setState(593);
			match(ELSE);
			setState(594);
			match(COLON);
			setState(596);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMENT) {
				{
				setState(595);
				commentText();
				}
			}

			setState(598);
			match(NL);
			setState(602);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,59,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(599);
					ordinaryStatement();
					}
					} 
				}
				setState(604);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,59,_ctx);
			}
			setState(606);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_END) {
				{
				setState(605);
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
			setState(609);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_START) {
				{
				setState(608);
				match(GHOSTED_BLOCK_START);
				}
			}

			setState(611);
			match(WHILE);
			setState(612);
			expression(0);
			setState(613);
			match(COLON);
			setState(615);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMENT) {
				{
				setState(614);
				commentText();
				}
			}

			setState(617);
			match(NL);
			setState(621);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & -6919640089966408656L) != 0) || ((((_la - 73)) & ~0x3f) == 0 && ((1L << (_la - 73)) & 36028908641980501L) != 0)) {
				{
				{
				setState(618);
				ordinaryStatement();
				}
				}
				setState(623);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(624);
			match(END_WHILE);
			setState(626);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_END) {
				{
				setState(625);
				match(GHOSTED_BLOCK_END);
				}
			}

			setState(628);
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
			setState(631);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_START) {
				{
				setState(630);
				match(GHOSTED_BLOCK_START);
				}
			}

			setState(633);
			match(FOR);
			setState(634);
			identifierDef();
			setState(635);
			match(IN);
			setState(636);
			expression(0);
			setState(637);
			match(COLON);
			setState(639);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMENT) {
				{
				setState(638);
				commentText();
				}
			}

			setState(641);
			match(NL);
			setState(645);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & -6919640089966408656L) != 0) || ((((_la - 73)) & ~0x3f) == 0 && ((1L << (_la - 73)) & 36028908641980501L) != 0)) {
				{
				{
				setState(642);
				ordinaryStatement();
				}
				}
				setState(647);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(648);
			match(END_FOR);
			setState(650);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_END) {
				{
				setState(649);
				match(GHOSTED_BLOCK_END);
				}
			}

			setState(652);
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
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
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
			setState(655);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_LINE) {
				{
				setState(654);
				match(GHOSTED_LINE);
				}
			}

			setState(657);
			expression(0);
			setState(659);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMENT) {
				{
				setState(658);
				commentText();
				}
			}

			setState(661);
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
			setState(664);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_START) {
				{
				setState(663);
				match(GHOSTED_BLOCK_START);
				}
			}

			setState(666);
			match(TRY);
			setState(667);
			match(COLON);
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
			setState(672);
			tryClause();
			setState(674); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(673);
				catchClause();
				}
				}
				setState(676); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==EXCEPT || _la==GHOSTED_BLOCK_START );
			setState(678);
			match(END_TRY);
			setState(680);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_END) {
				{
				setState(679);
				match(GHOSTED_BLOCK_END);
				}
			}

			setState(682);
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
			setState(687);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,75,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(684);
					ordinaryStatement();
					}
					} 
				}
				setState(689);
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
			setState(691);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_START) {
				{
				setState(690);
				match(GHOSTED_BLOCK_START);
				}
			}

			setState(693);
			match(EXCEPT);
			setState(694);
			typeName();
			setState(695);
			match(AS);
			setState(696);
			identifierDef();
			setState(697);
			match(COLON);
			setState(699);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMENT) {
				{
				setState(698);
				commentText();
				}
			}

			setState(701);
			match(NL);
			setState(705);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,78,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(702);
					ordinaryStatement();
					}
					} 
				}
				setState(707);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,78,_ctx);
			}
			setState(709);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_END) {
				{
				setState(708);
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
			setState(712);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_LINE) {
				{
				setState(711);
				match(GHOSTED_LINE);
				}
			}

			setState(714);
			match(RAISE);
			setState(715);
			typeName();
			setState(716);
			match(OPEN_BRACKET);
			setState(717);
			errorMessage();
			setState(718);
			match(CLOSE_BRACKET);
			setState(720);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMENT) {
				{
				setState(719);
				commentText();
				}
			}

			setState(722);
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
			setState(727);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case LITERAL_STRING:
				enterOuterAlt(_localctx, 1);
				{
				setState(724);
				litString();
				}
				break;
			case START_INTERPOLATED_STRING:
				enterOuterAlt(_localctx, 2);
				{
				setState(725);
				interpolatedString();
				}
				break;
			case NAME_STARTING_UNDERSCORE:
			case NAME_STARTING_LC:
				enterOuterAlt(_localctx, 3);
				{
				setState(726);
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
			setState(730);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_LINE) {
				{
				setState(729);
				match(GHOSTED_LINE);
				}
			}

			setState(732);
			match(THIS_INSTANCE);
			setState(733);
			match(DOT);
			setState(734);
			match(ASSERT_EQUAL);
			setState(735);
			match(OPEN_BRACKET);
			setState(736);
			assertActual();
			setState(737);
			match(COMMA);
			setState(738);
			assertExpected();
			setState(739);
			match(CLOSE_BRACKET);
			setState(741);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMENT) {
				{
				setState(740);
				commentText();
				}
			}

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
			setState(745);
			match(RETURN);
			setState(746);
			expression(0);
			setState(748);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMENT) {
				{
				setState(747);
				commentText();
				}
			}

			setState(750);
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
			setState(753); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(752);
				selectableMember();
				}
				}
				setState(755); 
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
			setState(762);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,87,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(757);
				property();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(758);
				functionMethod();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(759);
				procedureMethod();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(760);
				abstractFunction();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(761);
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
			setState(765);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_START) {
				{
				setState(764);
				match(GHOSTED_BLOCK_START);
				}
			}

			setState(767);
			match(DEF);
			setState(768);
			match(INIT);
			setState(769);
			match(OPEN_BRACKET);
			setState(770);
			memberParamList();
			setState(771);
			match(CLOSE_BRACKET);
			setState(772);
			match(ARROW);
			setState(773);
			match(NONE);
			setState(774);
			match(COLON);
			setState(776);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMENT) {
				{
				setState(775);
				commentText();
				}
			}

			setState(779);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_END) {
				{
				setState(778);
				match(GHOSTED_BLOCK_END);
				}
			}

			setState(781);
			match(NL);
			setState(785);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & -6919640089966408656L) != 0) || ((((_la - 73)) & ~0x3f) == 0 && ((1L << (_la - 73)) & 36028908641980501L) != 0)) {
				{
				{
				setState(782);
				ordinaryStatement();
				}
				}
				setState(787);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(788);
			match(END_CONSTRUCTOR);
			setState(789);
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
			setState(792);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_LINE) {
				{
				setState(791);
				match(GHOSTED_LINE);
				}
			}

			setState(794);
			identifierDef();
			setState(795);
			match(COLON);
			setState(796);
			type();
			setState(799);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==SINGLE_EQUALS) {
				{
				setState(797);
				match(SINGLE_EQUALS);
				setState(798);
				constantValue();
				}
			}

			setState(802);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==PRIVATE_ANNOTATION) {
				{
				setState(801);
				match(PRIVATE_ANNOTATION);
				}
			}

			setState(805);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMENT) {
				{
				setState(804);
				commentText();
				}
			}

			setState(807);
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
			setState(810);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_START) {
				{
				setState(809);
				match(GHOSTED_BLOCK_START);
				}
			}

			setState(812);
			match(DEF);
			setState(813);
			methodName();
			setState(814);
			match(OPEN_BRACKET);
			setState(815);
			memberParamList();
			setState(816);
			match(CLOSE_BRACKET);
			setState(817);
			match(ARROW);
			setState(818);
			type();
			setState(819);
			match(COLON);
			setState(821);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==PRIVATE_ANNOTATION) {
				{
				setState(820);
				match(PRIVATE_ANNOTATION);
				}
			}

			setState(823);
			match(NL);
			setState(827);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & -6919640089966408656L) != 0) || ((((_la - 73)) & ~0x3f) == 0 && ((1L << (_la - 73)) & 36028908641980501L) != 0)) {
				{
				{
				setState(824);
				ordinaryStatement();
				}
				}
				setState(829);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(830);
			returnStatement();
			setState(831);
			match(END_FUNCTION);
			setState(833);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_END) {
				{
				setState(832);
				match(GHOSTED_BLOCK_END);
				}
			}

			setState(835);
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
			setState(838);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_START) {
				{
				setState(837);
				match(GHOSTED_BLOCK_START);
				}
			}

			setState(840);
			match(DEF);
			setState(841);
			methodName();
			setState(842);
			match(OPEN_BRACKET);
			setState(843);
			memberParamList();
			setState(844);
			match(CLOSE_BRACKET);
			setState(845);
			match(ARROW);
			setState(846);
			match(NONE);
			setState(847);
			match(COLON);
			setState(849);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==PRIVATE_ANNOTATION) {
				{
				setState(848);
				match(PRIVATE_ANNOTATION);
				}
			}

			setState(851);
			match(NL);
			setState(855);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & -6919640089966408656L) != 0) || ((((_la - 73)) & ~0x3f) == 0 && ((1L << (_la - 73)) & 36028908641980501L) != 0)) {
				{
				{
				setState(852);
				ordinaryStatement();
				}
				}
				setState(857);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(858);
			match(END_PROCEDURE);
			setState(860);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_BLOCK_END) {
				{
				setState(859);
				match(GHOSTED_BLOCK_END);
				}
			}

			setState(862);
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
			setState(865);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_LINE) {
				{
				setState(864);
				match(GHOSTED_LINE);
				}
			}

			setState(867);
			match(ABSTRACT_METHOD);
			setState(868);
			match(NL);
			setState(869);
			match(DEF);
			setState(870);
			methodName();
			setState(871);
			match(OPEN_BRACKET);
			setState(872);
			memberParamList();
			setState(873);
			match(CLOSE_BRACKET);
			setState(874);
			match(ARROW);
			setState(875);
			type();
			setState(876);
			match(COLON);
			setState(877);
			match(NL);
			setState(878);
			match(PASS);
			setState(880);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMENT) {
				{
				setState(879);
				commentText();
				}
			}

			setState(882);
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
			setState(885);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_LINE) {
				{
				setState(884);
				match(GHOSTED_LINE);
				}
			}

			setState(887);
			match(ABSTRACT_METHOD);
			setState(888);
			match(NL);
			setState(889);
			match(DEF);
			setState(890);
			methodName();
			setState(891);
			match(OPEN_BRACKET);
			setState(892);
			memberParamList();
			setState(893);
			match(CLOSE_BRACKET);
			setState(894);
			match(ARROW);
			setState(895);
			match(NONE);
			setState(896);
			match(COLON);
			setState(898);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==PRIVATE_ANNOTATION) {
				{
				setState(897);
				match(PRIVATE_ANNOTATION);
				}
			}

			setState(900);
			match(NL);
			setState(901);
			match(PASS);
			setState(903);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMENT) {
				{
				setState(902);
				commentText();
				}
			}

			setState(905);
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
			setState(907);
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
			setState(909);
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
			setState(911);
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
			setState(918);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case NAME_STARTING_UNDERSCORE:
			case NAME_STARTING_LC:
				{
				_localctx = new SimpleAssignableContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;

				setState(914);
				identifierUse();
				}
				break;
			case THIS_INSTANCE:
				{
				_localctx = new ThisAssignableContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(915);
				match(THIS_INSTANCE);
				setState(916);
				match(DOT);
				setState(917);
				identifierUse();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			_ctx.stop = _input.LT(-1);
			setState(924);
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
					setState(920);
					if (!(precpred(_ctx, 1))) throw new FailedPredicateException(this, "precpred(_ctx, 1)");
					setState(921);
					index();
					}
					} 
				}
				setState(926);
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
			setState(927);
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
			setState(929);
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
			setState(931);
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
			setState(940);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case INT_NAME:
				_localctx = new IntTypeNameContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(933);
				match(INT_NAME);
				}
				break;
			case FLOAT_NAME:
				_localctx = new FloatTypeNameContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(934);
				match(FLOAT_NAME);
				}
				break;
			case BOOL_NAME:
				_localctx = new BoolTypeNameContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(935);
				match(BOOL_NAME);
				}
				break;
			case STRING_NAME:
				_localctx = new StringTypeNameContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(936);
				match(STRING_NAME);
				}
				break;
			case LIST_NAME:
				_localctx = new ListTypeNameContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(937);
				match(LIST_NAME);
				}
				break;
			case DICT_NAME:
				_localctx = new DictTypeNameContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(938);
				match(DICT_NAME);
				}
				break;
			case NAME_STARTING_UC:
				_localctx = new UdtTypeNameContext(_localctx);
				enterOuterAlt(_localctx, 7);
				{
				setState(939);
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
			setState(946);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case TRUE:
			case FALSE:
				enterOuterAlt(_localctx, 1);
				{
				setState(942);
				litBoolean();
				}
				break;
			case LITERAL_BINARY:
			case LITERAL_HEX:
			case LITERAL_INTEGER:
				enterOuterAlt(_localctx, 2);
				{
				setState(943);
				litInt();
				}
				break;
			case LITERAL_FLOAT:
				enterOuterAlt(_localctx, 3);
				{
				setState(944);
				litFloat();
				}
				break;
			case LITERAL_STRING:
				enterOuterAlt(_localctx, 4);
				{
				setState(945);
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
			setState(948);
			argument();
			setState(953);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(949);
				match(COMMA);
				setState(950);
				argument();
				}
				}
				setState(955);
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
			setState(958);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case LAMBDA:
				enterOuterAlt(_localctx, 1);
				{
				setState(956);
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
				setState(957);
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
			setState(960);
			paramDef();
			setState(965);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(961);
				match(COMMA);
				setState(962);
				paramDef();
				}
				}
				setState(967);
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
			setState(968);
			match(THIS_INSTANCE);
			setState(969);
			match(COLON);
			setState(970);
			type();
			setState(973);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMA) {
				{
				setState(971);
				match(COMMA);
				setState(972);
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
			setState(975);
			identifierDef();
			setState(980);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(976);
				match(COMMA);
				setState(977);
				identifierDef();
				}
				}
				setState(982);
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
			setState(983);
			expression(0);
			setState(988);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(984);
				match(COMMA);
				setState(985);
				expression(0);
				}
				}
				setState(990);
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
			setState(992);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==GHOSTED_LINE) {
				{
				setState(991);
				match(GHOSTED_LINE);
				}
			}

			setState(994);
			enumMemberName();
			setState(995);
			match(SINGLE_EQUALS);
			setState(996);
			litInt();
			setState(997);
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
			setState(999);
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
			setState(1005);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,120,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(1001);
				typeTuple();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(1002);
				typeName();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(1003);
				typeGeneric();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(1004);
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
			setState(1007);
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
			setState(1009);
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
			setState(1017);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case TRUE:
			case FALSE:
				enterOuterAlt(_localctx, 1);
				{
				setState(1011);
				litBoolean();
				}
				break;
			case LITERAL_BINARY:
			case LITERAL_HEX:
			case LITERAL_INTEGER:
				enterOuterAlt(_localctx, 2);
				{
				setState(1012);
				litInt();
				}
				break;
			case LITERAL_FLOAT:
				enterOuterAlt(_localctx, 3);
				{
				setState(1013);
				litFloat();
				}
				break;
			case LITERAL_STRING:
				enterOuterAlt(_localctx, 4);
				{
				setState(1014);
				litString();
				}
				break;
			case START_INTERPOLATED_STRING:
				enterOuterAlt(_localctx, 5);
				{
				setState(1015);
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
				setState(1016);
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
			setState(1021);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case TRUE:
				_localctx = new LitBooleanTrueContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(1019);
				match(TRUE);
				}
				break;
			case FALSE:
				_localctx = new LitBooleanFalseContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(1020);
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
			setState(1026);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case LITERAL_INTEGER:
				_localctx = new LitIntegerContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(1023);
				match(LITERAL_INTEGER);
				}
				break;
			case LITERAL_BINARY:
				_localctx = new LitBinaryContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(1024);
				match(LITERAL_BINARY);
				}
				break;
			case LITERAL_HEX:
				_localctx = new LitHexContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(1025);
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
			setState(1028);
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
			setState(1030);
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
			setState(1032);
			match(START_INTERPOLATED_STRING);
			setState(1036);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==OPEN_BRACE || _la==Grapheme) {
				{
				{
				setState(1033);
				segment();
				}
				}
				setState(1038);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(1039);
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
			setState(1043);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case Grapheme:
				enterOuterAlt(_localctx, 1);
				{
				setState(1041);
				interpolatedStringText();
				}
				break;
			case OPEN_BRACE:
				enterOuterAlt(_localctx, 2);
				{
				setState(1042);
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
			setState(1046); 
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					{
					setState(1045);
					match(Grapheme);
					}
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(1048); 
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
			setState(1050);
			match(OPEN_BRACE);
			setState(1051);
			expression(0);
			setState(1052);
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
			setState(1054);
			typeName();
			setState(1055);
			match(DOT);
			setState(1056);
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
			setState(1058);
			match(OPEN_SQ_BRACKET);
			setState(1059);
			expression(0);
			setState(1060);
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
	public static class NegateLogicalContext extends ExpressionContext {
		public TerminalNode NOT() { return getToken(PythonParser.NOT, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public NegateLogicalContext(ExpressionContext ctx) { copyFrom(ctx); }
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
	public static class NegateNumericContext extends ExpressionContext {
		public TerminalNode MINUS() { return getToken(PythonParser.MINUS, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public NegateNumericContext(ExpressionContext ctx) { copyFrom(ctx); }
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
			setState(1068);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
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
			case THIS_INSTANCE:
			case OPEN_BRACE:
			case OPEN_SQ_BRACKET:
			case OPEN_BRACKET:
			case NAME_STARTING_UNDERSCORE:
			case NAME_STARTING_LC:
			case NAME_STARTING_UC:
			case LITERAL_BINARY:
			case LITERAL_HEX:
			case LITERAL_INTEGER:
			case LITERAL_FLOAT:
			case START_INTERPOLATED_STRING:
			case LITERAL_STRING:
				{
				_localctx = new TermExpressionContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;

				setState(1063);
				term(0);
				}
				break;
			case MINUS:
				{
				_localctx = new NegateNumericContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(1064);
				match(MINUS);
				setState(1065);
				expression(9);
				}
				break;
			case NOT:
				{
				_localctx = new NegateLogicalContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(1066);
				match(NOT);
				setState(1067);
				expression(4);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			_ctx.stop = _input.LT(-1);
			setState(1123);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,133,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(1121);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,132,_ctx) ) {
					case 1:
						{
						_localctx = new PowerExpressionContext(new ExpressionContext(_parentctx, _parentState));
						((PowerExpressionContext)_localctx).left = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(1070);
						if (!(precpred(_ctx, 8))) throw new FailedPredicateException(this, "precpred(_ctx, 8)");
						setState(1071);
						opPOWER();
						setState(1072);
						((PowerExpressionContext)_localctx).right = expression(9);
						}
						break;
					case 2:
						{
						_localctx = new MultDivModExpressionContext(new ExpressionContext(_parentctx, _parentState));
						((MultDivModExpressionContext)_localctx).left = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(1074);
						if (!(precpred(_ctx, 7))) throw new FailedPredicateException(this, "precpred(_ctx, 7)");
						setState(1078);
						_errHandler.sync(this);
						switch (_input.LA(1)) {
						case MULT:
							{
							setState(1075);
							opMULT();
							}
							break;
						case DIVIDE:
							{
							setState(1076);
							opDIVIDE();
							}
							break;
						case MOD:
							{
							setState(1077);
							opMOD();
							}
							break;
						default:
							throw new NoViableAltException(this);
						}
						setState(1080);
						((MultDivModExpressionContext)_localctx).right = expression(8);
						}
						break;
					case 3:
						{
						_localctx = new AddSubtractExpressionContext(new ExpressionContext(_parentctx, _parentState));
						((AddSubtractExpressionContext)_localctx).left = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(1082);
						if (!(precpred(_ctx, 6))) throw new FailedPredicateException(this, "precpred(_ctx, 6)");
						setState(1085);
						_errHandler.sync(this);
						switch (_input.LA(1)) {
						case PLUS:
							{
							setState(1083);
							opPLUS();
							}
							break;
						case MINUS:
							{
							setState(1084);
							opMINUS();
							}
							break;
						default:
							throw new NoViableAltException(this);
						}
						setState(1087);
						((AddSubtractExpressionContext)_localctx).right = expression(7);
						}
						break;
					case 4:
						{
						_localctx = new ComparisonExpressionContext(new ExpressionContext(_parentctx, _parentState));
						((ComparisonExpressionContext)_localctx).left = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(1089);
						if (!(precpred(_ctx, 5))) throw new FailedPredicateException(this, "precpred(_ctx, 5)");
						setState(1096);
						_errHandler.sync(this);
						switch (_input.LA(1)) {
						case EQUAL:
							{
							setState(1090);
							opEQUAL();
							}
							break;
						case NOT_EQUAL:
							{
							setState(1091);
							opNOT_EQUAL();
							}
							break;
						case GT:
							{
							setState(1092);
							opGT();
							}
							break;
						case LT:
							{
							setState(1093);
							opLT();
							}
							break;
						case GE:
							{
							setState(1094);
							opGE();
							}
							break;
						case LE:
							{
							setState(1095);
							opLE();
							}
							break;
						default:
							throw new NoViableAltException(this);
						}
						setState(1098);
						((ComparisonExpressionContext)_localctx).right = expression(6);
						}
						break;
					case 5:
						{
						_localctx = new AndExpressionContext(new ExpressionContext(_parentctx, _parentState));
						((AndExpressionContext)_localctx).left = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(1100);
						if (!(precpred(_ctx, 3))) throw new FailedPredicateException(this, "precpred(_ctx, 3)");
						setState(1101);
						opAND();
						setState(1102);
						((AndExpressionContext)_localctx).right = expression(4);
						}
						break;
					case 6:
						{
						_localctx = new OrExpressionContext(new ExpressionContext(_parentctx, _parentState));
						((OrExpressionContext)_localctx).left = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(1104);
						if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
						setState(1105);
						opOR();
						setState(1106);
						((OrExpressionContext)_localctx).right = expression(3);
						}
						break;
					case 7:
						{
						_localctx = new IfExpressionContext(new ExpressionContext(_parentctx, _parentState));
						((IfExpressionContext)_localctx).trueExpr = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(1108);
						if (!(precpred(_ctx, 1))) throw new FailedPredicateException(this, "precpred(_ctx, 1)");
						setState(1109);
						match(IF);
						setState(1110);
						((IfExpressionContext)_localctx).condition = expression(0);
						setState(1115);
						_errHandler.sync(this);
						_la = _input.LA(1);
						while (_la==ELIF) {
							{
							{
							setState(1111);
							match(ELIF);
							setState(1112);
							((IfExpressionContext)_localctx).elifCondition = expression(0);
							}
							}
							setState(1117);
							_errHandler.sync(this);
							_la = _input.LA(1);
						}
						setState(1118);
						match(ELSE);
						setState(1119);
						((IfExpressionContext)_localctx).falseExpr = expression(2);
						}
						break;
					}
					} 
				}
				setState(1125);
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
	public static class MethodCallTermContext extends TermContext {
		public MethodCallContext methodCall() {
			return getRuleContext(MethodCallContext.class,0);
		}
		public MethodCallTermContext(TermContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class IdentifierUseTermContext extends TermContext {
		public IdentifierUseContext identifierUse() {
			return getRuleContext(IdentifierUseContext.class,0);
		}
		public IdentifierUseTermContext(TermContext ctx) { copyFrom(ctx); }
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
	public static class BracketedExpressionContext extends TermContext {
		public TerminalNode OPEN_BRACKET() { return getToken(PythonParser.OPEN_BRACKET, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode CLOSE_BRACKET() { return getToken(PythonParser.CLOSE_BRACKET, 0); }
		public BracketedExpressionContext(TermContext ctx) { copyFrom(ctx); }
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
	public static class NewInstanceExpressionContext extends TermContext {
		public NewInstanceContext newInstance() {
			return getRuleContext(NewInstanceContext.class,0);
		}
		public NewInstanceExpressionContext(TermContext ctx) { copyFrom(ctx); }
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
		int _startState = 152;
		enterRecursionRule(_localctx, 152, RULE_term, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(1139);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,134,_ctx) ) {
			case 1:
				{
				_localctx = new BracketedExpressionContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;

				setState(1127);
				match(OPEN_BRACKET);
				setState(1128);
				expression(0);
				setState(1129);
				match(CLOSE_BRACKET);
				}
				break;
			case 2:
				{
				_localctx = new ListTermContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(1131);
				list();
				}
				break;
			case 3:
				{
				_localctx = new DictionaryTermContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(1132);
				dictionary();
				}
				break;
			case 4:
				{
				_localctx = new TupleTermContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(1133);
				tuple();
				}
				break;
			case 5:
				{
				_localctx = new MethodCallTermContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(1134);
				methodCall();
				}
				break;
			case 6:
				{
				_localctx = new NewInstanceExpressionContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(1135);
				newInstance();
				}
				break;
			case 7:
				{
				_localctx = new ThisInstanceTermContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(1136);
				thisInstance();
				}
				break;
			case 8:
				{
				_localctx = new LitValueTermContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(1137);
				litValue();
				}
				break;
			case 9:
				{
				_localctx = new IdentifierUseTermContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(1138);
				identifierUse();
				}
				break;
			}
			_ctx.stop = _input.LT(-1);
			setState(1148);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,136,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(1146);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,135,_ctx) ) {
					case 1:
						{
						_localctx = new IndexedTermContext(new TermContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_term);
						setState(1141);
						if (!(precpred(_ctx, 5))) throw new FailedPredicateException(this, "precpred(_ctx, 5)");
						setState(1142);
						index();
						}
						break;
					case 2:
						{
						_localctx = new ChainableTermContext(new TermContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_term);
						setState(1143);
						if (!(precpred(_ctx, 4))) throw new FailedPredicateException(this, "precpred(_ctx, 4)");
						setState(1144);
						match(DOT);
						setState(1145);
						chainable();
						}
						break;
					}
					} 
				}
				setState(1150);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,136,_ctx);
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
		enterRule(_localctx, 154, RULE_chainable);
		try {
			setState(1153);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,137,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(1151);
				identifierUse();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(1152);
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
		enterRule(_localctx, 156, RULE_thisInstance);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1155);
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
	public static class OpPOWERContext extends ParserRuleContext {
		public TerminalNode POWER() { return getToken(PythonParser.POWER, 0); }
		public OpPOWERContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_opPOWER; }
	}

	public final OpPOWERContext opPOWER() throws RecognitionException {
		OpPOWERContext _localctx = new OpPOWERContext(_ctx, getState());
		enterRule(_localctx, 158, RULE_opPOWER);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1157);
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
		enterRule(_localctx, 160, RULE_opMULT);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1159);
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
		enterRule(_localctx, 162, RULE_opMOD);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1161);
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
		enterRule(_localctx, 164, RULE_opDIVIDE);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1163);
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
		enterRule(_localctx, 166, RULE_opPLUS);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1165);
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
		enterRule(_localctx, 168, RULE_opMINUS);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1167);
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
		enterRule(_localctx, 170, RULE_opEQUAL);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1169);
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
		enterRule(_localctx, 172, RULE_opNOT_EQUAL);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1171);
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
		enterRule(_localctx, 174, RULE_opGT);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1173);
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
		enterRule(_localctx, 176, RULE_opLT);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1175);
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
		enterRule(_localctx, 178, RULE_opGE);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1177);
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
		enterRule(_localctx, 180, RULE_opLE);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1179);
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
		enterRule(_localctx, 182, RULE_opAND);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1181);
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
		enterRule(_localctx, 184, RULE_opOR);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1183);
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
		enterRule(_localctx, 186, RULE_binaryOperator);
		try {
			setState(1187);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case REF_EQUAL:
				_localctx = new OpREF_EQUALContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(1185);
				match(REF_EQUAL);
				}
				break;
			case REF_NOT_EQUAL:
				_localctx = new OpREF_NOT_EQUALContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(1186);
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
		enterRule(_localctx, 188, RULE_list);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1189);
			match(OPEN_SQ_BRACKET);
			setState(1190);
			expressionList();
			setState(1191);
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
		enterRule(_localctx, 190, RULE_tuple);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1193);
			match(OPEN_BRACKET);
			setState(1194);
			expressionList();
			setState(1195);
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
		enterRule(_localctx, 192, RULE_dictionary);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1197);
			match(OPEN_BRACE);
			setState(1198);
			kvpList();
			setState(1199);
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
		enterRule(_localctx, 194, RULE_kvpList);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1201);
			kvp();
			setState(1206);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(1202);
				match(COMMA);
				setState(1203);
				kvp();
				}
				}
				setState(1208);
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
		enterRule(_localctx, 196, RULE_kvp);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1209);
			((KvpContext)_localctx).key = expression(0);
			setState(1210);
			match(COLON);
			setState(1211);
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
		enterRule(_localctx, 198, RULE_methodCall);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1213);
			methodName();
			setState(1214);
			match(OPEN_BRACKET);
			setState(1216);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & -6919780827454766976L) != 0) || ((((_la - 73)) & ~0x3f) == 0 && ((1L << (_la - 73)) & 8543801429L) != 0)) {
				{
				setState(1215);
				argList();
				}
			}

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
		enterRule(_localctx, 200, RULE_newInstance);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1220);
			type();
			setState(1221);
			match(OPEN_BRACKET);
			setState(1223);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & -6919780827454766976L) != 0) || ((((_la - 73)) & ~0x3f) == 0 && ((1L << (_la - 73)) & 8543801429L) != 0)) {
				{
				setState(1222);
				argList();
				}
			}

			setState(1225);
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
		enterRule(_localctx, 202, RULE_paramDef);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1229);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case NAME_STARTING_UNDERSCORE:
			case NAME_STARTING_LC:
				{
				setState(1227);
				identifierDef();
				}
				break;
			case THIS_INSTANCE:
				{
				setState(1228);
				match(THIS_INSTANCE);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(1231);
			match(COLON);
			setState(1232);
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
		enterRule(_localctx, 204, RULE_typeGeneric);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1234);
			typeName();
			setState(1235);
			match(OPEN_SQ_BRACKET);
			setState(1236);
			type();
			setState(1241);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(1237);
				match(COMMA);
				setState(1238);
				type();
				}
				}
				setState(1243);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(1244);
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
		enterRule(_localctx, 206, RULE_typeFunc);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1246);
			match(FUNC_NAME);
			setState(1247);
			match(OPEN_SQ_BRACKET);
			setState(1248);
			match(OPEN_SQ_BRACKET);
			setState(1249);
			type();
			setState(1254);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(1250);
				match(COMMA);
				setState(1251);
				type();
				}
				}
				setState(1256);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(1257);
			match(CLOSE_SQ_BRACKET);
			setState(1258);
			match(COMMA);
			setState(1259);
			type();
			setState(1260);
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
		enterRule(_localctx, 208, RULE_typeTuple);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1262);
			match(TUPLE);
			setState(1263);
			match(OPEN_SQ_BRACKET);
			setState(1264);
			type();
			setState(1267); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(1265);
				match(COMMA);
				setState(1266);
				type();
				}
				}
				setState(1269); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==COMMA );
			setState(1271);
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
		enterRule(_localctx, 210, RULE_lambda);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1273);
			match(LAMBDA);
			setState(1274);
			identifierList();
			setState(1275);
			match(COLON);
			setState(1276);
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
		enterRule(_localctx, 212, RULE_keyWords);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1278);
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
		case 76:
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
			return precpred(_ctx, 3);
		case 6:
			return precpred(_ctx, 2);
		case 7:
			return precpred(_ctx, 1);
		}
		return true;
	}
	private boolean term_sempred(TermContext _localctx, int predIndex) {
		switch (predIndex) {
		case 8:
			return precpred(_ctx, 5);
		case 9:
			return precpred(_ctx, 4);
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u0001\u0083\u0501\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001"+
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
		"h\u0002i\u0007i\u0002j\u0007j\u0001\u0000\u0005\u0000\u00d8\b\u0000\n"+
		"\u0000\f\u0000\u00db\t\u0000\u0001\u0000\u0003\u0000\u00de\b\u0000\u0001"+
		"\u0000\u0005\u0000\u00e1\b\u0000\n\u0000\f\u0000\u00e4\t\u0000\u0001\u0000"+
		"\u0001\u0000\u0001\u0001\u0004\u0001\u00e9\b\u0001\u000b\u0001\f\u0001"+
		"\u00ea\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0003\u0002\u00f6\b\u0002\u0001"+
		"\u0003\u0003\u0003\u00f9\b\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001"+
		"\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0005"+
		"\u0003\u0104\b\u0003\n\u0003\f\u0003\u0107\t\u0003\u0001\u0003\u0001\u0003"+
		"\u0003\u0003\u010b\b\u0003\u0001\u0003\u0001\u0003\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0004\u0001\u0005\u0003\u0005\u0114\b\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0003\u0005\u011a\b\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0003\u0005\u0121\b\u0005"+
		"\u0001\u0005\u0001\u0005\u0005\u0005\u0125\b\u0005\n\u0005\f\u0005\u0128"+
		"\t\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0003\u0005\u012d\b\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0006\u0003\u0006\u0132\b\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0003\u0006"+
		"\u0146\b\u0006\u0001\u0006\u0001\u0006\u0005\u0006\u014a\b\u0006\n\u0006"+
		"\f\u0006\u014d\t\u0006\u0001\u0006\u0001\u0006\u0003\u0006\u0151\b\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0007\u0001\u0007\u0001\u0007\u0003\u0007"+
		"\u0158\b\u0007\u0001\b\u0003\b\u015b\b\b\u0001\b\u0001\b\u0001\b\u0001"+
		"\b\u0003\b\u0161\b\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0003\b\u0168"+
		"\b\b\u0001\b\u0001\b\u0005\b\u016c\b\b\n\b\f\b\u016f\t\b\u0001\b\u0001"+
		"\b\u0003\b\u0173\b\b\u0001\b\u0001\b\u0001\t\u0003\t\u0178\b\t\u0001\t"+
		"\u0001\t\u0001\t\u0001\t\u0003\t\u017e\b\t\u0001\t\u0001\t\u0001\n\u0003"+
		"\n\u0183\b\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0003"+
		"\n\u018c\b\n\u0001\n\u0001\n\u0005\n\u0190\b\n\n\n\f\n\u0193\t\n\u0001"+
		"\n\u0001\n\u0003\n\u0197\b\n\u0001\n\u0001\n\u0001\u000b\u0003\u000b\u019c"+
		"\b\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001"+
		"\u000b\u0003\u000b\u01a4\b\u000b\u0001\u000b\u0001\u000b\u0003\u000b\u01a8"+
		"\b\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0005\u000b\u01ad\b\u000b"+
		"\n\u000b\f\u000b\u01b0\t\u000b\u0001\u000b\u0001\u000b\u0003\u000b\u01b4"+
		"\b\u000b\u0001\u000b\u0001\u000b\u0001\f\u0001\f\u0001\f\u0001\f\u0003"+
		"\f\u01bc\b\f\u0001\r\u0003\r\u01bf\b\r\u0001\r\u0001\r\u0001\r\u0001\r"+
		"\u0001\r\u0003\r\u01c6\b\r\u0001\r\u0001\r\u0001\r\u0001\r\u0003\r\u01cc"+
		"\b\r\u0001\r\u0001\r\u0005\r\u01d0\b\r\n\r\f\r\u01d3\t\r\u0001\r\u0001"+
		"\r\u0003\r\u01d7\b\r\u0001\r\u0001\r\u0001\u000e\u0001\u000e\u0001\u000e"+
		"\u0001\u000e\u0001\u000e\u0001\u000e\u0003\u000e\u01e1\b\u000e\u0001\u000f"+
		"\u0003\u000f\u01e4\b\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u0010"+
		"\u0001\u0010\u0001\u0011\u0004\u0011\u01ec\b\u0011\u000b\u0011\f\u0011"+
		"\u01ed\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001"+
		"\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001"+
		"\u0012\u0001\u0012\u0003\u0012\u01fd\b\u0012\u0001\u0013\u0001\u0013\u0001"+
		"\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001"+
		"\u0013\u0003\u0013\u0208\b\u0013\u0001\u0014\u0003\u0014\u020b\b\u0014"+
		"\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014"+
		"\u0001\u0015\u0003\u0015\u0214\b\u0015\u0001\u0015\u0001\u0015\u0001\u0015"+
		"\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0016\u0003\u0016\u021d\b\u0016"+
		"\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0003\u0016\u0223\b\u0016"+
		"\u0001\u0016\u0001\u0016\u0001\u0016\u0005\u0016\u0228\b\u0016\n\u0016"+
		"\f\u0016\u022b\t\u0016\u0001\u0016\u0003\u0016\u022e\b\u0016\u0001\u0016"+
		"\u0001\u0016\u0003\u0016\u0232\b\u0016\u0001\u0016\u0001\u0016\u0001\u0017"+
		"\u0005\u0017\u0237\b\u0017\n\u0017\f\u0017\u023a\t\u0017\u0001\u0018\u0003"+
		"\u0018\u023d\b\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0003"+
		"\u0018\u0243\b\u0018\u0001\u0018\u0001\u0018\u0005\u0018\u0247\b\u0018"+
		"\n\u0018\f\u0018\u024a\t\u0018\u0001\u0018\u0003\u0018\u024d\b\u0018\u0001"+
		"\u0019\u0003\u0019\u0250\b\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0003"+
		"\u0019\u0255\b\u0019\u0001\u0019\u0001\u0019\u0005\u0019\u0259\b\u0019"+
		"\n\u0019\f\u0019\u025c\t\u0019\u0001\u0019\u0003\u0019\u025f\b\u0019\u0001"+
		"\u001a\u0003\u001a\u0262\b\u001a\u0001\u001a\u0001\u001a\u0001\u001a\u0001"+
		"\u001a\u0003\u001a\u0268\b\u001a\u0001\u001a\u0001\u001a\u0005\u001a\u026c"+
		"\b\u001a\n\u001a\f\u001a\u026f\t\u001a\u0001\u001a\u0001\u001a\u0003\u001a"+
		"\u0273\b\u001a\u0001\u001a\u0001\u001a\u0001\u001b\u0003\u001b\u0278\b"+
		"\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001"+
		"\u001b\u0003\u001b\u0280\b\u001b\u0001\u001b\u0001\u001b\u0005\u001b\u0284"+
		"\b\u001b\n\u001b\f\u001b\u0287\t\u001b\u0001\u001b\u0001\u001b\u0003\u001b"+
		"\u028b\b\u001b\u0001\u001b\u0001\u001b\u0001\u001c\u0003\u001c\u0290\b"+
		"\u001c\u0001\u001c\u0001\u001c\u0003\u001c\u0294\b\u001c\u0001\u001c\u0001"+
		"\u001c\u0001\u001d\u0003\u001d\u0299\b\u001d\u0001\u001d\u0001\u001d\u0001"+
		"\u001d\u0003\u001d\u029e\b\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0004"+
		"\u001d\u02a3\b\u001d\u000b\u001d\f\u001d\u02a4\u0001\u001d\u0001\u001d"+
		"\u0003\u001d\u02a9\b\u001d\u0001\u001d\u0001\u001d\u0001\u001e\u0005\u001e"+
		"\u02ae\b\u001e\n\u001e\f\u001e\u02b1\t\u001e\u0001\u001f\u0003\u001f\u02b4"+
		"\b\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0001"+
		"\u001f\u0003\u001f\u02bc\b\u001f\u0001\u001f\u0001\u001f\u0005\u001f\u02c0"+
		"\b\u001f\n\u001f\f\u001f\u02c3\t\u001f\u0001\u001f\u0003\u001f\u02c6\b"+
		"\u001f\u0001 \u0003 \u02c9\b \u0001 \u0001 \u0001 \u0001 \u0001 \u0001"+
		" \u0003 \u02d1\b \u0001 \u0001 \u0001!\u0001!\u0001!\u0003!\u02d8\b!\u0001"+
		"\"\u0003\"\u02db\b\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001"+
		"\"\u0001\"\u0001\"\u0003\"\u02e6\b\"\u0001\"\u0001\"\u0001#\u0001#\u0001"+
		"#\u0003#\u02ed\b#\u0001#\u0001#\u0001$\u0004$\u02f2\b$\u000b$\f$\u02f3"+
		"\u0001%\u0001%\u0001%\u0001%\u0001%\u0003%\u02fb\b%\u0001&\u0003&\u02fe"+
		"\b&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0003"+
		"&\u0309\b&\u0001&\u0003&\u030c\b&\u0001&\u0001&\u0005&\u0310\b&\n&\f&"+
		"\u0313\t&\u0001&\u0001&\u0001&\u0001\'\u0003\'\u0319\b\'\u0001\'\u0001"+
		"\'\u0001\'\u0001\'\u0001\'\u0003\'\u0320\b\'\u0001\'\u0003\'\u0323\b\'"+
		"\u0001\'\u0003\'\u0326\b\'\u0001\'\u0001\'\u0001(\u0003(\u032b\b(\u0001"+
		"(\u0001(\u0001(\u0001(\u0001(\u0001(\u0001(\u0001(\u0001(\u0003(\u0336"+
		"\b(\u0001(\u0001(\u0005(\u033a\b(\n(\f(\u033d\t(\u0001(\u0001(\u0001("+
		"\u0003(\u0342\b(\u0001(\u0001(\u0001)\u0003)\u0347\b)\u0001)\u0001)\u0001"+
		")\u0001)\u0001)\u0001)\u0001)\u0001)\u0001)\u0003)\u0352\b)\u0001)\u0001"+
		")\u0005)\u0356\b)\n)\f)\u0359\t)\u0001)\u0001)\u0003)\u035d\b)\u0001)"+
		"\u0001)\u0001*\u0003*\u0362\b*\u0001*\u0001*\u0001*\u0001*\u0001*\u0001"+
		"*\u0001*\u0001*\u0001*\u0001*\u0001*\u0001*\u0001*\u0003*\u0371\b*\u0001"+
		"*\u0001*\u0001+\u0003+\u0376\b+\u0001+\u0001+\u0001+\u0001+\u0001+\u0001"+
		"+\u0001+\u0001+\u0001+\u0001+\u0001+\u0003+\u0383\b+\u0001+\u0001+\u0001"+
		"+\u0003+\u0388\b+\u0001+\u0001+\u0001,\u0001,\u0001-\u0001-\u0001.\u0001"+
		".\u0001/\u0001/\u0001/\u0001/\u0001/\u0003/\u0397\b/\u0001/\u0001/\u0005"+
		"/\u039b\b/\n/\f/\u039e\t/\u00010\u00010\u00011\u00011\u00012\u00012\u0001"+
		"3\u00013\u00013\u00013\u00013\u00013\u00013\u00033\u03ad\b3\u00014\u0001"+
		"4\u00014\u00014\u00034\u03b3\b4\u00015\u00015\u00015\u00055\u03b8\b5\n"+
		"5\f5\u03bb\t5\u00016\u00016\u00036\u03bf\b6\u00017\u00017\u00017\u0005"+
		"7\u03c4\b7\n7\f7\u03c7\t7\u00018\u00018\u00018\u00018\u00018\u00038\u03ce"+
		"\b8\u00019\u00019\u00019\u00059\u03d3\b9\n9\f9\u03d6\t9\u0001:\u0001:"+
		"\u0001:\u0005:\u03db\b:\n:\f:\u03de\t:\u0001;\u0003;\u03e1\b;\u0001;\u0001"+
		";\u0001;\u0001;\u0001;\u0001<\u0001<\u0001=\u0001=\u0001=\u0001=\u0003"+
		"=\u03ee\b=\u0001>\u0001>\u0001?\u0001?\u0001@\u0001@\u0001@\u0001@\u0001"+
		"@\u0001@\u0003@\u03fa\b@\u0001A\u0001A\u0003A\u03fe\bA\u0001B\u0001B\u0001"+
		"B\u0003B\u0403\bB\u0001C\u0001C\u0001D\u0001D\u0001E\u0001E\u0005E\u040b"+
		"\bE\nE\fE\u040e\tE\u0001E\u0001E\u0001F\u0001F\u0003F\u0414\bF\u0001G"+
		"\u0004G\u0417\bG\u000bG\fG\u0418\u0001H\u0001H\u0001H\u0001H\u0001I\u0001"+
		"I\u0001I\u0001I\u0001J\u0001J\u0001J\u0001J\u0001K\u0001K\u0001K\u0001"+
		"K\u0001K\u0001K\u0003K\u042d\bK\u0001K\u0001K\u0001K\u0001K\u0001K\u0001"+
		"K\u0001K\u0001K\u0003K\u0437\bK\u0001K\u0001K\u0001K\u0001K\u0001K\u0003"+
		"K\u043e\bK\u0001K\u0001K\u0001K\u0001K\u0001K\u0001K\u0001K\u0001K\u0001"+
		"K\u0003K\u0449\bK\u0001K\u0001K\u0001K\u0001K\u0001K\u0001K\u0001K\u0001"+
		"K\u0001K\u0001K\u0001K\u0001K\u0001K\u0001K\u0001K\u0005K\u045a\bK\nK"+
		"\fK\u045d\tK\u0001K\u0001K\u0001K\u0005K\u0462\bK\nK\fK\u0465\tK\u0001"+
		"L\u0001L\u0001L\u0001L\u0001L\u0001L\u0001L\u0001L\u0001L\u0001L\u0001"+
		"L\u0001L\u0001L\u0003L\u0474\bL\u0001L\u0001L\u0001L\u0001L\u0001L\u0005"+
		"L\u047b\bL\nL\fL\u047e\tL\u0001M\u0001M\u0003M\u0482\bM\u0001N\u0001N"+
		"\u0001O\u0001O\u0001P\u0001P\u0001Q\u0001Q\u0001R\u0001R\u0001S\u0001"+
		"S\u0001T\u0001T\u0001U\u0001U\u0001V\u0001V\u0001W\u0001W\u0001X\u0001"+
		"X\u0001Y\u0001Y\u0001Z\u0001Z\u0001[\u0001[\u0001\\\u0001\\\u0001]\u0001"+
		"]\u0003]\u04a4\b]\u0001^\u0001^\u0001^\u0001^\u0001_\u0001_\u0001_\u0001"+
		"_\u0001`\u0001`\u0001`\u0001`\u0001a\u0001a\u0001a\u0005a\u04b5\ba\na"+
		"\fa\u04b8\ta\u0001b\u0001b\u0001b\u0001b\u0001c\u0001c\u0001c\u0003c\u04c1"+
		"\bc\u0001c\u0001c\u0001d\u0001d\u0001d\u0003d\u04c8\bd\u0001d\u0001d\u0001"+
		"e\u0001e\u0003e\u04ce\be\u0001e\u0001e\u0001e\u0001f\u0001f\u0001f\u0001"+
		"f\u0001f\u0005f\u04d8\bf\nf\ff\u04db\tf\u0001f\u0001f\u0001g\u0001g\u0001"+
		"g\u0001g\u0001g\u0001g\u0005g\u04e5\bg\ng\fg\u04e8\tg\u0001g\u0001g\u0001"+
		"g\u0001g\u0001g\u0001h\u0001h\u0001h\u0001h\u0001h\u0004h\u04f4\bh\u000b"+
		"h\fh\u04f5\u0001h\u0001h\u0001i\u0001i\u0001i\u0001i\u0001i\u0001j\u0001"+
		"j\u0001j\u0000\u0003^\u0096\u0098k\u0000\u0002\u0004\u0006\b\n\f\u000e"+
		"\u0010\u0012\u0014\u0016\u0018\u001a\u001c\u001e \"$&(*,.02468:<>@BDF"+
		"HJLNPRTVXZ\\^`bdfhjlnprtvxz|~\u0080\u0082\u0084\u0086\u0088\u008a\u008c"+
		"\u008e\u0090\u0092\u0094\u0096\u0098\u009a\u009c\u009e\u00a0\u00a2\u00a4"+
		"\u00a6\u00a8\u00aa\u00ac\u00ae\u00b0\u00b2\u00b4\u00b6\u00b8\u00ba\u00bc"+
		"\u00be\u00c0\u00c2\u00c4\u00c6\u00c8\u00ca\u00cc\u00ce\u00d0\u00d2\u00d4"+
		"\u0000\u0003\u0002\u0000__aa\u0001\u0000ab\u0001\u0000)3\u056b\u0000\u00d9"+
		"\u0001\u0000\u0000\u0000\u0002\u00e8\u0001\u0000\u0000\u0000\u0004\u00f5"+
		"\u0001\u0000\u0000\u0000\u0006\u00f8\u0001\u0000\u0000\u0000\b\u010e\u0001"+
		"\u0000\u0000\u0000\n\u0113\u0001\u0000\u0000\u0000\f\u0131\u0001\u0000"+
		"\u0000\u0000\u000e\u0157\u0001\u0000\u0000\u0000\u0010\u015a\u0001\u0000"+
		"\u0000\u0000\u0012\u0177\u0001\u0000\u0000\u0000\u0014\u0182\u0001\u0000"+
		"\u0000\u0000\u0016\u019b\u0001\u0000\u0000\u0000\u0018\u01bb\u0001\u0000"+
		"\u0000\u0000\u001a\u01be\u0001\u0000\u0000\u0000\u001c\u01e0\u0001\u0000"+
		"\u0000\u0000\u001e\u01e3\u0001\u0000\u0000\u0000 \u01e8\u0001\u0000\u0000"+
		"\u0000\"\u01eb\u0001\u0000\u0000\u0000$\u01fc\u0001\u0000\u0000\u0000"+
		"&\u0207\u0001\u0000\u0000\u0000(\u020a\u0001\u0000\u0000\u0000*\u0213"+
		"\u0001\u0000\u0000\u0000,\u021c\u0001\u0000\u0000\u0000.\u0238\u0001\u0000"+
		"\u0000\u00000\u023c\u0001\u0000\u0000\u00002\u024f\u0001\u0000\u0000\u0000"+
		"4\u0261\u0001\u0000\u0000\u00006\u0277\u0001\u0000\u0000\u00008\u028f"+
		"\u0001\u0000\u0000\u0000:\u0298\u0001\u0000\u0000\u0000<\u02af\u0001\u0000"+
		"\u0000\u0000>\u02b3\u0001\u0000\u0000\u0000@\u02c8\u0001\u0000\u0000\u0000"+
		"B\u02d7\u0001\u0000\u0000\u0000D\u02da\u0001\u0000\u0000\u0000F\u02e9"+
		"\u0001\u0000\u0000\u0000H\u02f1\u0001\u0000\u0000\u0000J\u02fa\u0001\u0000"+
		"\u0000\u0000L\u02fd\u0001\u0000\u0000\u0000N\u0318\u0001\u0000\u0000\u0000"+
		"P\u032a\u0001\u0000\u0000\u0000R\u0346\u0001\u0000\u0000\u0000T\u0361"+
		"\u0001\u0000\u0000\u0000V\u0375\u0001\u0000\u0000\u0000X\u038b\u0001\u0000"+
		"\u0000\u0000Z\u038d\u0001\u0000\u0000\u0000\\\u038f\u0001\u0000\u0000"+
		"\u0000^\u0396\u0001\u0000\u0000\u0000`\u039f\u0001\u0000\u0000\u0000b"+
		"\u03a1\u0001\u0000\u0000\u0000d\u03a3\u0001\u0000\u0000\u0000f\u03ac\u0001"+
		"\u0000\u0000\u0000h\u03b2\u0001\u0000\u0000\u0000j\u03b4\u0001\u0000\u0000"+
		"\u0000l\u03be\u0001\u0000\u0000\u0000n\u03c0\u0001\u0000\u0000\u0000p"+
		"\u03c8\u0001\u0000\u0000\u0000r\u03cf\u0001\u0000\u0000\u0000t\u03d7\u0001"+
		"\u0000\u0000\u0000v\u03e0\u0001\u0000\u0000\u0000x\u03e7\u0001\u0000\u0000"+
		"\u0000z\u03ed\u0001\u0000\u0000\u0000|\u03ef\u0001\u0000\u0000\u0000~"+
		"\u03f1\u0001\u0000\u0000\u0000\u0080\u03f9\u0001\u0000\u0000\u0000\u0082"+
		"\u03fd\u0001\u0000\u0000\u0000\u0084\u0402\u0001\u0000\u0000\u0000\u0086"+
		"\u0404\u0001\u0000\u0000\u0000\u0088\u0406\u0001\u0000\u0000\u0000\u008a"+
		"\u0408\u0001\u0000\u0000\u0000\u008c\u0413\u0001\u0000\u0000\u0000\u008e"+
		"\u0416\u0001\u0000\u0000\u0000\u0090\u041a\u0001\u0000\u0000\u0000\u0092"+
		"\u041e\u0001\u0000\u0000\u0000\u0094\u0422\u0001\u0000\u0000\u0000\u0096"+
		"\u042c\u0001\u0000\u0000\u0000\u0098\u0473\u0001\u0000\u0000\u0000\u009a"+
		"\u0481\u0001\u0000\u0000\u0000\u009c\u0483\u0001\u0000\u0000\u0000\u009e"+
		"\u0485\u0001\u0000\u0000\u0000\u00a0\u0487\u0001\u0000\u0000\u0000\u00a2"+
		"\u0489\u0001\u0000\u0000\u0000\u00a4\u048b\u0001\u0000\u0000\u0000\u00a6"+
		"\u048d\u0001\u0000\u0000\u0000\u00a8\u048f\u0001\u0000\u0000\u0000\u00aa"+
		"\u0491\u0001\u0000\u0000\u0000\u00ac\u0493\u0001\u0000\u0000\u0000\u00ae"+
		"\u0495\u0001\u0000\u0000\u0000\u00b0\u0497\u0001\u0000\u0000\u0000\u00b2"+
		"\u0499\u0001\u0000\u0000\u0000\u00b4\u049b\u0001\u0000\u0000\u0000\u00b6"+
		"\u049d\u0001\u0000\u0000\u0000\u00b8\u049f\u0001\u0000\u0000\u0000\u00ba"+
		"\u04a3\u0001\u0000\u0000\u0000\u00bc\u04a5\u0001\u0000\u0000\u0000\u00be"+
		"\u04a9\u0001\u0000\u0000\u0000\u00c0\u04ad\u0001\u0000\u0000\u0000\u00c2"+
		"\u04b1\u0001\u0000\u0000\u0000\u00c4\u04b9\u0001\u0000\u0000\u0000\u00c6"+
		"\u04bd\u0001\u0000\u0000\u0000\u00c8\u04c4\u0001\u0000\u0000\u0000\u00ca"+
		"\u04cd\u0001\u0000\u0000\u0000\u00cc\u04d2\u0001\u0000\u0000\u0000\u00ce"+
		"\u04de\u0001\u0000\u0000\u0000\u00d0\u04ee\u0001\u0000\u0000\u0000\u00d2"+
		"\u04f9\u0001\u0000\u0000\u0000\u00d4\u04fe\u0001\u0000\u0000\u0000\u00d6"+
		"\u00d8\u0003\u0004\u0002\u0000\u00d7\u00d6\u0001\u0000\u0000\u0000\u00d8"+
		"\u00db\u0001\u0000\u0000\u0000\u00d9\u00d7\u0001\u0000\u0000\u0000\u00d9"+
		"\u00da\u0001\u0000\u0000\u0000\u00da\u00dd\u0001\u0000\u0000\u0000\u00db"+
		"\u00d9\u0001\u0000\u0000\u0000\u00dc\u00de\u0003\b\u0004\u0000\u00dd\u00dc"+
		"\u0001\u0000\u0000\u0000\u00dd\u00de\u0001\u0000\u0000\u0000\u00de\u00e2"+
		"\u0001\u0000\u0000\u0000\u00df\u00e1\u0005^\u0000\u0000\u00e0\u00df\u0001"+
		"\u0000\u0000\u0000\u00e1\u00e4\u0001\u0000\u0000\u0000\u00e2\u00e0\u0001"+
		"\u0000\u0000\u0000\u00e2\u00e3\u0001\u0000\u0000\u0000\u00e3\u00e5\u0001"+
		"\u0000\u0000\u0000\u00e4\u00e2\u0001\u0000\u0000\u0000\u00e5\u00e6\u0005"+
		"\u0000\u0000\u0001\u00e6\u0001\u0001\u0000\u0000\u0000\u00e7\u00e9\u0003"+
		"\u0004\u0002\u0000\u00e8\u00e7\u0001\u0000\u0000\u0000\u00e9\u00ea\u0001"+
		"\u0000\u0000\u0000\u00ea\u00e8\u0001\u0000\u0000\u0000\u00ea\u00eb\u0001"+
		"\u0000\u0000\u0000\u00eb\u0003\u0001\u0000\u0000\u0000\u00ec\u00f6\u0003"+
		"\u0006\u0003\u0000\u00ed\u00f6\u0003\n\u0005\u0000\u00ee\u00f6\u0003\f"+
		"\u0006\u0000\u00ef\u00f6\u0003\u0010\b\u0000\u00f0\u00f6\u0003\u0012\t"+
		"\u0000\u00f1\u00f6\u0003\u0014\n\u0000\u00f2\u00f6\u0003\u0016\u000b\u0000"+
		"\u00f3\u00f6\u0003\u001a\r\u0000\u00f4\u00f6\u0003\u001e\u000f\u0000\u00f5"+
		"\u00ec\u0001\u0000\u0000\u0000\u00f5\u00ed\u0001\u0000\u0000\u0000\u00f5"+
		"\u00ee\u0001\u0000\u0000\u0000\u00f5\u00ef\u0001\u0000\u0000\u0000\u00f5"+
		"\u00f0\u0001\u0000\u0000\u0000\u00f5\u00f1\u0001\u0000\u0000\u0000\u00f5"+
		"\u00f2\u0001\u0000\u0000\u0000\u00f5\u00f3\u0001\u0000\u0000\u0000\u00f5"+
		"\u00f4\u0001\u0000\u0000\u0000\u00f6\u0005\u0001\u0000\u0000\u0000\u00f7"+
		"\u00f9\u0005m\u0000\u0000\u00f8\u00f7\u0001\u0000\u0000\u0000\u00f8\u00f9"+
		"\u0001\u0000\u0000\u0000\u00f9\u00fa\u0001\u0000\u0000\u0000\u00fa\u00fb"+
		"\u0005*\u0000\u0000\u00fb\u00fc\u0005\b\u0000\u0000\u00fc\u00fd\u0005"+
		"O\u0000\u0000\u00fd\u00fe\u0005P\u0000\u0000\u00fe\u00ff\u0005E\u0000"+
		"\u0000\u00ff\u0100\u0005-\u0000\u0000\u0100\u0101\u0005S\u0000\u0000\u0101"+
		"\u0105\u0005^\u0000\u0000\u0102\u0104\u0003&\u0013\u0000\u0103\u0102\u0001"+
		"\u0000\u0000\u0000\u0104\u0107\u0001\u0000\u0000\u0000\u0105\u0103\u0001"+
		"\u0000\u0000\u0000\u0105\u0106\u0001\u0000\u0000\u0000\u0106\u0108\u0001"+
		"\u0000\u0000\u0000\u0107\u0105\u0001\u0000\u0000\u0000\u0108\u010a\u0005"+
		"o\u0000\u0000\u0109\u010b\u0005n\u0000\u0000\u010a\u0109\u0001\u0000\u0000"+
		"\u0000\u010a\u010b\u0001\u0000\u0000\u0000\u010b\u010c\u0001\u0000\u0000"+
		"\u0000\u010c\u010d\u0005^\u0000\u0000\u010d\u0007\u0001\u0000\u0000\u0000"+
		"\u010e\u010f\u0005\b\u0000\u0000\u010f\u0110\u0005O\u0000\u0000\u0110"+
		"\u0111\u0005P\u0000\u0000\u0111\t\u0001\u0000\u0000\u0000\u0112\u0114"+
		"\u0005m\u0000\u0000\u0113\u0112\u0001\u0000\u0000\u0000\u0113\u0114\u0001"+
		"\u0000\u0000\u0000\u0114\u0115\u0001\u0000\u0000\u0000\u0115\u0116\u0005"+
		"*\u0000\u0000\u0116\u0117\u0003`0\u0000\u0117\u0119\u0005O\u0000\u0000"+
		"\u0118\u011a\u0003n7\u0000\u0119\u0118\u0001\u0000\u0000\u0000\u0119\u011a"+
		"\u0001\u0000\u0000\u0000\u011a\u011b\u0001\u0000\u0000\u0000\u011b\u011c"+
		"\u0005P\u0000\u0000\u011c\u011d\u0005E\u0000\u0000\u011d\u011e\u0003z"+
		"=\u0000\u011e\u0120\u0005S\u0000\u0000\u011f\u0121\u0003 \u0010\u0000"+
		"\u0120\u011f\u0001\u0000\u0000\u0000\u0120\u0121\u0001\u0000\u0000\u0000"+
		"\u0121\u0122\u0001\u0000\u0000\u0000\u0122\u0126\u0005^\u0000\u0000\u0123"+
		"\u0125\u0003&\u0013\u0000\u0124\u0123\u0001\u0000\u0000\u0000\u0125\u0128"+
		"\u0001\u0000\u0000\u0000\u0126\u0124\u0001\u0000\u0000\u0000\u0126\u0127"+
		"\u0001\u0000\u0000\u0000\u0127\u0129\u0001\u0000\u0000\u0000\u0128\u0126"+
		"\u0001\u0000\u0000\u0000\u0129\u012a\u0003F#\u0000\u012a\u012c\u0005p"+
		"\u0000\u0000\u012b\u012d\u0005n\u0000\u0000\u012c\u012b\u0001\u0000\u0000"+
		"\u0000\u012c\u012d\u0001\u0000\u0000\u0000\u012d\u012e\u0001\u0000\u0000"+
		"\u0000\u012e\u012f\u0005^\u0000\u0000\u012f\u000b\u0001\u0000\u0000\u0000"+
		"\u0130\u0132\u0005m\u0000\u0000\u0131\u0130\u0001\u0000\u0000\u0000\u0131"+
		"\u0132\u0001\u0000\u0000\u0000\u0132\u0133\u0001\u0000\u0000\u0000\u0133"+
		"\u0134\u0005\u0001\u0000\u0000\u0134\u0135\u0003d2\u0000\u0135\u0136\u0005"+
		"O\u0000\u0000\u0136\u0137\u00052\u0000\u0000\u0137\u0138\u0005P\u0000"+
		"\u0000\u0138\u0139\u0005S\u0000\u0000\u0139\u013a\u0005^\u0000\u0000\u013a"+
		"\u013b\u0005*\u0000\u0000\u013b\u013c\u0003b1\u0000\u013c\u013d\u0005"+
		"O\u0000\u0000\u013d\u013e\u0005I\u0000\u0000\u013e\u013f\u0005S\u0000"+
		"\u0000\u013f\u0140\u0003d2\u0000\u0140\u0141\u0005P\u0000\u0000\u0141"+
		"\u0142\u0005E\u0000\u0000\u0142\u0143\u0005-\u0000\u0000\u0143\u0145\u0005"+
		"S\u0000\u0000\u0144\u0146\u0003 \u0010\u0000\u0145\u0144\u0001\u0000\u0000"+
		"\u0000\u0145\u0146\u0001\u0000\u0000\u0000\u0146\u0147\u0001\u0000\u0000"+
		"\u0000\u0147\u014b\u0005^\u0000\u0000\u0148\u014a\u0003\u000e\u0007\u0000"+
		"\u0149\u0148\u0001\u0000\u0000\u0000\u014a\u014d\u0001\u0000\u0000\u0000"+
		"\u014b\u0149\u0001\u0000\u0000\u0000\u014b\u014c\u0001\u0000\u0000\u0000"+
		"\u014c\u014e\u0001\u0000\u0000\u0000\u014d\u014b\u0001\u0000\u0000\u0000"+
		"\u014e\u0150\u0005q\u0000\u0000\u014f\u0151\u0005n\u0000\u0000\u0150\u014f"+
		"\u0001\u0000\u0000\u0000\u0150\u0151\u0001\u0000\u0000\u0000\u0151\u0152"+
		"\u0001\u0000\u0000\u0000\u0152\u0153\u0005^\u0000\u0000\u0153\r\u0001"+
		"\u0000\u0000\u0000\u0154\u0158\u0003D\"\u0000\u0155\u0158\u0003(\u0014"+
		"\u0000\u0156\u0158\u0003\u001e\u000f\u0000\u0157\u0154\u0001\u0000\u0000"+
		"\u0000\u0157\u0155\u0001\u0000\u0000\u0000\u0157\u0156\u0001\u0000\u0000"+
		"\u0000\u0158\u000f\u0001\u0000\u0000\u0000\u0159\u015b\u0005m\u0000\u0000"+
		"\u015a\u0159\u0001\u0000\u0000\u0000\u015a\u015b\u0001\u0000\u0000\u0000"+
		"\u015b\u015c\u0001\u0000\u0000\u0000\u015c\u015d\u0005*\u0000\u0000\u015d"+
		"\u015e\u0003`0\u0000\u015e\u0160\u0005O\u0000\u0000\u015f\u0161\u0003"+
		"n7\u0000\u0160\u015f\u0001\u0000\u0000\u0000\u0160\u0161\u0001\u0000\u0000"+
		"\u0000\u0161\u0162\u0001\u0000\u0000\u0000\u0162\u0163\u0005P\u0000\u0000"+
		"\u0163\u0164\u0005E\u0000\u0000\u0164\u0165\u0005-\u0000\u0000\u0165\u0167"+
		"\u0005S\u0000\u0000\u0166\u0168\u0003 \u0010\u0000\u0167\u0166\u0001\u0000"+
		"\u0000\u0000\u0167\u0168\u0001\u0000\u0000\u0000\u0168\u0169\u0001\u0000"+
		"\u0000\u0000\u0169\u016d\u0005^\u0000\u0000\u016a\u016c\u0003&\u0013\u0000"+
		"\u016b\u016a\u0001\u0000\u0000\u0000\u016c\u016f\u0001\u0000\u0000\u0000"+
		"\u016d\u016b\u0001\u0000\u0000\u0000\u016d\u016e\u0001\u0000\u0000\u0000"+
		"\u016e\u0170\u0001\u0000\u0000\u0000\u016f\u016d\u0001\u0000\u0000\u0000"+
		"\u0170\u0172\u0005r\u0000\u0000\u0171\u0173\u0005n\u0000\u0000\u0172\u0171"+
		"\u0001\u0000\u0000\u0000\u0172\u0173\u0001\u0000\u0000\u0000\u0173\u0174"+
		"\u0001\u0000\u0000\u0000\u0174\u0175\u0005^\u0000\u0000\u0175\u0011\u0001"+
		"\u0000\u0000\u0000\u0176\u0178\u0005l\u0000\u0000\u0177\u0176\u0001\u0000"+
		"\u0000\u0000\u0177\u0178\u0001\u0000\u0000\u0000\u0178\u0179\u0001\u0000"+
		"\u0000\u0000\u0179\u017a\u0003Z-\u0000\u017a\u017b\u0005J\u0000\u0000"+
		"\u017b\u017d\u0003h4\u0000\u017c\u017e\u0003 \u0010\u0000\u017d\u017c"+
		"\u0001\u0000\u0000\u0000\u017d\u017e\u0001\u0000\u0000\u0000\u017e\u017f"+
		"\u0001\u0000\u0000\u0000\u017f\u0180\u0005^\u0000\u0000\u0180\u0013\u0001"+
		"\u0000\u0000\u0000\u0181\u0183\u0005m\u0000\u0000\u0182\u0181\u0001\u0000"+
		"\u0000\u0000\u0182\u0183\u0001\u0000\u0000\u0000\u0183\u0184\u0001\u0000"+
		"\u0000\u0000\u0184\u0185\u0005\u0001\u0000\u0000\u0185\u0186\u0003f3\u0000"+
		"\u0186\u0187\u0005O\u0000\u0000\u0187\u0188\u00051\u0000\u0000\u0188\u0189"+
		"\u0005P\u0000\u0000\u0189\u018b\u0005S\u0000\u0000\u018a\u018c\u0003 "+
		"\u0010\u0000\u018b\u018a\u0001\u0000\u0000\u0000\u018b\u018c\u0001\u0000"+
		"\u0000\u0000\u018c\u018d\u0001\u0000\u0000\u0000\u018d\u0191\u0005^\u0000"+
		"\u0000\u018e\u0190\u0003v;\u0000\u018f\u018e\u0001\u0000\u0000\u0000\u0190"+
		"\u0193\u0001\u0000\u0000\u0000\u0191\u018f\u0001\u0000\u0000\u0000\u0191"+
		"\u0192\u0001\u0000\u0000\u0000\u0192\u0194\u0001\u0000\u0000\u0000\u0193"+
		"\u0191\u0001\u0000\u0000\u0000\u0194\u0196\u0005s\u0000\u0000\u0195\u0197"+
		"\u0005n\u0000\u0000\u0196\u0195\u0001\u0000\u0000\u0000\u0196\u0197\u0001"+
		"\u0000\u0000\u0000\u0197\u0198\u0001\u0000\u0000\u0000\u0198\u0199\u0005"+
		"^\u0000\u0000\u0199\u0015\u0001\u0000\u0000\u0000\u019a\u019c\u0005m\u0000"+
		"\u0000\u019b\u019a\u0001\u0000\u0000\u0000\u019b\u019c\u0001\u0000\u0000"+
		"\u0000\u019c\u019d\u0001\u0000\u0000\u0000\u019d\u019e\u0005\u0001\u0000"+
		"\u0000\u019e\u01a3\u0003f3\u0000\u019f\u01a0\u0005O\u0000\u0000\u01a0"+
		"\u01a1\u0003f3\u0000\u01a1\u01a2\u0005P\u0000\u0000\u01a2\u01a4\u0001"+
		"\u0000\u0000\u0000\u01a3\u019f\u0001\u0000\u0000\u0000\u01a3\u01a4\u0001"+
		"\u0000\u0000\u0000\u01a4\u01a5\u0001\u0000\u0000\u0000\u01a5\u01a7\u0005"+
		"S\u0000\u0000\u01a6\u01a8\u0003 \u0010\u0000\u01a7\u01a6\u0001\u0000\u0000"+
		"\u0000\u01a7\u01a8\u0001\u0000\u0000\u0000\u01a8\u01a9\u0001\u0000\u0000"+
		"\u0000\u01a9\u01aa\u0005^\u0000\u0000\u01aa\u01ae\u0003L&\u0000\u01ab"+
		"\u01ad\u0003\u0018\f\u0000\u01ac\u01ab\u0001\u0000\u0000\u0000\u01ad\u01b0"+
		"\u0001\u0000\u0000\u0000\u01ae\u01ac\u0001\u0000\u0000\u0000\u01ae\u01af"+
		"\u0001\u0000\u0000\u0000\u01af\u01b1\u0001\u0000\u0000\u0000\u01b0\u01ae"+
		"\u0001\u0000\u0000\u0000\u01b1\u01b3\u0005t\u0000\u0000\u01b2\u01b4\u0005"+
		"n\u0000\u0000\u01b3\u01b2\u0001\u0000\u0000\u0000\u01b3\u01b4\u0001\u0000"+
		"\u0000\u0000\u01b4\u01b5\u0001\u0000\u0000\u0000\u01b5\u01b6\u0005^\u0000"+
		"\u0000\u01b6\u0017\u0001\u0000\u0000\u0000\u01b7\u01bc\u0003N\'\u0000"+
		"\u01b8\u01bc\u0003P(\u0000\u01b9\u01bc\u0003R)\u0000\u01ba\u01bc\u0003"+
		"\u001e\u000f\u0000\u01bb\u01b7\u0001\u0000\u0000\u0000\u01bb\u01b8\u0001"+
		"\u0000\u0000\u0000\u01bb\u01b9\u0001\u0000\u0000\u0000\u01bb\u01ba\u0001"+
		"\u0000\u0000\u0000\u01bc\u0019\u0001\u0000\u0000\u0000\u01bd\u01bf\u0005"+
		"m\u0000\u0000\u01be\u01bd\u0001\u0000\u0000\u0000\u01be\u01bf\u0001\u0000"+
		"\u0000\u0000\u01bf\u01c0\u0001\u0000\u0000\u0000\u01c0\u01c1\u0005\u0001"+
		"\u0000\u0000\u01c1\u01c2\u0003f3\u0000\u01c2\u01c5\u0005O\u0000\u0000"+
		"\u01c3\u01c6\u0003f3\u0000\u01c4\u01c6\u00050\u0000\u0000\u01c5\u01c3"+
		"\u0001\u0000\u0000\u0000\u01c5\u01c4\u0001\u0000\u0000\u0000\u01c6\u01c7"+
		"\u0001\u0000\u0000\u0000\u01c7\u01c8\u0005P\u0000\u0000\u01c8\u01c9\u0001"+
		"\u0000\u0000\u0000\u01c9\u01cb\u0005S\u0000\u0000\u01ca\u01cc\u0003 \u0010"+
		"\u0000\u01cb\u01ca\u0001\u0000\u0000\u0000\u01cb\u01cc\u0001\u0000\u0000"+
		"\u0000\u01cc\u01cd\u0001\u0000\u0000\u0000\u01cd\u01d1\u0005^\u0000\u0000"+
		"\u01ce\u01d0\u0003\u001c\u000e\u0000\u01cf\u01ce\u0001\u0000\u0000\u0000"+
		"\u01d0\u01d3\u0001\u0000\u0000\u0000\u01d1\u01cf\u0001\u0000\u0000\u0000"+
		"\u01d1\u01d2\u0001\u0000\u0000\u0000\u01d2\u01d4\u0001\u0000\u0000\u0000"+
		"\u01d3\u01d1\u0001\u0000\u0000\u0000\u01d4\u01d6\u0005t\u0000\u0000\u01d5"+
		"\u01d7\u0005n\u0000\u0000\u01d6\u01d5\u0001\u0000\u0000\u0000\u01d6\u01d7"+
		"\u0001\u0000\u0000\u0000\u01d7\u01d8\u0001\u0000\u0000\u0000\u01d8\u01d9"+
		"\u0005^\u0000\u0000\u01d9\u001b\u0001\u0000\u0000\u0000\u01da\u01e1\u0003"+
		"N\'\u0000\u01db\u01e1\u0003P(\u0000\u01dc\u01e1\u0003R)\u0000\u01dd\u01e1"+
		"\u0003T*\u0000\u01de\u01e1\u0003V+\u0000\u01df\u01e1\u0003\u001e\u000f"+
		"\u0000\u01e0\u01da\u0001\u0000\u0000\u0000\u01e0\u01db\u0001\u0000\u0000"+
		"\u0000\u01e0\u01dc\u0001\u0000\u0000\u0000\u01e0\u01dd\u0001\u0000\u0000"+
		"\u0000\u01e0\u01de\u0001\u0000\u0000\u0000\u01e0\u01df\u0001\u0000\u0000"+
		"\u0000\u01e1\u001d\u0001\u0000\u0000\u0000\u01e2\u01e4\u0005l\u0000\u0000"+
		"\u01e3\u01e2\u0001\u0000\u0000\u0000\u01e3\u01e4\u0001\u0000\u0000\u0000"+
		"\u01e4\u01e5\u0001\u0000\u0000\u0000\u01e5\u01e6\u0003 \u0010\u0000\u01e6"+
		"\u01e7\u0005^\u0000\u0000\u01e7\u001f\u0001\u0000\u0000\u0000\u01e8\u01e9"+
		"\u0005\u0080\u0000\u0000\u01e9!\u0001\u0000\u0000\u0000\u01ea\u01ec\u0003"+
		"$\u0012\u0000\u01eb\u01ea\u0001\u0000\u0000\u0000\u01ec\u01ed\u0001\u0000"+
		"\u0000\u0000\u01ed\u01eb\u0001\u0000\u0000\u0000\u01ed\u01ee\u0001\u0000"+
		"\u0000\u0000\u01ee#\u0001\u0000\u0000\u0000\u01ef\u01fd\u0003(\u0014\u0000"+
		"\u01f0\u01fd\u0003D\"\u0000\u01f1\u01fd\u0003*\u0015\u0000\u01f2\u01fd"+
		"\u0003,\u0016\u0000\u01f3\u01fd\u00030\u0018\u0000\u01f4\u01fd\u00032"+
		"\u0019\u0000\u01f5\u01fd\u00034\u001a\u0000\u01f6\u01fd\u00036\u001b\u0000"+
		"\u01f7\u01fd\u00038\u001c\u0000\u01f8\u01fd\u0003:\u001d\u0000\u01f9\u01fd"+
		"\u0003>\u001f\u0000\u01fa\u01fd\u0003@ \u0000\u01fb\u01fd\u0003\u001e"+
		"\u000f\u0000\u01fc\u01ef\u0001\u0000\u0000\u0000\u01fc\u01f0\u0001\u0000"+
		"\u0000\u0000\u01fc\u01f1\u0001\u0000\u0000\u0000\u01fc\u01f2\u0001\u0000"+
		"\u0000\u0000\u01fc\u01f3\u0001\u0000\u0000\u0000\u01fc\u01f4\u0001\u0000"+
		"\u0000\u0000\u01fc\u01f5\u0001\u0000\u0000\u0000\u01fc\u01f6\u0001\u0000"+
		"\u0000\u0000\u01fc\u01f7\u0001\u0000\u0000\u0000\u01fc\u01f8\u0001\u0000"+
		"\u0000\u0000\u01fc\u01f9\u0001\u0000\u0000\u0000\u01fc\u01fa\u0001\u0000"+
		"\u0000\u0000\u01fc\u01fb\u0001\u0000\u0000\u0000\u01fd%\u0001\u0000\u0000"+
		"\u0000\u01fe\u0208\u0003(\u0014\u0000\u01ff\u0208\u0003*\u0015\u0000\u0200"+
		"\u0208\u0003,\u0016\u0000\u0201\u0208\u00034\u001a\u0000\u0202\u0208\u0003"+
		"6\u001b\u0000\u0203\u0208\u00038\u001c\u0000\u0204\u0208\u0003:\u001d"+
		"\u0000\u0205\u0208\u0003@ \u0000\u0206\u0208\u0003\u001e\u000f\u0000\u0207"+
		"\u01fe\u0001\u0000\u0000\u0000\u0207\u01ff\u0001\u0000\u0000\u0000\u0207"+
		"\u0200\u0001\u0000\u0000\u0000\u0207\u0201\u0001\u0000\u0000\u0000\u0207"+
		"\u0202\u0001\u0000\u0000\u0000\u0207\u0203\u0001\u0000\u0000\u0000\u0207"+
		"\u0204\u0001\u0000\u0000\u0000\u0207\u0205\u0001\u0000\u0000\u0000\u0207"+
		"\u0206\u0001\u0000\u0000\u0000\u0208\'\u0001\u0000\u0000\u0000\u0209\u020b"+
		"\u0005l\u0000\u0000\u020a\u0209\u0001\u0000\u0000\u0000\u020a\u020b\u0001"+
		"\u0000\u0000\u0000\u020b\u020c\u0001\u0000\u0000\u0000\u020c\u020d\u0003"+
		"Z-\u0000\u020d\u020e\u0005J\u0000\u0000\u020e\u020f\u0003\u0096K\u0000"+
		"\u020f\u0210\u0005}\u0000\u0000\u0210\u0211\u0005^\u0000\u0000\u0211)"+
		"\u0001\u0000\u0000\u0000\u0212\u0214\u0005l\u0000\u0000\u0213\u0212\u0001"+
		"\u0000\u0000\u0000\u0213\u0214\u0001\u0000\u0000\u0000\u0214\u0215\u0001"+
		"\u0000\u0000\u0000\u0215\u0216\u0003^/\u0000\u0216\u0217\u0005J\u0000"+
		"\u0000\u0217\u0218\u0003\u0096K\u0000\u0218\u0219\u0005|\u0000\u0000\u0219"+
		"\u021a\u0005^\u0000\u0000\u021a+\u0001\u0000\u0000\u0000\u021b\u021d\u0005"+
		"m\u0000\u0000\u021c\u021b\u0001\u0000\u0000\u0000\u021c\u021d\u0001\u0000"+
		"\u0000\u0000\u021d\u021e\u0001\u0000\u0000\u0000\u021e\u021f\u0005\u0005"+
		"\u0000\u0000\u021f\u0220\u0003\u0096K\u0000\u0220\u0222\u0005S\u0000\u0000"+
		"\u0221\u0223\u0003 \u0010\u0000\u0222\u0221\u0001\u0000\u0000\u0000\u0222"+
		"\u0223\u0001\u0000\u0000\u0000\u0223\u0224\u0001\u0000\u0000\u0000\u0224"+
		"\u0225\u0005^\u0000\u0000\u0225\u0229\u0003.\u0017\u0000\u0226\u0228\u0003"+
		"0\u0018\u0000\u0227\u0226\u0001\u0000\u0000\u0000\u0228\u022b\u0001\u0000"+
		"\u0000\u0000\u0229\u0227\u0001\u0000\u0000\u0000\u0229\u022a\u0001\u0000"+
		"\u0000\u0000\u022a\u022d\u0001\u0000\u0000\u0000\u022b\u0229\u0001\u0000"+
		"\u0000\u0000\u022c\u022e\u00032\u0019\u0000\u022d\u022c\u0001\u0000\u0000"+
		"\u0000\u022d\u022e\u0001\u0000\u0000\u0000\u022e\u022f\u0001\u0000\u0000"+
		"\u0000\u022f\u0231\u0005u\u0000\u0000\u0230\u0232\u0005n\u0000\u0000\u0231"+
		"\u0230\u0001\u0000\u0000\u0000\u0231\u0232\u0001\u0000\u0000\u0000\u0232"+
		"\u0233\u0001\u0000\u0000\u0000\u0233\u0234\u0005^\u0000\u0000\u0234-\u0001"+
		"\u0000\u0000\u0000\u0235\u0237\u0003&\u0013\u0000\u0236\u0235\u0001\u0000"+
		"\u0000\u0000\u0237\u023a\u0001\u0000\u0000\u0000\u0238\u0236\u0001\u0000"+
		"\u0000\u0000\u0238\u0239\u0001\u0000\u0000\u0000\u0239/\u0001\u0000\u0000"+
		"\u0000\u023a\u0238\u0001\u0000\u0000\u0000\u023b\u023d\u0005m\u0000\u0000"+
		"\u023c\u023b\u0001\u0000\u0000\u0000\u023c\u023d\u0001\u0000\u0000\u0000"+
		"\u023d\u023e\u0001\u0000\u0000\u0000\u023e\u023f\u0005\u0002\u0000\u0000"+
		"\u023f\u0240\u0003\u0096K\u0000\u0240\u0242\u0005S\u0000\u0000\u0241\u0243"+
		"\u0003 \u0010\u0000\u0242\u0241\u0001\u0000\u0000\u0000\u0242\u0243\u0001"+
		"\u0000\u0000\u0000\u0243\u0244\u0001\u0000\u0000\u0000\u0244\u0248\u0005"+
		"^\u0000\u0000\u0245\u0247\u0003&\u0013\u0000\u0246\u0245\u0001\u0000\u0000"+
		"\u0000\u0247\u024a\u0001\u0000\u0000\u0000\u0248\u0246\u0001\u0000\u0000"+
		"\u0000\u0248\u0249\u0001\u0000\u0000\u0000\u0249\u024c\u0001\u0000\u0000"+
		"\u0000\u024a\u0248\u0001\u0000\u0000\u0000\u024b\u024d\u0005n\u0000\u0000"+
		"\u024c\u024b\u0001\u0000\u0000\u0000\u024c\u024d\u0001\u0000\u0000\u0000"+
		"\u024d1\u0001\u0000\u0000\u0000\u024e\u0250\u0005m\u0000\u0000\u024f\u024e"+
		"\u0001\u0000\u0000\u0000\u024f\u0250\u0001\u0000\u0000\u0000\u0250\u0251"+
		"\u0001\u0000\u0000\u0000\u0251\u0252\u0005\u0003\u0000\u0000\u0252\u0254"+
		"\u0005S\u0000\u0000\u0253\u0255\u0003 \u0010\u0000\u0254\u0253\u0001\u0000"+
		"\u0000\u0000\u0254\u0255\u0001\u0000\u0000\u0000\u0255\u0256\u0001\u0000"+
		"\u0000\u0000\u0256\u025a\u0005^\u0000\u0000\u0257\u0259\u0003&\u0013\u0000"+
		"\u0258\u0257\u0001\u0000\u0000\u0000\u0259\u025c\u0001\u0000\u0000\u0000"+
		"\u025a\u0258\u0001\u0000\u0000\u0000\u025a\u025b\u0001\u0000\u0000\u0000"+
		"\u025b\u025e\u0001\u0000\u0000\u0000\u025c\u025a\u0001\u0000\u0000\u0000"+
		"\u025d\u025f\u0005n\u0000\u0000\u025e\u025d\u0001\u0000\u0000\u0000\u025e"+
		"\u025f\u0001\u0000\u0000\u0000\u025f3\u0001\u0000\u0000\u0000\u0260\u0262"+
		"\u0005m\u0000\u0000\u0261\u0260\u0001\u0000\u0000\u0000\u0261\u0262\u0001"+
		"\u0000\u0000\u0000\u0262\u0263\u0001\u0000\u0000\u0000\u0263\u0264\u0005"+
		"\u000b\u0000\u0000\u0264\u0265\u0003\u0096K\u0000\u0265\u0267\u0005S\u0000"+
		"\u0000\u0266\u0268\u0003 \u0010\u0000\u0267\u0266\u0001\u0000\u0000\u0000"+
		"\u0267\u0268\u0001\u0000\u0000\u0000\u0268\u0269\u0001\u0000\u0000\u0000"+
		"\u0269\u026d\u0005^\u0000\u0000\u026a\u026c\u0003&\u0013\u0000\u026b\u026a"+
		"\u0001\u0000\u0000\u0000\u026c\u026f\u0001\u0000\u0000\u0000\u026d\u026b"+
		"\u0001\u0000\u0000\u0000\u026d\u026e\u0001\u0000\u0000\u0000\u026e\u0270"+
		"\u0001\u0000\u0000\u0000\u026f\u026d\u0001\u0000\u0000\u0000\u0270\u0272"+
		"\u0005v\u0000\u0000\u0271\u0273\u0005n\u0000\u0000\u0272\u0271\u0001\u0000"+
		"\u0000\u0000\u0272\u0273\u0001\u0000\u0000\u0000\u0273\u0274\u0001\u0000"+
		"\u0000\u0000\u0274\u0275\u0005^\u0000\u0000\u02755\u0001\u0000\u0000\u0000"+
		"\u0276\u0278\u0005m\u0000\u0000\u0277\u0276\u0001\u0000\u0000\u0000\u0277"+
		"\u0278\u0001\u0000\u0000\u0000\u0278\u0279\u0001\u0000\u0000\u0000\u0279"+
		"\u027a\u0005\u0004\u0000\u0000\u027a\u027b\u0003Z-\u0000\u027b\u027c\u0005"+
		"\u0006\u0000\u0000\u027c\u027d\u0003\u0096K\u0000\u027d\u027f\u0005S\u0000"+
		"\u0000\u027e\u0280\u0003 \u0010\u0000\u027f\u027e\u0001\u0000\u0000\u0000"+
		"\u027f\u0280\u0001\u0000\u0000\u0000\u0280\u0281\u0001\u0000\u0000\u0000"+
		"\u0281\u0285\u0005^\u0000\u0000\u0282\u0284\u0003&\u0013\u0000\u0283\u0282"+
		"\u0001\u0000\u0000\u0000\u0284\u0287\u0001\u0000\u0000\u0000\u0285\u0283"+
		"\u0001\u0000\u0000\u0000\u0285\u0286\u0001\u0000\u0000\u0000\u0286\u0288"+
		"\u0001\u0000\u0000\u0000\u0287\u0285\u0001\u0000\u0000\u0000\u0288\u028a"+
		"\u0005w\u0000\u0000\u0289\u028b\u0005n\u0000\u0000\u028a\u0289\u0001\u0000"+
		"\u0000\u0000\u028a\u028b\u0001\u0000\u0000\u0000\u028b\u028c\u0001\u0000"+
		"\u0000\u0000\u028c\u028d\u0005^\u0000\u0000\u028d7\u0001\u0000\u0000\u0000"+
		"\u028e\u0290\u0005l\u0000\u0000\u028f\u028e\u0001\u0000\u0000\u0000\u028f"+
		"\u0290\u0001\u0000\u0000\u0000\u0290\u0291\u0001\u0000\u0000\u0000\u0291"+
		"\u0293\u0003\u0096K\u0000\u0292\u0294\u0003 \u0010\u0000\u0293\u0292\u0001"+
		"\u0000\u0000\u0000\u0293\u0294\u0001\u0000\u0000\u0000\u0294\u0295\u0001"+
		"\u0000\u0000\u0000\u0295\u0296\u0005^\u0000\u0000\u02969\u0001\u0000\u0000"+
		"\u0000\u0297\u0299\u0005m\u0000\u0000\u0298\u0297\u0001\u0000\u0000\u0000"+
		"\u0298\u0299\u0001\u0000\u0000\u0000\u0299\u029a\u0001\u0000\u0000\u0000"+
		"\u029a\u029b\u0005\n\u0000\u0000\u029b\u029d\u0005S\u0000\u0000\u029c"+
		"\u029e\u0003 \u0010\u0000\u029d\u029c\u0001\u0000\u0000\u0000\u029d\u029e"+
		"\u0001\u0000\u0000\u0000\u029e\u029f\u0001\u0000\u0000\u0000\u029f\u02a0"+
		"\u0005^\u0000\u0000\u02a0\u02a2\u0003<\u001e\u0000\u02a1\u02a3\u0003>"+
		"\u001f\u0000\u02a2\u02a1\u0001\u0000\u0000\u0000\u02a3\u02a4\u0001\u0000"+
		"\u0000\u0000\u02a4\u02a2\u0001\u0000\u0000\u0000\u02a4\u02a5\u0001\u0000"+
		"\u0000\u0000\u02a5\u02a6\u0001\u0000\u0000\u0000\u02a6\u02a8\u0005x\u0000"+
		"\u0000\u02a7\u02a9\u0005n\u0000\u0000\u02a8\u02a7\u0001\u0000\u0000\u0000"+
		"\u02a8\u02a9\u0001\u0000\u0000\u0000\u02a9\u02aa\u0001\u0000\u0000\u0000"+
		"\u02aa\u02ab\u0005^\u0000\u0000\u02ab;\u0001\u0000\u0000\u0000\u02ac\u02ae"+
		"\u0003&\u0013\u0000\u02ad\u02ac\u0001\u0000\u0000\u0000\u02ae\u02b1\u0001"+
		"\u0000\u0000\u0000\u02af\u02ad\u0001\u0000\u0000\u0000\u02af\u02b0\u0001"+
		"\u0000\u0000\u0000\u02b0=\u0001\u0000\u0000\u0000\u02b1\u02af\u0001\u0000"+
		"\u0000\u0000\u02b2\u02b4\u0005m\u0000\u0000\u02b3\u02b2\u0001\u0000\u0000"+
		"\u0000\u02b3\u02b4\u0001\u0000\u0000\u0000\u02b4\u02b5\u0001\u0000\u0000"+
		"\u0000\u02b5\u02b6\u0005+\u0000\u0000\u02b6\u02b7\u0003f3\u0000\u02b7"+
		"\u02b8\u0005)\u0000\u0000\u02b8\u02b9\u0003Z-\u0000\u02b9\u02bb\u0005"+
		"S\u0000\u0000\u02ba\u02bc\u0003 \u0010\u0000\u02bb\u02ba\u0001\u0000\u0000"+
		"\u0000\u02bb\u02bc\u0001\u0000\u0000\u0000\u02bc\u02bd\u0001\u0000\u0000"+
		"\u0000\u02bd\u02c1\u0005^\u0000\u0000\u02be\u02c0\u0003&\u0013\u0000\u02bf"+
		"\u02be\u0001\u0000\u0000\u0000\u02c0\u02c3\u0001\u0000\u0000\u0000\u02c1"+
		"\u02bf\u0001\u0000\u0000\u0000\u02c1\u02c2\u0001\u0000\u0000\u0000\u02c2"+
		"\u02c5\u0001\u0000\u0000\u0000\u02c3\u02c1\u0001\u0000\u0000\u0000\u02c4"+
		"\u02c6\u0005n\u0000\u0000\u02c5\u02c4\u0001\u0000\u0000\u0000\u02c5\u02c6"+
		"\u0001\u0000\u0000\u0000\u02c6?\u0001\u0000\u0000\u0000\u02c7\u02c9\u0005"+
		"l\u0000\u0000\u02c8\u02c7\u0001\u0000\u0000\u0000\u02c8\u02c9\u0001\u0000"+
		"\u0000\u0000\u02c9\u02ca\u0001\u0000\u0000\u0000\u02ca\u02cb\u0005/\u0000"+
		"\u0000\u02cb\u02cc\u0003f3\u0000\u02cc\u02cd\u0005O\u0000\u0000\u02cd"+
		"\u02ce\u0003B!\u0000\u02ce\u02d0\u0005P\u0000\u0000\u02cf\u02d1\u0003"+
		" \u0010\u0000\u02d0\u02cf\u0001\u0000\u0000\u0000\u02d0\u02d1\u0001\u0000"+
		"\u0000\u0000\u02d1\u02d2\u0001\u0000\u0000\u0000\u02d2\u02d3\u0005^\u0000"+
		"\u0000\u02d3A\u0001\u0000\u0000\u0000\u02d4\u02d8\u0003\u0088D\u0000\u02d5"+
		"\u02d8\u0003\u008aE\u0000\u02d6\u02d8\u0003\\.\u0000\u02d7\u02d4\u0001"+
		"\u0000\u0000\u0000\u02d7\u02d5\u0001\u0000\u0000\u0000\u02d7\u02d6\u0001"+
		"\u0000\u0000\u0000\u02d8C\u0001\u0000\u0000\u0000\u02d9\u02db\u0005l\u0000"+
		"\u0000\u02da\u02d9\u0001\u0000\u0000\u0000\u02da\u02db\u0001\u0000\u0000"+
		"\u0000\u02db\u02dc\u0001\u0000\u0000\u0000\u02dc\u02dd\u0005I\u0000\u0000"+
		"\u02dd\u02de\u0005Q\u0000\u0000\u02de\u02df\u0005(\u0000\u0000\u02df\u02e0"+
		"\u0005O\u0000\u0000\u02e0\u02e1\u0003|>\u0000\u02e1\u02e2\u0005R\u0000"+
		"\u0000\u02e2\u02e3\u0003~?\u0000\u02e3\u02e5\u0005P\u0000\u0000\u02e4"+
		"\u02e6\u0003 \u0010\u0000\u02e5\u02e4\u0001\u0000\u0000\u0000\u02e5\u02e6"+
		"\u0001\u0000\u0000\u0000\u02e6\u02e7\u0001\u0000\u0000\u0000\u02e7\u02e8"+
		"\u0005^\u0000\u0000\u02e8E\u0001\u0000\u0000\u0000\u02e9\u02ea\u0005\t"+
		"\u0000\u0000\u02ea\u02ec\u0003\u0096K\u0000\u02eb\u02ed\u0003 \u0010\u0000"+
		"\u02ec\u02eb\u0001\u0000\u0000\u0000\u02ec\u02ed\u0001\u0000\u0000\u0000"+
		"\u02ed\u02ee\u0001\u0000\u0000\u0000\u02ee\u02ef\u0005^\u0000\u0000\u02ef"+
		"G\u0001\u0000\u0000\u0000\u02f0\u02f2\u0003J%\u0000\u02f1\u02f0\u0001"+
		"\u0000\u0000\u0000\u02f2\u02f3\u0001\u0000\u0000\u0000\u02f3\u02f1\u0001"+
		"\u0000\u0000\u0000\u02f3\u02f4\u0001\u0000\u0000\u0000\u02f4I\u0001\u0000"+
		"\u0000\u0000\u02f5\u02fb\u0003N\'\u0000\u02f6\u02fb\u0003P(\u0000\u02f7"+
		"\u02fb\u0003R)\u0000\u02f8\u02fb\u0003T*\u0000\u02f9\u02fb\u0003V+\u0000"+
		"\u02fa\u02f5\u0001\u0000\u0000\u0000\u02fa\u02f6\u0001\u0000\u0000\u0000"+
		"\u02fa\u02f7\u0001\u0000\u0000\u0000\u02fa\u02f8\u0001\u0000\u0000\u0000"+
		"\u02fa\u02f9\u0001\u0000\u0000\u0000\u02fbK\u0001\u0000\u0000\u0000\u02fc"+
		"\u02fe\u0005m\u0000\u0000\u02fd\u02fc\u0001\u0000\u0000\u0000\u02fd\u02fe"+
		"\u0001\u0000\u0000\u0000\u02fe\u02ff\u0001\u0000\u0000\u0000\u02ff\u0300"+
		"\u0005*\u0000\u0000\u0300\u0301\u0005,\u0000\u0000\u0301\u0302\u0005O"+
		"\u0000\u0000\u0302\u0303\u0003p8\u0000\u0303\u0304\u0005P\u0000\u0000"+
		"\u0304\u0305\u0005E\u0000\u0000\u0305\u0306\u0005-\u0000\u0000\u0306\u0308"+
		"\u0005S\u0000\u0000\u0307\u0309\u0003 \u0010\u0000\u0308\u0307\u0001\u0000"+
		"\u0000\u0000\u0308\u0309\u0001\u0000\u0000\u0000\u0309\u030b\u0001\u0000"+
		"\u0000\u0000\u030a\u030c\u0005n\u0000\u0000\u030b\u030a\u0001\u0000\u0000"+
		"\u0000\u030b\u030c\u0001\u0000\u0000\u0000\u030c\u030d\u0001\u0000\u0000"+
		"\u0000\u030d\u0311\u0005^\u0000\u0000\u030e\u0310\u0003&\u0013\u0000\u030f"+
		"\u030e\u0001\u0000\u0000\u0000\u0310\u0313\u0001\u0000\u0000\u0000\u0311"+
		"\u030f\u0001\u0000\u0000\u0000\u0311\u0312\u0001\u0000\u0000\u0000\u0312"+
		"\u0314\u0001\u0000\u0000\u0000\u0313\u0311\u0001\u0000\u0000\u0000\u0314"+
		"\u0315\u0005y\u0000\u0000\u0315\u0316\u0005^\u0000\u0000\u0316M\u0001"+
		"\u0000\u0000\u0000\u0317\u0319\u0005l\u0000\u0000\u0318\u0317\u0001\u0000"+
		"\u0000\u0000\u0318\u0319\u0001\u0000\u0000\u0000\u0319\u031a\u0001\u0000"+
		"\u0000\u0000\u031a\u031b\u0003Z-\u0000\u031b\u031c\u0005S\u0000\u0000"+
		"\u031c\u031f\u0003z=\u0000\u031d\u031e\u0005J\u0000\u0000\u031e\u0320"+
		"\u0003h4\u0000\u031f\u031d\u0001\u0000\u0000\u0000\u031f\u0320\u0001\u0000"+
		"\u0000\u0000\u0320\u0322\u0001\u0000\u0000\u0000\u0321\u0323\u0005~\u0000"+
		"\u0000\u0322\u0321\u0001\u0000\u0000\u0000\u0322\u0323\u0001\u0000\u0000"+
		"\u0000\u0323\u0325\u0001\u0000\u0000\u0000\u0324\u0326\u0003 \u0010\u0000"+
		"\u0325\u0324\u0001\u0000\u0000\u0000\u0325\u0326\u0001\u0000\u0000\u0000"+
		"\u0326\u0327\u0001\u0000\u0000\u0000\u0327\u0328\u0005^\u0000\u0000\u0328"+
		"O\u0001\u0000\u0000\u0000\u0329\u032b\u0005m\u0000\u0000\u032a\u0329\u0001"+
		"\u0000\u0000\u0000\u032a\u032b\u0001\u0000\u0000\u0000\u032b\u032c\u0001"+
		"\u0000\u0000\u0000\u032c\u032d\u0005*\u0000\u0000\u032d\u032e\u0003`0"+
		"\u0000\u032e\u032f\u0005O\u0000\u0000\u032f\u0330\u0003p8\u0000\u0330"+
		"\u0331\u0005P\u0000\u0000\u0331\u0332\u0005E\u0000\u0000\u0332\u0333\u0003"+
		"z=\u0000\u0333\u0335\u0005S\u0000\u0000\u0334\u0336\u0005~\u0000\u0000"+
		"\u0335\u0334\u0001\u0000\u0000\u0000\u0335\u0336\u0001\u0000\u0000\u0000"+
		"\u0336\u0337\u0001\u0000\u0000\u0000\u0337\u033b\u0005^\u0000\u0000\u0338"+
		"\u033a\u0003&\u0013\u0000\u0339\u0338\u0001\u0000\u0000\u0000\u033a\u033d"+
		"\u0001\u0000\u0000\u0000\u033b\u0339\u0001\u0000\u0000\u0000\u033b\u033c"+
		"\u0001\u0000\u0000\u0000\u033c\u033e\u0001\u0000\u0000\u0000\u033d\u033b"+
		"\u0001\u0000\u0000\u0000\u033e\u033f\u0003F#\u0000\u033f\u0341\u0005p"+
		"\u0000\u0000\u0340\u0342\u0005n\u0000\u0000\u0341\u0340\u0001\u0000\u0000"+
		"\u0000\u0341\u0342\u0001\u0000\u0000\u0000\u0342\u0343\u0001\u0000\u0000"+
		"\u0000\u0343\u0344\u0005^\u0000\u0000\u0344Q\u0001\u0000\u0000\u0000\u0345"+
		"\u0347\u0005m\u0000\u0000\u0346\u0345\u0001\u0000\u0000\u0000\u0346\u0347"+
		"\u0001\u0000\u0000\u0000\u0347\u0348\u0001\u0000\u0000\u0000\u0348\u0349"+
		"\u0005*\u0000\u0000\u0349\u034a\u0003`0\u0000\u034a\u034b\u0005O\u0000"+
		"\u0000\u034b\u034c\u0003p8\u0000\u034c\u034d\u0005P\u0000\u0000\u034d"+
		"\u034e\u0005E\u0000\u0000\u034e\u034f\u0005-\u0000\u0000\u034f\u0351\u0005"+
		"S\u0000\u0000\u0350\u0352\u0005~\u0000\u0000\u0351\u0350\u0001\u0000\u0000"+
		"\u0000\u0351\u0352\u0001\u0000\u0000\u0000\u0352\u0353\u0001\u0000\u0000"+
		"\u0000\u0353\u0357\u0005^\u0000\u0000\u0354\u0356\u0003&\u0013\u0000\u0355"+
		"\u0354\u0001\u0000\u0000\u0000\u0356\u0359\u0001\u0000\u0000\u0000\u0357"+
		"\u0355\u0001\u0000\u0000\u0000\u0357\u0358\u0001\u0000\u0000\u0000\u0358"+
		"\u035a\u0001\u0000\u0000\u0000\u0359\u0357\u0001\u0000\u0000\u0000\u035a"+
		"\u035c\u0005r\u0000\u0000\u035b\u035d\u0005n\u0000\u0000\u035c\u035b\u0001"+
		"\u0000\u0000\u0000\u035c\u035d\u0001\u0000\u0000\u0000\u035d\u035e\u0001"+
		"\u0000\u0000\u0000\u035e\u035f\u0005^\u0000\u0000\u035fS\u0001\u0000\u0000"+
		"\u0000\u0360\u0362\u0005l\u0000\u0000\u0361\u0360\u0001\u0000\u0000\u0000"+
		"\u0361\u0362\u0001\u0000\u0000\u0000\u0362\u0363\u0001\u0000\u0000\u0000"+
		"\u0363\u0364\u0005\u007f\u0000\u0000\u0364\u0365\u0005^\u0000\u0000\u0365"+
		"\u0366\u0005*\u0000\u0000\u0366\u0367\u0003`0\u0000\u0367\u0368\u0005"+
		"O\u0000\u0000\u0368\u0369\u0003p8\u0000\u0369\u036a\u0005P\u0000\u0000"+
		"\u036a\u036b\u0005E\u0000\u0000\u036b\u036c\u0003z=\u0000\u036c\u036d"+
		"\u0005S\u0000\u0000\u036d\u036e\u0005^\u0000\u0000\u036e\u0370\u0005."+
		"\u0000\u0000\u036f\u0371\u0003 \u0010\u0000\u0370\u036f\u0001\u0000\u0000"+
		"\u0000\u0370\u0371\u0001\u0000\u0000\u0000\u0371\u0372\u0001\u0000\u0000"+
		"\u0000\u0372\u0373\u0005^\u0000\u0000\u0373U\u0001\u0000\u0000\u0000\u0374"+
		"\u0376\u0005l\u0000\u0000\u0375\u0374\u0001\u0000\u0000\u0000\u0375\u0376"+
		"\u0001\u0000\u0000\u0000\u0376\u0377\u0001\u0000\u0000\u0000\u0377\u0378"+
		"\u0005\u007f\u0000\u0000\u0378\u0379\u0005^\u0000\u0000\u0379\u037a\u0005"+
		"*\u0000\u0000\u037a\u037b\u0003`0\u0000\u037b\u037c\u0005O\u0000\u0000"+
		"\u037c\u037d\u0003p8\u0000\u037d\u037e\u0005P\u0000\u0000\u037e\u037f"+
		"\u0005E\u0000\u0000\u037f\u0380\u0005-\u0000\u0000\u0380\u0382\u0005S"+
		"\u0000\u0000\u0381\u0383\u0005~\u0000\u0000\u0382\u0381\u0001\u0000\u0000"+
		"\u0000\u0382\u0383\u0001\u0000\u0000\u0000\u0383\u0384\u0001\u0000\u0000"+
		"\u0000\u0384\u0385\u0005^\u0000\u0000\u0385\u0387\u0005.\u0000\u0000\u0386"+
		"\u0388\u0003 \u0010\u0000\u0387\u0386\u0001\u0000\u0000\u0000\u0387\u0388"+
		"\u0001\u0000\u0000\u0000\u0388\u0389\u0001\u0000\u0000\u0000\u0389\u038a"+
		"\u0005^\u0000\u0000\u038aW\u0001\u0000\u0000\u0000\u038b\u038c\u0007\u0000"+
		"\u0000\u0000\u038cY\u0001\u0000\u0000\u0000\u038d\u038e\u0003X,\u0000"+
		"\u038e[\u0001\u0000\u0000\u0000\u038f\u0390\u0003X,\u0000\u0390]\u0001"+
		"\u0000\u0000\u0000\u0391\u0392\u0006/\uffff\uffff\u0000\u0392\u0397\u0003"+
		"\\.\u0000\u0393\u0394\u0005I\u0000\u0000\u0394\u0395\u0005Q\u0000\u0000"+
		"\u0395\u0397\u0003\\.\u0000\u0396\u0391\u0001\u0000\u0000\u0000\u0396"+
		"\u0393\u0001\u0000\u0000\u0000\u0397\u039c\u0001\u0000\u0000\u0000\u0398"+
		"\u0399\n\u0001\u0000\u0000\u0399\u039b\u0003\u0094J\u0000\u039a\u0398"+
		"\u0001\u0000\u0000\u0000\u039b\u039e\u0001\u0000\u0000\u0000\u039c\u039a"+
		"\u0001\u0000\u0000\u0000\u039c\u039d\u0001\u0000\u0000\u0000\u039d_\u0001"+
		"\u0000\u0000\u0000\u039e\u039c\u0001\u0000\u0000\u0000\u039f\u03a0\u0003"+
		"X,\u0000\u03a0a\u0001\u0000\u0000\u0000\u03a1\u03a2\u0005`\u0000\u0000"+
		"\u03a2c\u0001\u0000\u0000\u0000\u03a3\u03a4\u0005c\u0000\u0000\u03a4e"+
		"\u0001\u0000\u0000\u0000\u03a5\u03ad\u00054\u0000\u0000\u03a6\u03ad\u0005"+
		"5\u0000\u0000\u03a7\u03ad\u00056\u0000\u0000\u03a8\u03ad\u00057\u0000"+
		"\u0000\u03a9\u03ad\u00058\u0000\u0000\u03aa\u03ad\u00059\u0000\u0000\u03ab"+
		"\u03ad\u0005c\u0000\u0000\u03ac\u03a5\u0001\u0000\u0000\u0000\u03ac\u03a6"+
		"\u0001\u0000\u0000\u0000\u03ac\u03a7\u0001\u0000\u0000\u0000\u03ac\u03a8"+
		"\u0001\u0000\u0000\u0000\u03ac\u03a9\u0001\u0000\u0000\u0000\u03ac\u03aa"+
		"\u0001\u0000\u0000\u0000\u03ac\u03ab\u0001\u0000\u0000\u0000\u03adg\u0001"+
		"\u0000\u0000\u0000\u03ae\u03b3\u0003\u0082A\u0000\u03af\u03b3\u0003\u0084"+
		"B\u0000\u03b0\u03b3\u0003\u0086C\u0000\u03b1\u03b3\u0003\u0088D\u0000"+
		"\u03b2\u03ae\u0001\u0000\u0000\u0000\u03b2\u03af\u0001\u0000\u0000\u0000"+
		"\u03b2\u03b0\u0001\u0000\u0000\u0000\u03b2\u03b1\u0001\u0000\u0000\u0000"+
		"\u03b3i\u0001\u0000\u0000\u0000\u03b4\u03b9\u0003l6\u0000\u03b5\u03b6"+
		"\u0005R\u0000\u0000\u03b6\u03b8\u0003l6\u0000\u03b7\u03b5\u0001\u0000"+
		"\u0000\u0000\u03b8\u03bb\u0001\u0000\u0000\u0000\u03b9\u03b7\u0001\u0000"+
		"\u0000\u0000\u03b9\u03ba\u0001\u0000\u0000\u0000\u03bak\u0001\u0000\u0000"+
		"\u0000\u03bb\u03b9\u0001\u0000\u0000\u0000\u03bc\u03bf\u0003\u00d2i\u0000"+
		"\u03bd\u03bf\u0003\u0096K\u0000\u03be\u03bc\u0001\u0000\u0000\u0000\u03be"+
		"\u03bd\u0001\u0000\u0000\u0000\u03bfm\u0001\u0000\u0000\u0000\u03c0\u03c5"+
		"\u0003\u00cae\u0000\u03c1\u03c2\u0005R\u0000\u0000\u03c2\u03c4\u0003\u00ca"+
		"e\u0000\u03c3\u03c1\u0001\u0000\u0000\u0000\u03c4\u03c7\u0001\u0000\u0000"+
		"\u0000\u03c5\u03c3\u0001\u0000\u0000\u0000\u03c5\u03c6\u0001\u0000\u0000"+
		"\u0000\u03c6o\u0001\u0000\u0000\u0000\u03c7\u03c5\u0001\u0000\u0000\u0000"+
		"\u03c8\u03c9\u0005I\u0000\u0000\u03c9\u03ca\u0005S\u0000\u0000\u03ca\u03cd"+
		"\u0003z=\u0000\u03cb\u03cc\u0005R\u0000\u0000\u03cc\u03ce\u0003n7\u0000"+
		"\u03cd\u03cb\u0001\u0000\u0000\u0000\u03cd\u03ce\u0001\u0000\u0000\u0000"+
		"\u03ceq\u0001\u0000\u0000\u0000\u03cf\u03d4\u0003Z-\u0000\u03d0\u03d1"+
		"\u0005R\u0000\u0000\u03d1\u03d3\u0003Z-\u0000\u03d2\u03d0\u0001\u0000"+
		"\u0000\u0000\u03d3\u03d6\u0001\u0000\u0000\u0000\u03d4\u03d2\u0001\u0000"+
		"\u0000\u0000\u03d4\u03d5\u0001\u0000\u0000\u0000\u03d5s\u0001\u0000\u0000"+
		"\u0000\u03d6\u03d4\u0001\u0000\u0000\u0000\u03d7\u03dc\u0003\u0096K\u0000"+
		"\u03d8\u03d9\u0005R\u0000\u0000\u03d9\u03db\u0003\u0096K\u0000\u03da\u03d8"+
		"\u0001\u0000\u0000\u0000\u03db\u03de\u0001\u0000\u0000\u0000\u03dc\u03da"+
		"\u0001\u0000\u0000\u0000\u03dc\u03dd\u0001\u0000\u0000\u0000\u03ddu\u0001"+
		"\u0000\u0000\u0000\u03de\u03dc\u0001\u0000\u0000\u0000\u03df\u03e1\u0005"+
		"l\u0000\u0000\u03e0\u03df\u0001\u0000\u0000\u0000\u03e0\u03e1\u0001\u0000"+
		"\u0000\u0000\u03e1\u03e2\u0001\u0000\u0000\u0000\u03e2\u03e3\u0003x<\u0000"+
		"\u03e3\u03e4\u0005J\u0000\u0000\u03e4\u03e5\u0003\u0084B\u0000\u03e5\u03e6"+
		"\u0005^\u0000\u0000\u03e6w\u0001\u0000\u0000\u0000\u03e7\u03e8\u0007\u0001"+
		"\u0000\u0000\u03e8y\u0001\u0000\u0000\u0000\u03e9\u03ee\u0003\u00d0h\u0000"+
		"\u03ea\u03ee\u0003f3\u0000\u03eb\u03ee\u0003\u00ccf\u0000\u03ec\u03ee"+
		"\u0003\u00ceg\u0000\u03ed\u03e9\u0001\u0000\u0000\u0000\u03ed\u03ea\u0001"+
		"\u0000\u0000\u0000\u03ed\u03eb\u0001\u0000\u0000\u0000\u03ed\u03ec\u0001"+
		"\u0000\u0000\u0000\u03ee{\u0001\u0000\u0000\u0000\u03ef\u03f0\u0003\u0096"+
		"K\u0000\u03f0}\u0001\u0000\u0000\u0000\u03f1\u03f2\u0003\u0096K\u0000"+
		"\u03f2\u007f\u0001\u0000\u0000\u0000\u03f3\u03fa\u0003\u0082A\u0000\u03f4"+
		"\u03fa\u0003\u0084B\u0000\u03f5\u03fa\u0003\u0086C\u0000\u03f6\u03fa\u0003"+
		"\u0088D\u0000\u03f7\u03fa\u0003\u008aE\u0000\u03f8\u03fa\u0003\u0092I"+
		"\u0000\u03f9\u03f3\u0001\u0000\u0000\u0000\u03f9\u03f4\u0001\u0000\u0000"+
		"\u0000\u03f9\u03f5\u0001\u0000\u0000\u0000\u03f9\u03f6\u0001\u0000\u0000"+
		"\u0000\u03f9\u03f7\u0001\u0000\u0000\u0000\u03f9\u03f8\u0001\u0000\u0000"+
		"\u0000\u03fa\u0081\u0001\u0000\u0000\u0000\u03fb\u03fe\u0005;\u0000\u0000"+
		"\u03fc\u03fe\u0005<\u0000\u0000\u03fd\u03fb\u0001\u0000\u0000\u0000\u03fd"+
		"\u03fc\u0001\u0000\u0000\u0000\u03fe\u0083\u0001\u0000\u0000\u0000\u03ff"+
		"\u0403\u0005f\u0000\u0000\u0400\u0403\u0005d\u0000\u0000\u0401\u0403\u0005"+
		"e\u0000\u0000\u0402\u03ff\u0001\u0000\u0000\u0000\u0402\u0400\u0001\u0000"+
		"\u0000\u0000\u0402\u0401\u0001\u0000\u0000\u0000\u0403\u0085\u0001\u0000"+
		"\u0000\u0000\u0404\u0405\u0005g\u0000\u0000\u0405\u0087\u0001\u0000\u0000"+
		"\u0000\u0406\u0407\u0005i\u0000\u0000\u0407\u0089\u0001\u0000\u0000\u0000"+
		"\u0408\u040c\u0005h\u0000\u0000\u0409\u040b\u0003\u008cF\u0000\u040a\u0409"+
		"\u0001\u0000\u0000\u0000\u040b\u040e\u0001\u0000\u0000\u0000\u040c\u040a"+
		"\u0001\u0000\u0000\u0000\u040c\u040d\u0001\u0000\u0000\u0000\u040d\u040f"+
		"\u0001\u0000\u0000\u0000\u040e\u040c\u0001\u0000\u0000\u0000\u040f\u0410"+
		"\u0005\\\u0000\u0000\u0410\u008b\u0001\u0000\u0000\u0000\u0411\u0414\u0003"+
		"\u008eG\u0000\u0412\u0414\u0003\u0090H\u0000\u0413\u0411\u0001\u0000\u0000"+
		"\u0000\u0413\u0412\u0001\u0000\u0000\u0000\u0414\u008d\u0001\u0000\u0000"+
		"\u0000\u0415\u0417\u0005\u0081\u0000\u0000\u0416\u0415\u0001\u0000\u0000"+
		"\u0000\u0417\u0418\u0001\u0000\u0000\u0000\u0418\u0416\u0001\u0000\u0000"+
		"\u0000\u0418\u0419\u0001\u0000\u0000\u0000\u0419\u008f\u0001\u0000\u0000"+
		"\u0000\u041a\u041b\u0005K\u0000\u0000\u041b\u041c\u0003\u0096K\u0000\u041c"+
		"\u041d\u0005L\u0000\u0000\u041d\u0091\u0001\u0000\u0000\u0000\u041e\u041f"+
		"\u0003f3\u0000\u041f\u0420\u0005Q\u0000\u0000\u0420\u0421\u0003x<\u0000"+
		"\u0421\u0093\u0001\u0000\u0000\u0000\u0422\u0423\u0005M\u0000\u0000\u0423"+
		"\u0424\u0003\u0096K\u0000\u0424\u0425\u0005N\u0000\u0000\u0425\u0095\u0001"+
		"\u0000\u0000\u0000\u0426\u0427\u0006K\uffff\uffff\u0000\u0427\u042d\u0003"+
		"\u0098L\u0000\u0428\u0429\u0005U\u0000\u0000\u0429\u042d\u0003\u0096K"+
		"\t\u042a\u042b\u0005?\u0000\u0000\u042b\u042d\u0003\u0096K\u0004\u042c"+
		"\u0426\u0001\u0000\u0000\u0000\u042c\u0428\u0001\u0000\u0000\u0000\u042c"+
		"\u042a\u0001\u0000\u0000\u0000\u042d\u0463\u0001\u0000\u0000\u0000\u042e"+
		"\u042f\n\b\u0000\u0000\u042f\u0430\u0003\u009eO\u0000\u0430\u0431\u0003"+
		"\u0096K\t\u0431\u0462\u0001\u0000\u0000\u0000\u0432\u0436\n\u0007\u0000"+
		"\u0000\u0433\u0437\u0003\u00a0P\u0000\u0434\u0437\u0003\u00a4R\u0000\u0435"+
		"\u0437\u0003\u00a2Q\u0000\u0436\u0433\u0001\u0000\u0000\u0000\u0436\u0434"+
		"\u0001\u0000\u0000\u0000\u0436\u0435\u0001\u0000\u0000\u0000\u0437\u0438"+
		"\u0001\u0000\u0000\u0000\u0438\u0439\u0003\u0096K\b\u0439\u0462\u0001"+
		"\u0000\u0000\u0000\u043a\u043d\n\u0006\u0000\u0000\u043b\u043e\u0003\u00a6"+
		"S\u0000\u043c\u043e\u0003\u00a8T\u0000\u043d\u043b\u0001\u0000\u0000\u0000"+
		"\u043d\u043c\u0001\u0000\u0000\u0000\u043e\u043f\u0001\u0000\u0000\u0000"+
		"\u043f\u0440\u0003\u0096K\u0007\u0440\u0462\u0001\u0000\u0000\u0000\u0441"+
		"\u0448\n\u0005\u0000\u0000\u0442\u0449\u0003\u00aaU\u0000\u0443\u0449"+
		"\u0003\u00acV\u0000\u0444\u0449\u0003\u00aeW\u0000\u0445\u0449\u0003\u00b0"+
		"X\u0000\u0446\u0449\u0003\u00b2Y\u0000\u0447\u0449\u0003\u00b4Z\u0000"+
		"\u0448\u0442\u0001\u0000\u0000\u0000\u0448\u0443\u0001\u0000\u0000\u0000"+
		"\u0448\u0444\u0001\u0000\u0000\u0000\u0448\u0445\u0001\u0000\u0000\u0000"+
		"\u0448\u0446\u0001\u0000\u0000\u0000\u0448\u0447\u0001\u0000\u0000\u0000"+
		"\u0449\u044a\u0001\u0000\u0000\u0000\u044a\u044b\u0003\u0096K\u0006\u044b"+
		"\u0462\u0001\u0000\u0000\u0000\u044c\u044d\n\u0003\u0000\u0000\u044d\u044e"+
		"\u0003\u00b6[\u0000\u044e\u044f\u0003\u0096K\u0004\u044f\u0462\u0001\u0000"+
		"\u0000\u0000\u0450\u0451\n\u0002\u0000\u0000\u0451\u0452\u0003\u00b8\\"+
		"\u0000\u0452\u0453\u0003\u0096K\u0003\u0453\u0462\u0001\u0000\u0000\u0000"+
		"\u0454\u0455\n\u0001\u0000\u0000\u0455\u0456\u0005\u0005\u0000\u0000\u0456"+
		"\u045b\u0003\u0096K\u0000\u0457\u0458\u0005\u0002\u0000\u0000\u0458\u045a"+
		"\u0003\u0096K\u0000\u0459\u0457\u0001\u0000\u0000\u0000\u045a\u045d\u0001"+
		"\u0000\u0000\u0000\u045b\u0459\u0001\u0000\u0000\u0000\u045b\u045c\u0001"+
		"\u0000\u0000\u0000\u045c\u045e\u0001\u0000\u0000\u0000\u045d\u045b\u0001"+
		"\u0000\u0000\u0000\u045e\u045f\u0005\u0003\u0000\u0000\u045f\u0460\u0003"+
		"\u0096K\u0002\u0460\u0462\u0001\u0000\u0000\u0000\u0461\u042e\u0001\u0000"+
		"\u0000\u0000\u0461\u0432\u0001\u0000\u0000\u0000\u0461\u043a\u0001\u0000"+
		"\u0000\u0000\u0461\u0441\u0001\u0000\u0000\u0000\u0461\u044c\u0001\u0000"+
		"\u0000\u0000\u0461\u0450\u0001\u0000\u0000\u0000\u0461\u0454\u0001\u0000"+
		"\u0000\u0000\u0462\u0465\u0001\u0000\u0000\u0000\u0463\u0461\u0001\u0000"+
		"\u0000\u0000\u0463\u0464\u0001\u0000\u0000\u0000\u0464\u0097\u0001\u0000"+
		"\u0000\u0000\u0465\u0463\u0001\u0000\u0000\u0000\u0466\u0467\u0006L\uffff"+
		"\uffff\u0000\u0467\u0468\u0005O\u0000\u0000\u0468\u0469\u0003\u0096K\u0000"+
		"\u0469\u046a\u0005P\u0000\u0000\u046a\u0474\u0001\u0000\u0000\u0000\u046b"+
		"\u0474\u0003\u00bc^\u0000\u046c\u0474\u0003\u00c0`\u0000\u046d\u0474\u0003"+
		"\u00be_\u0000\u046e\u0474\u0003\u00c6c\u0000\u046f\u0474\u0003\u00c8d"+
		"\u0000\u0470\u0474\u0003\u009cN\u0000\u0471\u0474\u0003\u0080@\u0000\u0472"+
		"\u0474\u0003\\.\u0000\u0473\u0466\u0001\u0000\u0000\u0000\u0473\u046b"+
		"\u0001\u0000\u0000\u0000\u0473\u046c\u0001\u0000\u0000\u0000\u0473\u046d"+
		"\u0001\u0000\u0000\u0000\u0473\u046e\u0001\u0000\u0000\u0000\u0473\u046f"+
		"\u0001\u0000\u0000\u0000\u0473\u0470\u0001\u0000\u0000\u0000\u0473\u0471"+
		"\u0001\u0000\u0000\u0000\u0473\u0472\u0001\u0000\u0000\u0000\u0474\u047c"+
		"\u0001\u0000\u0000\u0000\u0475\u0476\n\u0005\u0000\u0000\u0476\u047b\u0003"+
		"\u0094J\u0000\u0477\u0478\n\u0004\u0000\u0000\u0478\u0479\u0005Q\u0000"+
		"\u0000\u0479\u047b\u0003\u009aM\u0000\u047a\u0475\u0001\u0000\u0000\u0000"+
		"\u047a\u0477\u0001\u0000\u0000\u0000\u047b\u047e\u0001\u0000\u0000\u0000"+
		"\u047c\u047a\u0001\u0000\u0000\u0000\u047c\u047d\u0001\u0000\u0000\u0000"+
		"\u047d\u0099\u0001\u0000\u0000\u0000\u047e\u047c\u0001\u0000\u0000\u0000"+
		"\u047f\u0482\u0003\\.\u0000\u0480\u0482\u0003\u00c6c\u0000\u0481\u047f"+
		"\u0001\u0000\u0000\u0000\u0481\u0480\u0001\u0000\u0000\u0000\u0482\u009b"+
		"\u0001\u0000\u0000\u0000\u0483\u0484\u0005I\u0000\u0000\u0484\u009d\u0001"+
		"\u0000\u0000\u0000\u0485\u0486\u0005F\u0000\u0000\u0486\u009f\u0001\u0000"+
		"\u0000\u0000\u0487\u0488\u0005V\u0000\u0000\u0488\u00a1\u0001\u0000\u0000"+
		"\u0000\u0489\u048a\u0005D\u0000\u0000\u048a\u00a3\u0001\u0000\u0000\u0000"+
		"\u048b\u048c\u0005W\u0000\u0000\u048c\u00a5\u0001\u0000\u0000\u0000\u048d"+
		"\u048e\u0005T\u0000\u0000\u048e\u00a7\u0001\u0000\u0000\u0000\u048f\u0490"+
		"\u0005U\u0000\u0000\u0490\u00a9\u0001\u0000\u0000\u0000\u0491\u0492\u0005"+
		"@\u0000\u0000\u0492\u00ab\u0001\u0000\u0000\u0000\u0493\u0494\u0005A\u0000"+
		"\u0000\u0494\u00ad\u0001\u0000\u0000\u0000\u0495\u0496\u0005Y\u0000\u0000"+
		"\u0496\u00af\u0001\u0000\u0000\u0000\u0497\u0498\u0005X\u0000\u0000\u0498"+
		"\u00b1\u0001\u0000\u0000\u0000\u0499\u049a\u0005[\u0000\u0000\u049a\u00b3"+
		"\u0001\u0000\u0000\u0000\u049b\u049c\u0005Z\u0000\u0000\u049c\u00b5\u0001"+
		"\u0000\u0000\u0000\u049d\u049e\u0005=\u0000\u0000\u049e\u00b7\u0001\u0000"+
		"\u0000\u0000\u049f\u04a0\u0005>\u0000\u0000\u04a0\u00b9\u0001\u0000\u0000"+
		"\u0000\u04a1\u04a4\u0005B\u0000\u0000\u04a2\u04a4\u0005C\u0000\u0000\u04a3"+
		"\u04a1\u0001\u0000\u0000\u0000\u04a3\u04a2\u0001\u0000\u0000\u0000\u04a4"+
		"\u00bb\u0001\u0000\u0000\u0000\u04a5\u04a6\u0005M\u0000\u0000\u04a6\u04a7"+
		"\u0003t:\u0000\u04a7\u04a8\u0005N\u0000\u0000\u04a8\u00bd\u0001\u0000"+
		"\u0000\u0000\u04a9\u04aa\u0005O\u0000\u0000\u04aa\u04ab\u0003t:\u0000"+
		"\u04ab\u04ac\u0005P\u0000\u0000\u04ac\u00bf\u0001\u0000\u0000\u0000\u04ad"+
		"\u04ae\u0005K\u0000\u0000\u04ae\u04af\u0003\u00c2a\u0000\u04af\u04b0\u0005"+
		"L\u0000\u0000\u04b0\u00c1\u0001\u0000\u0000\u0000\u04b1\u04b6\u0003\u00c4"+
		"b\u0000\u04b2\u04b3\u0005R\u0000\u0000\u04b3\u04b5\u0003\u00c4b\u0000"+
		"\u04b4\u04b2\u0001\u0000\u0000\u0000\u04b5\u04b8\u0001\u0000\u0000\u0000"+
		"\u04b6\u04b4\u0001\u0000\u0000\u0000\u04b6\u04b7\u0001\u0000\u0000\u0000"+
		"\u04b7\u00c3\u0001\u0000\u0000\u0000\u04b8\u04b6\u0001\u0000\u0000\u0000"+
		"\u04b9\u04ba\u0003\u0096K\u0000\u04ba\u04bb\u0005S\u0000\u0000\u04bb\u04bc"+
		"\u0003\u0096K\u0000\u04bc\u00c5\u0001\u0000\u0000\u0000\u04bd\u04be\u0003"+
		"`0\u0000\u04be\u04c0\u0005O\u0000\u0000\u04bf\u04c1\u0003j5\u0000\u04c0"+
		"\u04bf\u0001\u0000\u0000\u0000\u04c0\u04c1\u0001\u0000\u0000\u0000\u04c1"+
		"\u04c2\u0001\u0000\u0000\u0000\u04c2\u04c3\u0005P\u0000\u0000\u04c3\u00c7"+
		"\u0001\u0000\u0000\u0000\u04c4\u04c5\u0003z=\u0000\u04c5\u04c7\u0005O"+
		"\u0000\u0000\u04c6\u04c8\u0003j5\u0000\u04c7\u04c6\u0001\u0000\u0000\u0000"+
		"\u04c7\u04c8\u0001\u0000\u0000\u0000\u04c8\u04c9\u0001\u0000\u0000\u0000"+
		"\u04c9\u04ca\u0005P\u0000\u0000\u04ca\u00c9\u0001\u0000\u0000\u0000\u04cb"+
		"\u04ce\u0003Z-\u0000\u04cc\u04ce\u0005I\u0000\u0000\u04cd\u04cb\u0001"+
		"\u0000\u0000\u0000\u04cd\u04cc\u0001\u0000\u0000\u0000\u04ce\u04cf\u0001"+
		"\u0000\u0000\u0000\u04cf\u04d0\u0005S\u0000\u0000\u04d0\u04d1\u0003z="+
		"\u0000\u04d1\u00cb\u0001\u0000\u0000\u0000\u04d2\u04d3\u0003f3\u0000\u04d3"+
		"\u04d4\u0005M\u0000\u0000\u04d4\u04d9\u0003z=\u0000\u04d5\u04d6\u0005"+
		"R\u0000\u0000\u04d6\u04d8\u0003z=\u0000\u04d7\u04d5\u0001\u0000\u0000"+
		"\u0000\u04d8\u04db\u0001\u0000\u0000\u0000\u04d9\u04d7\u0001\u0000\u0000"+
		"\u0000\u04d9\u04da\u0001\u0000\u0000\u0000\u04da\u04dc\u0001\u0000\u0000"+
		"\u0000\u04db\u04d9\u0001\u0000\u0000\u0000\u04dc\u04dd\u0005N\u0000\u0000"+
		"\u04dd\u00cd\u0001\u0000\u0000\u0000\u04de\u04df\u0005:\u0000\u0000\u04df"+
		"\u04e0\u0005M\u0000\u0000\u04e0\u04e1\u0005M\u0000\u0000\u04e1\u04e6\u0003"+
		"z=\u0000\u04e2\u04e3\u0005R\u0000\u0000\u04e3\u04e5\u0003z=\u0000\u04e4"+
		"\u04e2\u0001\u0000\u0000\u0000\u04e5\u04e8\u0001\u0000\u0000\u0000\u04e6"+
		"\u04e4\u0001\u0000\u0000\u0000\u04e6\u04e7\u0001\u0000\u0000\u0000\u04e7"+
		"\u04e9\u0001\u0000\u0000\u0000\u04e8\u04e6\u0001\u0000\u0000\u0000\u04e9"+
		"\u04ea\u0005N\u0000\u0000\u04ea\u04eb\u0005R\u0000\u0000\u04eb\u04ec\u0003"+
		"z=\u0000\u04ec\u04ed\u0005N\u0000\u0000\u04ed\u00cf\u0001\u0000\u0000"+
		"\u0000\u04ee\u04ef\u00053\u0000\u0000\u04ef\u04f0\u0005M\u0000\u0000\u04f0"+
		"\u04f3\u0003z=\u0000\u04f1\u04f2\u0005R\u0000\u0000\u04f2\u04f4\u0003"+
		"z=\u0000\u04f3\u04f1\u0001\u0000\u0000\u0000\u04f4\u04f5\u0001\u0000\u0000"+
		"\u0000\u04f5\u04f3\u0001\u0000\u0000\u0000\u04f5\u04f6\u0001\u0000\u0000"+
		"\u0000\u04f6\u04f7\u0001\u0000\u0000\u0000\u04f7\u04f8\u0005N\u0000\u0000"+
		"\u04f8\u00d1\u0001\u0000\u0000\u0000\u04f9\u04fa\u0005\u0007\u0000\u0000"+
		"\u04fa\u04fb\u0003r9\u0000\u04fb\u04fc\u0005S\u0000\u0000\u04fc\u04fd"+
		"\u0003\u0096K\u0000\u04fd\u00d3\u0001\u0000\u0000\u0000\u04fe\u04ff\u0007"+
		"\u0002\u0000\u0000\u04ff\u00d5\u0001\u0000\u0000\u0000\u0092\u00d9\u00dd"+
		"\u00e2\u00ea\u00f5\u00f8\u0105\u010a\u0113\u0119\u0120\u0126\u012c\u0131"+
		"\u0145\u014b\u0150\u0157\u015a\u0160\u0167\u016d\u0172\u0177\u017d\u0182"+
		"\u018b\u0191\u0196\u019b\u01a3\u01a7\u01ae\u01b3\u01bb\u01be\u01c5\u01cb"+
		"\u01d1\u01d6\u01e0\u01e3\u01ed\u01fc\u0207\u020a\u0213\u021c\u0222\u0229"+
		"\u022d\u0231\u0238\u023c\u0242\u0248\u024c\u024f\u0254\u025a\u025e\u0261"+
		"\u0267\u026d\u0272\u0277\u027f\u0285\u028a\u028f\u0293\u0298\u029d\u02a4"+
		"\u02a8\u02af\u02b3\u02bb\u02c1\u02c5\u02c8\u02d0\u02d7\u02da\u02e5\u02ec"+
		"\u02f3\u02fa\u02fd\u0308\u030b\u0311\u0318\u031f\u0322\u0325\u032a\u0335"+
		"\u033b\u0341\u0346\u0351\u0357\u035c\u0361\u0370\u0375\u0382\u0387\u0396"+
		"\u039c\u03ac\u03b2\u03b9\u03be\u03c5\u03cd\u03d4\u03dc\u03e0\u03ed\u03f9"+
		"\u03fd\u0402\u040c\u0413\u0418\u042c\u0436\u043d\u0448\u045b\u0461\u0463"+
		"\u0473\u047a\u047c\u0481\u04a3\u04b6\u04c0\u04c7\u04cd\u04d9\u04e6\u04f5";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}