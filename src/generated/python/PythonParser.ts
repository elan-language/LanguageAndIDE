// Generated from src/grammars/python/Python.g4 by ANTLR 4.13.1

import * as antlr from "antlr4ng";
import { Token } from "antlr4ng";

import { PythonListener } from "./PythonListener.js";
import { PythonVisitor } from "./PythonVisitor.js";

// for running tests with parameters, TODO: discuss strategy for typed parameters in CI
// eslint-disable-next-line no-unused-vars
type int = number;


export class PythonParser extends antlr.Parser {
    public static readonly CLASS = 1;
    public static readonly ELIF = 2;
    public static readonly ELSE = 3;
    public static readonly FOR = 4;
    public static readonly IF = 5;
    public static readonly IN = 6;
    public static readonly LAMBDA = 7;
    public static readonly MAIN = 8;
    public static readonly RETURN = 9;
    public static readonly TRY = 10;
    public static readonly WHILE = 11;
    public static readonly IF_ = 12;
    public static readonly ABSTRACT = 13;
    public static readonly ASSERT = 14;
    public static readonly ASSIGN = 15;
    public static readonly BE = 16;
    public static readonly CALL = 17;
    public static readonly CATCH = 18;
    public static readonly CONSTANT = 19;
    public static readonly CONSTRUCTOR = 20;
    public static readonly COPY = 21;
    public static readonly DIV = 22;
    public static readonly END = 23;
    public static readonly EVALUATES = 24;
    public static readonly FROM = 25;
    public static readonly FUNCTION = 26;
    public static readonly INHERITS = 27;
    public static readonly LET = 28;
    public static readonly NEW = 29;
    public static readonly PROCEDURE = 30;
    public static readonly PROPERTY = 31;
    public static readonly RETURNS = 32;
    public static readonly SET = 33;
    public static readonly STEP = 34;
    public static readonly TEST = 35;
    public static readonly THEN = 36;
    public static readonly THROW = 37;
    public static readonly TO = 38;
    public static readonly VARIABLE = 39;
    public static readonly ASSERT_EQUAL = 40;
    public static readonly AS = 41;
    public static readonly DEF = 42;
    public static readonly EXCEPT = 43;
    public static readonly INIT = 44;
    public static readonly NONE = 45;
    public static readonly PASS = 46;
    public static readonly RAISE = 47;
    public static readonly ABC = 48;
    public static readonly ENUM = 49;
    public static readonly TESTCASE = 50;
    public static readonly TUPLE = 51;
    public static readonly INT_NAME = 52;
    public static readonly FLOAT_NAME = 53;
    public static readonly BOOL_NAME = 54;
    public static readonly STRING_NAME = 55;
    public static readonly LIST_NAME = 56;
    public static readonly DICT_NAME = 57;
    public static readonly FUNC_NAME = 58;
    public static readonly TRUE = 59;
    public static readonly FALSE = 60;
    public static readonly AND = 61;
    public static readonly OR = 62;
    public static readonly NOT = 63;
    public static readonly EQUAL = 64;
    public static readonly NOT_EQUAL = 65;
    public static readonly REF_EQUAL = 66;
    public static readonly REF_NOT_EQUAL = 67;
    public static readonly MOD = 68;
    public static readonly ARROW = 69;
    public static readonly POWER = 70;
    public static readonly BINARY_PREFIX = 71;
    public static readonly HEX_PREFIX = 72;
    public static readonly THIS_INSTANCE = 73;
    public static readonly SINGLE_EQUALS = 74;
    public static readonly OPEN_BRACE = 75;
    public static readonly CLOSE_BRACE = 76;
    public static readonly OPEN_SQ_BRACKET = 77;
    public static readonly CLOSE_SQ_BRACKET = 78;
    public static readonly OPEN_BRACKET = 79;
    public static readonly CLOSE_BRACKET = 80;
    public static readonly DOT = 81;
    public static readonly COMMA = 82;
    public static readonly COLON = 83;
    public static readonly PLUS = 84;
    public static readonly MINUS = 85;
    public static readonly MULT = 86;
    public static readonly DIVIDE = 87;
    public static readonly LT = 88;
    public static readonly GT = 89;
    public static readonly LE = 90;
    public static readonly GE = 91;
    public static readonly DOUBLE_QUOTES = 92;
    public static readonly WS = 93;
    public static readonly NL = 94;
    public static readonly NAME_STARTING_UNDERSCORE = 95;
    public static readonly NAME_STARTING_TEST_ = 96;
    public static readonly NAME_STARTING_LC = 97;
    public static readonly NAME_ALL_CAPS = 98;
    public static readonly NAME_STARTING_UC = 99;
    public static readonly LITERAL_BINARY = 100;
    public static readonly LITERAL_HEX = 101;
    public static readonly LITERAL_INTEGER = 102;
    public static readonly LITERAL_FLOAT = 103;
    public static readonly START_INTERPOLATED_STRING = 104;
    public static readonly LITERAL_STRING = 105;
    public static readonly WHITESPACES = 106;
    public static readonly TEXT = 107;
    public static readonly GHOSTED_LINE = 108;
    public static readonly GHOSTED_BLOCK_START = 109;
    public static readonly GHOSTED_BLOCK_END = 110;
    public static readonly END_MAIN = 111;
    public static readonly END_FUNCTION = 112;
    public static readonly END_TEST = 113;
    public static readonly END_PROCEDURE = 114;
    public static readonly END_ENUM = 115;
    public static readonly END_CLASS = 116;
    public static readonly END_IF = 117;
    public static readonly END_WHILE = 118;
    public static readonly END_FOR = 119;
    public static readonly END_TRY = 120;
    public static readonly END_CONSTRUCTOR = 121;
    public static readonly END_FUNCTION_METHOD = 122;
    public static readonly END_PROCEDURE_METHOD = 123;
    public static readonly ASSIGNMENT_ANNOTATION = 124;
    public static readonly VARIABLE_DEFINITION_ANNOTATION = 125;
    public static readonly PRIVATE_ANNOTATION = 126;
    public static readonly ABSTRACT_METHOD = 127;
    public static readonly COMMENT = 128;
    public static readonly Grapheme = 129;
    public static readonly EscapedLeftBrace = 130;
    public static readonly EscapedDoubleQuotes = 131;
    public static readonly RULE_file = 0;
    public static readonly RULE_pasteableGlobals = 1;
    public static readonly RULE_global = 2;
    public static readonly RULE_main = 3;
    public static readonly RULE_mainCall = 4;
    public static readonly RULE_function = 5;
    public static readonly RULE_test = 6;
    public static readonly RULE_testStatement = 7;
    public static readonly RULE_procedure = 8;
    public static readonly RULE_constant = 9;
    public static readonly RULE_enum = 10;
    public static readonly RULE_concreteClass = 11;
    public static readonly RULE_concreteClassMember = 12;
    public static readonly RULE_abstractClass = 13;
    public static readonly RULE_abstractClassMember = 14;
    public static readonly RULE_comment = 15;
    public static readonly RULE_commentText = 16;
    public static readonly RULE_pasteableStatements = 17;
    public static readonly RULE_selectableStatement = 18;
    public static readonly RULE_ordinaryStatement = 19;
    public static readonly RULE_variableDefinition = 20;
    public static readonly RULE_assignment = 21;
    public static readonly RULE_ifStatement = 22;
    public static readonly RULE_thenClause = 23;
    public static readonly RULE_elseIfClause = 24;
    public static readonly RULE_elseClause = 25;
    public static readonly RULE_whileLoop = 26;
    public static readonly RULE_forLoop = 27;
    public static readonly RULE_procedureCall = 28;
    public static readonly RULE_tryStatement = 29;
    public static readonly RULE_tryClause = 30;
    public static readonly RULE_catchClause = 31;
    public static readonly RULE_throwStatement = 32;
    public static readonly RULE_errorMessage = 33;
    public static readonly RULE_assert = 34;
    public static readonly RULE_returnStatement = 35;
    public static readonly RULE_pasteableMembers = 36;
    public static readonly RULE_selectableMember = 37;
    public static readonly RULE_constructorMember = 38;
    public static readonly RULE_property = 39;
    public static readonly RULE_functionMethod = 40;
    public static readonly RULE_procedureMethod = 41;
    public static readonly RULE_abstractFunction = 42;
    public static readonly RULE_abstractProcedure = 43;
    public static readonly RULE_standardName = 44;
    public static readonly RULE_identifierDef = 45;
    public static readonly RULE_identifierUse = 46;
    public static readonly RULE_assignable = 47;
    public static readonly RULE_methodName = 48;
    public static readonly RULE_testName = 49;
    public static readonly RULE_testClassName = 50;
    public static readonly RULE_typeName = 51;
    public static readonly RULE_constantValue = 52;
    public static readonly RULE_argList = 53;
    public static readonly RULE_argument = 54;
    public static readonly RULE_paramList = 55;
    public static readonly RULE_memberParamList = 56;
    public static readonly RULE_identifierList = 57;
    public static readonly RULE_expressionList = 58;
    public static readonly RULE_enumMemberDef = 59;
    public static readonly RULE_enumMemberName = 60;
    public static readonly RULE_type = 61;
    public static readonly RULE_assertActual = 62;
    public static readonly RULE_assertExpected = 63;
    public static readonly RULE_litValue = 64;
    public static readonly RULE_litBoolean = 65;
    public static readonly RULE_litInt = 66;
    public static readonly RULE_litFloat = 67;
    public static readonly RULE_litString = 68;
    public static readonly RULE_interpolatedString = 69;
    public static readonly RULE_segment = 70;
    public static readonly RULE_interpolatedStringText = 71;
    public static readonly RULE_interpolatedStringExpression = 72;
    public static readonly RULE_enumMemberUse = 73;
    public static readonly RULE_index = 74;
    public static readonly RULE_expression = 75;
    public static readonly RULE_opPOWER = 76;
    public static readonly RULE_opMULT = 77;
    public static readonly RULE_opDIVIDE = 78;
    public static readonly RULE_opPLUS = 79;
    public static readonly RULE_opMINUS = 80;
    public static readonly RULE_opEQUAL = 81;
    public static readonly RULE_opNOT_EQUAL = 82;
    public static readonly RULE_opGT = 83;
    public static readonly RULE_opLT = 84;
    public static readonly RULE_opGE = 85;
    public static readonly RULE_opLE = 86;
    public static readonly RULE_binaryOperator = 87;
    public static readonly RULE_term = 88;
    public static readonly RULE_chainable = 89;
    public static readonly RULE_thisInstance = 90;
    public static readonly RULE_bracketedExpression = 91;
    public static readonly RULE_unaryExpression = 92;
    public static readonly RULE_negateNumeric = 93;
    public static readonly RULE_negateLogical = 94;
    public static readonly RULE_binaryExpression = 95;
    public static readonly RULE_list = 96;
    public static readonly RULE_tuple = 97;
    public static readonly RULE_dictionary = 98;
    public static readonly RULE_kvpList = 99;
    public static readonly RULE_kvp = 100;
    public static readonly RULE_methodCall = 101;
    public static readonly RULE_newInstance = 102;
    public static readonly RULE_paramDef = 103;
    public static readonly RULE_typeGeneric = 104;
    public static readonly RULE_typeFunc = 105;
    public static readonly RULE_typeTuple = 106;
    public static readonly RULE_lambda = 107;
    public static readonly RULE_keyWords = 108;

    public static readonly literalNames = [
        null, "'class'", "'elif'", "'else'", "'for'", "'if'", "'in'", "'lambda'", 
        "'main'", "'return'", "'try'", "'while'", "'if_'", "'abstract'", 
        "'assert'", "'assign'", "'be'", "'call'", "'catch'", "'constant'", 
        "'constructor'", "'copy'", "'div'", "'end'", "'evaluates'", "'from'", 
        "'function'", "'inherits'", "'let'", "'new'", "'procedure'", "'property'", 
        "'returns'", "'set'", "'step'", "'test'", "'then'", "'throw'", "'to'", 
        "'variable'", "'assertEqual'", "'as'", "'def'", "'except'", "'__init__'", 
        "'None'", "'pass'", "'raise'", "'ABC'", "'Enum'", "'unittest.TestCase'", 
        "'tuple'", "'int'", "'float'", "'bool'", "'str'", "'list'", "'dict'", 
        "'Callable'", "'True'", "'False'", "'and'", "'or'", "'not'", "'=='", 
        "'!='", "'is'", "'not is'", "'%'", "'->'", "'**'", "'0b'", "'0x'", 
        "'self'", "'='", "'{'", null, "'['", "']'", "'('", "')'", "'.'", 
        "','", "':'", "'+'", "'-'", "'*'", "'/'", "'<'", "'>'", "'<='", 
        "'>='", null, null, null, null, null, null, null, null, null, null, 
        null, null, "'f\"'", null, null, null, "'#[ghosted] '", "''''[ghosted] '", 
        null, "'# end main'", "'# end function'", "'# end test'", "'# end procedure'", 
        "'# end enum'", "'# end class'", "'# end if'", "'# end while'", 
        "'# end for'", "'# end try'", "'# end constructor'", "'# end function method'", 
        "'# end procedure method'", "'# assignment'", "'# variable definition'", 
        "'# private'", "'@abstractmethod'", null, null, "'\\{'", "'\\\"'"
    ];

    public static readonly symbolicNames = [
        null, "CLASS", "ELIF", "ELSE", "FOR", "IF", "IN", "LAMBDA", "MAIN", 
        "RETURN", "TRY", "WHILE", "IF_", "ABSTRACT", "ASSERT", "ASSIGN", 
        "BE", "CALL", "CATCH", "CONSTANT", "CONSTRUCTOR", "COPY", "DIV", 
        "END", "EVALUATES", "FROM", "FUNCTION", "INHERITS", "LET", "NEW", 
        "PROCEDURE", "PROPERTY", "RETURNS", "SET", "STEP", "TEST", "THEN", 
        "THROW", "TO", "VARIABLE", "ASSERT_EQUAL", "AS", "DEF", "EXCEPT", 
        "INIT", "NONE", "PASS", "RAISE", "ABC", "ENUM", "TESTCASE", "TUPLE", 
        "INT_NAME", "FLOAT_NAME", "BOOL_NAME", "STRING_NAME", "LIST_NAME", 
        "DICT_NAME", "FUNC_NAME", "TRUE", "FALSE", "AND", "OR", "NOT", "EQUAL", 
        "NOT_EQUAL", "REF_EQUAL", "REF_NOT_EQUAL", "MOD", "ARROW", "POWER", 
        "BINARY_PREFIX", "HEX_PREFIX", "THIS_INSTANCE", "SINGLE_EQUALS", 
        "OPEN_BRACE", "CLOSE_BRACE", "OPEN_SQ_BRACKET", "CLOSE_SQ_BRACKET", 
        "OPEN_BRACKET", "CLOSE_BRACKET", "DOT", "COMMA", "COLON", "PLUS", 
        "MINUS", "MULT", "DIVIDE", "LT", "GT", "LE", "GE", "DOUBLE_QUOTES", 
        "WS", "NL", "NAME_STARTING_UNDERSCORE", "NAME_STARTING_TEST_", "NAME_STARTING_LC", 
        "NAME_ALL_CAPS", "NAME_STARTING_UC", "LITERAL_BINARY", "LITERAL_HEX", 
        "LITERAL_INTEGER", "LITERAL_FLOAT", "START_INTERPOLATED_STRING", 
        "LITERAL_STRING", "WHITESPACES", "TEXT", "GHOSTED_LINE", "GHOSTED_BLOCK_START", 
        "GHOSTED_BLOCK_END", "END_MAIN", "END_FUNCTION", "END_TEST", "END_PROCEDURE", 
        "END_ENUM", "END_CLASS", "END_IF", "END_WHILE", "END_FOR", "END_TRY", 
        "END_CONSTRUCTOR", "END_FUNCTION_METHOD", "END_PROCEDURE_METHOD", 
        "ASSIGNMENT_ANNOTATION", "VARIABLE_DEFINITION_ANNOTATION", "PRIVATE_ANNOTATION", 
        "ABSTRACT_METHOD", "COMMENT", "Grapheme", "EscapedLeftBrace", "EscapedDoubleQuotes"
    ];
    public static readonly ruleNames = [
        "file", "pasteableGlobals", "global", "main", "mainCall", "function", 
        "test", "testStatement", "procedure", "constant", "enum", "concreteClass", 
        "concreteClassMember", "abstractClass", "abstractClassMember", "comment", 
        "commentText", "pasteableStatements", "selectableStatement", "ordinaryStatement", 
        "variableDefinition", "assignment", "ifStatement", "thenClause", 
        "elseIfClause", "elseClause", "whileLoop", "forLoop", "procedureCall", 
        "tryStatement", "tryClause", "catchClause", "throwStatement", "errorMessage", 
        "assert", "returnStatement", "pasteableMembers", "selectableMember", 
        "constructorMember", "property", "functionMethod", "procedureMethod", 
        "abstractFunction", "abstractProcedure", "standardName", "identifierDef", 
        "identifierUse", "assignable", "methodName", "testName", "testClassName", 
        "typeName", "constantValue", "argList", "argument", "paramList", 
        "memberParamList", "identifierList", "expressionList", "enumMemberDef", 
        "enumMemberName", "type", "assertActual", "assertExpected", "litValue", 
        "litBoolean", "litInt", "litFloat", "litString", "interpolatedString", 
        "segment", "interpolatedStringText", "interpolatedStringExpression", 
        "enumMemberUse", "index", "expression", "opPOWER", "opMULT", "opDIVIDE", 
        "opPLUS", "opMINUS", "opEQUAL", "opNOT_EQUAL", "opGT", "opLT", "opGE", 
        "opLE", "binaryOperator", "term", "chainable", "thisInstance", "bracketedExpression", 
        "unaryExpression", "negateNumeric", "negateLogical", "binaryExpression", 
        "list", "tuple", "dictionary", "kvpList", "kvp", "methodCall", "newInstance", 
        "paramDef", "typeGeneric", "typeFunc", "typeTuple", "lambda", "keyWords",
    ];

    public get grammarFileName(): string { return "Python.g4"; }
    public get literalNames(): (string | null)[] { return PythonParser.literalNames; }
    public get symbolicNames(): (string | null)[] { return PythonParser.symbolicNames; }
    public get ruleNames(): string[] { return PythonParser.ruleNames; }
    public get serializedATN(): number[] { return PythonParser._serializedATN; }

    protected createFailedPredicateException(predicate?: string, message?: string): antlr.FailedPredicateException {
        return new antlr.FailedPredicateException(this, predicate, message);
    }

    public constructor(input: antlr.TokenStream) {
        super(input);
        this.interpreter = new antlr.ParserATNSimulator(this, PythonParser._ATN, PythonParser.decisionsToDFA, new antlr.PredictionContextCache());
    }
    public file(): FileContext {
        let localContext = new FileContext(this.context, this.state);
        this.enterRule(localContext, 0, PythonParser.RULE_file);
        let _la: number;
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 221;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            while (_la === 1 || _la === 42 || ((((_la - 95)) & ~0x1F) === 0 && ((1 << (_la - 95)) & 24581) !== 0) || _la === 128) {
                {
                {
                this.state = 218;
                this.global();
                }
                }
                this.state = 223;
                this.errorHandler.sync(this);
                _la = this.tokenStream.LA(1);
            }
            this.state = 225;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 8) {
                {
                this.state = 224;
                this.mainCall();
                }
            }

            this.state = 230;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            while (_la === 94) {
                {
                {
                this.state = 227;
                this.match(PythonParser.NL);
                }
                }
                this.state = 232;
                this.errorHandler.sync(this);
                _la = this.tokenStream.LA(1);
            }
            this.state = 233;
            this.match(PythonParser.EOF);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public pasteableGlobals(): PasteableGlobalsContext {
        let localContext = new PasteableGlobalsContext(this.context, this.state);
        this.enterRule(localContext, 2, PythonParser.RULE_pasteableGlobals);
        let _la: number;
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 236;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            do {
                {
                {
                this.state = 235;
                this.global();
                }
                }
                this.state = 238;
                this.errorHandler.sync(this);
                _la = this.tokenStream.LA(1);
            } while (_la === 1 || _la === 42 || ((((_la - 95)) & ~0x1F) === 0 && ((1 << (_la - 95)) & 24581) !== 0) || _la === 128);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public global(): GlobalContext {
        let localContext = new GlobalContext(this.context, this.state);
        this.enterRule(localContext, 4, PythonParser.RULE_global);
        try {
            this.state = 249;
            this.errorHandler.sync(this);
            switch (this.interpreter.adaptivePredict(this.tokenStream, 4, this.context) ) {
            case 1:
                this.enterOuterAlt(localContext, 1);
                {
                this.state = 240;
                this.main();
                }
                break;
            case 2:
                this.enterOuterAlt(localContext, 2);
                {
                this.state = 241;
                this.function_();
                }
                break;
            case 3:
                this.enterOuterAlt(localContext, 3);
                {
                this.state = 242;
                this.test();
                }
                break;
            case 4:
                this.enterOuterAlt(localContext, 4);
                {
                this.state = 243;
                this.procedure();
                }
                break;
            case 5:
                this.enterOuterAlt(localContext, 5);
                {
                this.state = 244;
                this.constant();
                }
                break;
            case 6:
                this.enterOuterAlt(localContext, 6);
                {
                this.state = 245;
                this.enum_();
                }
                break;
            case 7:
                this.enterOuterAlt(localContext, 7);
                {
                this.state = 246;
                this.concreteClass();
                }
                break;
            case 8:
                this.enterOuterAlt(localContext, 8);
                {
                this.state = 247;
                this.abstractClass();
                }
                break;
            case 9:
                this.enterOuterAlt(localContext, 9);
                {
                this.state = 248;
                this.comment();
                }
                break;
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public main(): MainContext {
        let localContext = new MainContext(this.context, this.state);
        this.enterRule(localContext, 6, PythonParser.RULE_main);
        let _la: number;
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 252;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 109) {
                {
                this.state = 251;
                this.match(PythonParser.GHOSTED_BLOCK_START);
                }
            }

            this.state = 254;
            this.match(PythonParser.DEF);
            this.state = 255;
            this.match(PythonParser.MAIN);
            this.state = 256;
            this.match(PythonParser.OPEN_BRACKET);
            this.state = 257;
            this.match(PythonParser.CLOSE_BRACKET);
            this.state = 258;
            this.match(PythonParser.ARROW);
            this.state = 259;
            this.match(PythonParser.NONE);
            this.state = 260;
            this.match(PythonParser.COLON);
            this.state = 261;
            this.match(PythonParser.NL);
            this.state = 265;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            while ((((_la) & ~0x1F) === 0 && ((1 << _la) & 3120) !== 0) || ((((_la - 47)) & ~0x1F) === 0 && ((1 << (_la - 47)) & 1409365985) !== 0) || ((((_la - 79)) & ~0x1F) === 0 && ((1 << (_la - 79)) & 1744109633) !== 0) || _la === 128) {
                {
                {
                this.state = 262;
                this.ordinaryStatement();
                }
                }
                this.state = 267;
                this.errorHandler.sync(this);
                _la = this.tokenStream.LA(1);
            }
            this.state = 268;
            this.match(PythonParser.END_MAIN);
            this.state = 270;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 110) {
                {
                this.state = 269;
                this.match(PythonParser.GHOSTED_BLOCK_END);
                }
            }

            this.state = 272;
            this.match(PythonParser.NL);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public mainCall(): MainCallContext {
        let localContext = new MainCallContext(this.context, this.state);
        this.enterRule(localContext, 8, PythonParser.RULE_mainCall);
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 274;
            this.match(PythonParser.MAIN);
            this.state = 275;
            this.match(PythonParser.OPEN_BRACKET);
            this.state = 276;
            this.match(PythonParser.CLOSE_BRACKET);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public function_(): FunctionContext {
        let localContext = new FunctionContext(this.context, this.state);
        this.enterRule(localContext, 10, PythonParser.RULE_function);
        let _la: number;
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 279;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 109) {
                {
                this.state = 278;
                this.match(PythonParser.GHOSTED_BLOCK_START);
                }
            }

            this.state = 281;
            this.match(PythonParser.DEF);
            this.state = 282;
            this.methodName();
            this.state = 283;
            this.match(PythonParser.OPEN_BRACKET);
            this.state = 285;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (((((_la - 73)) & ~0x1F) === 0 && ((1 << (_la - 73)) & 20971521) !== 0)) {
                {
                this.state = 284;
                this.paramList();
                }
            }

            this.state = 287;
            this.match(PythonParser.CLOSE_BRACKET);
            this.state = 288;
            this.match(PythonParser.ARROW);
            this.state = 289;
            this.type_();
            this.state = 290;
            this.match(PythonParser.COLON);
            this.state = 292;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 128) {
                {
                this.state = 291;
                this.commentText();
                }
            }

            this.state = 294;
            this.match(PythonParser.NL);
            this.state = 298;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            while ((((_la) & ~0x1F) === 0 && ((1 << _la) & 3120) !== 0) || ((((_la - 47)) & ~0x1F) === 0 && ((1 << (_la - 47)) & 1409365985) !== 0) || ((((_la - 79)) & ~0x1F) === 0 && ((1 << (_la - 79)) & 1744109633) !== 0) || _la === 128) {
                {
                {
                this.state = 295;
                this.ordinaryStatement();
                }
                }
                this.state = 300;
                this.errorHandler.sync(this);
                _la = this.tokenStream.LA(1);
            }
            this.state = 301;
            this.returnStatement();
            this.state = 302;
            this.match(PythonParser.END_FUNCTION);
            this.state = 304;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 110) {
                {
                this.state = 303;
                this.match(PythonParser.GHOSTED_BLOCK_END);
                }
            }

            this.state = 306;
            this.match(PythonParser.NL);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public test(): TestContext {
        let localContext = new TestContext(this.context, this.state);
        this.enterRule(localContext, 12, PythonParser.RULE_test);
        let _la: number;
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 309;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 109) {
                {
                this.state = 308;
                this.match(PythonParser.GHOSTED_BLOCK_START);
                }
            }

            this.state = 311;
            this.match(PythonParser.CLASS);
            this.state = 312;
            this.testClassName();
            this.state = 313;
            this.match(PythonParser.OPEN_BRACKET);
            this.state = 314;
            this.match(PythonParser.TESTCASE);
            this.state = 315;
            this.match(PythonParser.CLOSE_BRACKET);
            this.state = 316;
            this.match(PythonParser.COLON);
            this.state = 317;
            this.match(PythonParser.NL);
            this.state = 318;
            this.match(PythonParser.DEF);
            this.state = 319;
            this.testName();
            this.state = 320;
            this.match(PythonParser.OPEN_BRACKET);
            this.state = 321;
            this.match(PythonParser.THIS_INSTANCE);
            this.state = 322;
            this.match(PythonParser.COLON);
            this.state = 323;
            this.testClassName();
            this.state = 324;
            this.match(PythonParser.CLOSE_BRACKET);
            this.state = 325;
            this.match(PythonParser.ARROW);
            this.state = 326;
            this.match(PythonParser.NONE);
            this.state = 327;
            this.match(PythonParser.COLON);
            this.state = 329;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 128) {
                {
                this.state = 328;
                this.commentText();
                }
            }

            this.state = 331;
            this.match(PythonParser.NL);
            this.state = 335;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            while (((((_la - 73)) & ~0x1F) === 0 && ((1 << (_la - 73)) & 20971521) !== 0) || _la === 108 || _la === 128) {
                {
                {
                this.state = 332;
                this.testStatement();
                }
                }
                this.state = 337;
                this.errorHandler.sync(this);
                _la = this.tokenStream.LA(1);
            }
            this.state = 338;
            this.match(PythonParser.END_TEST);
            this.state = 340;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 110) {
                {
                this.state = 339;
                this.match(PythonParser.GHOSTED_BLOCK_END);
                }
            }

            this.state = 342;
            this.match(PythonParser.NL);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public testStatement(): TestStatementContext {
        let localContext = new TestStatementContext(this.context, this.state);
        this.enterRule(localContext, 14, PythonParser.RULE_testStatement);
        try {
            this.state = 347;
            this.errorHandler.sync(this);
            switch (this.interpreter.adaptivePredict(this.tokenStream, 17, this.context) ) {
            case 1:
                this.enterOuterAlt(localContext, 1);
                {
                this.state = 344;
                this.assert();
                }
                break;
            case 2:
                this.enterOuterAlt(localContext, 2);
                {
                this.state = 345;
                this.variableDefinition();
                }
                break;
            case 3:
                this.enterOuterAlt(localContext, 3);
                {
                this.state = 346;
                this.comment();
                }
                break;
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public procedure(): ProcedureContext {
        let localContext = new ProcedureContext(this.context, this.state);
        this.enterRule(localContext, 16, PythonParser.RULE_procedure);
        let _la: number;
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 350;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 109) {
                {
                this.state = 349;
                this.match(PythonParser.GHOSTED_BLOCK_START);
                }
            }

            this.state = 352;
            this.match(PythonParser.DEF);
            this.state = 353;
            this.methodName();
            this.state = 354;
            this.match(PythonParser.OPEN_BRACKET);
            this.state = 356;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (((((_la - 73)) & ~0x1F) === 0 && ((1 << (_la - 73)) & 20971521) !== 0)) {
                {
                this.state = 355;
                this.paramList();
                }
            }

            this.state = 358;
            this.match(PythonParser.CLOSE_BRACKET);
            this.state = 359;
            this.match(PythonParser.ARROW);
            this.state = 360;
            this.match(PythonParser.NONE);
            this.state = 361;
            this.match(PythonParser.COLON);
            this.state = 363;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 128) {
                {
                this.state = 362;
                this.commentText();
                }
            }

            this.state = 365;
            this.match(PythonParser.NL);
            this.state = 369;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            while ((((_la) & ~0x1F) === 0 && ((1 << _la) & 3120) !== 0) || ((((_la - 47)) & ~0x1F) === 0 && ((1 << (_la - 47)) & 1409365985) !== 0) || ((((_la - 79)) & ~0x1F) === 0 && ((1 << (_la - 79)) & 1744109633) !== 0) || _la === 128) {
                {
                {
                this.state = 366;
                this.ordinaryStatement();
                }
                }
                this.state = 371;
                this.errorHandler.sync(this);
                _la = this.tokenStream.LA(1);
            }
            this.state = 372;
            this.match(PythonParser.END_PROCEDURE);
            this.state = 374;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 110) {
                {
                this.state = 373;
                this.match(PythonParser.GHOSTED_BLOCK_END);
                }
            }

            this.state = 376;
            this.match(PythonParser.NL);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public constant(): ConstantContext {
        let localContext = new ConstantContext(this.context, this.state);
        this.enterRule(localContext, 18, PythonParser.RULE_constant);
        let _la: number;
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 379;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 108) {
                {
                this.state = 378;
                this.match(PythonParser.GHOSTED_LINE);
                }
            }

            this.state = 381;
            this.identifierDef();
            this.state = 382;
            this.match(PythonParser.SINGLE_EQUALS);
            this.state = 383;
            this.constantValue();
            this.state = 385;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 128) {
                {
                this.state = 384;
                this.commentText();
                }
            }

            this.state = 387;
            this.match(PythonParser.NL);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public enum_(): EnumContext {
        let localContext = new EnumContext(this.context, this.state);
        this.enterRule(localContext, 20, PythonParser.RULE_enum);
        let _la: number;
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 390;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 109) {
                {
                this.state = 389;
                this.match(PythonParser.GHOSTED_BLOCK_START);
                }
            }

            this.state = 392;
            this.match(PythonParser.CLASS);
            this.state = 393;
            this.typeName();
            this.state = 394;
            this.match(PythonParser.OPEN_BRACKET);
            this.state = 395;
            this.match(PythonParser.ENUM);
            this.state = 396;
            this.match(PythonParser.CLOSE_BRACKET);
            this.state = 397;
            this.match(PythonParser.COLON);
            this.state = 399;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 128) {
                {
                this.state = 398;
                this.commentText();
                }
            }

            this.state = 401;
            this.match(PythonParser.NL);
            this.state = 405;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            while (((((_la - 97)) & ~0x1F) === 0 && ((1 << (_la - 97)) & 2051) !== 0)) {
                {
                {
                this.state = 402;
                this.enumMemberDef();
                }
                }
                this.state = 407;
                this.errorHandler.sync(this);
                _la = this.tokenStream.LA(1);
            }
            this.state = 408;
            this.match(PythonParser.END_ENUM);
            this.state = 410;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 110) {
                {
                this.state = 409;
                this.match(PythonParser.GHOSTED_BLOCK_END);
                }
            }

            this.state = 412;
            this.match(PythonParser.NL);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public concreteClass(): ConcreteClassContext {
        let localContext = new ConcreteClassContext(this.context, this.state);
        this.enterRule(localContext, 22, PythonParser.RULE_concreteClass);
        let _la: number;
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 415;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 109) {
                {
                this.state = 414;
                this.match(PythonParser.GHOSTED_BLOCK_START);
                }
            }

            this.state = 417;
            this.match(PythonParser.CLASS);
            this.state = 418;
            localContext._classTypeName = this.typeName();
            this.state = 423;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 79) {
                {
                this.state = 419;
                this.match(PythonParser.OPEN_BRACKET);
                this.state = 420;
                localContext._inheritsTypeName = this.typeName();
                this.state = 421;
                this.match(PythonParser.CLOSE_BRACKET);
                }
            }

            this.state = 425;
            this.match(PythonParser.COLON);
            this.state = 427;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 128) {
                {
                this.state = 426;
                this.commentText();
                }
            }

            this.state = 429;
            this.match(PythonParser.NL);
            this.state = 430;
            this.constructorMember();
            this.state = 434;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            while (_la === 42 || ((((_la - 95)) & ~0x1F) === 0 && ((1 << (_la - 95)) & 24581) !== 0) || _la === 128) {
                {
                {
                this.state = 431;
                this.concreteClassMember();
                }
                }
                this.state = 436;
                this.errorHandler.sync(this);
                _la = this.tokenStream.LA(1);
            }
            this.state = 437;
            this.match(PythonParser.END_CLASS);
            this.state = 439;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 110) {
                {
                this.state = 438;
                this.match(PythonParser.GHOSTED_BLOCK_END);
                }
            }

            this.state = 441;
            this.match(PythonParser.NL);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public concreteClassMember(): ConcreteClassMemberContext {
        let localContext = new ConcreteClassMemberContext(this.context, this.state);
        this.enterRule(localContext, 24, PythonParser.RULE_concreteClassMember);
        try {
            this.state = 447;
            this.errorHandler.sync(this);
            switch (this.interpreter.adaptivePredict(this.tokenStream, 34, this.context) ) {
            case 1:
                this.enterOuterAlt(localContext, 1);
                {
                this.state = 443;
                this.property();
                }
                break;
            case 2:
                this.enterOuterAlt(localContext, 2);
                {
                this.state = 444;
                this.functionMethod();
                }
                break;
            case 3:
                this.enterOuterAlt(localContext, 3);
                {
                this.state = 445;
                this.procedureMethod();
                }
                break;
            case 4:
                this.enterOuterAlt(localContext, 4);
                {
                this.state = 446;
                this.comment();
                }
                break;
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public abstractClass(): AbstractClassContext {
        let localContext = new AbstractClassContext(this.context, this.state);
        this.enterRule(localContext, 26, PythonParser.RULE_abstractClass);
        let _la: number;
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 450;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 109) {
                {
                this.state = 449;
                this.match(PythonParser.GHOSTED_BLOCK_START);
                }
            }

            this.state = 452;
            this.match(PythonParser.CLASS);
            this.state = 453;
            localContext._classTypeName = this.typeName();
            {
            this.state = 454;
            this.match(PythonParser.OPEN_BRACKET);
            this.state = 457;
            this.errorHandler.sync(this);
            switch (this.tokenStream.LA(1)) {
            case PythonParser.INT_NAME:
            case PythonParser.FLOAT_NAME:
            case PythonParser.BOOL_NAME:
            case PythonParser.STRING_NAME:
            case PythonParser.LIST_NAME:
            case PythonParser.DICT_NAME:
            case PythonParser.NAME_STARTING_UC:
                {
                this.state = 455;
                localContext._inheritsTypeName = this.typeName();
                }
                break;
            case PythonParser.ABC:
                {
                this.state = 456;
                this.match(PythonParser.ABC);
                }
                break;
            default:
                throw new antlr.NoViableAltException(this);
            }
            this.state = 459;
            this.match(PythonParser.CLOSE_BRACKET);
            }
            this.state = 461;
            this.match(PythonParser.COLON);
            this.state = 463;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 128) {
                {
                this.state = 462;
                this.commentText();
                }
            }

            this.state = 465;
            this.match(PythonParser.NL);
            this.state = 469;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            while (_la === 42 || ((((_la - 95)) & ~0x1F) === 0 && ((1 << (_la - 95)) & 24581) !== 0) || _la === 127 || _la === 128) {
                {
                {
                this.state = 466;
                this.abstractClassMember();
                }
                }
                this.state = 471;
                this.errorHandler.sync(this);
                _la = this.tokenStream.LA(1);
            }
            this.state = 472;
            this.match(PythonParser.END_CLASS);
            this.state = 474;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 110) {
                {
                this.state = 473;
                this.match(PythonParser.GHOSTED_BLOCK_END);
                }
            }

            this.state = 476;
            this.match(PythonParser.NL);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public abstractClassMember(): AbstractClassMemberContext {
        let localContext = new AbstractClassMemberContext(this.context, this.state);
        this.enterRule(localContext, 28, PythonParser.RULE_abstractClassMember);
        try {
            this.state = 484;
            this.errorHandler.sync(this);
            switch (this.interpreter.adaptivePredict(this.tokenStream, 40, this.context) ) {
            case 1:
                this.enterOuterAlt(localContext, 1);
                {
                this.state = 478;
                this.property();
                }
                break;
            case 2:
                this.enterOuterAlt(localContext, 2);
                {
                this.state = 479;
                this.functionMethod();
                }
                break;
            case 3:
                this.enterOuterAlt(localContext, 3);
                {
                this.state = 480;
                this.procedureMethod();
                }
                break;
            case 4:
                this.enterOuterAlt(localContext, 4);
                {
                this.state = 481;
                this.abstractFunction();
                }
                break;
            case 5:
                this.enterOuterAlt(localContext, 5);
                {
                this.state = 482;
                this.abstractProcedure();
                }
                break;
            case 6:
                this.enterOuterAlt(localContext, 6);
                {
                this.state = 483;
                this.comment();
                }
                break;
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public comment(): CommentContext {
        let localContext = new CommentContext(this.context, this.state);
        this.enterRule(localContext, 30, PythonParser.RULE_comment);
        let _la: number;
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 487;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 108) {
                {
                this.state = 486;
                this.match(PythonParser.GHOSTED_LINE);
                }
            }

            this.state = 489;
            this.commentText();
            this.state = 490;
            this.match(PythonParser.NL);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public commentText(): CommentTextContext {
        let localContext = new CommentTextContext(this.context, this.state);
        this.enterRule(localContext, 32, PythonParser.RULE_commentText);
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 492;
            this.match(PythonParser.COMMENT);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public pasteableStatements(): PasteableStatementsContext {
        let localContext = new PasteableStatementsContext(this.context, this.state);
        this.enterRule(localContext, 34, PythonParser.RULE_pasteableStatements);
        let _la: number;
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 495;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            do {
                {
                {
                this.state = 494;
                this.selectableStatement();
                }
                }
                this.state = 497;
                this.errorHandler.sync(this);
                _la = this.tokenStream.LA(1);
            } while ((((_la) & ~0x1F) === 0 && ((1 << _la) & 3132) !== 0) || ((((_la - 43)) & ~0x1F) === 0 && ((1 << (_la - 43)) & 1075019281) !== 0) || ((((_la - 75)) & ~0x1F) === 0 && ((1 << (_la - 75)) & 2135950357) !== 0) || ((((_la - 108)) & ~0x1F) === 0 && ((1 << (_la - 108)) & 1048579) !== 0));
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public selectableStatement(): SelectableStatementContext {
        let localContext = new SelectableStatementContext(this.context, this.state);
        this.enterRule(localContext, 36, PythonParser.RULE_selectableStatement);
        try {
            this.state = 512;
            this.errorHandler.sync(this);
            switch (this.interpreter.adaptivePredict(this.tokenStream, 43, this.context) ) {
            case 1:
                this.enterOuterAlt(localContext, 1);
                {
                this.state = 499;
                this.variableDefinition();
                }
                break;
            case 2:
                this.enterOuterAlt(localContext, 2);
                {
                this.state = 500;
                this.assert();
                }
                break;
            case 3:
                this.enterOuterAlt(localContext, 3);
                {
                this.state = 501;
                this.assignment();
                }
                break;
            case 4:
                this.enterOuterAlt(localContext, 4);
                {
                this.state = 502;
                this.ifStatement();
                }
                break;
            case 5:
                this.enterOuterAlt(localContext, 5);
                {
                this.state = 503;
                this.elseIfClause();
                }
                break;
            case 6:
                this.enterOuterAlt(localContext, 6);
                {
                this.state = 504;
                this.elseClause();
                }
                break;
            case 7:
                this.enterOuterAlt(localContext, 7);
                {
                this.state = 505;
                this.whileLoop();
                }
                break;
            case 8:
                this.enterOuterAlt(localContext, 8);
                {
                this.state = 506;
                this.forLoop();
                }
                break;
            case 9:
                this.enterOuterAlt(localContext, 9);
                {
                this.state = 507;
                this.procedureCall();
                }
                break;
            case 10:
                this.enterOuterAlt(localContext, 10);
                {
                this.state = 508;
                this.tryStatement();
                }
                break;
            case 11:
                this.enterOuterAlt(localContext, 11);
                {
                this.state = 509;
                this.catchClause();
                }
                break;
            case 12:
                this.enterOuterAlt(localContext, 12);
                {
                this.state = 510;
                this.throwStatement();
                }
                break;
            case 13:
                this.enterOuterAlt(localContext, 13);
                {
                this.state = 511;
                this.comment();
                }
                break;
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public ordinaryStatement(): OrdinaryStatementContext {
        let localContext = new OrdinaryStatementContext(this.context, this.state);
        this.enterRule(localContext, 38, PythonParser.RULE_ordinaryStatement);
        try {
            this.state = 523;
            this.errorHandler.sync(this);
            switch (this.interpreter.adaptivePredict(this.tokenStream, 44, this.context) ) {
            case 1:
                this.enterOuterAlt(localContext, 1);
                {
                this.state = 514;
                this.variableDefinition();
                }
                break;
            case 2:
                this.enterOuterAlt(localContext, 2);
                {
                this.state = 515;
                this.assignment();
                }
                break;
            case 3:
                this.enterOuterAlt(localContext, 3);
                {
                this.state = 516;
                this.ifStatement();
                }
                break;
            case 4:
                this.enterOuterAlt(localContext, 4);
                {
                this.state = 517;
                this.whileLoop();
                }
                break;
            case 5:
                this.enterOuterAlt(localContext, 5);
                {
                this.state = 518;
                this.forLoop();
                }
                break;
            case 6:
                this.enterOuterAlt(localContext, 6);
                {
                this.state = 519;
                this.procedureCall();
                }
                break;
            case 7:
                this.enterOuterAlt(localContext, 7);
                {
                this.state = 520;
                this.tryStatement();
                }
                break;
            case 8:
                this.enterOuterAlt(localContext, 8);
                {
                this.state = 521;
                this.throwStatement();
                }
                break;
            case 9:
                this.enterOuterAlt(localContext, 9);
                {
                this.state = 522;
                this.comment();
                }
                break;
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public variableDefinition(): VariableDefinitionContext {
        let localContext = new VariableDefinitionContext(this.context, this.state);
        this.enterRule(localContext, 40, PythonParser.RULE_variableDefinition);
        let _la: number;
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 526;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 108) {
                {
                this.state = 525;
                this.match(PythonParser.GHOSTED_LINE);
                }
            }

            this.state = 528;
            this.identifierDef();
            this.state = 529;
            this.match(PythonParser.SINGLE_EQUALS);
            this.state = 530;
            this.expression(0);
            this.state = 531;
            this.match(PythonParser.VARIABLE_DEFINITION_ANNOTATION);
            this.state = 532;
            this.match(PythonParser.NL);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public assignment(): AssignmentContext {
        let localContext = new AssignmentContext(this.context, this.state);
        this.enterRule(localContext, 42, PythonParser.RULE_assignment);
        let _la: number;
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 535;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 108) {
                {
                this.state = 534;
                this.match(PythonParser.GHOSTED_LINE);
                }
            }

            this.state = 537;
            this.assignable(0);
            this.state = 538;
            this.match(PythonParser.SINGLE_EQUALS);
            this.state = 539;
            this.expression(0);
            this.state = 540;
            this.match(PythonParser.ASSIGNMENT_ANNOTATION);
            this.state = 541;
            this.match(PythonParser.NL);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public ifStatement(): IfStatementContext {
        let localContext = new IfStatementContext(this.context, this.state);
        this.enterRule(localContext, 44, PythonParser.RULE_ifStatement);
        let _la: number;
        try {
            let alternative: number;
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 544;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 109) {
                {
                this.state = 543;
                this.match(PythonParser.GHOSTED_BLOCK_START);
                }
            }

            this.state = 546;
            this.match(PythonParser.IF);
            this.state = 547;
            localContext._condition = this.expression(0);
            this.state = 548;
            this.match(PythonParser.COLON);
            this.state = 550;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 128) {
                {
                this.state = 549;
                this.commentText();
                }
            }

            this.state = 552;
            this.match(PythonParser.NL);
            this.state = 553;
            this.thenClause();
            this.state = 557;
            this.errorHandler.sync(this);
            alternative = this.interpreter.adaptivePredict(this.tokenStream, 49, this.context);
            while (alternative !== 2 && alternative !== antlr.ATN.INVALID_ALT_NUMBER) {
                if (alternative === 1) {
                    {
                    {
                    this.state = 554;
                    this.elseIfClause();
                    }
                    }
                }
                this.state = 559;
                this.errorHandler.sync(this);
                alternative = this.interpreter.adaptivePredict(this.tokenStream, 49, this.context);
            }
            this.state = 561;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 3 || _la === 109) {
                {
                this.state = 560;
                this.elseClause();
                }
            }

            this.state = 563;
            this.match(PythonParser.END_IF);
            this.state = 565;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 110) {
                {
                this.state = 564;
                this.match(PythonParser.GHOSTED_BLOCK_END);
                }
            }

            this.state = 567;
            this.match(PythonParser.NL);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public thenClause(): ThenClauseContext {
        let localContext = new ThenClauseContext(this.context, this.state);
        this.enterRule(localContext, 46, PythonParser.RULE_thenClause);
        try {
            let alternative: number;
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 572;
            this.errorHandler.sync(this);
            alternative = this.interpreter.adaptivePredict(this.tokenStream, 52, this.context);
            while (alternative !== 2 && alternative !== antlr.ATN.INVALID_ALT_NUMBER) {
                if (alternative === 1) {
                    {
                    {
                    this.state = 569;
                    this.ordinaryStatement();
                    }
                    }
                }
                this.state = 574;
                this.errorHandler.sync(this);
                alternative = this.interpreter.adaptivePredict(this.tokenStream, 52, this.context);
            }
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public elseIfClause(): ElseIfClauseContext {
        let localContext = new ElseIfClauseContext(this.context, this.state);
        this.enterRule(localContext, 48, PythonParser.RULE_elseIfClause);
        let _la: number;
        try {
            let alternative: number;
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 576;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 109) {
                {
                this.state = 575;
                this.match(PythonParser.GHOSTED_BLOCK_START);
                }
            }

            this.state = 578;
            this.match(PythonParser.ELIF);
            this.state = 579;
            this.expression(0);
            this.state = 580;
            this.match(PythonParser.COLON);
            this.state = 582;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 128) {
                {
                this.state = 581;
                this.commentText();
                }
            }

            this.state = 584;
            this.match(PythonParser.NL);
            this.state = 588;
            this.errorHandler.sync(this);
            alternative = this.interpreter.adaptivePredict(this.tokenStream, 55, this.context);
            while (alternative !== 2 && alternative !== antlr.ATN.INVALID_ALT_NUMBER) {
                if (alternative === 1) {
                    {
                    {
                    this.state = 585;
                    this.ordinaryStatement();
                    }
                    }
                }
                this.state = 590;
                this.errorHandler.sync(this);
                alternative = this.interpreter.adaptivePredict(this.tokenStream, 55, this.context);
            }
            this.state = 592;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 110) {
                {
                this.state = 591;
                this.match(PythonParser.GHOSTED_BLOCK_END);
                }
            }

            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public elseClause(): ElseClauseContext {
        let localContext = new ElseClauseContext(this.context, this.state);
        this.enterRule(localContext, 50, PythonParser.RULE_elseClause);
        let _la: number;
        try {
            let alternative: number;
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 595;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 109) {
                {
                this.state = 594;
                this.match(PythonParser.GHOSTED_BLOCK_START);
                }
            }

            this.state = 597;
            this.match(PythonParser.ELSE);
            this.state = 598;
            this.match(PythonParser.COLON);
            this.state = 600;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 128) {
                {
                this.state = 599;
                this.commentText();
                }
            }

            this.state = 602;
            this.match(PythonParser.NL);
            this.state = 606;
            this.errorHandler.sync(this);
            alternative = this.interpreter.adaptivePredict(this.tokenStream, 59, this.context);
            while (alternative !== 2 && alternative !== antlr.ATN.INVALID_ALT_NUMBER) {
                if (alternative === 1) {
                    {
                    {
                    this.state = 603;
                    this.ordinaryStatement();
                    }
                    }
                }
                this.state = 608;
                this.errorHandler.sync(this);
                alternative = this.interpreter.adaptivePredict(this.tokenStream, 59, this.context);
            }
            this.state = 610;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 110) {
                {
                this.state = 609;
                this.match(PythonParser.GHOSTED_BLOCK_END);
                }
            }

            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public whileLoop(): WhileLoopContext {
        let localContext = new WhileLoopContext(this.context, this.state);
        this.enterRule(localContext, 52, PythonParser.RULE_whileLoop);
        let _la: number;
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 613;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 109) {
                {
                this.state = 612;
                this.match(PythonParser.GHOSTED_BLOCK_START);
                }
            }

            this.state = 615;
            this.match(PythonParser.WHILE);
            this.state = 616;
            this.expression(0);
            this.state = 617;
            this.match(PythonParser.COLON);
            this.state = 619;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 128) {
                {
                this.state = 618;
                this.commentText();
                }
            }

            this.state = 621;
            this.match(PythonParser.NL);
            this.state = 625;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            while ((((_la) & ~0x1F) === 0 && ((1 << _la) & 3120) !== 0) || ((((_la - 47)) & ~0x1F) === 0 && ((1 << (_la - 47)) & 1409365985) !== 0) || ((((_la - 79)) & ~0x1F) === 0 && ((1 << (_la - 79)) & 1744109633) !== 0) || _la === 128) {
                {
                {
                this.state = 622;
                this.ordinaryStatement();
                }
                }
                this.state = 627;
                this.errorHandler.sync(this);
                _la = this.tokenStream.LA(1);
            }
            this.state = 628;
            this.match(PythonParser.END_WHILE);
            this.state = 630;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 110) {
                {
                this.state = 629;
                this.match(PythonParser.GHOSTED_BLOCK_END);
                }
            }

            this.state = 632;
            this.match(PythonParser.NL);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public forLoop(): ForLoopContext {
        let localContext = new ForLoopContext(this.context, this.state);
        this.enterRule(localContext, 54, PythonParser.RULE_forLoop);
        let _la: number;
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 635;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 109) {
                {
                this.state = 634;
                this.match(PythonParser.GHOSTED_BLOCK_START);
                }
            }

            this.state = 637;
            this.match(PythonParser.FOR);
            this.state = 638;
            this.identifierDef();
            this.state = 639;
            this.match(PythonParser.IN);
            this.state = 640;
            this.expression(0);
            this.state = 641;
            this.match(PythonParser.COLON);
            this.state = 643;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 128) {
                {
                this.state = 642;
                this.commentText();
                }
            }

            this.state = 645;
            this.match(PythonParser.NL);
            this.state = 649;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            while ((((_la) & ~0x1F) === 0 && ((1 << _la) & 3120) !== 0) || ((((_la - 47)) & ~0x1F) === 0 && ((1 << (_la - 47)) & 1409365985) !== 0) || ((((_la - 79)) & ~0x1F) === 0 && ((1 << (_la - 79)) & 1744109633) !== 0) || _la === 128) {
                {
                {
                this.state = 646;
                this.ordinaryStatement();
                }
                }
                this.state = 651;
                this.errorHandler.sync(this);
                _la = this.tokenStream.LA(1);
            }
            this.state = 652;
            this.match(PythonParser.END_FOR);
            this.state = 654;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 110) {
                {
                this.state = 653;
                this.match(PythonParser.GHOSTED_BLOCK_END);
                }
            }

            this.state = 656;
            this.match(PythonParser.NL);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public procedureCall(): ProcedureCallContext {
        let localContext = new ProcedureCallContext(this.context, this.state);
        this.enterRule(localContext, 56, PythonParser.RULE_procedureCall);
        let _la: number;
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 659;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 108) {
                {
                this.state = 658;
                this.match(PythonParser.GHOSTED_LINE);
                }
            }

            this.state = 661;
            this.term(0);
            this.state = 663;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 128) {
                {
                this.state = 662;
                this.commentText();
                }
            }

            this.state = 665;
            this.match(PythonParser.NL);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public tryStatement(): TryStatementContext {
        let localContext = new TryStatementContext(this.context, this.state);
        this.enterRule(localContext, 58, PythonParser.RULE_tryStatement);
        let _la: number;
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 668;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 109) {
                {
                this.state = 667;
                this.match(PythonParser.GHOSTED_BLOCK_START);
                }
            }

            this.state = 670;
            this.match(PythonParser.TRY);
            this.state = 671;
            this.match(PythonParser.COLON);
            this.state = 673;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 128) {
                {
                this.state = 672;
                this.commentText();
                }
            }

            this.state = 675;
            this.match(PythonParser.NL);
            this.state = 676;
            this.tryClause();
            this.state = 678;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            do {
                {
                {
                this.state = 677;
                this.catchClause();
                }
                }
                this.state = 680;
                this.errorHandler.sync(this);
                _la = this.tokenStream.LA(1);
            } while (_la === 43 || _la === 109);
            this.state = 682;
            this.match(PythonParser.END_TRY);
            this.state = 684;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 110) {
                {
                this.state = 683;
                this.match(PythonParser.GHOSTED_BLOCK_END);
                }
            }

            this.state = 686;
            this.match(PythonParser.NL);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public tryClause(): TryClauseContext {
        let localContext = new TryClauseContext(this.context, this.state);
        this.enterRule(localContext, 60, PythonParser.RULE_tryClause);
        try {
            let alternative: number;
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 691;
            this.errorHandler.sync(this);
            alternative = this.interpreter.adaptivePredict(this.tokenStream, 75, this.context);
            while (alternative !== 2 && alternative !== antlr.ATN.INVALID_ALT_NUMBER) {
                if (alternative === 1) {
                    {
                    {
                    this.state = 688;
                    this.ordinaryStatement();
                    }
                    }
                }
                this.state = 693;
                this.errorHandler.sync(this);
                alternative = this.interpreter.adaptivePredict(this.tokenStream, 75, this.context);
            }
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public catchClause(): CatchClauseContext {
        let localContext = new CatchClauseContext(this.context, this.state);
        this.enterRule(localContext, 62, PythonParser.RULE_catchClause);
        let _la: number;
        try {
            let alternative: number;
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 695;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 109) {
                {
                this.state = 694;
                this.match(PythonParser.GHOSTED_BLOCK_START);
                }
            }

            this.state = 697;
            this.match(PythonParser.EXCEPT);
            this.state = 698;
            this.typeName();
            this.state = 699;
            this.match(PythonParser.AS);
            this.state = 700;
            this.identifierDef();
            this.state = 701;
            this.match(PythonParser.COLON);
            this.state = 703;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 128) {
                {
                this.state = 702;
                this.commentText();
                }
            }

            this.state = 705;
            this.match(PythonParser.NL);
            this.state = 709;
            this.errorHandler.sync(this);
            alternative = this.interpreter.adaptivePredict(this.tokenStream, 78, this.context);
            while (alternative !== 2 && alternative !== antlr.ATN.INVALID_ALT_NUMBER) {
                if (alternative === 1) {
                    {
                    {
                    this.state = 706;
                    this.ordinaryStatement();
                    }
                    }
                }
                this.state = 711;
                this.errorHandler.sync(this);
                alternative = this.interpreter.adaptivePredict(this.tokenStream, 78, this.context);
            }
            this.state = 713;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 110) {
                {
                this.state = 712;
                this.match(PythonParser.GHOSTED_BLOCK_END);
                }
            }

            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public throwStatement(): ThrowStatementContext {
        let localContext = new ThrowStatementContext(this.context, this.state);
        this.enterRule(localContext, 64, PythonParser.RULE_throwStatement);
        let _la: number;
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 716;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 108) {
                {
                this.state = 715;
                this.match(PythonParser.GHOSTED_LINE);
                }
            }

            this.state = 718;
            this.match(PythonParser.RAISE);
            this.state = 719;
            this.typeName();
            this.state = 720;
            this.match(PythonParser.OPEN_BRACKET);
            this.state = 721;
            this.errorMessage();
            this.state = 722;
            this.match(PythonParser.CLOSE_BRACKET);
            this.state = 724;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 128) {
                {
                this.state = 723;
                this.commentText();
                }
            }

            this.state = 726;
            this.match(PythonParser.NL);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public errorMessage(): ErrorMessageContext {
        let localContext = new ErrorMessageContext(this.context, this.state);
        this.enterRule(localContext, 66, PythonParser.RULE_errorMessage);
        try {
            this.state = 731;
            this.errorHandler.sync(this);
            switch (this.tokenStream.LA(1)) {
            case PythonParser.LITERAL_STRING:
                this.enterOuterAlt(localContext, 1);
                {
                this.state = 728;
                this.litString();
                }
                break;
            case PythonParser.START_INTERPOLATED_STRING:
                this.enterOuterAlt(localContext, 2);
                {
                this.state = 729;
                this.interpolatedString();
                }
                break;
            case PythonParser.NAME_STARTING_UNDERSCORE:
            case PythonParser.NAME_STARTING_LC:
                this.enterOuterAlt(localContext, 3);
                {
                this.state = 730;
                this.identifierUse();
                }
                break;
            default:
                throw new antlr.NoViableAltException(this);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public assert(): AssertContext {
        let localContext = new AssertContext(this.context, this.state);
        this.enterRule(localContext, 68, PythonParser.RULE_assert);
        let _la: number;
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 734;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 108) {
                {
                this.state = 733;
                this.match(PythonParser.GHOSTED_LINE);
                }
            }

            this.state = 736;
            this.match(PythonParser.THIS_INSTANCE);
            this.state = 737;
            this.match(PythonParser.DOT);
            this.state = 738;
            this.match(PythonParser.ASSERT_EQUAL);
            this.state = 739;
            this.match(PythonParser.OPEN_BRACKET);
            this.state = 740;
            this.assertActual();
            this.state = 741;
            this.match(PythonParser.COMMA);
            this.state = 742;
            this.assertExpected();
            this.state = 743;
            this.match(PythonParser.CLOSE_BRACKET);
            this.state = 745;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 128) {
                {
                this.state = 744;
                this.commentText();
                }
            }

            this.state = 747;
            this.match(PythonParser.NL);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public returnStatement(): ReturnStatementContext {
        let localContext = new ReturnStatementContext(this.context, this.state);
        this.enterRule(localContext, 70, PythonParser.RULE_returnStatement);
        let _la: number;
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 749;
            this.match(PythonParser.RETURN);
            this.state = 750;
            this.expression(0);
            this.state = 752;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 128) {
                {
                this.state = 751;
                this.commentText();
                }
            }

            this.state = 754;
            this.match(PythonParser.NL);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public pasteableMembers(): PasteableMembersContext {
        let localContext = new PasteableMembersContext(this.context, this.state);
        this.enterRule(localContext, 72, PythonParser.RULE_pasteableMembers);
        let _la: number;
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 757;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            do {
                {
                {
                this.state = 756;
                this.selectableMember();
                }
                }
                this.state = 759;
                this.errorHandler.sync(this);
                _la = this.tokenStream.LA(1);
            } while (_la === 42 || ((((_la - 95)) & ~0x1F) === 0 && ((1 << (_la - 95)) & 24581) !== 0) || _la === 127);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public selectableMember(): SelectableMemberContext {
        let localContext = new SelectableMemberContext(this.context, this.state);
        this.enterRule(localContext, 74, PythonParser.RULE_selectableMember);
        try {
            this.state = 766;
            this.errorHandler.sync(this);
            switch (this.interpreter.adaptivePredict(this.tokenStream, 87, this.context) ) {
            case 1:
                this.enterOuterAlt(localContext, 1);
                {
                this.state = 761;
                this.property();
                }
                break;
            case 2:
                this.enterOuterAlt(localContext, 2);
                {
                this.state = 762;
                this.functionMethod();
                }
                break;
            case 3:
                this.enterOuterAlt(localContext, 3);
                {
                this.state = 763;
                this.procedureMethod();
                }
                break;
            case 4:
                this.enterOuterAlt(localContext, 4);
                {
                this.state = 764;
                this.abstractFunction();
                }
                break;
            case 5:
                this.enterOuterAlt(localContext, 5);
                {
                this.state = 765;
                this.abstractProcedure();
                }
                break;
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public constructorMember(): ConstructorMemberContext {
        let localContext = new ConstructorMemberContext(this.context, this.state);
        this.enterRule(localContext, 76, PythonParser.RULE_constructorMember);
        let _la: number;
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 769;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 109) {
                {
                this.state = 768;
                this.match(PythonParser.GHOSTED_BLOCK_START);
                }
            }

            this.state = 771;
            this.match(PythonParser.DEF);
            this.state = 772;
            this.match(PythonParser.INIT);
            this.state = 773;
            this.match(PythonParser.OPEN_BRACKET);
            this.state = 774;
            this.memberParamList();
            this.state = 775;
            this.match(PythonParser.CLOSE_BRACKET);
            this.state = 776;
            this.match(PythonParser.ARROW);
            this.state = 777;
            this.match(PythonParser.NONE);
            this.state = 778;
            this.match(PythonParser.COLON);
            this.state = 780;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 128) {
                {
                this.state = 779;
                this.commentText();
                }
            }

            this.state = 783;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 110) {
                {
                this.state = 782;
                this.match(PythonParser.GHOSTED_BLOCK_END);
                }
            }

            this.state = 785;
            this.match(PythonParser.NL);
            this.state = 789;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            while ((((_la) & ~0x1F) === 0 && ((1 << _la) & 3120) !== 0) || ((((_la - 47)) & ~0x1F) === 0 && ((1 << (_la - 47)) & 1409365985) !== 0) || ((((_la - 79)) & ~0x1F) === 0 && ((1 << (_la - 79)) & 1744109633) !== 0) || _la === 128) {
                {
                {
                this.state = 786;
                this.ordinaryStatement();
                }
                }
                this.state = 791;
                this.errorHandler.sync(this);
                _la = this.tokenStream.LA(1);
            }
            this.state = 792;
            this.match(PythonParser.END_CONSTRUCTOR);
            this.state = 793;
            this.match(PythonParser.NL);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public property(): PropertyContext {
        let localContext = new PropertyContext(this.context, this.state);
        this.enterRule(localContext, 78, PythonParser.RULE_property);
        let _la: number;
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 796;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 108) {
                {
                this.state = 795;
                this.match(PythonParser.GHOSTED_LINE);
                }
            }

            this.state = 798;
            this.identifierDef();
            this.state = 799;
            this.match(PythonParser.COLON);
            this.state = 800;
            this.type_();
            this.state = 803;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 74) {
                {
                this.state = 801;
                this.match(PythonParser.SINGLE_EQUALS);
                this.state = 802;
                this.constantValue();
                }
            }

            this.state = 806;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 126) {
                {
                this.state = 805;
                this.match(PythonParser.PRIVATE_ANNOTATION);
                }
            }

            this.state = 809;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 128) {
                {
                this.state = 808;
                this.commentText();
                }
            }

            this.state = 811;
            this.match(PythonParser.NL);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public functionMethod(): FunctionMethodContext {
        let localContext = new FunctionMethodContext(this.context, this.state);
        this.enterRule(localContext, 80, PythonParser.RULE_functionMethod);
        let _la: number;
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 814;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 109) {
                {
                this.state = 813;
                this.match(PythonParser.GHOSTED_BLOCK_START);
                }
            }

            this.state = 816;
            this.match(PythonParser.DEF);
            this.state = 817;
            this.methodName();
            this.state = 818;
            this.match(PythonParser.OPEN_BRACKET);
            this.state = 819;
            this.memberParamList();
            this.state = 820;
            this.match(PythonParser.CLOSE_BRACKET);
            this.state = 821;
            this.match(PythonParser.ARROW);
            this.state = 822;
            this.type_();
            this.state = 823;
            this.match(PythonParser.COLON);
            this.state = 825;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 126) {
                {
                this.state = 824;
                this.match(PythonParser.PRIVATE_ANNOTATION);
                }
            }

            this.state = 827;
            this.match(PythonParser.NL);
            this.state = 831;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            while ((((_la) & ~0x1F) === 0 && ((1 << _la) & 3120) !== 0) || ((((_la - 47)) & ~0x1F) === 0 && ((1 << (_la - 47)) & 1409365985) !== 0) || ((((_la - 79)) & ~0x1F) === 0 && ((1 << (_la - 79)) & 1744109633) !== 0) || _la === 128) {
                {
                {
                this.state = 828;
                this.ordinaryStatement();
                }
                }
                this.state = 833;
                this.errorHandler.sync(this);
                _la = this.tokenStream.LA(1);
            }
            this.state = 834;
            this.returnStatement();
            this.state = 835;
            this.match(PythonParser.END_FUNCTION);
            this.state = 837;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 110) {
                {
                this.state = 836;
                this.match(PythonParser.GHOSTED_BLOCK_END);
                }
            }

            this.state = 839;
            this.match(PythonParser.NL);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public procedureMethod(): ProcedureMethodContext {
        let localContext = new ProcedureMethodContext(this.context, this.state);
        this.enterRule(localContext, 82, PythonParser.RULE_procedureMethod);
        let _la: number;
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 842;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 109) {
                {
                this.state = 841;
                this.match(PythonParser.GHOSTED_BLOCK_START);
                }
            }

            this.state = 844;
            this.match(PythonParser.DEF);
            this.state = 845;
            this.methodName();
            this.state = 846;
            this.match(PythonParser.OPEN_BRACKET);
            this.state = 847;
            this.memberParamList();
            this.state = 848;
            this.match(PythonParser.CLOSE_BRACKET);
            this.state = 849;
            this.match(PythonParser.ARROW);
            this.state = 850;
            this.match(PythonParser.NONE);
            this.state = 851;
            this.match(PythonParser.COLON);
            this.state = 853;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 126) {
                {
                this.state = 852;
                this.match(PythonParser.PRIVATE_ANNOTATION);
                }
            }

            this.state = 855;
            this.match(PythonParser.NL);
            this.state = 859;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            while ((((_la) & ~0x1F) === 0 && ((1 << _la) & 3120) !== 0) || ((((_la - 47)) & ~0x1F) === 0 && ((1 << (_la - 47)) & 1409365985) !== 0) || ((((_la - 79)) & ~0x1F) === 0 && ((1 << (_la - 79)) & 1744109633) !== 0) || _la === 128) {
                {
                {
                this.state = 856;
                this.ordinaryStatement();
                }
                }
                this.state = 861;
                this.errorHandler.sync(this);
                _la = this.tokenStream.LA(1);
            }
            this.state = 862;
            this.match(PythonParser.END_PROCEDURE);
            this.state = 864;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 110) {
                {
                this.state = 863;
                this.match(PythonParser.GHOSTED_BLOCK_END);
                }
            }

            this.state = 866;
            this.match(PythonParser.NL);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public abstractFunction(): AbstractFunctionContext {
        let localContext = new AbstractFunctionContext(this.context, this.state);
        this.enterRule(localContext, 84, PythonParser.RULE_abstractFunction);
        let _la: number;
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 869;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 108) {
                {
                this.state = 868;
                this.match(PythonParser.GHOSTED_LINE);
                }
            }

            this.state = 871;
            this.match(PythonParser.ABSTRACT_METHOD);
            this.state = 872;
            this.match(PythonParser.NL);
            this.state = 873;
            this.match(PythonParser.DEF);
            this.state = 874;
            this.methodName();
            this.state = 875;
            this.match(PythonParser.OPEN_BRACKET);
            this.state = 876;
            this.memberParamList();
            this.state = 877;
            this.match(PythonParser.CLOSE_BRACKET);
            this.state = 878;
            this.match(PythonParser.ARROW);
            this.state = 879;
            this.type_();
            this.state = 880;
            this.match(PythonParser.COLON);
            this.state = 881;
            this.match(PythonParser.NL);
            this.state = 882;
            this.match(PythonParser.PASS);
            this.state = 884;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 128) {
                {
                this.state = 883;
                this.commentText();
                }
            }

            this.state = 886;
            this.match(PythonParser.NL);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public abstractProcedure(): AbstractProcedureContext {
        let localContext = new AbstractProcedureContext(this.context, this.state);
        this.enterRule(localContext, 86, PythonParser.RULE_abstractProcedure);
        let _la: number;
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 889;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 108) {
                {
                this.state = 888;
                this.match(PythonParser.GHOSTED_LINE);
                }
            }

            this.state = 891;
            this.match(PythonParser.ABSTRACT_METHOD);
            this.state = 892;
            this.match(PythonParser.NL);
            this.state = 893;
            this.match(PythonParser.DEF);
            this.state = 894;
            this.methodName();
            this.state = 895;
            this.match(PythonParser.OPEN_BRACKET);
            this.state = 896;
            this.memberParamList();
            this.state = 897;
            this.match(PythonParser.CLOSE_BRACKET);
            this.state = 898;
            this.match(PythonParser.ARROW);
            this.state = 899;
            this.match(PythonParser.NONE);
            this.state = 900;
            this.match(PythonParser.COLON);
            this.state = 902;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 126) {
                {
                this.state = 901;
                this.match(PythonParser.PRIVATE_ANNOTATION);
                }
            }

            this.state = 904;
            this.match(PythonParser.NL);
            this.state = 905;
            this.match(PythonParser.PASS);
            this.state = 907;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 128) {
                {
                this.state = 906;
                this.commentText();
                }
            }

            this.state = 909;
            this.match(PythonParser.NL);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public standardName(): StandardNameContext {
        let localContext = new StandardNameContext(this.context, this.state);
        this.enterRule(localContext, 88, PythonParser.RULE_standardName);
        let _la: number;
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 911;
            _la = this.tokenStream.LA(1);
            if(!(_la === 95 || _la === 97)) {
            this.errorHandler.recoverInline(this);
            }
            else {
                this.errorHandler.reportMatch(this);
                this.consume();
            }
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public identifierDef(): IdentifierDefContext {
        let localContext = new IdentifierDefContext(this.context, this.state);
        this.enterRule(localContext, 90, PythonParser.RULE_identifierDef);
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 913;
            this.standardName();
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public identifierUse(): IdentifierUseContext {
        let localContext = new IdentifierUseContext(this.context, this.state);
        this.enterRule(localContext, 92, PythonParser.RULE_identifierUse);
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 915;
            this.standardName();
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }

    public assignable(): AssignableContext;
    public assignable(_p: number): AssignableContext;
    public assignable(_p?: number): AssignableContext {
        if (_p === undefined) {
            _p = 0;
        }

        let parentContext = this.context;
        let parentState = this.state;
        let localContext = new AssignableContext(this.context, parentState);
        let previousContext = localContext;
        let _startState = 94;
        this.enterRecursionRule(localContext, 94, PythonParser.RULE_assignable, _p);
        try {
            let alternative: number;
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 922;
            this.errorHandler.sync(this);
            switch (this.tokenStream.LA(1)) {
            case PythonParser.NAME_STARTING_UNDERSCORE:
            case PythonParser.NAME_STARTING_LC:
                {
                localContext = new SimpleAssignableContext(localContext);
                this.context = localContext;
                previousContext = localContext;

                this.state = 918;
                this.identifierUse();
                }
                break;
            case PythonParser.THIS_INSTANCE:
                {
                localContext = new ThisAssignableContext(localContext);
                this.context = localContext;
                previousContext = localContext;
                this.state = 919;
                this.match(PythonParser.THIS_INSTANCE);
                this.state = 920;
                this.match(PythonParser.DOT);
                this.state = 921;
                this.identifierUse();
                }
                break;
            default:
                throw new antlr.NoViableAltException(this);
            }
            this.context!.stop = this.tokenStream.LT(-1);
            this.state = 928;
            this.errorHandler.sync(this);
            alternative = this.interpreter.adaptivePredict(this.tokenStream, 110, this.context);
            while (alternative !== 2 && alternative !== antlr.ATN.INVALID_ALT_NUMBER) {
                if (alternative === 1) {
                    if (this.parseListeners != null) {
                        this.triggerExitRuleEvent();
                    }
                    previousContext = localContext;
                    {
                    {
                    localContext = new IndexedAssignableContext(new AssignableContext(parentContext, parentState));
                    this.pushNewRecursionContext(localContext, _startState, PythonParser.RULE_assignable);
                    this.state = 924;
                    if (!(this.precpred(this.context, 1))) {
                        throw this.createFailedPredicateException("this.precpred(this.context, 1)");
                    }
                    this.state = 925;
                    this.index();
                    }
                    }
                }
                this.state = 930;
                this.errorHandler.sync(this);
                alternative = this.interpreter.adaptivePredict(this.tokenStream, 110, this.context);
            }
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.unrollRecursionContexts(parentContext);
        }
        return localContext;
    }
    public methodName(): MethodNameContext {
        let localContext = new MethodNameContext(this.context, this.state);
        this.enterRule(localContext, 96, PythonParser.RULE_methodName);
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 931;
            this.standardName();
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public testName(): TestNameContext {
        let localContext = new TestNameContext(this.context, this.state);
        this.enterRule(localContext, 98, PythonParser.RULE_testName);
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 933;
            this.match(PythonParser.NAME_STARTING_TEST_);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public testClassName(): TestClassNameContext {
        let localContext = new TestClassNameContext(this.context, this.state);
        this.enterRule(localContext, 100, PythonParser.RULE_testClassName);
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 935;
            this.match(PythonParser.NAME_STARTING_UC);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public typeName(): TypeNameContext {
        let localContext = new TypeNameContext(this.context, this.state);
        this.enterRule(localContext, 102, PythonParser.RULE_typeName);
        try {
            this.state = 944;
            this.errorHandler.sync(this);
            switch (this.tokenStream.LA(1)) {
            case PythonParser.INT_NAME:
                localContext = new IntTypeNameContext(localContext);
                this.enterOuterAlt(localContext, 1);
                {
                this.state = 937;
                this.match(PythonParser.INT_NAME);
                }
                break;
            case PythonParser.FLOAT_NAME:
                localContext = new FloatTypeNameContext(localContext);
                this.enterOuterAlt(localContext, 2);
                {
                this.state = 938;
                this.match(PythonParser.FLOAT_NAME);
                }
                break;
            case PythonParser.BOOL_NAME:
                localContext = new BoolTypeNameContext(localContext);
                this.enterOuterAlt(localContext, 3);
                {
                this.state = 939;
                this.match(PythonParser.BOOL_NAME);
                }
                break;
            case PythonParser.STRING_NAME:
                localContext = new StringTypeNameContext(localContext);
                this.enterOuterAlt(localContext, 4);
                {
                this.state = 940;
                this.match(PythonParser.STRING_NAME);
                }
                break;
            case PythonParser.LIST_NAME:
                localContext = new ListTypeNameContext(localContext);
                this.enterOuterAlt(localContext, 5);
                {
                this.state = 941;
                this.match(PythonParser.LIST_NAME);
                }
                break;
            case PythonParser.DICT_NAME:
                localContext = new DictTypeNameContext(localContext);
                this.enterOuterAlt(localContext, 6);
                {
                this.state = 942;
                this.match(PythonParser.DICT_NAME);
                }
                break;
            case PythonParser.NAME_STARTING_UC:
                localContext = new UdtTypeNameContext(localContext);
                this.enterOuterAlt(localContext, 7);
                {
                this.state = 943;
                this.match(PythonParser.NAME_STARTING_UC);
                }
                break;
            default:
                throw new antlr.NoViableAltException(this);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public constantValue(): ConstantValueContext {
        let localContext = new ConstantValueContext(this.context, this.state);
        this.enterRule(localContext, 104, PythonParser.RULE_constantValue);
        try {
            this.state = 950;
            this.errorHandler.sync(this);
            switch (this.tokenStream.LA(1)) {
            case PythonParser.TRUE:
            case PythonParser.FALSE:
                this.enterOuterAlt(localContext, 1);
                {
                this.state = 946;
                this.litBoolean();
                }
                break;
            case PythonParser.LITERAL_BINARY:
            case PythonParser.LITERAL_HEX:
            case PythonParser.LITERAL_INTEGER:
                this.enterOuterAlt(localContext, 2);
                {
                this.state = 947;
                this.litInt();
                }
                break;
            case PythonParser.LITERAL_FLOAT:
                this.enterOuterAlt(localContext, 3);
                {
                this.state = 948;
                this.litFloat();
                }
                break;
            case PythonParser.LITERAL_STRING:
                this.enterOuterAlt(localContext, 4);
                {
                this.state = 949;
                this.litString();
                }
                break;
            default:
                throw new antlr.NoViableAltException(this);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public argList(): ArgListContext {
        let localContext = new ArgListContext(this.context, this.state);
        this.enterRule(localContext, 106, PythonParser.RULE_argList);
        let _la: number;
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 952;
            this.argument();
            this.state = 957;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            while (_la === 82) {
                {
                {
                this.state = 953;
                this.match(PythonParser.COMMA);
                this.state = 954;
                this.argument();
                }
                }
                this.state = 959;
                this.errorHandler.sync(this);
                _la = this.tokenStream.LA(1);
            }
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public argument(): ArgumentContext {
        let localContext = new ArgumentContext(this.context, this.state);
        this.enterRule(localContext, 108, PythonParser.RULE_argument);
        try {
            this.state = 962;
            this.errorHandler.sync(this);
            switch (this.tokenStream.LA(1)) {
            case PythonParser.LAMBDA:
                this.enterOuterAlt(localContext, 1);
                {
                this.state = 960;
                this.lambda();
                }
                break;
            case PythonParser.TUPLE:
            case PythonParser.INT_NAME:
            case PythonParser.FLOAT_NAME:
            case PythonParser.BOOL_NAME:
            case PythonParser.STRING_NAME:
            case PythonParser.LIST_NAME:
            case PythonParser.DICT_NAME:
            case PythonParser.FUNC_NAME:
            case PythonParser.TRUE:
            case PythonParser.FALSE:
            case PythonParser.NOT:
            case PythonParser.THIS_INSTANCE:
            case PythonParser.OPEN_BRACE:
            case PythonParser.OPEN_SQ_BRACKET:
            case PythonParser.OPEN_BRACKET:
            case PythonParser.MINUS:
            case PythonParser.NAME_STARTING_UNDERSCORE:
            case PythonParser.NAME_STARTING_LC:
            case PythonParser.NAME_STARTING_UC:
            case PythonParser.LITERAL_BINARY:
            case PythonParser.LITERAL_HEX:
            case PythonParser.LITERAL_INTEGER:
            case PythonParser.LITERAL_FLOAT:
            case PythonParser.START_INTERPOLATED_STRING:
            case PythonParser.LITERAL_STRING:
                this.enterOuterAlt(localContext, 2);
                {
                this.state = 961;
                this.expression(0);
                }
                break;
            default:
                throw new antlr.NoViableAltException(this);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public paramList(): ParamListContext {
        let localContext = new ParamListContext(this.context, this.state);
        this.enterRule(localContext, 110, PythonParser.RULE_paramList);
        let _la: number;
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 964;
            this.paramDef();
            this.state = 969;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            while (_la === 82) {
                {
                {
                this.state = 965;
                this.match(PythonParser.COMMA);
                this.state = 966;
                this.paramDef();
                }
                }
                this.state = 971;
                this.errorHandler.sync(this);
                _la = this.tokenStream.LA(1);
            }
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public memberParamList(): MemberParamListContext {
        let localContext = new MemberParamListContext(this.context, this.state);
        this.enterRule(localContext, 112, PythonParser.RULE_memberParamList);
        let _la: number;
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 972;
            this.match(PythonParser.THIS_INSTANCE);
            this.state = 973;
            this.match(PythonParser.COLON);
            this.state = 974;
            this.type_();
            this.state = 977;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 82) {
                {
                this.state = 975;
                this.match(PythonParser.COMMA);
                this.state = 976;
                this.paramList();
                }
            }

            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public identifierList(): IdentifierListContext {
        let localContext = new IdentifierListContext(this.context, this.state);
        this.enterRule(localContext, 114, PythonParser.RULE_identifierList);
        let _la: number;
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 979;
            this.identifierDef();
            this.state = 984;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            while (_la === 82) {
                {
                {
                this.state = 980;
                this.match(PythonParser.COMMA);
                this.state = 981;
                this.identifierDef();
                }
                }
                this.state = 986;
                this.errorHandler.sync(this);
                _la = this.tokenStream.LA(1);
            }
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public expressionList(): ExpressionListContext {
        let localContext = new ExpressionListContext(this.context, this.state);
        this.enterRule(localContext, 116, PythonParser.RULE_expressionList);
        let _la: number;
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 987;
            this.expression(0);
            this.state = 992;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            while (_la === 82) {
                {
                {
                this.state = 988;
                this.match(PythonParser.COMMA);
                this.state = 989;
                this.expression(0);
                }
                }
                this.state = 994;
                this.errorHandler.sync(this);
                _la = this.tokenStream.LA(1);
            }
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public enumMemberDef(): EnumMemberDefContext {
        let localContext = new EnumMemberDefContext(this.context, this.state);
        this.enterRule(localContext, 118, PythonParser.RULE_enumMemberDef);
        let _la: number;
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 996;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 108) {
                {
                this.state = 995;
                this.match(PythonParser.GHOSTED_LINE);
                }
            }

            this.state = 998;
            this.enumMemberName();
            this.state = 999;
            this.match(PythonParser.SINGLE_EQUALS);
            this.state = 1000;
            this.litInt();
            this.state = 1001;
            this.match(PythonParser.NL);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public enumMemberName(): EnumMemberNameContext {
        let localContext = new EnumMemberNameContext(this.context, this.state);
        this.enterRule(localContext, 120, PythonParser.RULE_enumMemberName);
        let _la: number;
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 1003;
            _la = this.tokenStream.LA(1);
            if(!(_la === 97 || _la === 98)) {
            this.errorHandler.recoverInline(this);
            }
            else {
                this.errorHandler.reportMatch(this);
                this.consume();
            }
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public type_(): TypeContext {
        let localContext = new TypeContext(this.context, this.state);
        this.enterRule(localContext, 122, PythonParser.RULE_type);
        try {
            this.state = 1009;
            this.errorHandler.sync(this);
            switch (this.interpreter.adaptivePredict(this.tokenStream, 120, this.context) ) {
            case 1:
                this.enterOuterAlt(localContext, 1);
                {
                this.state = 1005;
                this.typeTuple();
                }
                break;
            case 2:
                this.enterOuterAlt(localContext, 2);
                {
                this.state = 1006;
                this.typeName();
                }
                break;
            case 3:
                this.enterOuterAlt(localContext, 3);
                {
                this.state = 1007;
                this.typeGeneric();
                }
                break;
            case 4:
                this.enterOuterAlt(localContext, 4);
                {
                this.state = 1008;
                this.typeFunc();
                }
                break;
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public assertActual(): AssertActualContext {
        let localContext = new AssertActualContext(this.context, this.state);
        this.enterRule(localContext, 124, PythonParser.RULE_assertActual);
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 1011;
            this.expression(0);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public assertExpected(): AssertExpectedContext {
        let localContext = new AssertExpectedContext(this.context, this.state);
        this.enterRule(localContext, 126, PythonParser.RULE_assertExpected);
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 1013;
            this.expression(0);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public litValue(): LitValueContext {
        let localContext = new LitValueContext(this.context, this.state);
        this.enterRule(localContext, 128, PythonParser.RULE_litValue);
        try {
            this.state = 1021;
            this.errorHandler.sync(this);
            switch (this.tokenStream.LA(1)) {
            case PythonParser.TRUE:
            case PythonParser.FALSE:
                this.enterOuterAlt(localContext, 1);
                {
                this.state = 1015;
                this.litBoolean();
                }
                break;
            case PythonParser.LITERAL_BINARY:
            case PythonParser.LITERAL_HEX:
            case PythonParser.LITERAL_INTEGER:
                this.enterOuterAlt(localContext, 2);
                {
                this.state = 1016;
                this.litInt();
                }
                break;
            case PythonParser.LITERAL_FLOAT:
                this.enterOuterAlt(localContext, 3);
                {
                this.state = 1017;
                this.litFloat();
                }
                break;
            case PythonParser.LITERAL_STRING:
                this.enterOuterAlt(localContext, 4);
                {
                this.state = 1018;
                this.litString();
                }
                break;
            case PythonParser.START_INTERPOLATED_STRING:
                this.enterOuterAlt(localContext, 5);
                {
                this.state = 1019;
                this.interpolatedString();
                }
                break;
            case PythonParser.INT_NAME:
            case PythonParser.FLOAT_NAME:
            case PythonParser.BOOL_NAME:
            case PythonParser.STRING_NAME:
            case PythonParser.LIST_NAME:
            case PythonParser.DICT_NAME:
            case PythonParser.NAME_STARTING_UC:
                this.enterOuterAlt(localContext, 6);
                {
                this.state = 1020;
                this.enumMemberUse();
                }
                break;
            default:
                throw new antlr.NoViableAltException(this);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public litBoolean(): LitBooleanContext {
        let localContext = new LitBooleanContext(this.context, this.state);
        this.enterRule(localContext, 130, PythonParser.RULE_litBoolean);
        try {
            this.state = 1025;
            this.errorHandler.sync(this);
            switch (this.tokenStream.LA(1)) {
            case PythonParser.TRUE:
                localContext = new LitBooleanTrueContext(localContext);
                this.enterOuterAlt(localContext, 1);
                {
                this.state = 1023;
                this.match(PythonParser.TRUE);
                }
                break;
            case PythonParser.FALSE:
                localContext = new LitBooleanFalseContext(localContext);
                this.enterOuterAlt(localContext, 2);
                {
                this.state = 1024;
                this.match(PythonParser.FALSE);
                }
                break;
            default:
                throw new antlr.NoViableAltException(this);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public litInt(): LitIntContext {
        let localContext = new LitIntContext(this.context, this.state);
        this.enterRule(localContext, 132, PythonParser.RULE_litInt);
        try {
            this.state = 1030;
            this.errorHandler.sync(this);
            switch (this.tokenStream.LA(1)) {
            case PythonParser.LITERAL_INTEGER:
                localContext = new LitIntegerContext(localContext);
                this.enterOuterAlt(localContext, 1);
                {
                this.state = 1027;
                this.match(PythonParser.LITERAL_INTEGER);
                }
                break;
            case PythonParser.LITERAL_BINARY:
                localContext = new LitBinaryContext(localContext);
                this.enterOuterAlt(localContext, 2);
                {
                this.state = 1028;
                this.match(PythonParser.LITERAL_BINARY);
                }
                break;
            case PythonParser.LITERAL_HEX:
                localContext = new LitHexContext(localContext);
                this.enterOuterAlt(localContext, 3);
                {
                this.state = 1029;
                this.match(PythonParser.LITERAL_HEX);
                }
                break;
            default:
                throw new antlr.NoViableAltException(this);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public litFloat(): LitFloatContext {
        let localContext = new LitFloatContext(this.context, this.state);
        this.enterRule(localContext, 134, PythonParser.RULE_litFloat);
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 1032;
            this.match(PythonParser.LITERAL_FLOAT);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public litString(): LitStringContext {
        let localContext = new LitStringContext(this.context, this.state);
        this.enterRule(localContext, 136, PythonParser.RULE_litString);
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 1034;
            this.match(PythonParser.LITERAL_STRING);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public interpolatedString(): InterpolatedStringContext {
        let localContext = new InterpolatedStringContext(this.context, this.state);
        this.enterRule(localContext, 138, PythonParser.RULE_interpolatedString);
        let _la: number;
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 1036;
            this.match(PythonParser.START_INTERPOLATED_STRING);
            this.state = 1040;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            while (_la === 75 || _la === 129) {
                {
                {
                this.state = 1037;
                this.segment();
                }
                }
                this.state = 1042;
                this.errorHandler.sync(this);
                _la = this.tokenStream.LA(1);
            }
            this.state = 1043;
            this.match(PythonParser.DOUBLE_QUOTES);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public segment(): SegmentContext {
        let localContext = new SegmentContext(this.context, this.state);
        this.enterRule(localContext, 140, PythonParser.RULE_segment);
        try {
            this.state = 1047;
            this.errorHandler.sync(this);
            switch (this.tokenStream.LA(1)) {
            case PythonParser.Grapheme:
                this.enterOuterAlt(localContext, 1);
                {
                this.state = 1045;
                this.interpolatedStringText();
                }
                break;
            case PythonParser.OPEN_BRACE:
                this.enterOuterAlt(localContext, 2);
                {
                this.state = 1046;
                this.interpolatedStringExpression();
                }
                break;
            default:
                throw new antlr.NoViableAltException(this);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public interpolatedStringText(): InterpolatedStringTextContext {
        let localContext = new InterpolatedStringTextContext(this.context, this.state);
        this.enterRule(localContext, 142, PythonParser.RULE_interpolatedStringText);
        try {
            let alternative: number;
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 1050;
            this.errorHandler.sync(this);
            alternative = 1;
            do {
                switch (alternative) {
                case 1:
                    {
                    {
                    this.state = 1049;
                    this.match(PythonParser.Grapheme);
                    }
                    }
                    break;
                default:
                    throw new antlr.NoViableAltException(this);
                }
                this.state = 1052;
                this.errorHandler.sync(this);
                alternative = this.interpreter.adaptivePredict(this.tokenStream, 126, this.context);
            } while (alternative !== 2 && alternative !== antlr.ATN.INVALID_ALT_NUMBER);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public interpolatedStringExpression(): InterpolatedStringExpressionContext {
        let localContext = new InterpolatedStringExpressionContext(this.context, this.state);
        this.enterRule(localContext, 144, PythonParser.RULE_interpolatedStringExpression);
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 1054;
            this.match(PythonParser.OPEN_BRACE);
            this.state = 1055;
            this.expression(0);
            this.state = 1056;
            this.match(PythonParser.CLOSE_BRACE);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public enumMemberUse(): EnumMemberUseContext {
        let localContext = new EnumMemberUseContext(this.context, this.state);
        this.enterRule(localContext, 146, PythonParser.RULE_enumMemberUse);
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 1058;
            this.typeName();
            this.state = 1059;
            this.match(PythonParser.DOT);
            this.state = 1060;
            this.enumMemberName();
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public index(): IndexContext {
        let localContext = new IndexContext(this.context, this.state);
        this.enterRule(localContext, 148, PythonParser.RULE_index);
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 1062;
            this.match(PythonParser.OPEN_SQ_BRACKET);
            this.state = 1063;
            this.expression(0);
            this.state = 1064;
            this.match(PythonParser.CLOSE_SQ_BRACKET);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }

    public expression(): ExpressionContext;
    public expression(_p: number): ExpressionContext;
    public expression(_p?: number): ExpressionContext {
        if (_p === undefined) {
            _p = 0;
        }

        let parentContext = this.context;
        let parentState = this.state;
        let localContext = new ExpressionContext(this.context, parentState);
        let previousContext = localContext;
        let _startState = 150;
        this.enterRecursionRule(localContext, 150, PythonParser.RULE_expression, _p);
        let _la: number;
        try {
            let alternative: number;
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 1070;
            this.errorHandler.sync(this);
            switch (this.interpreter.adaptivePredict(this.tokenStream, 127, this.context) ) {
            case 1:
                {
                localContext = new NewInstanceExpressionContext(localContext);
                this.context = localContext;
                previousContext = localContext;

                this.state = 1067;
                this.newInstance();
                }
                break;
            case 2:
                {
                localContext = new TermExpressionContext(localContext);
                this.context = localContext;
                previousContext = localContext;
                this.state = 1068;
                this.term(0);
                }
                break;
            case 3:
                {
                localContext = new BinaryExpressionLabelContext(localContext);
                this.context = localContext;
                previousContext = localContext;
                this.state = 1069;
                this.binaryExpression();
                }
                break;
            }
            this.context!.stop = this.tokenStream.LT(-1);
            this.state = 1116;
            this.errorHandler.sync(this);
            alternative = this.interpreter.adaptivePredict(this.tokenStream, 133, this.context);
            while (alternative !== 2 && alternative !== antlr.ATN.INVALID_ALT_NUMBER) {
                if (alternative === 1) {
                    if (this.parseListeners != null) {
                        this.triggerExitRuleEvent();
                    }
                    previousContext = localContext;
                    {
                    this.state = 1114;
                    this.errorHandler.sync(this);
                    switch (this.interpreter.adaptivePredict(this.tokenStream, 132, this.context) ) {
                    case 1:
                        {
                        localContext = new PowerExpressionContext(new ExpressionContext(parentContext, parentState));
                        (localContext as PowerExpressionContext)._left = previousContext;
                        this.pushNewRecursionContext(localContext, _startState, PythonParser.RULE_expression);
                        this.state = 1072;
                        if (!(this.precpred(this.context, 6))) {
                            throw this.createFailedPredicateException("this.precpred(this.context, 6)");
                        }
                        this.state = 1073;
                        this.opPOWER();
                        this.state = 1074;
                        (localContext as PowerExpressionContext)._right = this.expression(7);
                        }
                        break;
                    case 2:
                        {
                        localContext = new MultDivExpressionContext(new ExpressionContext(parentContext, parentState));
                        (localContext as MultDivExpressionContext)._left = previousContext;
                        this.pushNewRecursionContext(localContext, _startState, PythonParser.RULE_expression);
                        this.state = 1076;
                        if (!(this.precpred(this.context, 5))) {
                            throw this.createFailedPredicateException("this.precpred(this.context, 5)");
                        }
                        this.state = 1079;
                        this.errorHandler.sync(this);
                        switch (this.tokenStream.LA(1)) {
                        case PythonParser.MULT:
                            {
                            this.state = 1077;
                            this.opMULT();
                            }
                            break;
                        case PythonParser.DIVIDE:
                            {
                            this.state = 1078;
                            this.opDIVIDE();
                            }
                            break;
                        default:
                            throw new antlr.NoViableAltException(this);
                        }
                        this.state = 1081;
                        (localContext as MultDivExpressionContext)._right = this.expression(6);
                        }
                        break;
                    case 3:
                        {
                        localContext = new AddSubtractExpressionContext(new ExpressionContext(parentContext, parentState));
                        (localContext as AddSubtractExpressionContext)._left = previousContext;
                        this.pushNewRecursionContext(localContext, _startState, PythonParser.RULE_expression);
                        this.state = 1083;
                        if (!(this.precpred(this.context, 4))) {
                            throw this.createFailedPredicateException("this.precpred(this.context, 4)");
                        }
                        this.state = 1086;
                        this.errorHandler.sync(this);
                        switch (this.tokenStream.LA(1)) {
                        case PythonParser.PLUS:
                            {
                            this.state = 1084;
                            this.opPLUS();
                            }
                            break;
                        case PythonParser.MINUS:
                            {
                            this.state = 1085;
                            this.opMINUS();
                            }
                            break;
                        default:
                            throw new antlr.NoViableAltException(this);
                        }
                        this.state = 1088;
                        (localContext as AddSubtractExpressionContext)._right = this.expression(5);
                        }
                        break;
                    case 4:
                        {
                        localContext = new ComparisonExpressionContext(new ExpressionContext(parentContext, parentState));
                        (localContext as ComparisonExpressionContext)._left = previousContext;
                        this.pushNewRecursionContext(localContext, _startState, PythonParser.RULE_expression);
                        this.state = 1090;
                        if (!(this.precpred(this.context, 3))) {
                            throw this.createFailedPredicateException("this.precpred(this.context, 3)");
                        }
                        this.state = 1097;
                        this.errorHandler.sync(this);
                        switch (this.tokenStream.LA(1)) {
                        case PythonParser.EQUAL:
                            {
                            this.state = 1091;
                            this.opEQUAL();
                            }
                            break;
                        case PythonParser.NOT_EQUAL:
                            {
                            this.state = 1092;
                            this.opNOT_EQUAL();
                            }
                            break;
                        case PythonParser.GT:
                            {
                            this.state = 1093;
                            this.opGT();
                            }
                            break;
                        case PythonParser.LT:
                            {
                            this.state = 1094;
                            this.opLT();
                            }
                            break;
                        case PythonParser.GE:
                            {
                            this.state = 1095;
                            this.opGE();
                            }
                            break;
                        case PythonParser.LE:
                            {
                            this.state = 1096;
                            this.opLE();
                            }
                            break;
                        default:
                            throw new antlr.NoViableAltException(this);
                        }
                        this.state = 1099;
                        (localContext as ComparisonExpressionContext)._right = this.expression(4);
                        }
                        break;
                    case 5:
                        {
                        localContext = new IfExpressionContext(new ExpressionContext(parentContext, parentState));
                        (localContext as IfExpressionContext)._trueExpr = previousContext;
                        this.pushNewRecursionContext(localContext, _startState, PythonParser.RULE_expression);
                        this.state = 1101;
                        if (!(this.precpred(this.context, 1))) {
                            throw this.createFailedPredicateException("this.precpred(this.context, 1)");
                        }
                        this.state = 1102;
                        this.match(PythonParser.IF);
                        this.state = 1103;
                        (localContext as IfExpressionContext)._condition = this.expression(0);
                        this.state = 1108;
                        this.errorHandler.sync(this);
                        _la = this.tokenStream.LA(1);
                        while (_la === 2) {
                            {
                            {
                            this.state = 1104;
                            this.match(PythonParser.ELIF);
                            this.state = 1105;
                            (localContext as IfExpressionContext)._elifCondition = this.expression(0);
                            }
                            }
                            this.state = 1110;
                            this.errorHandler.sync(this);
                            _la = this.tokenStream.LA(1);
                        }
                        this.state = 1111;
                        this.match(PythonParser.ELSE);
                        this.state = 1112;
                        (localContext as IfExpressionContext)._falseExpr = this.expression(2);
                        }
                        break;
                    }
                    }
                }
                this.state = 1118;
                this.errorHandler.sync(this);
                alternative = this.interpreter.adaptivePredict(this.tokenStream, 133, this.context);
            }
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.unrollRecursionContexts(parentContext);
        }
        return localContext;
    }
    public opPOWER(): OpPOWERContext {
        let localContext = new OpPOWERContext(this.context, this.state);
        this.enterRule(localContext, 152, PythonParser.RULE_opPOWER);
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 1119;
            this.match(PythonParser.POWER);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public opMULT(): OpMULTContext {
        let localContext = new OpMULTContext(this.context, this.state);
        this.enterRule(localContext, 154, PythonParser.RULE_opMULT);
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 1121;
            this.match(PythonParser.MULT);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public opDIVIDE(): OpDIVIDEContext {
        let localContext = new OpDIVIDEContext(this.context, this.state);
        this.enterRule(localContext, 156, PythonParser.RULE_opDIVIDE);
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 1123;
            this.match(PythonParser.DIVIDE);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public opPLUS(): OpPLUSContext {
        let localContext = new OpPLUSContext(this.context, this.state);
        this.enterRule(localContext, 158, PythonParser.RULE_opPLUS);
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 1125;
            this.match(PythonParser.PLUS);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public opMINUS(): OpMINUSContext {
        let localContext = new OpMINUSContext(this.context, this.state);
        this.enterRule(localContext, 160, PythonParser.RULE_opMINUS);
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 1127;
            this.match(PythonParser.MINUS);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public opEQUAL(): OpEQUALContext {
        let localContext = new OpEQUALContext(this.context, this.state);
        this.enterRule(localContext, 162, PythonParser.RULE_opEQUAL);
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 1129;
            this.match(PythonParser.EQUAL);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public opNOT_EQUAL(): OpNOT_EQUALContext {
        let localContext = new OpNOT_EQUALContext(this.context, this.state);
        this.enterRule(localContext, 164, PythonParser.RULE_opNOT_EQUAL);
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 1131;
            this.match(PythonParser.NOT_EQUAL);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public opGT(): OpGTContext {
        let localContext = new OpGTContext(this.context, this.state);
        this.enterRule(localContext, 166, PythonParser.RULE_opGT);
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 1133;
            this.match(PythonParser.GT);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public opLT(): OpLTContext {
        let localContext = new OpLTContext(this.context, this.state);
        this.enterRule(localContext, 168, PythonParser.RULE_opLT);
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 1135;
            this.match(PythonParser.LT);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public opGE(): OpGEContext {
        let localContext = new OpGEContext(this.context, this.state);
        this.enterRule(localContext, 170, PythonParser.RULE_opGE);
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 1137;
            this.match(PythonParser.GE);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public opLE(): OpLEContext {
        let localContext = new OpLEContext(this.context, this.state);
        this.enterRule(localContext, 172, PythonParser.RULE_opLE);
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 1139;
            this.match(PythonParser.LE);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public binaryOperator(): BinaryOperatorContext {
        let localContext = new BinaryOperatorContext(this.context, this.state);
        this.enterRule(localContext, 174, PythonParser.RULE_binaryOperator);
        try {
            this.state = 1146;
            this.errorHandler.sync(this);
            switch (this.tokenStream.LA(1)) {
            case PythonParser.REF_EQUAL:
                localContext = new OpREF_EQUALContext(localContext);
                this.enterOuterAlt(localContext, 1);
                {
                this.state = 1141;
                this.match(PythonParser.REF_EQUAL);
                }
                break;
            case PythonParser.REF_NOT_EQUAL:
                localContext = new OpREF_NOT_EQUALContext(localContext);
                this.enterOuterAlt(localContext, 2);
                {
                this.state = 1142;
                this.match(PythonParser.REF_NOT_EQUAL);
                }
                break;
            case PythonParser.AND:
                localContext = new OpANDContext(localContext);
                this.enterOuterAlt(localContext, 3);
                {
                this.state = 1143;
                this.match(PythonParser.AND);
                }
                break;
            case PythonParser.OR:
                localContext = new OpORContext(localContext);
                this.enterOuterAlt(localContext, 4);
                {
                this.state = 1144;
                this.match(PythonParser.OR);
                }
                break;
            case PythonParser.MOD:
                localContext = new OpMODContext(localContext);
                this.enterOuterAlt(localContext, 5);
                {
                this.state = 1145;
                this.match(PythonParser.MOD);
                }
                break;
            default:
                throw new antlr.NoViableAltException(this);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }

    public term(): TermContext;
    public term(_p: number): TermContext;
    public term(_p?: number): TermContext {
        if (_p === undefined) {
            _p = 0;
        }

        let parentContext = this.context;
        let parentState = this.state;
        let localContext = new TermContext(this.context, parentState);
        let previousContext = localContext;
        let _startState = 176;
        this.enterRecursionRule(localContext, 176, PythonParser.RULE_term, _p);
        try {
            let alternative: number;
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 1158;
            this.errorHandler.sync(this);
            switch (this.interpreter.adaptivePredict(this.tokenStream, 135, this.context) ) {
            case 1:
                {
                localContext = new ThisInstanceTermContext(localContext);
                this.context = localContext;
                previousContext = localContext;

                this.state = 1149;
                this.thisInstance();
                }
                break;
            case 2:
                {
                localContext = new BracketedExpressionTermContext(localContext);
                this.context = localContext;
                previousContext = localContext;
                this.state = 1150;
                this.bracketedExpression();
                }
                break;
            case 3:
                {
                localContext = new UnaryExpressionTermContext(localContext);
                this.context = localContext;
                previousContext = localContext;
                this.state = 1151;
                this.unaryExpression();
                }
                break;
            case 4:
                {
                localContext = new LitValueTermContext(localContext);
                this.context = localContext;
                previousContext = localContext;
                this.state = 1152;
                this.litValue();
                }
                break;
            case 5:
                {
                localContext = new ListTermContext(localContext);
                this.context = localContext;
                previousContext = localContext;
                this.state = 1153;
                this.list();
                }
                break;
            case 6:
                {
                localContext = new DictionaryTermContext(localContext);
                this.context = localContext;
                previousContext = localContext;
                this.state = 1154;
                this.dictionary();
                }
                break;
            case 7:
                {
                localContext = new TupleTermContext(localContext);
                this.context = localContext;
                previousContext = localContext;
                this.state = 1155;
                this.tuple();
                }
                break;
            case 8:
                {
                localContext = new IdentifierUseTermContext(localContext);
                this.context = localContext;
                previousContext = localContext;
                this.state = 1156;
                this.identifierUse();
                }
                break;
            case 9:
                {
                localContext = new MethodCallTermContext(localContext);
                this.context = localContext;
                previousContext = localContext;
                this.state = 1157;
                this.methodCall();
                }
                break;
            }
            this.context!.stop = this.tokenStream.LT(-1);
            this.state = 1167;
            this.errorHandler.sync(this);
            alternative = this.interpreter.adaptivePredict(this.tokenStream, 137, this.context);
            while (alternative !== 2 && alternative !== antlr.ATN.INVALID_ALT_NUMBER) {
                if (alternative === 1) {
                    if (this.parseListeners != null) {
                        this.triggerExitRuleEvent();
                    }
                    previousContext = localContext;
                    {
                    this.state = 1165;
                    this.errorHandler.sync(this);
                    switch (this.interpreter.adaptivePredict(this.tokenStream, 136, this.context) ) {
                    case 1:
                        {
                        localContext = new IndexedTermContext(new TermContext(parentContext, parentState));
                        this.pushNewRecursionContext(localContext, _startState, PythonParser.RULE_term);
                        this.state = 1160;
                        if (!(this.precpred(this.context, 2))) {
                            throw this.createFailedPredicateException("this.precpred(this.context, 2)");
                        }
                        this.state = 1161;
                        this.index();
                        }
                        break;
                    case 2:
                        {
                        localContext = new ChainableTermContext(new TermContext(parentContext, parentState));
                        this.pushNewRecursionContext(localContext, _startState, PythonParser.RULE_term);
                        this.state = 1162;
                        if (!(this.precpred(this.context, 1))) {
                            throw this.createFailedPredicateException("this.precpred(this.context, 1)");
                        }
                        this.state = 1163;
                        this.match(PythonParser.DOT);
                        this.state = 1164;
                        this.chainable();
                        }
                        break;
                    }
                    }
                }
                this.state = 1169;
                this.errorHandler.sync(this);
                alternative = this.interpreter.adaptivePredict(this.tokenStream, 137, this.context);
            }
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.unrollRecursionContexts(parentContext);
        }
        return localContext;
    }
    public chainable(): ChainableContext {
        let localContext = new ChainableContext(this.context, this.state);
        this.enterRule(localContext, 178, PythonParser.RULE_chainable);
        try {
            this.state = 1172;
            this.errorHandler.sync(this);
            switch (this.interpreter.adaptivePredict(this.tokenStream, 138, this.context) ) {
            case 1:
                this.enterOuterAlt(localContext, 1);
                {
                this.state = 1170;
                this.identifierUse();
                }
                break;
            case 2:
                this.enterOuterAlt(localContext, 2);
                {
                this.state = 1171;
                this.methodCall();
                }
                break;
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public thisInstance(): ThisInstanceContext {
        let localContext = new ThisInstanceContext(this.context, this.state);
        this.enterRule(localContext, 180, PythonParser.RULE_thisInstance);
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 1174;
            this.match(PythonParser.THIS_INSTANCE);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public bracketedExpression(): BracketedExpressionContext {
        let localContext = new BracketedExpressionContext(this.context, this.state);
        this.enterRule(localContext, 182, PythonParser.RULE_bracketedExpression);
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 1176;
            this.match(PythonParser.OPEN_BRACKET);
            this.state = 1177;
            this.expression(0);
            this.state = 1178;
            this.match(PythonParser.CLOSE_BRACKET);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public unaryExpression(): UnaryExpressionContext {
        let localContext = new UnaryExpressionContext(this.context, this.state);
        this.enterRule(localContext, 184, PythonParser.RULE_unaryExpression);
        try {
            this.state = 1182;
            this.errorHandler.sync(this);
            switch (this.tokenStream.LA(1)) {
            case PythonParser.MINUS:
                this.enterOuterAlt(localContext, 1);
                {
                this.state = 1180;
                this.negateNumeric();
                }
                break;
            case PythonParser.NOT:
                this.enterOuterAlt(localContext, 2);
                {
                this.state = 1181;
                this.negateLogical();
                }
                break;
            default:
                throw new antlr.NoViableAltException(this);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public negateNumeric(): NegateNumericContext {
        let localContext = new NegateNumericContext(this.context, this.state);
        this.enterRule(localContext, 186, PythonParser.RULE_negateNumeric);
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 1184;
            this.match(PythonParser.MINUS);
            this.state = 1185;
            this.term(0);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public negateLogical(): NegateLogicalContext {
        let localContext = new NegateLogicalContext(this.context, this.state);
        this.enterRule(localContext, 188, PythonParser.RULE_negateLogical);
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 1187;
            this.match(PythonParser.NOT);
            this.state = 1188;
            this.term(0);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public binaryExpression(): BinaryExpressionContext {
        let localContext = new BinaryExpressionContext(this.context, this.state);
        this.enterRule(localContext, 190, PythonParser.RULE_binaryExpression);
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 1190;
            localContext._left = this.term(0);
            this.state = 1191;
            this.binaryOperator();
            this.state = 1192;
            localContext._right = this.expression(0);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public list(): ListContext {
        let localContext = new ListContext(this.context, this.state);
        this.enterRule(localContext, 192, PythonParser.RULE_list);
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 1194;
            this.match(PythonParser.OPEN_SQ_BRACKET);
            this.state = 1195;
            this.expressionList();
            this.state = 1196;
            this.match(PythonParser.CLOSE_SQ_BRACKET);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public tuple(): TupleContext {
        let localContext = new TupleContext(this.context, this.state);
        this.enterRule(localContext, 194, PythonParser.RULE_tuple);
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 1198;
            this.match(PythonParser.OPEN_BRACKET);
            this.state = 1199;
            this.expressionList();
            this.state = 1200;
            this.match(PythonParser.CLOSE_BRACKET);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public dictionary(): DictionaryContext {
        let localContext = new DictionaryContext(this.context, this.state);
        this.enterRule(localContext, 196, PythonParser.RULE_dictionary);
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 1202;
            this.match(PythonParser.OPEN_BRACE);
            this.state = 1203;
            this.kvpList();
            this.state = 1204;
            this.match(PythonParser.CLOSE_BRACE);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public kvpList(): KvpListContext {
        let localContext = new KvpListContext(this.context, this.state);
        this.enterRule(localContext, 198, PythonParser.RULE_kvpList);
        let _la: number;
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 1206;
            this.kvp();
            this.state = 1211;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            while (_la === 82) {
                {
                {
                this.state = 1207;
                this.match(PythonParser.COMMA);
                this.state = 1208;
                this.kvp();
                }
                }
                this.state = 1213;
                this.errorHandler.sync(this);
                _la = this.tokenStream.LA(1);
            }
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public kvp(): KvpContext {
        let localContext = new KvpContext(this.context, this.state);
        this.enterRule(localContext, 200, PythonParser.RULE_kvp);
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 1214;
            localContext._key = this.expression(0);
            this.state = 1215;
            this.match(PythonParser.COLON);
            this.state = 1216;
            localContext._value = this.expression(0);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public methodCall(): MethodCallContext {
        let localContext = new MethodCallContext(this.context, this.state);
        this.enterRule(localContext, 202, PythonParser.RULE_methodCall);
        let _la: number;
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 1218;
            this.methodName();
            this.state = 1219;
            this.match(PythonParser.OPEN_BRACKET);
            this.state = 1221;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 7 || ((((_la - 51)) & ~0x1F) === 0 && ((1 << (_la - 51)) & 356520959) !== 0) || ((((_la - 85)) & ~0x1F) === 0 && ((1 << (_la - 85)) & 2085889) !== 0)) {
                {
                this.state = 1220;
                this.argList();
                }
            }

            this.state = 1223;
            this.match(PythonParser.CLOSE_BRACKET);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public newInstance(): NewInstanceContext {
        let localContext = new NewInstanceContext(this.context, this.state);
        this.enterRule(localContext, 204, PythonParser.RULE_newInstance);
        let _la: number;
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 1225;
            this.type_();
            this.state = 1226;
            this.match(PythonParser.OPEN_BRACKET);
            this.state = 1228;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            if (_la === 7 || ((((_la - 51)) & ~0x1F) === 0 && ((1 << (_la - 51)) & 356520959) !== 0) || ((((_la - 85)) & ~0x1F) === 0 && ((1 << (_la - 85)) & 2085889) !== 0)) {
                {
                this.state = 1227;
                this.argList();
                }
            }

            this.state = 1230;
            this.match(PythonParser.CLOSE_BRACKET);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public paramDef(): ParamDefContext {
        let localContext = new ParamDefContext(this.context, this.state);
        this.enterRule(localContext, 206, PythonParser.RULE_paramDef);
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 1234;
            this.errorHandler.sync(this);
            switch (this.tokenStream.LA(1)) {
            case PythonParser.NAME_STARTING_UNDERSCORE:
            case PythonParser.NAME_STARTING_LC:
                {
                this.state = 1232;
                this.identifierDef();
                }
                break;
            case PythonParser.THIS_INSTANCE:
                {
                this.state = 1233;
                this.match(PythonParser.THIS_INSTANCE);
                }
                break;
            default:
                throw new antlr.NoViableAltException(this);
            }
            this.state = 1236;
            this.match(PythonParser.COLON);
            this.state = 1237;
            this.type_();
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public typeGeneric(): TypeGenericContext {
        let localContext = new TypeGenericContext(this.context, this.state);
        this.enterRule(localContext, 208, PythonParser.RULE_typeGeneric);
        let _la: number;
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 1239;
            this.typeName();
            this.state = 1240;
            this.match(PythonParser.OPEN_SQ_BRACKET);
            this.state = 1241;
            this.type_();
            this.state = 1246;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            while (_la === 82) {
                {
                {
                this.state = 1242;
                this.match(PythonParser.COMMA);
                this.state = 1243;
                this.type_();
                }
                }
                this.state = 1248;
                this.errorHandler.sync(this);
                _la = this.tokenStream.LA(1);
            }
            this.state = 1249;
            this.match(PythonParser.CLOSE_SQ_BRACKET);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public typeFunc(): TypeFuncContext {
        let localContext = new TypeFuncContext(this.context, this.state);
        this.enterRule(localContext, 210, PythonParser.RULE_typeFunc);
        let _la: number;
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 1251;
            this.match(PythonParser.FUNC_NAME);
            this.state = 1252;
            this.match(PythonParser.OPEN_SQ_BRACKET);
            this.state = 1253;
            this.match(PythonParser.OPEN_SQ_BRACKET);
            this.state = 1254;
            this.type_();
            this.state = 1259;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            while (_la === 82) {
                {
                {
                this.state = 1255;
                this.match(PythonParser.COMMA);
                this.state = 1256;
                this.type_();
                }
                }
                this.state = 1261;
                this.errorHandler.sync(this);
                _la = this.tokenStream.LA(1);
            }
            this.state = 1262;
            this.match(PythonParser.CLOSE_SQ_BRACKET);
            this.state = 1263;
            this.match(PythonParser.COMMA);
            this.state = 1264;
            this.type_();
            this.state = 1265;
            this.match(PythonParser.CLOSE_SQ_BRACKET);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public typeTuple(): TypeTupleContext {
        let localContext = new TypeTupleContext(this.context, this.state);
        this.enterRule(localContext, 212, PythonParser.RULE_typeTuple);
        let _la: number;
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 1267;
            this.match(PythonParser.TUPLE);
            this.state = 1268;
            this.match(PythonParser.OPEN_SQ_BRACKET);
            this.state = 1269;
            this.type_();
            this.state = 1272;
            this.errorHandler.sync(this);
            _la = this.tokenStream.LA(1);
            do {
                {
                {
                this.state = 1270;
                this.match(PythonParser.COMMA);
                this.state = 1271;
                this.type_();
                }
                }
                this.state = 1274;
                this.errorHandler.sync(this);
                _la = this.tokenStream.LA(1);
            } while (_la === 82);
            this.state = 1276;
            this.match(PythonParser.CLOSE_SQ_BRACKET);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public lambda(): LambdaContext {
        let localContext = new LambdaContext(this.context, this.state);
        this.enterRule(localContext, 214, PythonParser.RULE_lambda);
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 1278;
            this.match(PythonParser.LAMBDA);
            this.state = 1279;
            this.identifierList();
            this.state = 1280;
            this.match(PythonParser.COLON);
            this.state = 1281;
            this.expression(0);
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }
    public keyWords(): KeyWordsContext {
        let localContext = new KeyWordsContext(this.context, this.state);
        this.enterRule(localContext, 216, PythonParser.RULE_keyWords);
        let _la: number;
        try {
            this.enterOuterAlt(localContext, 1);
            {
            this.state = 1283;
            _la = this.tokenStream.LA(1);
            if(!(((((_la - 41)) & ~0x1F) === 0 && ((1 << (_la - 41)) & 2047) !== 0))) {
            this.errorHandler.recoverInline(this);
            }
            else {
                this.errorHandler.reportMatch(this);
                this.consume();
            }
            }
        }
        catch (re) {
            if (re instanceof antlr.RecognitionException) {
                this.errorHandler.reportError(this, re);
                this.errorHandler.recover(this, re);
            } else {
                throw re;
            }
        }
        finally {
            this.exitRule();
        }
        return localContext;
    }

    public override sempred(localContext: antlr.ParserRuleContext | null, ruleIndex: number, predIndex: number): boolean {
        switch (ruleIndex) {
        case 47:
            return this.assignable_sempred(localContext as AssignableContext, predIndex);
        case 75:
            return this.expression_sempred(localContext as ExpressionContext, predIndex);
        case 88:
            return this.term_sempred(localContext as TermContext, predIndex);
        }
        return true;
    }
    private assignable_sempred(localContext: AssignableContext | null, predIndex: number): boolean {
        switch (predIndex) {
        case 0:
            return this.precpred(this.context, 1);
        }
        return true;
    }
    private expression_sempred(localContext: ExpressionContext | null, predIndex: number): boolean {
        switch (predIndex) {
        case 1:
            return this.precpred(this.context, 6);
        case 2:
            return this.precpred(this.context, 5);
        case 3:
            return this.precpred(this.context, 4);
        case 4:
            return this.precpred(this.context, 3);
        case 5:
            return this.precpred(this.context, 1);
        }
        return true;
    }
    private term_sempred(localContext: TermContext | null, predIndex: number): boolean {
        switch (predIndex) {
        case 6:
            return this.precpred(this.context, 2);
        case 7:
            return this.precpred(this.context, 1);
        }
        return true;
    }

    public static readonly _serializedATN: number[] = [
        4,1,131,1286,2,0,7,0,2,1,7,1,2,2,7,2,2,3,7,3,2,4,7,4,2,5,7,5,2,6,
        7,6,2,7,7,7,2,8,7,8,2,9,7,9,2,10,7,10,2,11,7,11,2,12,7,12,2,13,7,
        13,2,14,7,14,2,15,7,15,2,16,7,16,2,17,7,17,2,18,7,18,2,19,7,19,2,
        20,7,20,2,21,7,21,2,22,7,22,2,23,7,23,2,24,7,24,2,25,7,25,2,26,7,
        26,2,27,7,27,2,28,7,28,2,29,7,29,2,30,7,30,2,31,7,31,2,32,7,32,2,
        33,7,33,2,34,7,34,2,35,7,35,2,36,7,36,2,37,7,37,2,38,7,38,2,39,7,
        39,2,40,7,40,2,41,7,41,2,42,7,42,2,43,7,43,2,44,7,44,2,45,7,45,2,
        46,7,46,2,47,7,47,2,48,7,48,2,49,7,49,2,50,7,50,2,51,7,51,2,52,7,
        52,2,53,7,53,2,54,7,54,2,55,7,55,2,56,7,56,2,57,7,57,2,58,7,58,2,
        59,7,59,2,60,7,60,2,61,7,61,2,62,7,62,2,63,7,63,2,64,7,64,2,65,7,
        65,2,66,7,66,2,67,7,67,2,68,7,68,2,69,7,69,2,70,7,70,2,71,7,71,2,
        72,7,72,2,73,7,73,2,74,7,74,2,75,7,75,2,76,7,76,2,77,7,77,2,78,7,
        78,2,79,7,79,2,80,7,80,2,81,7,81,2,82,7,82,2,83,7,83,2,84,7,84,2,
        85,7,85,2,86,7,86,2,87,7,87,2,88,7,88,2,89,7,89,2,90,7,90,2,91,7,
        91,2,92,7,92,2,93,7,93,2,94,7,94,2,95,7,95,2,96,7,96,2,97,7,97,2,
        98,7,98,2,99,7,99,2,100,7,100,2,101,7,101,2,102,7,102,2,103,7,103,
        2,104,7,104,2,105,7,105,2,106,7,106,2,107,7,107,2,108,7,108,1,0,
        5,0,220,8,0,10,0,12,0,223,9,0,1,0,3,0,226,8,0,1,0,5,0,229,8,0,10,
        0,12,0,232,9,0,1,0,1,0,1,1,4,1,237,8,1,11,1,12,1,238,1,2,1,2,1,2,
        1,2,1,2,1,2,1,2,1,2,1,2,3,2,250,8,2,1,3,3,3,253,8,3,1,3,1,3,1,3,
        1,3,1,3,1,3,1,3,1,3,1,3,5,3,264,8,3,10,3,12,3,267,9,3,1,3,1,3,3,
        3,271,8,3,1,3,1,3,1,4,1,4,1,4,1,4,1,5,3,5,280,8,5,1,5,1,5,1,5,1,
        5,3,5,286,8,5,1,5,1,5,1,5,1,5,1,5,3,5,293,8,5,1,5,1,5,5,5,297,8,
        5,10,5,12,5,300,9,5,1,5,1,5,1,5,3,5,305,8,5,1,5,1,5,1,6,3,6,310,
        8,6,1,6,1,6,1,6,1,6,1,6,1,6,1,6,1,6,1,6,1,6,1,6,1,6,1,6,1,6,1,6,
        1,6,1,6,1,6,3,6,330,8,6,1,6,1,6,5,6,334,8,6,10,6,12,6,337,9,6,1,
        6,1,6,3,6,341,8,6,1,6,1,6,1,7,1,7,1,7,3,7,348,8,7,1,8,3,8,351,8,
        8,1,8,1,8,1,8,1,8,3,8,357,8,8,1,8,1,8,1,8,1,8,1,8,3,8,364,8,8,1,
        8,1,8,5,8,368,8,8,10,8,12,8,371,9,8,1,8,1,8,3,8,375,8,8,1,8,1,8,
        1,9,3,9,380,8,9,1,9,1,9,1,9,1,9,3,9,386,8,9,1,9,1,9,1,10,3,10,391,
        8,10,1,10,1,10,1,10,1,10,1,10,1,10,1,10,3,10,400,8,10,1,10,1,10,
        5,10,404,8,10,10,10,12,10,407,9,10,1,10,1,10,3,10,411,8,10,1,10,
        1,10,1,11,3,11,416,8,11,1,11,1,11,1,11,1,11,1,11,1,11,3,11,424,8,
        11,1,11,1,11,3,11,428,8,11,1,11,1,11,1,11,5,11,433,8,11,10,11,12,
        11,436,9,11,1,11,1,11,3,11,440,8,11,1,11,1,11,1,12,1,12,1,12,1,12,
        3,12,448,8,12,1,13,3,13,451,8,13,1,13,1,13,1,13,1,13,1,13,3,13,458,
        8,13,1,13,1,13,1,13,1,13,3,13,464,8,13,1,13,1,13,5,13,468,8,13,10,
        13,12,13,471,9,13,1,13,1,13,3,13,475,8,13,1,13,1,13,1,14,1,14,1,
        14,1,14,1,14,1,14,3,14,485,8,14,1,15,3,15,488,8,15,1,15,1,15,1,15,
        1,16,1,16,1,17,4,17,496,8,17,11,17,12,17,497,1,18,1,18,1,18,1,18,
        1,18,1,18,1,18,1,18,1,18,1,18,1,18,1,18,1,18,3,18,513,8,18,1,19,
        1,19,1,19,1,19,1,19,1,19,1,19,1,19,1,19,3,19,524,8,19,1,20,3,20,
        527,8,20,1,20,1,20,1,20,1,20,1,20,1,20,1,21,3,21,536,8,21,1,21,1,
        21,1,21,1,21,1,21,1,21,1,22,3,22,545,8,22,1,22,1,22,1,22,1,22,3,
        22,551,8,22,1,22,1,22,1,22,5,22,556,8,22,10,22,12,22,559,9,22,1,
        22,3,22,562,8,22,1,22,1,22,3,22,566,8,22,1,22,1,22,1,23,5,23,571,
        8,23,10,23,12,23,574,9,23,1,24,3,24,577,8,24,1,24,1,24,1,24,1,24,
        3,24,583,8,24,1,24,1,24,5,24,587,8,24,10,24,12,24,590,9,24,1,24,
        3,24,593,8,24,1,25,3,25,596,8,25,1,25,1,25,1,25,3,25,601,8,25,1,
        25,1,25,5,25,605,8,25,10,25,12,25,608,9,25,1,25,3,25,611,8,25,1,
        26,3,26,614,8,26,1,26,1,26,1,26,1,26,3,26,620,8,26,1,26,1,26,5,26,
        624,8,26,10,26,12,26,627,9,26,1,26,1,26,3,26,631,8,26,1,26,1,26,
        1,27,3,27,636,8,27,1,27,1,27,1,27,1,27,1,27,1,27,3,27,644,8,27,1,
        27,1,27,5,27,648,8,27,10,27,12,27,651,9,27,1,27,1,27,3,27,655,8,
        27,1,27,1,27,1,28,3,28,660,8,28,1,28,1,28,3,28,664,8,28,1,28,1,28,
        1,29,3,29,669,8,29,1,29,1,29,1,29,3,29,674,8,29,1,29,1,29,1,29,4,
        29,679,8,29,11,29,12,29,680,1,29,1,29,3,29,685,8,29,1,29,1,29,1,
        30,5,30,690,8,30,10,30,12,30,693,9,30,1,31,3,31,696,8,31,1,31,1,
        31,1,31,1,31,1,31,1,31,3,31,704,8,31,1,31,1,31,5,31,708,8,31,10,
        31,12,31,711,9,31,1,31,3,31,714,8,31,1,32,3,32,717,8,32,1,32,1,32,
        1,32,1,32,1,32,1,32,3,32,725,8,32,1,32,1,32,1,33,1,33,1,33,3,33,
        732,8,33,1,34,3,34,735,8,34,1,34,1,34,1,34,1,34,1,34,1,34,1,34,1,
        34,1,34,3,34,746,8,34,1,34,1,34,1,35,1,35,1,35,3,35,753,8,35,1,35,
        1,35,1,36,4,36,758,8,36,11,36,12,36,759,1,37,1,37,1,37,1,37,1,37,
        3,37,767,8,37,1,38,3,38,770,8,38,1,38,1,38,1,38,1,38,1,38,1,38,1,
        38,1,38,1,38,3,38,781,8,38,1,38,3,38,784,8,38,1,38,1,38,5,38,788,
        8,38,10,38,12,38,791,9,38,1,38,1,38,1,38,1,39,3,39,797,8,39,1,39,
        1,39,1,39,1,39,1,39,3,39,804,8,39,1,39,3,39,807,8,39,1,39,3,39,810,
        8,39,1,39,1,39,1,40,3,40,815,8,40,1,40,1,40,1,40,1,40,1,40,1,40,
        1,40,1,40,1,40,3,40,826,8,40,1,40,1,40,5,40,830,8,40,10,40,12,40,
        833,9,40,1,40,1,40,1,40,3,40,838,8,40,1,40,1,40,1,41,3,41,843,8,
        41,1,41,1,41,1,41,1,41,1,41,1,41,1,41,1,41,1,41,3,41,854,8,41,1,
        41,1,41,5,41,858,8,41,10,41,12,41,861,9,41,1,41,1,41,3,41,865,8,
        41,1,41,1,41,1,42,3,42,870,8,42,1,42,1,42,1,42,1,42,1,42,1,42,1,
        42,1,42,1,42,1,42,1,42,1,42,1,42,3,42,885,8,42,1,42,1,42,1,43,3,
        43,890,8,43,1,43,1,43,1,43,1,43,1,43,1,43,1,43,1,43,1,43,1,43,1,
        43,3,43,903,8,43,1,43,1,43,1,43,3,43,908,8,43,1,43,1,43,1,44,1,44,
        1,45,1,45,1,46,1,46,1,47,1,47,1,47,1,47,1,47,3,47,923,8,47,1,47,
        1,47,5,47,927,8,47,10,47,12,47,930,9,47,1,48,1,48,1,49,1,49,1,50,
        1,50,1,51,1,51,1,51,1,51,1,51,1,51,1,51,3,51,945,8,51,1,52,1,52,
        1,52,1,52,3,52,951,8,52,1,53,1,53,1,53,5,53,956,8,53,10,53,12,53,
        959,9,53,1,54,1,54,3,54,963,8,54,1,55,1,55,1,55,5,55,968,8,55,10,
        55,12,55,971,9,55,1,56,1,56,1,56,1,56,1,56,3,56,978,8,56,1,57,1,
        57,1,57,5,57,983,8,57,10,57,12,57,986,9,57,1,58,1,58,1,58,5,58,991,
        8,58,10,58,12,58,994,9,58,1,59,3,59,997,8,59,1,59,1,59,1,59,1,59,
        1,59,1,60,1,60,1,61,1,61,1,61,1,61,3,61,1010,8,61,1,62,1,62,1,63,
        1,63,1,64,1,64,1,64,1,64,1,64,1,64,3,64,1022,8,64,1,65,1,65,3,65,
        1026,8,65,1,66,1,66,1,66,3,66,1031,8,66,1,67,1,67,1,68,1,68,1,69,
        1,69,5,69,1039,8,69,10,69,12,69,1042,9,69,1,69,1,69,1,70,1,70,3,
        70,1048,8,70,1,71,4,71,1051,8,71,11,71,12,71,1052,1,72,1,72,1,72,
        1,72,1,73,1,73,1,73,1,73,1,74,1,74,1,74,1,74,1,75,1,75,1,75,1,75,
        3,75,1071,8,75,1,75,1,75,1,75,1,75,1,75,1,75,1,75,3,75,1080,8,75,
        1,75,1,75,1,75,1,75,1,75,3,75,1087,8,75,1,75,1,75,1,75,1,75,1,75,
        1,75,1,75,1,75,1,75,3,75,1098,8,75,1,75,1,75,1,75,1,75,1,75,1,75,
        1,75,5,75,1107,8,75,10,75,12,75,1110,9,75,1,75,1,75,1,75,5,75,1115,
        8,75,10,75,12,75,1118,9,75,1,76,1,76,1,77,1,77,1,78,1,78,1,79,1,
        79,1,80,1,80,1,81,1,81,1,82,1,82,1,83,1,83,1,84,1,84,1,85,1,85,1,
        86,1,86,1,87,1,87,1,87,1,87,1,87,3,87,1147,8,87,1,88,1,88,1,88,1,
        88,1,88,1,88,1,88,1,88,1,88,1,88,3,88,1159,8,88,1,88,1,88,1,88,1,
        88,1,88,5,88,1166,8,88,10,88,12,88,1169,9,88,1,89,1,89,3,89,1173,
        8,89,1,90,1,90,1,91,1,91,1,91,1,91,1,92,1,92,3,92,1183,8,92,1,93,
        1,93,1,93,1,94,1,94,1,94,1,95,1,95,1,95,1,95,1,96,1,96,1,96,1,96,
        1,97,1,97,1,97,1,97,1,98,1,98,1,98,1,98,1,99,1,99,1,99,5,99,1210,
        8,99,10,99,12,99,1213,9,99,1,100,1,100,1,100,1,100,1,101,1,101,1,
        101,3,101,1222,8,101,1,101,1,101,1,102,1,102,1,102,3,102,1229,8,
        102,1,102,1,102,1,103,1,103,3,103,1235,8,103,1,103,1,103,1,103,1,
        104,1,104,1,104,1,104,1,104,5,104,1245,8,104,10,104,12,104,1248,
        9,104,1,104,1,104,1,105,1,105,1,105,1,105,1,105,1,105,5,105,1258,
        8,105,10,105,12,105,1261,9,105,1,105,1,105,1,105,1,105,1,105,1,106,
        1,106,1,106,1,106,1,106,4,106,1273,8,106,11,106,12,106,1274,1,106,
        1,106,1,107,1,107,1,107,1,107,1,107,1,108,1,108,1,108,0,3,94,150,
        176,109,0,2,4,6,8,10,12,14,16,18,20,22,24,26,28,30,32,34,36,38,40,
        42,44,46,48,50,52,54,56,58,60,62,64,66,68,70,72,74,76,78,80,82,84,
        86,88,90,92,94,96,98,100,102,104,106,108,110,112,114,116,118,120,
        122,124,126,128,130,132,134,136,138,140,142,144,146,148,150,152,
        154,156,158,160,162,164,166,168,170,172,174,176,178,180,182,184,
        186,188,190,192,194,196,198,200,202,204,206,208,210,212,214,216,
        0,3,2,0,95,95,97,97,1,0,97,98,1,0,41,51,1391,0,221,1,0,0,0,2,236,
        1,0,0,0,4,249,1,0,0,0,6,252,1,0,0,0,8,274,1,0,0,0,10,279,1,0,0,0,
        12,309,1,0,0,0,14,347,1,0,0,0,16,350,1,0,0,0,18,379,1,0,0,0,20,390,
        1,0,0,0,22,415,1,0,0,0,24,447,1,0,0,0,26,450,1,0,0,0,28,484,1,0,
        0,0,30,487,1,0,0,0,32,492,1,0,0,0,34,495,1,0,0,0,36,512,1,0,0,0,
        38,523,1,0,0,0,40,526,1,0,0,0,42,535,1,0,0,0,44,544,1,0,0,0,46,572,
        1,0,0,0,48,576,1,0,0,0,50,595,1,0,0,0,52,613,1,0,0,0,54,635,1,0,
        0,0,56,659,1,0,0,0,58,668,1,0,0,0,60,691,1,0,0,0,62,695,1,0,0,0,
        64,716,1,0,0,0,66,731,1,0,0,0,68,734,1,0,0,0,70,749,1,0,0,0,72,757,
        1,0,0,0,74,766,1,0,0,0,76,769,1,0,0,0,78,796,1,0,0,0,80,814,1,0,
        0,0,82,842,1,0,0,0,84,869,1,0,0,0,86,889,1,0,0,0,88,911,1,0,0,0,
        90,913,1,0,0,0,92,915,1,0,0,0,94,922,1,0,0,0,96,931,1,0,0,0,98,933,
        1,0,0,0,100,935,1,0,0,0,102,944,1,0,0,0,104,950,1,0,0,0,106,952,
        1,0,0,0,108,962,1,0,0,0,110,964,1,0,0,0,112,972,1,0,0,0,114,979,
        1,0,0,0,116,987,1,0,0,0,118,996,1,0,0,0,120,1003,1,0,0,0,122,1009,
        1,0,0,0,124,1011,1,0,0,0,126,1013,1,0,0,0,128,1021,1,0,0,0,130,1025,
        1,0,0,0,132,1030,1,0,0,0,134,1032,1,0,0,0,136,1034,1,0,0,0,138,1036,
        1,0,0,0,140,1047,1,0,0,0,142,1050,1,0,0,0,144,1054,1,0,0,0,146,1058,
        1,0,0,0,148,1062,1,0,0,0,150,1070,1,0,0,0,152,1119,1,0,0,0,154,1121,
        1,0,0,0,156,1123,1,0,0,0,158,1125,1,0,0,0,160,1127,1,0,0,0,162,1129,
        1,0,0,0,164,1131,1,0,0,0,166,1133,1,0,0,0,168,1135,1,0,0,0,170,1137,
        1,0,0,0,172,1139,1,0,0,0,174,1146,1,0,0,0,176,1158,1,0,0,0,178,1172,
        1,0,0,0,180,1174,1,0,0,0,182,1176,1,0,0,0,184,1182,1,0,0,0,186,1184,
        1,0,0,0,188,1187,1,0,0,0,190,1190,1,0,0,0,192,1194,1,0,0,0,194,1198,
        1,0,0,0,196,1202,1,0,0,0,198,1206,1,0,0,0,200,1214,1,0,0,0,202,1218,
        1,0,0,0,204,1225,1,0,0,0,206,1234,1,0,0,0,208,1239,1,0,0,0,210,1251,
        1,0,0,0,212,1267,1,0,0,0,214,1278,1,0,0,0,216,1283,1,0,0,0,218,220,
        3,4,2,0,219,218,1,0,0,0,220,223,1,0,0,0,221,219,1,0,0,0,221,222,
        1,0,0,0,222,225,1,0,0,0,223,221,1,0,0,0,224,226,3,8,4,0,225,224,
        1,0,0,0,225,226,1,0,0,0,226,230,1,0,0,0,227,229,5,94,0,0,228,227,
        1,0,0,0,229,232,1,0,0,0,230,228,1,0,0,0,230,231,1,0,0,0,231,233,
        1,0,0,0,232,230,1,0,0,0,233,234,5,0,0,1,234,1,1,0,0,0,235,237,3,
        4,2,0,236,235,1,0,0,0,237,238,1,0,0,0,238,236,1,0,0,0,238,239,1,
        0,0,0,239,3,1,0,0,0,240,250,3,6,3,0,241,250,3,10,5,0,242,250,3,12,
        6,0,243,250,3,16,8,0,244,250,3,18,9,0,245,250,3,20,10,0,246,250,
        3,22,11,0,247,250,3,26,13,0,248,250,3,30,15,0,249,240,1,0,0,0,249,
        241,1,0,0,0,249,242,1,0,0,0,249,243,1,0,0,0,249,244,1,0,0,0,249,
        245,1,0,0,0,249,246,1,0,0,0,249,247,1,0,0,0,249,248,1,0,0,0,250,
        5,1,0,0,0,251,253,5,109,0,0,252,251,1,0,0,0,252,253,1,0,0,0,253,
        254,1,0,0,0,254,255,5,42,0,0,255,256,5,8,0,0,256,257,5,79,0,0,257,
        258,5,80,0,0,258,259,5,69,0,0,259,260,5,45,0,0,260,261,5,83,0,0,
        261,265,5,94,0,0,262,264,3,38,19,0,263,262,1,0,0,0,264,267,1,0,0,
        0,265,263,1,0,0,0,265,266,1,0,0,0,266,268,1,0,0,0,267,265,1,0,0,
        0,268,270,5,111,0,0,269,271,5,110,0,0,270,269,1,0,0,0,270,271,1,
        0,0,0,271,272,1,0,0,0,272,273,5,94,0,0,273,7,1,0,0,0,274,275,5,8,
        0,0,275,276,5,79,0,0,276,277,5,80,0,0,277,9,1,0,0,0,278,280,5,109,
        0,0,279,278,1,0,0,0,279,280,1,0,0,0,280,281,1,0,0,0,281,282,5,42,
        0,0,282,283,3,96,48,0,283,285,5,79,0,0,284,286,3,110,55,0,285,284,
        1,0,0,0,285,286,1,0,0,0,286,287,1,0,0,0,287,288,5,80,0,0,288,289,
        5,69,0,0,289,290,3,122,61,0,290,292,5,83,0,0,291,293,3,32,16,0,292,
        291,1,0,0,0,292,293,1,0,0,0,293,294,1,0,0,0,294,298,5,94,0,0,295,
        297,3,38,19,0,296,295,1,0,0,0,297,300,1,0,0,0,298,296,1,0,0,0,298,
        299,1,0,0,0,299,301,1,0,0,0,300,298,1,0,0,0,301,302,3,70,35,0,302,
        304,5,112,0,0,303,305,5,110,0,0,304,303,1,0,0,0,304,305,1,0,0,0,
        305,306,1,0,0,0,306,307,5,94,0,0,307,11,1,0,0,0,308,310,5,109,0,
        0,309,308,1,0,0,0,309,310,1,0,0,0,310,311,1,0,0,0,311,312,5,1,0,
        0,312,313,3,100,50,0,313,314,5,79,0,0,314,315,5,50,0,0,315,316,5,
        80,0,0,316,317,5,83,0,0,317,318,5,94,0,0,318,319,5,42,0,0,319,320,
        3,98,49,0,320,321,5,79,0,0,321,322,5,73,0,0,322,323,5,83,0,0,323,
        324,3,100,50,0,324,325,5,80,0,0,325,326,5,69,0,0,326,327,5,45,0,
        0,327,329,5,83,0,0,328,330,3,32,16,0,329,328,1,0,0,0,329,330,1,0,
        0,0,330,331,1,0,0,0,331,335,5,94,0,0,332,334,3,14,7,0,333,332,1,
        0,0,0,334,337,1,0,0,0,335,333,1,0,0,0,335,336,1,0,0,0,336,338,1,
        0,0,0,337,335,1,0,0,0,338,340,5,113,0,0,339,341,5,110,0,0,340,339,
        1,0,0,0,340,341,1,0,0,0,341,342,1,0,0,0,342,343,5,94,0,0,343,13,
        1,0,0,0,344,348,3,68,34,0,345,348,3,40,20,0,346,348,3,30,15,0,347,
        344,1,0,0,0,347,345,1,0,0,0,347,346,1,0,0,0,348,15,1,0,0,0,349,351,
        5,109,0,0,350,349,1,0,0,0,350,351,1,0,0,0,351,352,1,0,0,0,352,353,
        5,42,0,0,353,354,3,96,48,0,354,356,5,79,0,0,355,357,3,110,55,0,356,
        355,1,0,0,0,356,357,1,0,0,0,357,358,1,0,0,0,358,359,5,80,0,0,359,
        360,5,69,0,0,360,361,5,45,0,0,361,363,5,83,0,0,362,364,3,32,16,0,
        363,362,1,0,0,0,363,364,1,0,0,0,364,365,1,0,0,0,365,369,5,94,0,0,
        366,368,3,38,19,0,367,366,1,0,0,0,368,371,1,0,0,0,369,367,1,0,0,
        0,369,370,1,0,0,0,370,372,1,0,0,0,371,369,1,0,0,0,372,374,5,114,
        0,0,373,375,5,110,0,0,374,373,1,0,0,0,374,375,1,0,0,0,375,376,1,
        0,0,0,376,377,5,94,0,0,377,17,1,0,0,0,378,380,5,108,0,0,379,378,
        1,0,0,0,379,380,1,0,0,0,380,381,1,0,0,0,381,382,3,90,45,0,382,383,
        5,74,0,0,383,385,3,104,52,0,384,386,3,32,16,0,385,384,1,0,0,0,385,
        386,1,0,0,0,386,387,1,0,0,0,387,388,5,94,0,0,388,19,1,0,0,0,389,
        391,5,109,0,0,390,389,1,0,0,0,390,391,1,0,0,0,391,392,1,0,0,0,392,
        393,5,1,0,0,393,394,3,102,51,0,394,395,5,79,0,0,395,396,5,49,0,0,
        396,397,5,80,0,0,397,399,5,83,0,0,398,400,3,32,16,0,399,398,1,0,
        0,0,399,400,1,0,0,0,400,401,1,0,0,0,401,405,5,94,0,0,402,404,3,118,
        59,0,403,402,1,0,0,0,404,407,1,0,0,0,405,403,1,0,0,0,405,406,1,0,
        0,0,406,408,1,0,0,0,407,405,1,0,0,0,408,410,5,115,0,0,409,411,5,
        110,0,0,410,409,1,0,0,0,410,411,1,0,0,0,411,412,1,0,0,0,412,413,
        5,94,0,0,413,21,1,0,0,0,414,416,5,109,0,0,415,414,1,0,0,0,415,416,
        1,0,0,0,416,417,1,0,0,0,417,418,5,1,0,0,418,423,3,102,51,0,419,420,
        5,79,0,0,420,421,3,102,51,0,421,422,5,80,0,0,422,424,1,0,0,0,423,
        419,1,0,0,0,423,424,1,0,0,0,424,425,1,0,0,0,425,427,5,83,0,0,426,
        428,3,32,16,0,427,426,1,0,0,0,427,428,1,0,0,0,428,429,1,0,0,0,429,
        430,5,94,0,0,430,434,3,76,38,0,431,433,3,24,12,0,432,431,1,0,0,0,
        433,436,1,0,0,0,434,432,1,0,0,0,434,435,1,0,0,0,435,437,1,0,0,0,
        436,434,1,0,0,0,437,439,5,116,0,0,438,440,5,110,0,0,439,438,1,0,
        0,0,439,440,1,0,0,0,440,441,1,0,0,0,441,442,5,94,0,0,442,23,1,0,
        0,0,443,448,3,78,39,0,444,448,3,80,40,0,445,448,3,82,41,0,446,448,
        3,30,15,0,447,443,1,0,0,0,447,444,1,0,0,0,447,445,1,0,0,0,447,446,
        1,0,0,0,448,25,1,0,0,0,449,451,5,109,0,0,450,449,1,0,0,0,450,451,
        1,0,0,0,451,452,1,0,0,0,452,453,5,1,0,0,453,454,3,102,51,0,454,457,
        5,79,0,0,455,458,3,102,51,0,456,458,5,48,0,0,457,455,1,0,0,0,457,
        456,1,0,0,0,458,459,1,0,0,0,459,460,5,80,0,0,460,461,1,0,0,0,461,
        463,5,83,0,0,462,464,3,32,16,0,463,462,1,0,0,0,463,464,1,0,0,0,464,
        465,1,0,0,0,465,469,5,94,0,0,466,468,3,28,14,0,467,466,1,0,0,0,468,
        471,1,0,0,0,469,467,1,0,0,0,469,470,1,0,0,0,470,472,1,0,0,0,471,
        469,1,0,0,0,472,474,5,116,0,0,473,475,5,110,0,0,474,473,1,0,0,0,
        474,475,1,0,0,0,475,476,1,0,0,0,476,477,5,94,0,0,477,27,1,0,0,0,
        478,485,3,78,39,0,479,485,3,80,40,0,480,485,3,82,41,0,481,485,3,
        84,42,0,482,485,3,86,43,0,483,485,3,30,15,0,484,478,1,0,0,0,484,
        479,1,0,0,0,484,480,1,0,0,0,484,481,1,0,0,0,484,482,1,0,0,0,484,
        483,1,0,0,0,485,29,1,0,0,0,486,488,5,108,0,0,487,486,1,0,0,0,487,
        488,1,0,0,0,488,489,1,0,0,0,489,490,3,32,16,0,490,491,5,94,0,0,491,
        31,1,0,0,0,492,493,5,128,0,0,493,33,1,0,0,0,494,496,3,36,18,0,495,
        494,1,0,0,0,496,497,1,0,0,0,497,495,1,0,0,0,497,498,1,0,0,0,498,
        35,1,0,0,0,499,513,3,40,20,0,500,513,3,68,34,0,501,513,3,42,21,0,
        502,513,3,44,22,0,503,513,3,48,24,0,504,513,3,50,25,0,505,513,3,
        52,26,0,506,513,3,54,27,0,507,513,3,56,28,0,508,513,3,58,29,0,509,
        513,3,62,31,0,510,513,3,64,32,0,511,513,3,30,15,0,512,499,1,0,0,
        0,512,500,1,0,0,0,512,501,1,0,0,0,512,502,1,0,0,0,512,503,1,0,0,
        0,512,504,1,0,0,0,512,505,1,0,0,0,512,506,1,0,0,0,512,507,1,0,0,
        0,512,508,1,0,0,0,512,509,1,0,0,0,512,510,1,0,0,0,512,511,1,0,0,
        0,513,37,1,0,0,0,514,524,3,40,20,0,515,524,3,42,21,0,516,524,3,44,
        22,0,517,524,3,52,26,0,518,524,3,54,27,0,519,524,3,56,28,0,520,524,
        3,58,29,0,521,524,3,64,32,0,522,524,3,30,15,0,523,514,1,0,0,0,523,
        515,1,0,0,0,523,516,1,0,0,0,523,517,1,0,0,0,523,518,1,0,0,0,523,
        519,1,0,0,0,523,520,1,0,0,0,523,521,1,0,0,0,523,522,1,0,0,0,524,
        39,1,0,0,0,525,527,5,108,0,0,526,525,1,0,0,0,526,527,1,0,0,0,527,
        528,1,0,0,0,528,529,3,90,45,0,529,530,5,74,0,0,530,531,3,150,75,
        0,531,532,5,125,0,0,532,533,5,94,0,0,533,41,1,0,0,0,534,536,5,108,
        0,0,535,534,1,0,0,0,535,536,1,0,0,0,536,537,1,0,0,0,537,538,3,94,
        47,0,538,539,5,74,0,0,539,540,3,150,75,0,540,541,5,124,0,0,541,542,
        5,94,0,0,542,43,1,0,0,0,543,545,5,109,0,0,544,543,1,0,0,0,544,545,
        1,0,0,0,545,546,1,0,0,0,546,547,5,5,0,0,547,548,3,150,75,0,548,550,
        5,83,0,0,549,551,3,32,16,0,550,549,1,0,0,0,550,551,1,0,0,0,551,552,
        1,0,0,0,552,553,5,94,0,0,553,557,3,46,23,0,554,556,3,48,24,0,555,
        554,1,0,0,0,556,559,1,0,0,0,557,555,1,0,0,0,557,558,1,0,0,0,558,
        561,1,0,0,0,559,557,1,0,0,0,560,562,3,50,25,0,561,560,1,0,0,0,561,
        562,1,0,0,0,562,563,1,0,0,0,563,565,5,117,0,0,564,566,5,110,0,0,
        565,564,1,0,0,0,565,566,1,0,0,0,566,567,1,0,0,0,567,568,5,94,0,0,
        568,45,1,0,0,0,569,571,3,38,19,0,570,569,1,0,0,0,571,574,1,0,0,0,
        572,570,1,0,0,0,572,573,1,0,0,0,573,47,1,0,0,0,574,572,1,0,0,0,575,
        577,5,109,0,0,576,575,1,0,0,0,576,577,1,0,0,0,577,578,1,0,0,0,578,
        579,5,2,0,0,579,580,3,150,75,0,580,582,5,83,0,0,581,583,3,32,16,
        0,582,581,1,0,0,0,582,583,1,0,0,0,583,584,1,0,0,0,584,588,5,94,0,
        0,585,587,3,38,19,0,586,585,1,0,0,0,587,590,1,0,0,0,588,586,1,0,
        0,0,588,589,1,0,0,0,589,592,1,0,0,0,590,588,1,0,0,0,591,593,5,110,
        0,0,592,591,1,0,0,0,592,593,1,0,0,0,593,49,1,0,0,0,594,596,5,109,
        0,0,595,594,1,0,0,0,595,596,1,0,0,0,596,597,1,0,0,0,597,598,5,3,
        0,0,598,600,5,83,0,0,599,601,3,32,16,0,600,599,1,0,0,0,600,601,1,
        0,0,0,601,602,1,0,0,0,602,606,5,94,0,0,603,605,3,38,19,0,604,603,
        1,0,0,0,605,608,1,0,0,0,606,604,1,0,0,0,606,607,1,0,0,0,607,610,
        1,0,0,0,608,606,1,0,0,0,609,611,5,110,0,0,610,609,1,0,0,0,610,611,
        1,0,0,0,611,51,1,0,0,0,612,614,5,109,0,0,613,612,1,0,0,0,613,614,
        1,0,0,0,614,615,1,0,0,0,615,616,5,11,0,0,616,617,3,150,75,0,617,
        619,5,83,0,0,618,620,3,32,16,0,619,618,1,0,0,0,619,620,1,0,0,0,620,
        621,1,0,0,0,621,625,5,94,0,0,622,624,3,38,19,0,623,622,1,0,0,0,624,
        627,1,0,0,0,625,623,1,0,0,0,625,626,1,0,0,0,626,628,1,0,0,0,627,
        625,1,0,0,0,628,630,5,118,0,0,629,631,5,110,0,0,630,629,1,0,0,0,
        630,631,1,0,0,0,631,632,1,0,0,0,632,633,5,94,0,0,633,53,1,0,0,0,
        634,636,5,109,0,0,635,634,1,0,0,0,635,636,1,0,0,0,636,637,1,0,0,
        0,637,638,5,4,0,0,638,639,3,90,45,0,639,640,5,6,0,0,640,641,3,150,
        75,0,641,643,5,83,0,0,642,644,3,32,16,0,643,642,1,0,0,0,643,644,
        1,0,0,0,644,645,1,0,0,0,645,649,5,94,0,0,646,648,3,38,19,0,647,646,
        1,0,0,0,648,651,1,0,0,0,649,647,1,0,0,0,649,650,1,0,0,0,650,652,
        1,0,0,0,651,649,1,0,0,0,652,654,5,119,0,0,653,655,5,110,0,0,654,
        653,1,0,0,0,654,655,1,0,0,0,655,656,1,0,0,0,656,657,5,94,0,0,657,
        55,1,0,0,0,658,660,5,108,0,0,659,658,1,0,0,0,659,660,1,0,0,0,660,
        661,1,0,0,0,661,663,3,176,88,0,662,664,3,32,16,0,663,662,1,0,0,0,
        663,664,1,0,0,0,664,665,1,0,0,0,665,666,5,94,0,0,666,57,1,0,0,0,
        667,669,5,109,0,0,668,667,1,0,0,0,668,669,1,0,0,0,669,670,1,0,0,
        0,670,671,5,10,0,0,671,673,5,83,0,0,672,674,3,32,16,0,673,672,1,
        0,0,0,673,674,1,0,0,0,674,675,1,0,0,0,675,676,5,94,0,0,676,678,3,
        60,30,0,677,679,3,62,31,0,678,677,1,0,0,0,679,680,1,0,0,0,680,678,
        1,0,0,0,680,681,1,0,0,0,681,682,1,0,0,0,682,684,5,120,0,0,683,685,
        5,110,0,0,684,683,1,0,0,0,684,685,1,0,0,0,685,686,1,0,0,0,686,687,
        5,94,0,0,687,59,1,0,0,0,688,690,3,38,19,0,689,688,1,0,0,0,690,693,
        1,0,0,0,691,689,1,0,0,0,691,692,1,0,0,0,692,61,1,0,0,0,693,691,1,
        0,0,0,694,696,5,109,0,0,695,694,1,0,0,0,695,696,1,0,0,0,696,697,
        1,0,0,0,697,698,5,43,0,0,698,699,3,102,51,0,699,700,5,41,0,0,700,
        701,3,90,45,0,701,703,5,83,0,0,702,704,3,32,16,0,703,702,1,0,0,0,
        703,704,1,0,0,0,704,705,1,0,0,0,705,709,5,94,0,0,706,708,3,38,19,
        0,707,706,1,0,0,0,708,711,1,0,0,0,709,707,1,0,0,0,709,710,1,0,0,
        0,710,713,1,0,0,0,711,709,1,0,0,0,712,714,5,110,0,0,713,712,1,0,
        0,0,713,714,1,0,0,0,714,63,1,0,0,0,715,717,5,108,0,0,716,715,1,0,
        0,0,716,717,1,0,0,0,717,718,1,0,0,0,718,719,5,47,0,0,719,720,3,102,
        51,0,720,721,5,79,0,0,721,722,3,66,33,0,722,724,5,80,0,0,723,725,
        3,32,16,0,724,723,1,0,0,0,724,725,1,0,0,0,725,726,1,0,0,0,726,727,
        5,94,0,0,727,65,1,0,0,0,728,732,3,136,68,0,729,732,3,138,69,0,730,
        732,3,92,46,0,731,728,1,0,0,0,731,729,1,0,0,0,731,730,1,0,0,0,732,
        67,1,0,0,0,733,735,5,108,0,0,734,733,1,0,0,0,734,735,1,0,0,0,735,
        736,1,0,0,0,736,737,5,73,0,0,737,738,5,81,0,0,738,739,5,40,0,0,739,
        740,5,79,0,0,740,741,3,124,62,0,741,742,5,82,0,0,742,743,3,126,63,
        0,743,745,5,80,0,0,744,746,3,32,16,0,745,744,1,0,0,0,745,746,1,0,
        0,0,746,747,1,0,0,0,747,748,5,94,0,0,748,69,1,0,0,0,749,750,5,9,
        0,0,750,752,3,150,75,0,751,753,3,32,16,0,752,751,1,0,0,0,752,753,
        1,0,0,0,753,754,1,0,0,0,754,755,5,94,0,0,755,71,1,0,0,0,756,758,
        3,74,37,0,757,756,1,0,0,0,758,759,1,0,0,0,759,757,1,0,0,0,759,760,
        1,0,0,0,760,73,1,0,0,0,761,767,3,78,39,0,762,767,3,80,40,0,763,767,
        3,82,41,0,764,767,3,84,42,0,765,767,3,86,43,0,766,761,1,0,0,0,766,
        762,1,0,0,0,766,763,1,0,0,0,766,764,1,0,0,0,766,765,1,0,0,0,767,
        75,1,0,0,0,768,770,5,109,0,0,769,768,1,0,0,0,769,770,1,0,0,0,770,
        771,1,0,0,0,771,772,5,42,0,0,772,773,5,44,0,0,773,774,5,79,0,0,774,
        775,3,112,56,0,775,776,5,80,0,0,776,777,5,69,0,0,777,778,5,45,0,
        0,778,780,5,83,0,0,779,781,3,32,16,0,780,779,1,0,0,0,780,781,1,0,
        0,0,781,783,1,0,0,0,782,784,5,110,0,0,783,782,1,0,0,0,783,784,1,
        0,0,0,784,785,1,0,0,0,785,789,5,94,0,0,786,788,3,38,19,0,787,786,
        1,0,0,0,788,791,1,0,0,0,789,787,1,0,0,0,789,790,1,0,0,0,790,792,
        1,0,0,0,791,789,1,0,0,0,792,793,5,121,0,0,793,794,5,94,0,0,794,77,
        1,0,0,0,795,797,5,108,0,0,796,795,1,0,0,0,796,797,1,0,0,0,797,798,
        1,0,0,0,798,799,3,90,45,0,799,800,5,83,0,0,800,803,3,122,61,0,801,
        802,5,74,0,0,802,804,3,104,52,0,803,801,1,0,0,0,803,804,1,0,0,0,
        804,806,1,0,0,0,805,807,5,126,0,0,806,805,1,0,0,0,806,807,1,0,0,
        0,807,809,1,0,0,0,808,810,3,32,16,0,809,808,1,0,0,0,809,810,1,0,
        0,0,810,811,1,0,0,0,811,812,5,94,0,0,812,79,1,0,0,0,813,815,5,109,
        0,0,814,813,1,0,0,0,814,815,1,0,0,0,815,816,1,0,0,0,816,817,5,42,
        0,0,817,818,3,96,48,0,818,819,5,79,0,0,819,820,3,112,56,0,820,821,
        5,80,0,0,821,822,5,69,0,0,822,823,3,122,61,0,823,825,5,83,0,0,824,
        826,5,126,0,0,825,824,1,0,0,0,825,826,1,0,0,0,826,827,1,0,0,0,827,
        831,5,94,0,0,828,830,3,38,19,0,829,828,1,0,0,0,830,833,1,0,0,0,831,
        829,1,0,0,0,831,832,1,0,0,0,832,834,1,0,0,0,833,831,1,0,0,0,834,
        835,3,70,35,0,835,837,5,112,0,0,836,838,5,110,0,0,837,836,1,0,0,
        0,837,838,1,0,0,0,838,839,1,0,0,0,839,840,5,94,0,0,840,81,1,0,0,
        0,841,843,5,109,0,0,842,841,1,0,0,0,842,843,1,0,0,0,843,844,1,0,
        0,0,844,845,5,42,0,0,845,846,3,96,48,0,846,847,5,79,0,0,847,848,
        3,112,56,0,848,849,5,80,0,0,849,850,5,69,0,0,850,851,5,45,0,0,851,
        853,5,83,0,0,852,854,5,126,0,0,853,852,1,0,0,0,853,854,1,0,0,0,854,
        855,1,0,0,0,855,859,5,94,0,0,856,858,3,38,19,0,857,856,1,0,0,0,858,
        861,1,0,0,0,859,857,1,0,0,0,859,860,1,0,0,0,860,862,1,0,0,0,861,
        859,1,0,0,0,862,864,5,114,0,0,863,865,5,110,0,0,864,863,1,0,0,0,
        864,865,1,0,0,0,865,866,1,0,0,0,866,867,5,94,0,0,867,83,1,0,0,0,
        868,870,5,108,0,0,869,868,1,0,0,0,869,870,1,0,0,0,870,871,1,0,0,
        0,871,872,5,127,0,0,872,873,5,94,0,0,873,874,5,42,0,0,874,875,3,
        96,48,0,875,876,5,79,0,0,876,877,3,112,56,0,877,878,5,80,0,0,878,
        879,5,69,0,0,879,880,3,122,61,0,880,881,5,83,0,0,881,882,5,94,0,
        0,882,884,5,46,0,0,883,885,3,32,16,0,884,883,1,0,0,0,884,885,1,0,
        0,0,885,886,1,0,0,0,886,887,5,94,0,0,887,85,1,0,0,0,888,890,5,108,
        0,0,889,888,1,0,0,0,889,890,1,0,0,0,890,891,1,0,0,0,891,892,5,127,
        0,0,892,893,5,94,0,0,893,894,5,42,0,0,894,895,3,96,48,0,895,896,
        5,79,0,0,896,897,3,112,56,0,897,898,5,80,0,0,898,899,5,69,0,0,899,
        900,5,45,0,0,900,902,5,83,0,0,901,903,5,126,0,0,902,901,1,0,0,0,
        902,903,1,0,0,0,903,904,1,0,0,0,904,905,5,94,0,0,905,907,5,46,0,
        0,906,908,3,32,16,0,907,906,1,0,0,0,907,908,1,0,0,0,908,909,1,0,
        0,0,909,910,5,94,0,0,910,87,1,0,0,0,911,912,7,0,0,0,912,89,1,0,0,
        0,913,914,3,88,44,0,914,91,1,0,0,0,915,916,3,88,44,0,916,93,1,0,
        0,0,917,918,6,47,-1,0,918,923,3,92,46,0,919,920,5,73,0,0,920,921,
        5,81,0,0,921,923,3,92,46,0,922,917,1,0,0,0,922,919,1,0,0,0,923,928,
        1,0,0,0,924,925,10,1,0,0,925,927,3,148,74,0,926,924,1,0,0,0,927,
        930,1,0,0,0,928,926,1,0,0,0,928,929,1,0,0,0,929,95,1,0,0,0,930,928,
        1,0,0,0,931,932,3,88,44,0,932,97,1,0,0,0,933,934,5,96,0,0,934,99,
        1,0,0,0,935,936,5,99,0,0,936,101,1,0,0,0,937,945,5,52,0,0,938,945,
        5,53,0,0,939,945,5,54,0,0,940,945,5,55,0,0,941,945,5,56,0,0,942,
        945,5,57,0,0,943,945,5,99,0,0,944,937,1,0,0,0,944,938,1,0,0,0,944,
        939,1,0,0,0,944,940,1,0,0,0,944,941,1,0,0,0,944,942,1,0,0,0,944,
        943,1,0,0,0,945,103,1,0,0,0,946,951,3,130,65,0,947,951,3,132,66,
        0,948,951,3,134,67,0,949,951,3,136,68,0,950,946,1,0,0,0,950,947,
        1,0,0,0,950,948,1,0,0,0,950,949,1,0,0,0,951,105,1,0,0,0,952,957,
        3,108,54,0,953,954,5,82,0,0,954,956,3,108,54,0,955,953,1,0,0,0,956,
        959,1,0,0,0,957,955,1,0,0,0,957,958,1,0,0,0,958,107,1,0,0,0,959,
        957,1,0,0,0,960,963,3,214,107,0,961,963,3,150,75,0,962,960,1,0,0,
        0,962,961,1,0,0,0,963,109,1,0,0,0,964,969,3,206,103,0,965,966,5,
        82,0,0,966,968,3,206,103,0,967,965,1,0,0,0,968,971,1,0,0,0,969,967,
        1,0,0,0,969,970,1,0,0,0,970,111,1,0,0,0,971,969,1,0,0,0,972,973,
        5,73,0,0,973,974,5,83,0,0,974,977,3,122,61,0,975,976,5,82,0,0,976,
        978,3,110,55,0,977,975,1,0,0,0,977,978,1,0,0,0,978,113,1,0,0,0,979,
        984,3,90,45,0,980,981,5,82,0,0,981,983,3,90,45,0,982,980,1,0,0,0,
        983,986,1,0,0,0,984,982,1,0,0,0,984,985,1,0,0,0,985,115,1,0,0,0,
        986,984,1,0,0,0,987,992,3,150,75,0,988,989,5,82,0,0,989,991,3,150,
        75,0,990,988,1,0,0,0,991,994,1,0,0,0,992,990,1,0,0,0,992,993,1,0,
        0,0,993,117,1,0,0,0,994,992,1,0,0,0,995,997,5,108,0,0,996,995,1,
        0,0,0,996,997,1,0,0,0,997,998,1,0,0,0,998,999,3,120,60,0,999,1000,
        5,74,0,0,1000,1001,3,132,66,0,1001,1002,5,94,0,0,1002,119,1,0,0,
        0,1003,1004,7,1,0,0,1004,121,1,0,0,0,1005,1010,3,212,106,0,1006,
        1010,3,102,51,0,1007,1010,3,208,104,0,1008,1010,3,210,105,0,1009,
        1005,1,0,0,0,1009,1006,1,0,0,0,1009,1007,1,0,0,0,1009,1008,1,0,0,
        0,1010,123,1,0,0,0,1011,1012,3,150,75,0,1012,125,1,0,0,0,1013,1014,
        3,150,75,0,1014,127,1,0,0,0,1015,1022,3,130,65,0,1016,1022,3,132,
        66,0,1017,1022,3,134,67,0,1018,1022,3,136,68,0,1019,1022,3,138,69,
        0,1020,1022,3,146,73,0,1021,1015,1,0,0,0,1021,1016,1,0,0,0,1021,
        1017,1,0,0,0,1021,1018,1,0,0,0,1021,1019,1,0,0,0,1021,1020,1,0,0,
        0,1022,129,1,0,0,0,1023,1026,5,59,0,0,1024,1026,5,60,0,0,1025,1023,
        1,0,0,0,1025,1024,1,0,0,0,1026,131,1,0,0,0,1027,1031,5,102,0,0,1028,
        1031,5,100,0,0,1029,1031,5,101,0,0,1030,1027,1,0,0,0,1030,1028,1,
        0,0,0,1030,1029,1,0,0,0,1031,133,1,0,0,0,1032,1033,5,103,0,0,1033,
        135,1,0,0,0,1034,1035,5,105,0,0,1035,137,1,0,0,0,1036,1040,5,104,
        0,0,1037,1039,3,140,70,0,1038,1037,1,0,0,0,1039,1042,1,0,0,0,1040,
        1038,1,0,0,0,1040,1041,1,0,0,0,1041,1043,1,0,0,0,1042,1040,1,0,0,
        0,1043,1044,5,92,0,0,1044,139,1,0,0,0,1045,1048,3,142,71,0,1046,
        1048,3,144,72,0,1047,1045,1,0,0,0,1047,1046,1,0,0,0,1048,141,1,0,
        0,0,1049,1051,5,129,0,0,1050,1049,1,0,0,0,1051,1052,1,0,0,0,1052,
        1050,1,0,0,0,1052,1053,1,0,0,0,1053,143,1,0,0,0,1054,1055,5,75,0,
        0,1055,1056,3,150,75,0,1056,1057,5,76,0,0,1057,145,1,0,0,0,1058,
        1059,3,102,51,0,1059,1060,5,81,0,0,1060,1061,3,120,60,0,1061,147,
        1,0,0,0,1062,1063,5,77,0,0,1063,1064,3,150,75,0,1064,1065,5,78,0,
        0,1065,149,1,0,0,0,1066,1067,6,75,-1,0,1067,1071,3,204,102,0,1068,
        1071,3,176,88,0,1069,1071,3,190,95,0,1070,1066,1,0,0,0,1070,1068,
        1,0,0,0,1070,1069,1,0,0,0,1071,1116,1,0,0,0,1072,1073,10,6,0,0,1073,
        1074,3,152,76,0,1074,1075,3,150,75,7,1075,1115,1,0,0,0,1076,1079,
        10,5,0,0,1077,1080,3,154,77,0,1078,1080,3,156,78,0,1079,1077,1,0,
        0,0,1079,1078,1,0,0,0,1080,1081,1,0,0,0,1081,1082,3,150,75,6,1082,
        1115,1,0,0,0,1083,1086,10,4,0,0,1084,1087,3,158,79,0,1085,1087,3,
        160,80,0,1086,1084,1,0,0,0,1086,1085,1,0,0,0,1087,1088,1,0,0,0,1088,
        1089,3,150,75,5,1089,1115,1,0,0,0,1090,1097,10,3,0,0,1091,1098,3,
        162,81,0,1092,1098,3,164,82,0,1093,1098,3,166,83,0,1094,1098,3,168,
        84,0,1095,1098,3,170,85,0,1096,1098,3,172,86,0,1097,1091,1,0,0,0,
        1097,1092,1,0,0,0,1097,1093,1,0,0,0,1097,1094,1,0,0,0,1097,1095,
        1,0,0,0,1097,1096,1,0,0,0,1098,1099,1,0,0,0,1099,1100,3,150,75,4,
        1100,1115,1,0,0,0,1101,1102,10,1,0,0,1102,1103,5,5,0,0,1103,1108,
        3,150,75,0,1104,1105,5,2,0,0,1105,1107,3,150,75,0,1106,1104,1,0,
        0,0,1107,1110,1,0,0,0,1108,1106,1,0,0,0,1108,1109,1,0,0,0,1109,1111,
        1,0,0,0,1110,1108,1,0,0,0,1111,1112,5,3,0,0,1112,1113,3,150,75,2,
        1113,1115,1,0,0,0,1114,1072,1,0,0,0,1114,1076,1,0,0,0,1114,1083,
        1,0,0,0,1114,1090,1,0,0,0,1114,1101,1,0,0,0,1115,1118,1,0,0,0,1116,
        1114,1,0,0,0,1116,1117,1,0,0,0,1117,151,1,0,0,0,1118,1116,1,0,0,
        0,1119,1120,5,70,0,0,1120,153,1,0,0,0,1121,1122,5,86,0,0,1122,155,
        1,0,0,0,1123,1124,5,87,0,0,1124,157,1,0,0,0,1125,1126,5,84,0,0,1126,
        159,1,0,0,0,1127,1128,5,85,0,0,1128,161,1,0,0,0,1129,1130,5,64,0,
        0,1130,163,1,0,0,0,1131,1132,5,65,0,0,1132,165,1,0,0,0,1133,1134,
        5,89,0,0,1134,167,1,0,0,0,1135,1136,5,88,0,0,1136,169,1,0,0,0,1137,
        1138,5,91,0,0,1138,171,1,0,0,0,1139,1140,5,90,0,0,1140,173,1,0,0,
        0,1141,1147,5,66,0,0,1142,1147,5,67,0,0,1143,1147,5,61,0,0,1144,
        1147,5,62,0,0,1145,1147,5,68,0,0,1146,1141,1,0,0,0,1146,1142,1,0,
        0,0,1146,1143,1,0,0,0,1146,1144,1,0,0,0,1146,1145,1,0,0,0,1147,175,
        1,0,0,0,1148,1149,6,88,-1,0,1149,1159,3,180,90,0,1150,1159,3,182,
        91,0,1151,1159,3,184,92,0,1152,1159,3,128,64,0,1153,1159,3,192,96,
        0,1154,1159,3,196,98,0,1155,1159,3,194,97,0,1156,1159,3,92,46,0,
        1157,1159,3,202,101,0,1158,1148,1,0,0,0,1158,1150,1,0,0,0,1158,1151,
        1,0,0,0,1158,1152,1,0,0,0,1158,1153,1,0,0,0,1158,1154,1,0,0,0,1158,
        1155,1,0,0,0,1158,1156,1,0,0,0,1158,1157,1,0,0,0,1159,1167,1,0,0,
        0,1160,1161,10,2,0,0,1161,1166,3,148,74,0,1162,1163,10,1,0,0,1163,
        1164,5,81,0,0,1164,1166,3,178,89,0,1165,1160,1,0,0,0,1165,1162,1,
        0,0,0,1166,1169,1,0,0,0,1167,1165,1,0,0,0,1167,1168,1,0,0,0,1168,
        177,1,0,0,0,1169,1167,1,0,0,0,1170,1173,3,92,46,0,1171,1173,3,202,
        101,0,1172,1170,1,0,0,0,1172,1171,1,0,0,0,1173,179,1,0,0,0,1174,
        1175,5,73,0,0,1175,181,1,0,0,0,1176,1177,5,79,0,0,1177,1178,3,150,
        75,0,1178,1179,5,80,0,0,1179,183,1,0,0,0,1180,1183,3,186,93,0,1181,
        1183,3,188,94,0,1182,1180,1,0,0,0,1182,1181,1,0,0,0,1183,185,1,0,
        0,0,1184,1185,5,85,0,0,1185,1186,3,176,88,0,1186,187,1,0,0,0,1187,
        1188,5,63,0,0,1188,1189,3,176,88,0,1189,189,1,0,0,0,1190,1191,3,
        176,88,0,1191,1192,3,174,87,0,1192,1193,3,150,75,0,1193,191,1,0,
        0,0,1194,1195,5,77,0,0,1195,1196,3,116,58,0,1196,1197,5,78,0,0,1197,
        193,1,0,0,0,1198,1199,5,79,0,0,1199,1200,3,116,58,0,1200,1201,5,
        80,0,0,1201,195,1,0,0,0,1202,1203,5,75,0,0,1203,1204,3,198,99,0,
        1204,1205,5,76,0,0,1205,197,1,0,0,0,1206,1211,3,200,100,0,1207,1208,
        5,82,0,0,1208,1210,3,200,100,0,1209,1207,1,0,0,0,1210,1213,1,0,0,
        0,1211,1209,1,0,0,0,1211,1212,1,0,0,0,1212,199,1,0,0,0,1213,1211,
        1,0,0,0,1214,1215,3,150,75,0,1215,1216,5,83,0,0,1216,1217,3,150,
        75,0,1217,201,1,0,0,0,1218,1219,3,96,48,0,1219,1221,5,79,0,0,1220,
        1222,3,106,53,0,1221,1220,1,0,0,0,1221,1222,1,0,0,0,1222,1223,1,
        0,0,0,1223,1224,5,80,0,0,1224,203,1,0,0,0,1225,1226,3,122,61,0,1226,
        1228,5,79,0,0,1227,1229,3,106,53,0,1228,1227,1,0,0,0,1228,1229,1,
        0,0,0,1229,1230,1,0,0,0,1230,1231,5,80,0,0,1231,205,1,0,0,0,1232,
        1235,3,90,45,0,1233,1235,5,73,0,0,1234,1232,1,0,0,0,1234,1233,1,
        0,0,0,1235,1236,1,0,0,0,1236,1237,5,83,0,0,1237,1238,3,122,61,0,
        1238,207,1,0,0,0,1239,1240,3,102,51,0,1240,1241,5,77,0,0,1241,1246,
        3,122,61,0,1242,1243,5,82,0,0,1243,1245,3,122,61,0,1244,1242,1,0,
        0,0,1245,1248,1,0,0,0,1246,1244,1,0,0,0,1246,1247,1,0,0,0,1247,1249,
        1,0,0,0,1248,1246,1,0,0,0,1249,1250,5,78,0,0,1250,209,1,0,0,0,1251,
        1252,5,58,0,0,1252,1253,5,77,0,0,1253,1254,5,77,0,0,1254,1259,3,
        122,61,0,1255,1256,5,82,0,0,1256,1258,3,122,61,0,1257,1255,1,0,0,
        0,1258,1261,1,0,0,0,1259,1257,1,0,0,0,1259,1260,1,0,0,0,1260,1262,
        1,0,0,0,1261,1259,1,0,0,0,1262,1263,5,78,0,0,1263,1264,5,82,0,0,
        1264,1265,3,122,61,0,1265,1266,5,78,0,0,1266,211,1,0,0,0,1267,1268,
        5,51,0,0,1268,1269,5,77,0,0,1269,1272,3,122,61,0,1270,1271,5,82,
        0,0,1271,1273,3,122,61,0,1272,1270,1,0,0,0,1273,1274,1,0,0,0,1274,
        1272,1,0,0,0,1274,1275,1,0,0,0,1275,1276,1,0,0,0,1276,1277,5,78,
        0,0,1277,213,1,0,0,0,1278,1279,5,7,0,0,1279,1280,3,114,57,0,1280,
        1281,5,83,0,0,1281,1282,3,150,75,0,1282,215,1,0,0,0,1283,1284,7,
        2,0,0,1284,217,1,0,0,0,147,221,225,230,238,249,252,265,270,279,285,
        292,298,304,309,329,335,340,347,350,356,363,369,374,379,385,390,
        399,405,410,415,423,427,434,439,447,450,457,463,469,474,484,487,
        497,512,523,526,535,544,550,557,561,565,572,576,582,588,592,595,
        600,606,610,613,619,625,630,635,643,649,654,659,663,668,673,680,
        684,691,695,703,709,713,716,724,731,734,745,752,759,766,769,780,
        783,789,796,803,806,809,814,825,831,837,842,853,859,864,869,884,
        889,902,907,922,928,944,950,957,962,969,977,984,992,996,1009,1021,
        1025,1030,1040,1047,1052,1070,1079,1086,1097,1108,1114,1116,1146,
        1158,1165,1167,1172,1182,1211,1221,1228,1234,1246,1259,1274
    ];

    private static __ATN: antlr.ATN;
    public static get _ATN(): antlr.ATN {
        if (!PythonParser.__ATN) {
            PythonParser.__ATN = new antlr.ATNDeserializer().deserialize(PythonParser._serializedATN);
        }

        return PythonParser.__ATN;
    }


    private static readonly vocabulary = new antlr.Vocabulary(PythonParser.literalNames, PythonParser.symbolicNames, []);

    public override get vocabulary(): antlr.Vocabulary {
        return PythonParser.vocabulary;
    }

    private static readonly decisionsToDFA = PythonParser._ATN.decisionToState.map( (ds: antlr.DecisionState, index: number) => new antlr.DFA(ds, index) );
}

export class FileContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public EOF(): antlr.TerminalNode {
        return this.getToken(PythonParser.EOF, 0)!;
    }
    public global(): GlobalContext[];
    public global(i: number): GlobalContext | null;
    public global(i?: number): GlobalContext[] | GlobalContext | null {
        if (i === undefined) {
            return this.getRuleContexts(GlobalContext);
        }

        return this.getRuleContext(i, GlobalContext);
    }
    public mainCall(): MainCallContext | null {
        return this.getRuleContext(0, MainCallContext);
    }
    public NL(): antlr.TerminalNode[];
    public NL(i: number): antlr.TerminalNode | null;
    public NL(i?: number): antlr.TerminalNode | null | antlr.TerminalNode[] {
    	if (i === undefined) {
    		return this.getTokens(PythonParser.NL);
    	} else {
    		return this.getToken(PythonParser.NL, i);
    	}
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_file;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterFile) {
             listener.enterFile(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitFile) {
             listener.exitFile(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitFile) {
            return visitor.visitFile(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class PasteableGlobalsContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public global(): GlobalContext[];
    public global(i: number): GlobalContext | null;
    public global(i?: number): GlobalContext[] | GlobalContext | null {
        if (i === undefined) {
            return this.getRuleContexts(GlobalContext);
        }

        return this.getRuleContext(i, GlobalContext);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_pasteableGlobals;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterPasteableGlobals) {
             listener.enterPasteableGlobals(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitPasteableGlobals) {
             listener.exitPasteableGlobals(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitPasteableGlobals) {
            return visitor.visitPasteableGlobals(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class GlobalContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public main(): MainContext | null {
        return this.getRuleContext(0, MainContext);
    }
    public function(): FunctionContext | null {
        return this.getRuleContext(0, FunctionContext);
    }
    public test(): TestContext | null {
        return this.getRuleContext(0, TestContext);
    }
    public procedure(): ProcedureContext | null {
        return this.getRuleContext(0, ProcedureContext);
    }
    public constant(): ConstantContext | null {
        return this.getRuleContext(0, ConstantContext);
    }
    public enum(): EnumContext | null {
        return this.getRuleContext(0, EnumContext);
    }
    public concreteClass(): ConcreteClassContext | null {
        return this.getRuleContext(0, ConcreteClassContext);
    }
    public abstractClass(): AbstractClassContext | null {
        return this.getRuleContext(0, AbstractClassContext);
    }
    public comment(): CommentContext | null {
        return this.getRuleContext(0, CommentContext);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_global;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterGlobal) {
             listener.enterGlobal(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitGlobal) {
             listener.exitGlobal(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitGlobal) {
            return visitor.visitGlobal(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class MainContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public DEF(): antlr.TerminalNode {
        return this.getToken(PythonParser.DEF, 0)!;
    }
    public MAIN(): antlr.TerminalNode {
        return this.getToken(PythonParser.MAIN, 0)!;
    }
    public OPEN_BRACKET(): antlr.TerminalNode {
        return this.getToken(PythonParser.OPEN_BRACKET, 0)!;
    }
    public CLOSE_BRACKET(): antlr.TerminalNode {
        return this.getToken(PythonParser.CLOSE_BRACKET, 0)!;
    }
    public ARROW(): antlr.TerminalNode {
        return this.getToken(PythonParser.ARROW, 0)!;
    }
    public NONE(): antlr.TerminalNode {
        return this.getToken(PythonParser.NONE, 0)!;
    }
    public COLON(): antlr.TerminalNode {
        return this.getToken(PythonParser.COLON, 0)!;
    }
    public NL(): antlr.TerminalNode[];
    public NL(i: number): antlr.TerminalNode | null;
    public NL(i?: number): antlr.TerminalNode | null | antlr.TerminalNode[] {
    	if (i === undefined) {
    		return this.getTokens(PythonParser.NL);
    	} else {
    		return this.getToken(PythonParser.NL, i);
    	}
    }
    public END_MAIN(): antlr.TerminalNode {
        return this.getToken(PythonParser.END_MAIN, 0)!;
    }
    public GHOSTED_BLOCK_START(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.GHOSTED_BLOCK_START, 0);
    }
    public ordinaryStatement(): OrdinaryStatementContext[];
    public ordinaryStatement(i: number): OrdinaryStatementContext | null;
    public ordinaryStatement(i?: number): OrdinaryStatementContext[] | OrdinaryStatementContext | null {
        if (i === undefined) {
            return this.getRuleContexts(OrdinaryStatementContext);
        }

        return this.getRuleContext(i, OrdinaryStatementContext);
    }
    public GHOSTED_BLOCK_END(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.GHOSTED_BLOCK_END, 0);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_main;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterMain) {
             listener.enterMain(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitMain) {
             listener.exitMain(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitMain) {
            return visitor.visitMain(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class MainCallContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public MAIN(): antlr.TerminalNode {
        return this.getToken(PythonParser.MAIN, 0)!;
    }
    public OPEN_BRACKET(): antlr.TerminalNode {
        return this.getToken(PythonParser.OPEN_BRACKET, 0)!;
    }
    public CLOSE_BRACKET(): antlr.TerminalNode {
        return this.getToken(PythonParser.CLOSE_BRACKET, 0)!;
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_mainCall;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterMainCall) {
             listener.enterMainCall(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitMainCall) {
             listener.exitMainCall(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitMainCall) {
            return visitor.visitMainCall(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class FunctionContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public DEF(): antlr.TerminalNode {
        return this.getToken(PythonParser.DEF, 0)!;
    }
    public methodName(): MethodNameContext {
        return this.getRuleContext(0, MethodNameContext)!;
    }
    public OPEN_BRACKET(): antlr.TerminalNode {
        return this.getToken(PythonParser.OPEN_BRACKET, 0)!;
    }
    public CLOSE_BRACKET(): antlr.TerminalNode {
        return this.getToken(PythonParser.CLOSE_BRACKET, 0)!;
    }
    public ARROW(): antlr.TerminalNode {
        return this.getToken(PythonParser.ARROW, 0)!;
    }
    public type(): TypeContext {
        return this.getRuleContext(0, TypeContext)!;
    }
    public COLON(): antlr.TerminalNode {
        return this.getToken(PythonParser.COLON, 0)!;
    }
    public NL(): antlr.TerminalNode[];
    public NL(i: number): antlr.TerminalNode | null;
    public NL(i?: number): antlr.TerminalNode | null | antlr.TerminalNode[] {
    	if (i === undefined) {
    		return this.getTokens(PythonParser.NL);
    	} else {
    		return this.getToken(PythonParser.NL, i);
    	}
    }
    public returnStatement(): ReturnStatementContext {
        return this.getRuleContext(0, ReturnStatementContext)!;
    }
    public END_FUNCTION(): antlr.TerminalNode {
        return this.getToken(PythonParser.END_FUNCTION, 0)!;
    }
    public GHOSTED_BLOCK_START(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.GHOSTED_BLOCK_START, 0);
    }
    public paramList(): ParamListContext | null {
        return this.getRuleContext(0, ParamListContext);
    }
    public commentText(): CommentTextContext | null {
        return this.getRuleContext(0, CommentTextContext);
    }
    public ordinaryStatement(): OrdinaryStatementContext[];
    public ordinaryStatement(i: number): OrdinaryStatementContext | null;
    public ordinaryStatement(i?: number): OrdinaryStatementContext[] | OrdinaryStatementContext | null {
        if (i === undefined) {
            return this.getRuleContexts(OrdinaryStatementContext);
        }

        return this.getRuleContext(i, OrdinaryStatementContext);
    }
    public GHOSTED_BLOCK_END(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.GHOSTED_BLOCK_END, 0);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_function;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterFunction) {
             listener.enterFunction(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitFunction) {
             listener.exitFunction(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitFunction) {
            return visitor.visitFunction(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class TestContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public CLASS(): antlr.TerminalNode {
        return this.getToken(PythonParser.CLASS, 0)!;
    }
    public testClassName(): TestClassNameContext[];
    public testClassName(i: number): TestClassNameContext | null;
    public testClassName(i?: number): TestClassNameContext[] | TestClassNameContext | null {
        if (i === undefined) {
            return this.getRuleContexts(TestClassNameContext);
        }

        return this.getRuleContext(i, TestClassNameContext);
    }
    public OPEN_BRACKET(): antlr.TerminalNode[];
    public OPEN_BRACKET(i: number): antlr.TerminalNode | null;
    public OPEN_BRACKET(i?: number): antlr.TerminalNode | null | antlr.TerminalNode[] {
    	if (i === undefined) {
    		return this.getTokens(PythonParser.OPEN_BRACKET);
    	} else {
    		return this.getToken(PythonParser.OPEN_BRACKET, i);
    	}
    }
    public TESTCASE(): antlr.TerminalNode {
        return this.getToken(PythonParser.TESTCASE, 0)!;
    }
    public CLOSE_BRACKET(): antlr.TerminalNode[];
    public CLOSE_BRACKET(i: number): antlr.TerminalNode | null;
    public CLOSE_BRACKET(i?: number): antlr.TerminalNode | null | antlr.TerminalNode[] {
    	if (i === undefined) {
    		return this.getTokens(PythonParser.CLOSE_BRACKET);
    	} else {
    		return this.getToken(PythonParser.CLOSE_BRACKET, i);
    	}
    }
    public COLON(): antlr.TerminalNode[];
    public COLON(i: number): antlr.TerminalNode | null;
    public COLON(i?: number): antlr.TerminalNode | null | antlr.TerminalNode[] {
    	if (i === undefined) {
    		return this.getTokens(PythonParser.COLON);
    	} else {
    		return this.getToken(PythonParser.COLON, i);
    	}
    }
    public NL(): antlr.TerminalNode[];
    public NL(i: number): antlr.TerminalNode | null;
    public NL(i?: number): antlr.TerminalNode | null | antlr.TerminalNode[] {
    	if (i === undefined) {
    		return this.getTokens(PythonParser.NL);
    	} else {
    		return this.getToken(PythonParser.NL, i);
    	}
    }
    public DEF(): antlr.TerminalNode {
        return this.getToken(PythonParser.DEF, 0)!;
    }
    public testName(): TestNameContext {
        return this.getRuleContext(0, TestNameContext)!;
    }
    public THIS_INSTANCE(): antlr.TerminalNode {
        return this.getToken(PythonParser.THIS_INSTANCE, 0)!;
    }
    public ARROW(): antlr.TerminalNode {
        return this.getToken(PythonParser.ARROW, 0)!;
    }
    public NONE(): antlr.TerminalNode {
        return this.getToken(PythonParser.NONE, 0)!;
    }
    public END_TEST(): antlr.TerminalNode {
        return this.getToken(PythonParser.END_TEST, 0)!;
    }
    public GHOSTED_BLOCK_START(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.GHOSTED_BLOCK_START, 0);
    }
    public commentText(): CommentTextContext | null {
        return this.getRuleContext(0, CommentTextContext);
    }
    public testStatement(): TestStatementContext[];
    public testStatement(i: number): TestStatementContext | null;
    public testStatement(i?: number): TestStatementContext[] | TestStatementContext | null {
        if (i === undefined) {
            return this.getRuleContexts(TestStatementContext);
        }

        return this.getRuleContext(i, TestStatementContext);
    }
    public GHOSTED_BLOCK_END(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.GHOSTED_BLOCK_END, 0);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_test;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterTest) {
             listener.enterTest(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitTest) {
             listener.exitTest(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitTest) {
            return visitor.visitTest(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class TestStatementContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public assert(): AssertContext | null {
        return this.getRuleContext(0, AssertContext);
    }
    public variableDefinition(): VariableDefinitionContext | null {
        return this.getRuleContext(0, VariableDefinitionContext);
    }
    public comment(): CommentContext | null {
        return this.getRuleContext(0, CommentContext);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_testStatement;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterTestStatement) {
             listener.enterTestStatement(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitTestStatement) {
             listener.exitTestStatement(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitTestStatement) {
            return visitor.visitTestStatement(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class ProcedureContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public DEF(): antlr.TerminalNode {
        return this.getToken(PythonParser.DEF, 0)!;
    }
    public methodName(): MethodNameContext {
        return this.getRuleContext(0, MethodNameContext)!;
    }
    public OPEN_BRACKET(): antlr.TerminalNode {
        return this.getToken(PythonParser.OPEN_BRACKET, 0)!;
    }
    public CLOSE_BRACKET(): antlr.TerminalNode {
        return this.getToken(PythonParser.CLOSE_BRACKET, 0)!;
    }
    public ARROW(): antlr.TerminalNode {
        return this.getToken(PythonParser.ARROW, 0)!;
    }
    public NONE(): antlr.TerminalNode {
        return this.getToken(PythonParser.NONE, 0)!;
    }
    public COLON(): antlr.TerminalNode {
        return this.getToken(PythonParser.COLON, 0)!;
    }
    public NL(): antlr.TerminalNode[];
    public NL(i: number): antlr.TerminalNode | null;
    public NL(i?: number): antlr.TerminalNode | null | antlr.TerminalNode[] {
    	if (i === undefined) {
    		return this.getTokens(PythonParser.NL);
    	} else {
    		return this.getToken(PythonParser.NL, i);
    	}
    }
    public END_PROCEDURE(): antlr.TerminalNode {
        return this.getToken(PythonParser.END_PROCEDURE, 0)!;
    }
    public GHOSTED_BLOCK_START(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.GHOSTED_BLOCK_START, 0);
    }
    public paramList(): ParamListContext | null {
        return this.getRuleContext(0, ParamListContext);
    }
    public commentText(): CommentTextContext | null {
        return this.getRuleContext(0, CommentTextContext);
    }
    public ordinaryStatement(): OrdinaryStatementContext[];
    public ordinaryStatement(i: number): OrdinaryStatementContext | null;
    public ordinaryStatement(i?: number): OrdinaryStatementContext[] | OrdinaryStatementContext | null {
        if (i === undefined) {
            return this.getRuleContexts(OrdinaryStatementContext);
        }

        return this.getRuleContext(i, OrdinaryStatementContext);
    }
    public GHOSTED_BLOCK_END(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.GHOSTED_BLOCK_END, 0);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_procedure;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterProcedure) {
             listener.enterProcedure(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitProcedure) {
             listener.exitProcedure(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitProcedure) {
            return visitor.visitProcedure(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class ConstantContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public identifierDef(): IdentifierDefContext {
        return this.getRuleContext(0, IdentifierDefContext)!;
    }
    public SINGLE_EQUALS(): antlr.TerminalNode {
        return this.getToken(PythonParser.SINGLE_EQUALS, 0)!;
    }
    public constantValue(): ConstantValueContext {
        return this.getRuleContext(0, ConstantValueContext)!;
    }
    public NL(): antlr.TerminalNode {
        return this.getToken(PythonParser.NL, 0)!;
    }
    public GHOSTED_LINE(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.GHOSTED_LINE, 0);
    }
    public commentText(): CommentTextContext | null {
        return this.getRuleContext(0, CommentTextContext);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_constant;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterConstant) {
             listener.enterConstant(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitConstant) {
             listener.exitConstant(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitConstant) {
            return visitor.visitConstant(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class EnumContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public CLASS(): antlr.TerminalNode {
        return this.getToken(PythonParser.CLASS, 0)!;
    }
    public typeName(): TypeNameContext {
        return this.getRuleContext(0, TypeNameContext)!;
    }
    public OPEN_BRACKET(): antlr.TerminalNode {
        return this.getToken(PythonParser.OPEN_BRACKET, 0)!;
    }
    public ENUM(): antlr.TerminalNode {
        return this.getToken(PythonParser.ENUM, 0)!;
    }
    public CLOSE_BRACKET(): antlr.TerminalNode {
        return this.getToken(PythonParser.CLOSE_BRACKET, 0)!;
    }
    public COLON(): antlr.TerminalNode {
        return this.getToken(PythonParser.COLON, 0)!;
    }
    public NL(): antlr.TerminalNode[];
    public NL(i: number): antlr.TerminalNode | null;
    public NL(i?: number): antlr.TerminalNode | null | antlr.TerminalNode[] {
    	if (i === undefined) {
    		return this.getTokens(PythonParser.NL);
    	} else {
    		return this.getToken(PythonParser.NL, i);
    	}
    }
    public END_ENUM(): antlr.TerminalNode {
        return this.getToken(PythonParser.END_ENUM, 0)!;
    }
    public GHOSTED_BLOCK_START(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.GHOSTED_BLOCK_START, 0);
    }
    public commentText(): CommentTextContext | null {
        return this.getRuleContext(0, CommentTextContext);
    }
    public enumMemberDef(): EnumMemberDefContext[];
    public enumMemberDef(i: number): EnumMemberDefContext | null;
    public enumMemberDef(i?: number): EnumMemberDefContext[] | EnumMemberDefContext | null {
        if (i === undefined) {
            return this.getRuleContexts(EnumMemberDefContext);
        }

        return this.getRuleContext(i, EnumMemberDefContext);
    }
    public GHOSTED_BLOCK_END(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.GHOSTED_BLOCK_END, 0);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_enum;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterEnum) {
             listener.enterEnum(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitEnum) {
             listener.exitEnum(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitEnum) {
            return visitor.visitEnum(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class ConcreteClassContext extends antlr.ParserRuleContext {
    public _classTypeName?: TypeNameContext;
    public _inheritsTypeName?: TypeNameContext;
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public CLASS(): antlr.TerminalNode {
        return this.getToken(PythonParser.CLASS, 0)!;
    }
    public COLON(): antlr.TerminalNode {
        return this.getToken(PythonParser.COLON, 0)!;
    }
    public NL(): antlr.TerminalNode[];
    public NL(i: number): antlr.TerminalNode | null;
    public NL(i?: number): antlr.TerminalNode | null | antlr.TerminalNode[] {
    	if (i === undefined) {
    		return this.getTokens(PythonParser.NL);
    	} else {
    		return this.getToken(PythonParser.NL, i);
    	}
    }
    public constructorMember(): ConstructorMemberContext {
        return this.getRuleContext(0, ConstructorMemberContext)!;
    }
    public END_CLASS(): antlr.TerminalNode {
        return this.getToken(PythonParser.END_CLASS, 0)!;
    }
    public typeName(): TypeNameContext[];
    public typeName(i: number): TypeNameContext | null;
    public typeName(i?: number): TypeNameContext[] | TypeNameContext | null {
        if (i === undefined) {
            return this.getRuleContexts(TypeNameContext);
        }

        return this.getRuleContext(i, TypeNameContext);
    }
    public GHOSTED_BLOCK_START(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.GHOSTED_BLOCK_START, 0);
    }
    public OPEN_BRACKET(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.OPEN_BRACKET, 0);
    }
    public CLOSE_BRACKET(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.CLOSE_BRACKET, 0);
    }
    public commentText(): CommentTextContext | null {
        return this.getRuleContext(0, CommentTextContext);
    }
    public concreteClassMember(): ConcreteClassMemberContext[];
    public concreteClassMember(i: number): ConcreteClassMemberContext | null;
    public concreteClassMember(i?: number): ConcreteClassMemberContext[] | ConcreteClassMemberContext | null {
        if (i === undefined) {
            return this.getRuleContexts(ConcreteClassMemberContext);
        }

        return this.getRuleContext(i, ConcreteClassMemberContext);
    }
    public GHOSTED_BLOCK_END(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.GHOSTED_BLOCK_END, 0);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_concreteClass;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterConcreteClass) {
             listener.enterConcreteClass(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitConcreteClass) {
             listener.exitConcreteClass(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitConcreteClass) {
            return visitor.visitConcreteClass(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class ConcreteClassMemberContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public property(): PropertyContext | null {
        return this.getRuleContext(0, PropertyContext);
    }
    public functionMethod(): FunctionMethodContext | null {
        return this.getRuleContext(0, FunctionMethodContext);
    }
    public procedureMethod(): ProcedureMethodContext | null {
        return this.getRuleContext(0, ProcedureMethodContext);
    }
    public comment(): CommentContext | null {
        return this.getRuleContext(0, CommentContext);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_concreteClassMember;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterConcreteClassMember) {
             listener.enterConcreteClassMember(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitConcreteClassMember) {
             listener.exitConcreteClassMember(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitConcreteClassMember) {
            return visitor.visitConcreteClassMember(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class AbstractClassContext extends antlr.ParserRuleContext {
    public _classTypeName?: TypeNameContext;
    public _inheritsTypeName?: TypeNameContext;
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public CLASS(): antlr.TerminalNode {
        return this.getToken(PythonParser.CLASS, 0)!;
    }
    public COLON(): antlr.TerminalNode {
        return this.getToken(PythonParser.COLON, 0)!;
    }
    public NL(): antlr.TerminalNode[];
    public NL(i: number): antlr.TerminalNode | null;
    public NL(i?: number): antlr.TerminalNode | null | antlr.TerminalNode[] {
    	if (i === undefined) {
    		return this.getTokens(PythonParser.NL);
    	} else {
    		return this.getToken(PythonParser.NL, i);
    	}
    }
    public END_CLASS(): antlr.TerminalNode {
        return this.getToken(PythonParser.END_CLASS, 0)!;
    }
    public typeName(): TypeNameContext[];
    public typeName(i: number): TypeNameContext | null;
    public typeName(i?: number): TypeNameContext[] | TypeNameContext | null {
        if (i === undefined) {
            return this.getRuleContexts(TypeNameContext);
        }

        return this.getRuleContext(i, TypeNameContext);
    }
    public OPEN_BRACKET(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.OPEN_BRACKET, 0);
    }
    public CLOSE_BRACKET(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.CLOSE_BRACKET, 0);
    }
    public GHOSTED_BLOCK_START(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.GHOSTED_BLOCK_START, 0);
    }
    public commentText(): CommentTextContext | null {
        return this.getRuleContext(0, CommentTextContext);
    }
    public abstractClassMember(): AbstractClassMemberContext[];
    public abstractClassMember(i: number): AbstractClassMemberContext | null;
    public abstractClassMember(i?: number): AbstractClassMemberContext[] | AbstractClassMemberContext | null {
        if (i === undefined) {
            return this.getRuleContexts(AbstractClassMemberContext);
        }

        return this.getRuleContext(i, AbstractClassMemberContext);
    }
    public GHOSTED_BLOCK_END(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.GHOSTED_BLOCK_END, 0);
    }
    public ABC(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.ABC, 0);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_abstractClass;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterAbstractClass) {
             listener.enterAbstractClass(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitAbstractClass) {
             listener.exitAbstractClass(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitAbstractClass) {
            return visitor.visitAbstractClass(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class AbstractClassMemberContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public property(): PropertyContext | null {
        return this.getRuleContext(0, PropertyContext);
    }
    public functionMethod(): FunctionMethodContext | null {
        return this.getRuleContext(0, FunctionMethodContext);
    }
    public procedureMethod(): ProcedureMethodContext | null {
        return this.getRuleContext(0, ProcedureMethodContext);
    }
    public abstractFunction(): AbstractFunctionContext | null {
        return this.getRuleContext(0, AbstractFunctionContext);
    }
    public abstractProcedure(): AbstractProcedureContext | null {
        return this.getRuleContext(0, AbstractProcedureContext);
    }
    public comment(): CommentContext | null {
        return this.getRuleContext(0, CommentContext);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_abstractClassMember;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterAbstractClassMember) {
             listener.enterAbstractClassMember(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitAbstractClassMember) {
             listener.exitAbstractClassMember(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitAbstractClassMember) {
            return visitor.visitAbstractClassMember(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class CommentContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public commentText(): CommentTextContext {
        return this.getRuleContext(0, CommentTextContext)!;
    }
    public NL(): antlr.TerminalNode {
        return this.getToken(PythonParser.NL, 0)!;
    }
    public GHOSTED_LINE(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.GHOSTED_LINE, 0);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_comment;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterComment) {
             listener.enterComment(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitComment) {
             listener.exitComment(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitComment) {
            return visitor.visitComment(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class CommentTextContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public COMMENT(): antlr.TerminalNode {
        return this.getToken(PythonParser.COMMENT, 0)!;
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_commentText;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterCommentText) {
             listener.enterCommentText(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitCommentText) {
             listener.exitCommentText(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitCommentText) {
            return visitor.visitCommentText(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class PasteableStatementsContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public selectableStatement(): SelectableStatementContext[];
    public selectableStatement(i: number): SelectableStatementContext | null;
    public selectableStatement(i?: number): SelectableStatementContext[] | SelectableStatementContext | null {
        if (i === undefined) {
            return this.getRuleContexts(SelectableStatementContext);
        }

        return this.getRuleContext(i, SelectableStatementContext);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_pasteableStatements;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterPasteableStatements) {
             listener.enterPasteableStatements(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitPasteableStatements) {
             listener.exitPasteableStatements(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitPasteableStatements) {
            return visitor.visitPasteableStatements(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class SelectableStatementContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public variableDefinition(): VariableDefinitionContext | null {
        return this.getRuleContext(0, VariableDefinitionContext);
    }
    public assert(): AssertContext | null {
        return this.getRuleContext(0, AssertContext);
    }
    public assignment(): AssignmentContext | null {
        return this.getRuleContext(0, AssignmentContext);
    }
    public ifStatement(): IfStatementContext | null {
        return this.getRuleContext(0, IfStatementContext);
    }
    public elseIfClause(): ElseIfClauseContext | null {
        return this.getRuleContext(0, ElseIfClauseContext);
    }
    public elseClause(): ElseClauseContext | null {
        return this.getRuleContext(0, ElseClauseContext);
    }
    public whileLoop(): WhileLoopContext | null {
        return this.getRuleContext(0, WhileLoopContext);
    }
    public forLoop(): ForLoopContext | null {
        return this.getRuleContext(0, ForLoopContext);
    }
    public procedureCall(): ProcedureCallContext | null {
        return this.getRuleContext(0, ProcedureCallContext);
    }
    public tryStatement(): TryStatementContext | null {
        return this.getRuleContext(0, TryStatementContext);
    }
    public catchClause(): CatchClauseContext | null {
        return this.getRuleContext(0, CatchClauseContext);
    }
    public throwStatement(): ThrowStatementContext | null {
        return this.getRuleContext(0, ThrowStatementContext);
    }
    public comment(): CommentContext | null {
        return this.getRuleContext(0, CommentContext);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_selectableStatement;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterSelectableStatement) {
             listener.enterSelectableStatement(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitSelectableStatement) {
             listener.exitSelectableStatement(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitSelectableStatement) {
            return visitor.visitSelectableStatement(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class OrdinaryStatementContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public variableDefinition(): VariableDefinitionContext | null {
        return this.getRuleContext(0, VariableDefinitionContext);
    }
    public assignment(): AssignmentContext | null {
        return this.getRuleContext(0, AssignmentContext);
    }
    public ifStatement(): IfStatementContext | null {
        return this.getRuleContext(0, IfStatementContext);
    }
    public whileLoop(): WhileLoopContext | null {
        return this.getRuleContext(0, WhileLoopContext);
    }
    public forLoop(): ForLoopContext | null {
        return this.getRuleContext(0, ForLoopContext);
    }
    public procedureCall(): ProcedureCallContext | null {
        return this.getRuleContext(0, ProcedureCallContext);
    }
    public tryStatement(): TryStatementContext | null {
        return this.getRuleContext(0, TryStatementContext);
    }
    public throwStatement(): ThrowStatementContext | null {
        return this.getRuleContext(0, ThrowStatementContext);
    }
    public comment(): CommentContext | null {
        return this.getRuleContext(0, CommentContext);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_ordinaryStatement;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterOrdinaryStatement) {
             listener.enterOrdinaryStatement(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitOrdinaryStatement) {
             listener.exitOrdinaryStatement(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitOrdinaryStatement) {
            return visitor.visitOrdinaryStatement(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class VariableDefinitionContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public identifierDef(): IdentifierDefContext {
        return this.getRuleContext(0, IdentifierDefContext)!;
    }
    public SINGLE_EQUALS(): antlr.TerminalNode {
        return this.getToken(PythonParser.SINGLE_EQUALS, 0)!;
    }
    public expression(): ExpressionContext {
        return this.getRuleContext(0, ExpressionContext)!;
    }
    public VARIABLE_DEFINITION_ANNOTATION(): antlr.TerminalNode {
        return this.getToken(PythonParser.VARIABLE_DEFINITION_ANNOTATION, 0)!;
    }
    public NL(): antlr.TerminalNode {
        return this.getToken(PythonParser.NL, 0)!;
    }
    public GHOSTED_LINE(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.GHOSTED_LINE, 0);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_variableDefinition;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterVariableDefinition) {
             listener.enterVariableDefinition(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitVariableDefinition) {
             listener.exitVariableDefinition(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitVariableDefinition) {
            return visitor.visitVariableDefinition(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class AssignmentContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public assignable(): AssignableContext {
        return this.getRuleContext(0, AssignableContext)!;
    }
    public SINGLE_EQUALS(): antlr.TerminalNode {
        return this.getToken(PythonParser.SINGLE_EQUALS, 0)!;
    }
    public expression(): ExpressionContext {
        return this.getRuleContext(0, ExpressionContext)!;
    }
    public ASSIGNMENT_ANNOTATION(): antlr.TerminalNode {
        return this.getToken(PythonParser.ASSIGNMENT_ANNOTATION, 0)!;
    }
    public NL(): antlr.TerminalNode {
        return this.getToken(PythonParser.NL, 0)!;
    }
    public GHOSTED_LINE(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.GHOSTED_LINE, 0);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_assignment;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterAssignment) {
             listener.enterAssignment(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitAssignment) {
             listener.exitAssignment(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitAssignment) {
            return visitor.visitAssignment(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class IfStatementContext extends antlr.ParserRuleContext {
    public _condition?: ExpressionContext;
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public IF(): antlr.TerminalNode {
        return this.getToken(PythonParser.IF, 0)!;
    }
    public COLON(): antlr.TerminalNode {
        return this.getToken(PythonParser.COLON, 0)!;
    }
    public NL(): antlr.TerminalNode[];
    public NL(i: number): antlr.TerminalNode | null;
    public NL(i?: number): antlr.TerminalNode | null | antlr.TerminalNode[] {
    	if (i === undefined) {
    		return this.getTokens(PythonParser.NL);
    	} else {
    		return this.getToken(PythonParser.NL, i);
    	}
    }
    public thenClause(): ThenClauseContext {
        return this.getRuleContext(0, ThenClauseContext)!;
    }
    public END_IF(): antlr.TerminalNode {
        return this.getToken(PythonParser.END_IF, 0)!;
    }
    public expression(): ExpressionContext {
        return this.getRuleContext(0, ExpressionContext)!;
    }
    public GHOSTED_BLOCK_START(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.GHOSTED_BLOCK_START, 0);
    }
    public commentText(): CommentTextContext | null {
        return this.getRuleContext(0, CommentTextContext);
    }
    public elseIfClause(): ElseIfClauseContext[];
    public elseIfClause(i: number): ElseIfClauseContext | null;
    public elseIfClause(i?: number): ElseIfClauseContext[] | ElseIfClauseContext | null {
        if (i === undefined) {
            return this.getRuleContexts(ElseIfClauseContext);
        }

        return this.getRuleContext(i, ElseIfClauseContext);
    }
    public elseClause(): ElseClauseContext | null {
        return this.getRuleContext(0, ElseClauseContext);
    }
    public GHOSTED_BLOCK_END(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.GHOSTED_BLOCK_END, 0);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_ifStatement;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterIfStatement) {
             listener.enterIfStatement(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitIfStatement) {
             listener.exitIfStatement(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitIfStatement) {
            return visitor.visitIfStatement(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class ThenClauseContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public ordinaryStatement(): OrdinaryStatementContext[];
    public ordinaryStatement(i: number): OrdinaryStatementContext | null;
    public ordinaryStatement(i?: number): OrdinaryStatementContext[] | OrdinaryStatementContext | null {
        if (i === undefined) {
            return this.getRuleContexts(OrdinaryStatementContext);
        }

        return this.getRuleContext(i, OrdinaryStatementContext);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_thenClause;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterThenClause) {
             listener.enterThenClause(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitThenClause) {
             listener.exitThenClause(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitThenClause) {
            return visitor.visitThenClause(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class ElseIfClauseContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public ELIF(): antlr.TerminalNode {
        return this.getToken(PythonParser.ELIF, 0)!;
    }
    public expression(): ExpressionContext {
        return this.getRuleContext(0, ExpressionContext)!;
    }
    public COLON(): antlr.TerminalNode {
        return this.getToken(PythonParser.COLON, 0)!;
    }
    public NL(): antlr.TerminalNode {
        return this.getToken(PythonParser.NL, 0)!;
    }
    public GHOSTED_BLOCK_START(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.GHOSTED_BLOCK_START, 0);
    }
    public commentText(): CommentTextContext | null {
        return this.getRuleContext(0, CommentTextContext);
    }
    public ordinaryStatement(): OrdinaryStatementContext[];
    public ordinaryStatement(i: number): OrdinaryStatementContext | null;
    public ordinaryStatement(i?: number): OrdinaryStatementContext[] | OrdinaryStatementContext | null {
        if (i === undefined) {
            return this.getRuleContexts(OrdinaryStatementContext);
        }

        return this.getRuleContext(i, OrdinaryStatementContext);
    }
    public GHOSTED_BLOCK_END(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.GHOSTED_BLOCK_END, 0);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_elseIfClause;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterElseIfClause) {
             listener.enterElseIfClause(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitElseIfClause) {
             listener.exitElseIfClause(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitElseIfClause) {
            return visitor.visitElseIfClause(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class ElseClauseContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public ELSE(): antlr.TerminalNode {
        return this.getToken(PythonParser.ELSE, 0)!;
    }
    public COLON(): antlr.TerminalNode {
        return this.getToken(PythonParser.COLON, 0)!;
    }
    public NL(): antlr.TerminalNode {
        return this.getToken(PythonParser.NL, 0)!;
    }
    public GHOSTED_BLOCK_START(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.GHOSTED_BLOCK_START, 0);
    }
    public commentText(): CommentTextContext | null {
        return this.getRuleContext(0, CommentTextContext);
    }
    public ordinaryStatement(): OrdinaryStatementContext[];
    public ordinaryStatement(i: number): OrdinaryStatementContext | null;
    public ordinaryStatement(i?: number): OrdinaryStatementContext[] | OrdinaryStatementContext | null {
        if (i === undefined) {
            return this.getRuleContexts(OrdinaryStatementContext);
        }

        return this.getRuleContext(i, OrdinaryStatementContext);
    }
    public GHOSTED_BLOCK_END(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.GHOSTED_BLOCK_END, 0);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_elseClause;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterElseClause) {
             listener.enterElseClause(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitElseClause) {
             listener.exitElseClause(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitElseClause) {
            return visitor.visitElseClause(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class WhileLoopContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public WHILE(): antlr.TerminalNode {
        return this.getToken(PythonParser.WHILE, 0)!;
    }
    public expression(): ExpressionContext {
        return this.getRuleContext(0, ExpressionContext)!;
    }
    public COLON(): antlr.TerminalNode {
        return this.getToken(PythonParser.COLON, 0)!;
    }
    public NL(): antlr.TerminalNode[];
    public NL(i: number): antlr.TerminalNode | null;
    public NL(i?: number): antlr.TerminalNode | null | antlr.TerminalNode[] {
    	if (i === undefined) {
    		return this.getTokens(PythonParser.NL);
    	} else {
    		return this.getToken(PythonParser.NL, i);
    	}
    }
    public END_WHILE(): antlr.TerminalNode {
        return this.getToken(PythonParser.END_WHILE, 0)!;
    }
    public GHOSTED_BLOCK_START(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.GHOSTED_BLOCK_START, 0);
    }
    public commentText(): CommentTextContext | null {
        return this.getRuleContext(0, CommentTextContext);
    }
    public ordinaryStatement(): OrdinaryStatementContext[];
    public ordinaryStatement(i: number): OrdinaryStatementContext | null;
    public ordinaryStatement(i?: number): OrdinaryStatementContext[] | OrdinaryStatementContext | null {
        if (i === undefined) {
            return this.getRuleContexts(OrdinaryStatementContext);
        }

        return this.getRuleContext(i, OrdinaryStatementContext);
    }
    public GHOSTED_BLOCK_END(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.GHOSTED_BLOCK_END, 0);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_whileLoop;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterWhileLoop) {
             listener.enterWhileLoop(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitWhileLoop) {
             listener.exitWhileLoop(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitWhileLoop) {
            return visitor.visitWhileLoop(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class ForLoopContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public FOR(): antlr.TerminalNode {
        return this.getToken(PythonParser.FOR, 0)!;
    }
    public identifierDef(): IdentifierDefContext {
        return this.getRuleContext(0, IdentifierDefContext)!;
    }
    public IN(): antlr.TerminalNode {
        return this.getToken(PythonParser.IN, 0)!;
    }
    public expression(): ExpressionContext {
        return this.getRuleContext(0, ExpressionContext)!;
    }
    public COLON(): antlr.TerminalNode {
        return this.getToken(PythonParser.COLON, 0)!;
    }
    public NL(): antlr.TerminalNode[];
    public NL(i: number): antlr.TerminalNode | null;
    public NL(i?: number): antlr.TerminalNode | null | antlr.TerminalNode[] {
    	if (i === undefined) {
    		return this.getTokens(PythonParser.NL);
    	} else {
    		return this.getToken(PythonParser.NL, i);
    	}
    }
    public END_FOR(): antlr.TerminalNode {
        return this.getToken(PythonParser.END_FOR, 0)!;
    }
    public GHOSTED_BLOCK_START(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.GHOSTED_BLOCK_START, 0);
    }
    public commentText(): CommentTextContext | null {
        return this.getRuleContext(0, CommentTextContext);
    }
    public ordinaryStatement(): OrdinaryStatementContext[];
    public ordinaryStatement(i: number): OrdinaryStatementContext | null;
    public ordinaryStatement(i?: number): OrdinaryStatementContext[] | OrdinaryStatementContext | null {
        if (i === undefined) {
            return this.getRuleContexts(OrdinaryStatementContext);
        }

        return this.getRuleContext(i, OrdinaryStatementContext);
    }
    public GHOSTED_BLOCK_END(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.GHOSTED_BLOCK_END, 0);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_forLoop;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterForLoop) {
             listener.enterForLoop(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitForLoop) {
             listener.exitForLoop(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitForLoop) {
            return visitor.visitForLoop(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class ProcedureCallContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public term(): TermContext {
        return this.getRuleContext(0, TermContext)!;
    }
    public NL(): antlr.TerminalNode {
        return this.getToken(PythonParser.NL, 0)!;
    }
    public GHOSTED_LINE(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.GHOSTED_LINE, 0);
    }
    public commentText(): CommentTextContext | null {
        return this.getRuleContext(0, CommentTextContext);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_procedureCall;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterProcedureCall) {
             listener.enterProcedureCall(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitProcedureCall) {
             listener.exitProcedureCall(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitProcedureCall) {
            return visitor.visitProcedureCall(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class TryStatementContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public TRY(): antlr.TerminalNode {
        return this.getToken(PythonParser.TRY, 0)!;
    }
    public COLON(): antlr.TerminalNode {
        return this.getToken(PythonParser.COLON, 0)!;
    }
    public NL(): antlr.TerminalNode[];
    public NL(i: number): antlr.TerminalNode | null;
    public NL(i?: number): antlr.TerminalNode | null | antlr.TerminalNode[] {
    	if (i === undefined) {
    		return this.getTokens(PythonParser.NL);
    	} else {
    		return this.getToken(PythonParser.NL, i);
    	}
    }
    public tryClause(): TryClauseContext {
        return this.getRuleContext(0, TryClauseContext)!;
    }
    public END_TRY(): antlr.TerminalNode {
        return this.getToken(PythonParser.END_TRY, 0)!;
    }
    public GHOSTED_BLOCK_START(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.GHOSTED_BLOCK_START, 0);
    }
    public commentText(): CommentTextContext | null {
        return this.getRuleContext(0, CommentTextContext);
    }
    public catchClause(): CatchClauseContext[];
    public catchClause(i: number): CatchClauseContext | null;
    public catchClause(i?: number): CatchClauseContext[] | CatchClauseContext | null {
        if (i === undefined) {
            return this.getRuleContexts(CatchClauseContext);
        }

        return this.getRuleContext(i, CatchClauseContext);
    }
    public GHOSTED_BLOCK_END(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.GHOSTED_BLOCK_END, 0);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_tryStatement;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterTryStatement) {
             listener.enterTryStatement(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitTryStatement) {
             listener.exitTryStatement(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitTryStatement) {
            return visitor.visitTryStatement(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class TryClauseContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public ordinaryStatement(): OrdinaryStatementContext[];
    public ordinaryStatement(i: number): OrdinaryStatementContext | null;
    public ordinaryStatement(i?: number): OrdinaryStatementContext[] | OrdinaryStatementContext | null {
        if (i === undefined) {
            return this.getRuleContexts(OrdinaryStatementContext);
        }

        return this.getRuleContext(i, OrdinaryStatementContext);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_tryClause;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterTryClause) {
             listener.enterTryClause(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitTryClause) {
             listener.exitTryClause(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitTryClause) {
            return visitor.visitTryClause(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class CatchClauseContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public EXCEPT(): antlr.TerminalNode {
        return this.getToken(PythonParser.EXCEPT, 0)!;
    }
    public typeName(): TypeNameContext {
        return this.getRuleContext(0, TypeNameContext)!;
    }
    public AS(): antlr.TerminalNode {
        return this.getToken(PythonParser.AS, 0)!;
    }
    public identifierDef(): IdentifierDefContext {
        return this.getRuleContext(0, IdentifierDefContext)!;
    }
    public COLON(): antlr.TerminalNode {
        return this.getToken(PythonParser.COLON, 0)!;
    }
    public NL(): antlr.TerminalNode {
        return this.getToken(PythonParser.NL, 0)!;
    }
    public GHOSTED_BLOCK_START(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.GHOSTED_BLOCK_START, 0);
    }
    public commentText(): CommentTextContext | null {
        return this.getRuleContext(0, CommentTextContext);
    }
    public ordinaryStatement(): OrdinaryStatementContext[];
    public ordinaryStatement(i: number): OrdinaryStatementContext | null;
    public ordinaryStatement(i?: number): OrdinaryStatementContext[] | OrdinaryStatementContext | null {
        if (i === undefined) {
            return this.getRuleContexts(OrdinaryStatementContext);
        }

        return this.getRuleContext(i, OrdinaryStatementContext);
    }
    public GHOSTED_BLOCK_END(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.GHOSTED_BLOCK_END, 0);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_catchClause;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterCatchClause) {
             listener.enterCatchClause(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitCatchClause) {
             listener.exitCatchClause(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitCatchClause) {
            return visitor.visitCatchClause(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class ThrowStatementContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public RAISE(): antlr.TerminalNode {
        return this.getToken(PythonParser.RAISE, 0)!;
    }
    public typeName(): TypeNameContext {
        return this.getRuleContext(0, TypeNameContext)!;
    }
    public OPEN_BRACKET(): antlr.TerminalNode {
        return this.getToken(PythonParser.OPEN_BRACKET, 0)!;
    }
    public errorMessage(): ErrorMessageContext {
        return this.getRuleContext(0, ErrorMessageContext)!;
    }
    public CLOSE_BRACKET(): antlr.TerminalNode {
        return this.getToken(PythonParser.CLOSE_BRACKET, 0)!;
    }
    public NL(): antlr.TerminalNode {
        return this.getToken(PythonParser.NL, 0)!;
    }
    public GHOSTED_LINE(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.GHOSTED_LINE, 0);
    }
    public commentText(): CommentTextContext | null {
        return this.getRuleContext(0, CommentTextContext);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_throwStatement;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterThrowStatement) {
             listener.enterThrowStatement(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitThrowStatement) {
             listener.exitThrowStatement(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitThrowStatement) {
            return visitor.visitThrowStatement(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class ErrorMessageContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public litString(): LitStringContext | null {
        return this.getRuleContext(0, LitStringContext);
    }
    public interpolatedString(): InterpolatedStringContext | null {
        return this.getRuleContext(0, InterpolatedStringContext);
    }
    public identifierUse(): IdentifierUseContext | null {
        return this.getRuleContext(0, IdentifierUseContext);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_errorMessage;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterErrorMessage) {
             listener.enterErrorMessage(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitErrorMessage) {
             listener.exitErrorMessage(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitErrorMessage) {
            return visitor.visitErrorMessage(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class AssertContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public THIS_INSTANCE(): antlr.TerminalNode {
        return this.getToken(PythonParser.THIS_INSTANCE, 0)!;
    }
    public DOT(): antlr.TerminalNode {
        return this.getToken(PythonParser.DOT, 0)!;
    }
    public ASSERT_EQUAL(): antlr.TerminalNode {
        return this.getToken(PythonParser.ASSERT_EQUAL, 0)!;
    }
    public OPEN_BRACKET(): antlr.TerminalNode {
        return this.getToken(PythonParser.OPEN_BRACKET, 0)!;
    }
    public assertActual(): AssertActualContext {
        return this.getRuleContext(0, AssertActualContext)!;
    }
    public COMMA(): antlr.TerminalNode {
        return this.getToken(PythonParser.COMMA, 0)!;
    }
    public assertExpected(): AssertExpectedContext {
        return this.getRuleContext(0, AssertExpectedContext)!;
    }
    public CLOSE_BRACKET(): antlr.TerminalNode {
        return this.getToken(PythonParser.CLOSE_BRACKET, 0)!;
    }
    public NL(): antlr.TerminalNode {
        return this.getToken(PythonParser.NL, 0)!;
    }
    public GHOSTED_LINE(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.GHOSTED_LINE, 0);
    }
    public commentText(): CommentTextContext | null {
        return this.getRuleContext(0, CommentTextContext);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_assert;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterAssert) {
             listener.enterAssert(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitAssert) {
             listener.exitAssert(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitAssert) {
            return visitor.visitAssert(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class ReturnStatementContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public RETURN(): antlr.TerminalNode {
        return this.getToken(PythonParser.RETURN, 0)!;
    }
    public expression(): ExpressionContext {
        return this.getRuleContext(0, ExpressionContext)!;
    }
    public NL(): antlr.TerminalNode {
        return this.getToken(PythonParser.NL, 0)!;
    }
    public commentText(): CommentTextContext | null {
        return this.getRuleContext(0, CommentTextContext);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_returnStatement;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterReturnStatement) {
             listener.enterReturnStatement(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitReturnStatement) {
             listener.exitReturnStatement(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitReturnStatement) {
            return visitor.visitReturnStatement(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class PasteableMembersContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public selectableMember(): SelectableMemberContext[];
    public selectableMember(i: number): SelectableMemberContext | null;
    public selectableMember(i?: number): SelectableMemberContext[] | SelectableMemberContext | null {
        if (i === undefined) {
            return this.getRuleContexts(SelectableMemberContext);
        }

        return this.getRuleContext(i, SelectableMemberContext);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_pasteableMembers;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterPasteableMembers) {
             listener.enterPasteableMembers(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitPasteableMembers) {
             listener.exitPasteableMembers(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitPasteableMembers) {
            return visitor.visitPasteableMembers(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class SelectableMemberContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public property(): PropertyContext | null {
        return this.getRuleContext(0, PropertyContext);
    }
    public functionMethod(): FunctionMethodContext | null {
        return this.getRuleContext(0, FunctionMethodContext);
    }
    public procedureMethod(): ProcedureMethodContext | null {
        return this.getRuleContext(0, ProcedureMethodContext);
    }
    public abstractFunction(): AbstractFunctionContext | null {
        return this.getRuleContext(0, AbstractFunctionContext);
    }
    public abstractProcedure(): AbstractProcedureContext | null {
        return this.getRuleContext(0, AbstractProcedureContext);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_selectableMember;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterSelectableMember) {
             listener.enterSelectableMember(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitSelectableMember) {
             listener.exitSelectableMember(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitSelectableMember) {
            return visitor.visitSelectableMember(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class ConstructorMemberContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public DEF(): antlr.TerminalNode {
        return this.getToken(PythonParser.DEF, 0)!;
    }
    public INIT(): antlr.TerminalNode {
        return this.getToken(PythonParser.INIT, 0)!;
    }
    public OPEN_BRACKET(): antlr.TerminalNode {
        return this.getToken(PythonParser.OPEN_BRACKET, 0)!;
    }
    public memberParamList(): MemberParamListContext {
        return this.getRuleContext(0, MemberParamListContext)!;
    }
    public CLOSE_BRACKET(): antlr.TerminalNode {
        return this.getToken(PythonParser.CLOSE_BRACKET, 0)!;
    }
    public ARROW(): antlr.TerminalNode {
        return this.getToken(PythonParser.ARROW, 0)!;
    }
    public NONE(): antlr.TerminalNode {
        return this.getToken(PythonParser.NONE, 0)!;
    }
    public COLON(): antlr.TerminalNode {
        return this.getToken(PythonParser.COLON, 0)!;
    }
    public NL(): antlr.TerminalNode[];
    public NL(i: number): antlr.TerminalNode | null;
    public NL(i?: number): antlr.TerminalNode | null | antlr.TerminalNode[] {
    	if (i === undefined) {
    		return this.getTokens(PythonParser.NL);
    	} else {
    		return this.getToken(PythonParser.NL, i);
    	}
    }
    public END_CONSTRUCTOR(): antlr.TerminalNode {
        return this.getToken(PythonParser.END_CONSTRUCTOR, 0)!;
    }
    public GHOSTED_BLOCK_START(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.GHOSTED_BLOCK_START, 0);
    }
    public commentText(): CommentTextContext | null {
        return this.getRuleContext(0, CommentTextContext);
    }
    public GHOSTED_BLOCK_END(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.GHOSTED_BLOCK_END, 0);
    }
    public ordinaryStatement(): OrdinaryStatementContext[];
    public ordinaryStatement(i: number): OrdinaryStatementContext | null;
    public ordinaryStatement(i?: number): OrdinaryStatementContext[] | OrdinaryStatementContext | null {
        if (i === undefined) {
            return this.getRuleContexts(OrdinaryStatementContext);
        }

        return this.getRuleContext(i, OrdinaryStatementContext);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_constructorMember;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterConstructorMember) {
             listener.enterConstructorMember(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitConstructorMember) {
             listener.exitConstructorMember(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitConstructorMember) {
            return visitor.visitConstructorMember(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class PropertyContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public identifierDef(): IdentifierDefContext {
        return this.getRuleContext(0, IdentifierDefContext)!;
    }
    public COLON(): antlr.TerminalNode {
        return this.getToken(PythonParser.COLON, 0)!;
    }
    public type(): TypeContext {
        return this.getRuleContext(0, TypeContext)!;
    }
    public NL(): antlr.TerminalNode {
        return this.getToken(PythonParser.NL, 0)!;
    }
    public GHOSTED_LINE(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.GHOSTED_LINE, 0);
    }
    public SINGLE_EQUALS(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.SINGLE_EQUALS, 0);
    }
    public constantValue(): ConstantValueContext | null {
        return this.getRuleContext(0, ConstantValueContext);
    }
    public PRIVATE_ANNOTATION(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.PRIVATE_ANNOTATION, 0);
    }
    public commentText(): CommentTextContext | null {
        return this.getRuleContext(0, CommentTextContext);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_property;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterProperty) {
             listener.enterProperty(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitProperty) {
             listener.exitProperty(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitProperty) {
            return visitor.visitProperty(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class FunctionMethodContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public DEF(): antlr.TerminalNode {
        return this.getToken(PythonParser.DEF, 0)!;
    }
    public methodName(): MethodNameContext {
        return this.getRuleContext(0, MethodNameContext)!;
    }
    public OPEN_BRACKET(): antlr.TerminalNode {
        return this.getToken(PythonParser.OPEN_BRACKET, 0)!;
    }
    public memberParamList(): MemberParamListContext {
        return this.getRuleContext(0, MemberParamListContext)!;
    }
    public CLOSE_BRACKET(): antlr.TerminalNode {
        return this.getToken(PythonParser.CLOSE_BRACKET, 0)!;
    }
    public ARROW(): antlr.TerminalNode {
        return this.getToken(PythonParser.ARROW, 0)!;
    }
    public type(): TypeContext {
        return this.getRuleContext(0, TypeContext)!;
    }
    public COLON(): antlr.TerminalNode {
        return this.getToken(PythonParser.COLON, 0)!;
    }
    public NL(): antlr.TerminalNode[];
    public NL(i: number): antlr.TerminalNode | null;
    public NL(i?: number): antlr.TerminalNode | null | antlr.TerminalNode[] {
    	if (i === undefined) {
    		return this.getTokens(PythonParser.NL);
    	} else {
    		return this.getToken(PythonParser.NL, i);
    	}
    }
    public returnStatement(): ReturnStatementContext {
        return this.getRuleContext(0, ReturnStatementContext)!;
    }
    public END_FUNCTION(): antlr.TerminalNode {
        return this.getToken(PythonParser.END_FUNCTION, 0)!;
    }
    public GHOSTED_BLOCK_START(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.GHOSTED_BLOCK_START, 0);
    }
    public PRIVATE_ANNOTATION(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.PRIVATE_ANNOTATION, 0);
    }
    public ordinaryStatement(): OrdinaryStatementContext[];
    public ordinaryStatement(i: number): OrdinaryStatementContext | null;
    public ordinaryStatement(i?: number): OrdinaryStatementContext[] | OrdinaryStatementContext | null {
        if (i === undefined) {
            return this.getRuleContexts(OrdinaryStatementContext);
        }

        return this.getRuleContext(i, OrdinaryStatementContext);
    }
    public GHOSTED_BLOCK_END(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.GHOSTED_BLOCK_END, 0);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_functionMethod;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterFunctionMethod) {
             listener.enterFunctionMethod(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitFunctionMethod) {
             listener.exitFunctionMethod(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitFunctionMethod) {
            return visitor.visitFunctionMethod(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class ProcedureMethodContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public DEF(): antlr.TerminalNode {
        return this.getToken(PythonParser.DEF, 0)!;
    }
    public methodName(): MethodNameContext {
        return this.getRuleContext(0, MethodNameContext)!;
    }
    public OPEN_BRACKET(): antlr.TerminalNode {
        return this.getToken(PythonParser.OPEN_BRACKET, 0)!;
    }
    public memberParamList(): MemberParamListContext {
        return this.getRuleContext(0, MemberParamListContext)!;
    }
    public CLOSE_BRACKET(): antlr.TerminalNode {
        return this.getToken(PythonParser.CLOSE_BRACKET, 0)!;
    }
    public ARROW(): antlr.TerminalNode {
        return this.getToken(PythonParser.ARROW, 0)!;
    }
    public NONE(): antlr.TerminalNode {
        return this.getToken(PythonParser.NONE, 0)!;
    }
    public COLON(): antlr.TerminalNode {
        return this.getToken(PythonParser.COLON, 0)!;
    }
    public NL(): antlr.TerminalNode[];
    public NL(i: number): antlr.TerminalNode | null;
    public NL(i?: number): antlr.TerminalNode | null | antlr.TerminalNode[] {
    	if (i === undefined) {
    		return this.getTokens(PythonParser.NL);
    	} else {
    		return this.getToken(PythonParser.NL, i);
    	}
    }
    public END_PROCEDURE(): antlr.TerminalNode {
        return this.getToken(PythonParser.END_PROCEDURE, 0)!;
    }
    public GHOSTED_BLOCK_START(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.GHOSTED_BLOCK_START, 0);
    }
    public PRIVATE_ANNOTATION(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.PRIVATE_ANNOTATION, 0);
    }
    public ordinaryStatement(): OrdinaryStatementContext[];
    public ordinaryStatement(i: number): OrdinaryStatementContext | null;
    public ordinaryStatement(i?: number): OrdinaryStatementContext[] | OrdinaryStatementContext | null {
        if (i === undefined) {
            return this.getRuleContexts(OrdinaryStatementContext);
        }

        return this.getRuleContext(i, OrdinaryStatementContext);
    }
    public GHOSTED_BLOCK_END(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.GHOSTED_BLOCK_END, 0);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_procedureMethod;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterProcedureMethod) {
             listener.enterProcedureMethod(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitProcedureMethod) {
             listener.exitProcedureMethod(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitProcedureMethod) {
            return visitor.visitProcedureMethod(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class AbstractFunctionContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public ABSTRACT_METHOD(): antlr.TerminalNode {
        return this.getToken(PythonParser.ABSTRACT_METHOD, 0)!;
    }
    public NL(): antlr.TerminalNode[];
    public NL(i: number): antlr.TerminalNode | null;
    public NL(i?: number): antlr.TerminalNode | null | antlr.TerminalNode[] {
    	if (i === undefined) {
    		return this.getTokens(PythonParser.NL);
    	} else {
    		return this.getToken(PythonParser.NL, i);
    	}
    }
    public DEF(): antlr.TerminalNode {
        return this.getToken(PythonParser.DEF, 0)!;
    }
    public methodName(): MethodNameContext {
        return this.getRuleContext(0, MethodNameContext)!;
    }
    public OPEN_BRACKET(): antlr.TerminalNode {
        return this.getToken(PythonParser.OPEN_BRACKET, 0)!;
    }
    public memberParamList(): MemberParamListContext {
        return this.getRuleContext(0, MemberParamListContext)!;
    }
    public CLOSE_BRACKET(): antlr.TerminalNode {
        return this.getToken(PythonParser.CLOSE_BRACKET, 0)!;
    }
    public ARROW(): antlr.TerminalNode {
        return this.getToken(PythonParser.ARROW, 0)!;
    }
    public type(): TypeContext {
        return this.getRuleContext(0, TypeContext)!;
    }
    public COLON(): antlr.TerminalNode {
        return this.getToken(PythonParser.COLON, 0)!;
    }
    public PASS(): antlr.TerminalNode {
        return this.getToken(PythonParser.PASS, 0)!;
    }
    public GHOSTED_LINE(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.GHOSTED_LINE, 0);
    }
    public commentText(): CommentTextContext | null {
        return this.getRuleContext(0, CommentTextContext);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_abstractFunction;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterAbstractFunction) {
             listener.enterAbstractFunction(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitAbstractFunction) {
             listener.exitAbstractFunction(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitAbstractFunction) {
            return visitor.visitAbstractFunction(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class AbstractProcedureContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public ABSTRACT_METHOD(): antlr.TerminalNode {
        return this.getToken(PythonParser.ABSTRACT_METHOD, 0)!;
    }
    public NL(): antlr.TerminalNode[];
    public NL(i: number): antlr.TerminalNode | null;
    public NL(i?: number): antlr.TerminalNode | null | antlr.TerminalNode[] {
    	if (i === undefined) {
    		return this.getTokens(PythonParser.NL);
    	} else {
    		return this.getToken(PythonParser.NL, i);
    	}
    }
    public DEF(): antlr.TerminalNode {
        return this.getToken(PythonParser.DEF, 0)!;
    }
    public methodName(): MethodNameContext {
        return this.getRuleContext(0, MethodNameContext)!;
    }
    public OPEN_BRACKET(): antlr.TerminalNode {
        return this.getToken(PythonParser.OPEN_BRACKET, 0)!;
    }
    public memberParamList(): MemberParamListContext {
        return this.getRuleContext(0, MemberParamListContext)!;
    }
    public CLOSE_BRACKET(): antlr.TerminalNode {
        return this.getToken(PythonParser.CLOSE_BRACKET, 0)!;
    }
    public ARROW(): antlr.TerminalNode {
        return this.getToken(PythonParser.ARROW, 0)!;
    }
    public NONE(): antlr.TerminalNode {
        return this.getToken(PythonParser.NONE, 0)!;
    }
    public COLON(): antlr.TerminalNode {
        return this.getToken(PythonParser.COLON, 0)!;
    }
    public PASS(): antlr.TerminalNode {
        return this.getToken(PythonParser.PASS, 0)!;
    }
    public GHOSTED_LINE(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.GHOSTED_LINE, 0);
    }
    public PRIVATE_ANNOTATION(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.PRIVATE_ANNOTATION, 0);
    }
    public commentText(): CommentTextContext | null {
        return this.getRuleContext(0, CommentTextContext);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_abstractProcedure;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterAbstractProcedure) {
             listener.enterAbstractProcedure(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitAbstractProcedure) {
             listener.exitAbstractProcedure(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitAbstractProcedure) {
            return visitor.visitAbstractProcedure(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class StandardNameContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public NAME_STARTING_LC(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.NAME_STARTING_LC, 0);
    }
    public NAME_STARTING_UNDERSCORE(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.NAME_STARTING_UNDERSCORE, 0);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_standardName;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterStandardName) {
             listener.enterStandardName(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitStandardName) {
             listener.exitStandardName(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitStandardName) {
            return visitor.visitStandardName(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class IdentifierDefContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public standardName(): StandardNameContext {
        return this.getRuleContext(0, StandardNameContext)!;
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_identifierDef;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterIdentifierDef) {
             listener.enterIdentifierDef(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitIdentifierDef) {
             listener.exitIdentifierDef(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitIdentifierDef) {
            return visitor.visitIdentifierDef(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class IdentifierUseContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public standardName(): StandardNameContext {
        return this.getRuleContext(0, StandardNameContext)!;
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_identifierUse;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterIdentifierUse) {
             listener.enterIdentifierUse(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitIdentifierUse) {
             listener.exitIdentifierUse(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitIdentifierUse) {
            return visitor.visitIdentifierUse(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class AssignableContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_assignable;
    }
    public override copyFrom(ctx: AssignableContext): void {
        super.copyFrom(ctx);
    }
}
export class SimpleAssignableContext extends AssignableContext {
    public constructor(ctx: AssignableContext) {
        super(ctx.parent, ctx.invokingState);
        super.copyFrom(ctx);
    }
    public identifierUse(): IdentifierUseContext {
        return this.getRuleContext(0, IdentifierUseContext)!;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterSimpleAssignable) {
             listener.enterSimpleAssignable(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitSimpleAssignable) {
             listener.exitSimpleAssignable(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitSimpleAssignable) {
            return visitor.visitSimpleAssignable(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}
export class IndexedAssignableContext extends AssignableContext {
    public constructor(ctx: AssignableContext) {
        super(ctx.parent, ctx.invokingState);
        super.copyFrom(ctx);
    }
    public assignable(): AssignableContext {
        return this.getRuleContext(0, AssignableContext)!;
    }
    public index(): IndexContext {
        return this.getRuleContext(0, IndexContext)!;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterIndexedAssignable) {
             listener.enterIndexedAssignable(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitIndexedAssignable) {
             listener.exitIndexedAssignable(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitIndexedAssignable) {
            return visitor.visitIndexedAssignable(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}
export class ThisAssignableContext extends AssignableContext {
    public constructor(ctx: AssignableContext) {
        super(ctx.parent, ctx.invokingState);
        super.copyFrom(ctx);
    }
    public THIS_INSTANCE(): antlr.TerminalNode {
        return this.getToken(PythonParser.THIS_INSTANCE, 0)!;
    }
    public DOT(): antlr.TerminalNode {
        return this.getToken(PythonParser.DOT, 0)!;
    }
    public identifierUse(): IdentifierUseContext {
        return this.getRuleContext(0, IdentifierUseContext)!;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterThisAssignable) {
             listener.enterThisAssignable(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitThisAssignable) {
             listener.exitThisAssignable(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitThisAssignable) {
            return visitor.visitThisAssignable(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class MethodNameContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public standardName(): StandardNameContext {
        return this.getRuleContext(0, StandardNameContext)!;
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_methodName;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterMethodName) {
             listener.enterMethodName(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitMethodName) {
             listener.exitMethodName(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitMethodName) {
            return visitor.visitMethodName(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class TestNameContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public NAME_STARTING_TEST_(): antlr.TerminalNode {
        return this.getToken(PythonParser.NAME_STARTING_TEST_, 0)!;
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_testName;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterTestName) {
             listener.enterTestName(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitTestName) {
             listener.exitTestName(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitTestName) {
            return visitor.visitTestName(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class TestClassNameContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public NAME_STARTING_UC(): antlr.TerminalNode {
        return this.getToken(PythonParser.NAME_STARTING_UC, 0)!;
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_testClassName;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterTestClassName) {
             listener.enterTestClassName(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitTestClassName) {
             listener.exitTestClassName(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitTestClassName) {
            return visitor.visitTestClassName(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class TypeNameContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_typeName;
    }
    public override copyFrom(ctx: TypeNameContext): void {
        super.copyFrom(ctx);
    }
}
export class IntTypeNameContext extends TypeNameContext {
    public constructor(ctx: TypeNameContext) {
        super(ctx.parent, ctx.invokingState);
        super.copyFrom(ctx);
    }
    public INT_NAME(): antlr.TerminalNode {
        return this.getToken(PythonParser.INT_NAME, 0)!;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterIntTypeName) {
             listener.enterIntTypeName(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitIntTypeName) {
             listener.exitIntTypeName(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitIntTypeName) {
            return visitor.visitIntTypeName(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}
export class ListTypeNameContext extends TypeNameContext {
    public constructor(ctx: TypeNameContext) {
        super(ctx.parent, ctx.invokingState);
        super.copyFrom(ctx);
    }
    public LIST_NAME(): antlr.TerminalNode {
        return this.getToken(PythonParser.LIST_NAME, 0)!;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterListTypeName) {
             listener.enterListTypeName(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitListTypeName) {
             listener.exitListTypeName(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitListTypeName) {
            return visitor.visitListTypeName(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}
export class UdtTypeNameContext extends TypeNameContext {
    public constructor(ctx: TypeNameContext) {
        super(ctx.parent, ctx.invokingState);
        super.copyFrom(ctx);
    }
    public NAME_STARTING_UC(): antlr.TerminalNode {
        return this.getToken(PythonParser.NAME_STARTING_UC, 0)!;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterUdtTypeName) {
             listener.enterUdtTypeName(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitUdtTypeName) {
             listener.exitUdtTypeName(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitUdtTypeName) {
            return visitor.visitUdtTypeName(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}
export class BoolTypeNameContext extends TypeNameContext {
    public constructor(ctx: TypeNameContext) {
        super(ctx.parent, ctx.invokingState);
        super.copyFrom(ctx);
    }
    public BOOL_NAME(): antlr.TerminalNode {
        return this.getToken(PythonParser.BOOL_NAME, 0)!;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterBoolTypeName) {
             listener.enterBoolTypeName(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitBoolTypeName) {
             listener.exitBoolTypeName(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitBoolTypeName) {
            return visitor.visitBoolTypeName(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}
export class DictTypeNameContext extends TypeNameContext {
    public constructor(ctx: TypeNameContext) {
        super(ctx.parent, ctx.invokingState);
        super.copyFrom(ctx);
    }
    public DICT_NAME(): antlr.TerminalNode {
        return this.getToken(PythonParser.DICT_NAME, 0)!;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterDictTypeName) {
             listener.enterDictTypeName(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitDictTypeName) {
             listener.exitDictTypeName(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitDictTypeName) {
            return visitor.visitDictTypeName(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}
export class FloatTypeNameContext extends TypeNameContext {
    public constructor(ctx: TypeNameContext) {
        super(ctx.parent, ctx.invokingState);
        super.copyFrom(ctx);
    }
    public FLOAT_NAME(): antlr.TerminalNode {
        return this.getToken(PythonParser.FLOAT_NAME, 0)!;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterFloatTypeName) {
             listener.enterFloatTypeName(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitFloatTypeName) {
             listener.exitFloatTypeName(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitFloatTypeName) {
            return visitor.visitFloatTypeName(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}
export class StringTypeNameContext extends TypeNameContext {
    public constructor(ctx: TypeNameContext) {
        super(ctx.parent, ctx.invokingState);
        super.copyFrom(ctx);
    }
    public STRING_NAME(): antlr.TerminalNode {
        return this.getToken(PythonParser.STRING_NAME, 0)!;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterStringTypeName) {
             listener.enterStringTypeName(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitStringTypeName) {
             listener.exitStringTypeName(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitStringTypeName) {
            return visitor.visitStringTypeName(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class ConstantValueContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public litBoolean(): LitBooleanContext | null {
        return this.getRuleContext(0, LitBooleanContext);
    }
    public litInt(): LitIntContext | null {
        return this.getRuleContext(0, LitIntContext);
    }
    public litFloat(): LitFloatContext | null {
        return this.getRuleContext(0, LitFloatContext);
    }
    public litString(): LitStringContext | null {
        return this.getRuleContext(0, LitStringContext);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_constantValue;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterConstantValue) {
             listener.enterConstantValue(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitConstantValue) {
             listener.exitConstantValue(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitConstantValue) {
            return visitor.visitConstantValue(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class ArgListContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public argument(): ArgumentContext[];
    public argument(i: number): ArgumentContext | null;
    public argument(i?: number): ArgumentContext[] | ArgumentContext | null {
        if (i === undefined) {
            return this.getRuleContexts(ArgumentContext);
        }

        return this.getRuleContext(i, ArgumentContext);
    }
    public COMMA(): antlr.TerminalNode[];
    public COMMA(i: number): antlr.TerminalNode | null;
    public COMMA(i?: number): antlr.TerminalNode | null | antlr.TerminalNode[] {
    	if (i === undefined) {
    		return this.getTokens(PythonParser.COMMA);
    	} else {
    		return this.getToken(PythonParser.COMMA, i);
    	}
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_argList;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterArgList) {
             listener.enterArgList(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitArgList) {
             listener.exitArgList(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitArgList) {
            return visitor.visitArgList(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class ArgumentContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public lambda(): LambdaContext | null {
        return this.getRuleContext(0, LambdaContext);
    }
    public expression(): ExpressionContext | null {
        return this.getRuleContext(0, ExpressionContext);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_argument;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterArgument) {
             listener.enterArgument(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitArgument) {
             listener.exitArgument(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitArgument) {
            return visitor.visitArgument(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class ParamListContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public paramDef(): ParamDefContext[];
    public paramDef(i: number): ParamDefContext | null;
    public paramDef(i?: number): ParamDefContext[] | ParamDefContext | null {
        if (i === undefined) {
            return this.getRuleContexts(ParamDefContext);
        }

        return this.getRuleContext(i, ParamDefContext);
    }
    public COMMA(): antlr.TerminalNode[];
    public COMMA(i: number): antlr.TerminalNode | null;
    public COMMA(i?: number): antlr.TerminalNode | null | antlr.TerminalNode[] {
    	if (i === undefined) {
    		return this.getTokens(PythonParser.COMMA);
    	} else {
    		return this.getToken(PythonParser.COMMA, i);
    	}
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_paramList;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterParamList) {
             listener.enterParamList(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitParamList) {
             listener.exitParamList(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitParamList) {
            return visitor.visitParamList(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class MemberParamListContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public THIS_INSTANCE(): antlr.TerminalNode {
        return this.getToken(PythonParser.THIS_INSTANCE, 0)!;
    }
    public COLON(): antlr.TerminalNode {
        return this.getToken(PythonParser.COLON, 0)!;
    }
    public type(): TypeContext {
        return this.getRuleContext(0, TypeContext)!;
    }
    public COMMA(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.COMMA, 0);
    }
    public paramList(): ParamListContext | null {
        return this.getRuleContext(0, ParamListContext);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_memberParamList;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterMemberParamList) {
             listener.enterMemberParamList(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitMemberParamList) {
             listener.exitMemberParamList(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitMemberParamList) {
            return visitor.visitMemberParamList(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class IdentifierListContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public identifierDef(): IdentifierDefContext[];
    public identifierDef(i: number): IdentifierDefContext | null;
    public identifierDef(i?: number): IdentifierDefContext[] | IdentifierDefContext | null {
        if (i === undefined) {
            return this.getRuleContexts(IdentifierDefContext);
        }

        return this.getRuleContext(i, IdentifierDefContext);
    }
    public COMMA(): antlr.TerminalNode[];
    public COMMA(i: number): antlr.TerminalNode | null;
    public COMMA(i?: number): antlr.TerminalNode | null | antlr.TerminalNode[] {
    	if (i === undefined) {
    		return this.getTokens(PythonParser.COMMA);
    	} else {
    		return this.getToken(PythonParser.COMMA, i);
    	}
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_identifierList;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterIdentifierList) {
             listener.enterIdentifierList(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitIdentifierList) {
             listener.exitIdentifierList(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitIdentifierList) {
            return visitor.visitIdentifierList(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class ExpressionListContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public expression(): ExpressionContext[];
    public expression(i: number): ExpressionContext | null;
    public expression(i?: number): ExpressionContext[] | ExpressionContext | null {
        if (i === undefined) {
            return this.getRuleContexts(ExpressionContext);
        }

        return this.getRuleContext(i, ExpressionContext);
    }
    public COMMA(): antlr.TerminalNode[];
    public COMMA(i: number): antlr.TerminalNode | null;
    public COMMA(i?: number): antlr.TerminalNode | null | antlr.TerminalNode[] {
    	if (i === undefined) {
    		return this.getTokens(PythonParser.COMMA);
    	} else {
    		return this.getToken(PythonParser.COMMA, i);
    	}
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_expressionList;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterExpressionList) {
             listener.enterExpressionList(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitExpressionList) {
             listener.exitExpressionList(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitExpressionList) {
            return visitor.visitExpressionList(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class EnumMemberDefContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public enumMemberName(): EnumMemberNameContext {
        return this.getRuleContext(0, EnumMemberNameContext)!;
    }
    public SINGLE_EQUALS(): antlr.TerminalNode {
        return this.getToken(PythonParser.SINGLE_EQUALS, 0)!;
    }
    public litInt(): LitIntContext {
        return this.getRuleContext(0, LitIntContext)!;
    }
    public NL(): antlr.TerminalNode {
        return this.getToken(PythonParser.NL, 0)!;
    }
    public GHOSTED_LINE(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.GHOSTED_LINE, 0);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_enumMemberDef;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterEnumMemberDef) {
             listener.enterEnumMemberDef(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitEnumMemberDef) {
             listener.exitEnumMemberDef(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitEnumMemberDef) {
            return visitor.visitEnumMemberDef(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class EnumMemberNameContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public NAME_STARTING_LC(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.NAME_STARTING_LC, 0);
    }
    public NAME_ALL_CAPS(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.NAME_ALL_CAPS, 0);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_enumMemberName;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterEnumMemberName) {
             listener.enterEnumMemberName(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitEnumMemberName) {
             listener.exitEnumMemberName(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitEnumMemberName) {
            return visitor.visitEnumMemberName(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class TypeContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public typeTuple(): TypeTupleContext | null {
        return this.getRuleContext(0, TypeTupleContext);
    }
    public typeName(): TypeNameContext | null {
        return this.getRuleContext(0, TypeNameContext);
    }
    public typeGeneric(): TypeGenericContext | null {
        return this.getRuleContext(0, TypeGenericContext);
    }
    public typeFunc(): TypeFuncContext | null {
        return this.getRuleContext(0, TypeFuncContext);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_type;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterType) {
             listener.enterType(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitType) {
             listener.exitType(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitType) {
            return visitor.visitType(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class AssertActualContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public expression(): ExpressionContext {
        return this.getRuleContext(0, ExpressionContext)!;
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_assertActual;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterAssertActual) {
             listener.enterAssertActual(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitAssertActual) {
             listener.exitAssertActual(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitAssertActual) {
            return visitor.visitAssertActual(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class AssertExpectedContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public expression(): ExpressionContext {
        return this.getRuleContext(0, ExpressionContext)!;
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_assertExpected;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterAssertExpected) {
             listener.enterAssertExpected(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitAssertExpected) {
             listener.exitAssertExpected(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitAssertExpected) {
            return visitor.visitAssertExpected(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class LitValueContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public litBoolean(): LitBooleanContext | null {
        return this.getRuleContext(0, LitBooleanContext);
    }
    public litInt(): LitIntContext | null {
        return this.getRuleContext(0, LitIntContext);
    }
    public litFloat(): LitFloatContext | null {
        return this.getRuleContext(0, LitFloatContext);
    }
    public litString(): LitStringContext | null {
        return this.getRuleContext(0, LitStringContext);
    }
    public interpolatedString(): InterpolatedStringContext | null {
        return this.getRuleContext(0, InterpolatedStringContext);
    }
    public enumMemberUse(): EnumMemberUseContext | null {
        return this.getRuleContext(0, EnumMemberUseContext);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_litValue;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterLitValue) {
             listener.enterLitValue(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitLitValue) {
             listener.exitLitValue(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitLitValue) {
            return visitor.visitLitValue(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class LitBooleanContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_litBoolean;
    }
    public override copyFrom(ctx: LitBooleanContext): void {
        super.copyFrom(ctx);
    }
}
export class LitBooleanFalseContext extends LitBooleanContext {
    public constructor(ctx: LitBooleanContext) {
        super(ctx.parent, ctx.invokingState);
        super.copyFrom(ctx);
    }
    public FALSE(): antlr.TerminalNode {
        return this.getToken(PythonParser.FALSE, 0)!;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterLitBooleanFalse) {
             listener.enterLitBooleanFalse(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitLitBooleanFalse) {
             listener.exitLitBooleanFalse(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitLitBooleanFalse) {
            return visitor.visitLitBooleanFalse(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}
export class LitBooleanTrueContext extends LitBooleanContext {
    public constructor(ctx: LitBooleanContext) {
        super(ctx.parent, ctx.invokingState);
        super.copyFrom(ctx);
    }
    public TRUE(): antlr.TerminalNode {
        return this.getToken(PythonParser.TRUE, 0)!;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterLitBooleanTrue) {
             listener.enterLitBooleanTrue(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitLitBooleanTrue) {
             listener.exitLitBooleanTrue(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitLitBooleanTrue) {
            return visitor.visitLitBooleanTrue(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class LitIntContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_litInt;
    }
    public override copyFrom(ctx: LitIntContext): void {
        super.copyFrom(ctx);
    }
}
export class LitBinaryContext extends LitIntContext {
    public constructor(ctx: LitIntContext) {
        super(ctx.parent, ctx.invokingState);
        super.copyFrom(ctx);
    }
    public LITERAL_BINARY(): antlr.TerminalNode {
        return this.getToken(PythonParser.LITERAL_BINARY, 0)!;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterLitBinary) {
             listener.enterLitBinary(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitLitBinary) {
             listener.exitLitBinary(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitLitBinary) {
            return visitor.visitLitBinary(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}
export class LitIntegerContext extends LitIntContext {
    public constructor(ctx: LitIntContext) {
        super(ctx.parent, ctx.invokingState);
        super.copyFrom(ctx);
    }
    public LITERAL_INTEGER(): antlr.TerminalNode {
        return this.getToken(PythonParser.LITERAL_INTEGER, 0)!;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterLitInteger) {
             listener.enterLitInteger(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitLitInteger) {
             listener.exitLitInteger(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitLitInteger) {
            return visitor.visitLitInteger(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}
export class LitHexContext extends LitIntContext {
    public constructor(ctx: LitIntContext) {
        super(ctx.parent, ctx.invokingState);
        super.copyFrom(ctx);
    }
    public LITERAL_HEX(): antlr.TerminalNode {
        return this.getToken(PythonParser.LITERAL_HEX, 0)!;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterLitHex) {
             listener.enterLitHex(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitLitHex) {
             listener.exitLitHex(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitLitHex) {
            return visitor.visitLitHex(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class LitFloatContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public LITERAL_FLOAT(): antlr.TerminalNode {
        return this.getToken(PythonParser.LITERAL_FLOAT, 0)!;
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_litFloat;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterLitFloat) {
             listener.enterLitFloat(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitLitFloat) {
             listener.exitLitFloat(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitLitFloat) {
            return visitor.visitLitFloat(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class LitStringContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public LITERAL_STRING(): antlr.TerminalNode {
        return this.getToken(PythonParser.LITERAL_STRING, 0)!;
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_litString;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterLitString) {
             listener.enterLitString(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitLitString) {
             listener.exitLitString(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitLitString) {
            return visitor.visitLitString(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class InterpolatedStringContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public START_INTERPOLATED_STRING(): antlr.TerminalNode {
        return this.getToken(PythonParser.START_INTERPOLATED_STRING, 0)!;
    }
    public DOUBLE_QUOTES(): antlr.TerminalNode {
        return this.getToken(PythonParser.DOUBLE_QUOTES, 0)!;
    }
    public segment(): SegmentContext[];
    public segment(i: number): SegmentContext | null;
    public segment(i?: number): SegmentContext[] | SegmentContext | null {
        if (i === undefined) {
            return this.getRuleContexts(SegmentContext);
        }

        return this.getRuleContext(i, SegmentContext);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_interpolatedString;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterInterpolatedString) {
             listener.enterInterpolatedString(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitInterpolatedString) {
             listener.exitInterpolatedString(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitInterpolatedString) {
            return visitor.visitInterpolatedString(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class SegmentContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public interpolatedStringText(): InterpolatedStringTextContext | null {
        return this.getRuleContext(0, InterpolatedStringTextContext);
    }
    public interpolatedStringExpression(): InterpolatedStringExpressionContext | null {
        return this.getRuleContext(0, InterpolatedStringExpressionContext);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_segment;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterSegment) {
             listener.enterSegment(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitSegment) {
             listener.exitSegment(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitSegment) {
            return visitor.visitSegment(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class InterpolatedStringTextContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public Grapheme(): antlr.TerminalNode[];
    public Grapheme(i: number): antlr.TerminalNode | null;
    public Grapheme(i?: number): antlr.TerminalNode | null | antlr.TerminalNode[] {
    	if (i === undefined) {
    		return this.getTokens(PythonParser.Grapheme);
    	} else {
    		return this.getToken(PythonParser.Grapheme, i);
    	}
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_interpolatedStringText;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterInterpolatedStringText) {
             listener.enterInterpolatedStringText(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitInterpolatedStringText) {
             listener.exitInterpolatedStringText(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitInterpolatedStringText) {
            return visitor.visitInterpolatedStringText(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class InterpolatedStringExpressionContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public OPEN_BRACE(): antlr.TerminalNode {
        return this.getToken(PythonParser.OPEN_BRACE, 0)!;
    }
    public expression(): ExpressionContext {
        return this.getRuleContext(0, ExpressionContext)!;
    }
    public CLOSE_BRACE(): antlr.TerminalNode {
        return this.getToken(PythonParser.CLOSE_BRACE, 0)!;
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_interpolatedStringExpression;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterInterpolatedStringExpression) {
             listener.enterInterpolatedStringExpression(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitInterpolatedStringExpression) {
             listener.exitInterpolatedStringExpression(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitInterpolatedStringExpression) {
            return visitor.visitInterpolatedStringExpression(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class EnumMemberUseContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public typeName(): TypeNameContext {
        return this.getRuleContext(0, TypeNameContext)!;
    }
    public DOT(): antlr.TerminalNode {
        return this.getToken(PythonParser.DOT, 0)!;
    }
    public enumMemberName(): EnumMemberNameContext {
        return this.getRuleContext(0, EnumMemberNameContext)!;
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_enumMemberUse;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterEnumMemberUse) {
             listener.enterEnumMemberUse(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitEnumMemberUse) {
             listener.exitEnumMemberUse(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitEnumMemberUse) {
            return visitor.visitEnumMemberUse(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class IndexContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public OPEN_SQ_BRACKET(): antlr.TerminalNode {
        return this.getToken(PythonParser.OPEN_SQ_BRACKET, 0)!;
    }
    public expression(): ExpressionContext {
        return this.getRuleContext(0, ExpressionContext)!;
    }
    public CLOSE_SQ_BRACKET(): antlr.TerminalNode {
        return this.getToken(PythonParser.CLOSE_SQ_BRACKET, 0)!;
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_index;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterIndex) {
             listener.enterIndex(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitIndex) {
             listener.exitIndex(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitIndex) {
            return visitor.visitIndex(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class ExpressionContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_expression;
    }
    public override copyFrom(ctx: ExpressionContext): void {
        super.copyFrom(ctx);
    }
}
export class PowerExpressionContext extends ExpressionContext {
    public _left?: ExpressionContext;
    public _right?: ExpressionContext;
    public constructor(ctx: ExpressionContext) {
        super(ctx.parent, ctx.invokingState);
        super.copyFrom(ctx);
    }
    public opPOWER(): OpPOWERContext {
        return this.getRuleContext(0, OpPOWERContext)!;
    }
    public expression(): ExpressionContext[];
    public expression(i: number): ExpressionContext | null;
    public expression(i?: number): ExpressionContext[] | ExpressionContext | null {
        if (i === undefined) {
            return this.getRuleContexts(ExpressionContext);
        }

        return this.getRuleContext(i, ExpressionContext);
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterPowerExpression) {
             listener.enterPowerExpression(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitPowerExpression) {
             listener.exitPowerExpression(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitPowerExpression) {
            return visitor.visitPowerExpression(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}
export class MultDivExpressionContext extends ExpressionContext {
    public _left?: ExpressionContext;
    public _right?: ExpressionContext;
    public constructor(ctx: ExpressionContext) {
        super(ctx.parent, ctx.invokingState);
        super.copyFrom(ctx);
    }
    public expression(): ExpressionContext[];
    public expression(i: number): ExpressionContext | null;
    public expression(i?: number): ExpressionContext[] | ExpressionContext | null {
        if (i === undefined) {
            return this.getRuleContexts(ExpressionContext);
        }

        return this.getRuleContext(i, ExpressionContext);
    }
    public opMULT(): OpMULTContext | null {
        return this.getRuleContext(0, OpMULTContext);
    }
    public opDIVIDE(): OpDIVIDEContext | null {
        return this.getRuleContext(0, OpDIVIDEContext);
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterMultDivExpression) {
             listener.enterMultDivExpression(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitMultDivExpression) {
             listener.exitMultDivExpression(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitMultDivExpression) {
            return visitor.visitMultDivExpression(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}
export class BinaryExpressionLabelContext extends ExpressionContext {
    public constructor(ctx: ExpressionContext) {
        super(ctx.parent, ctx.invokingState);
        super.copyFrom(ctx);
    }
    public binaryExpression(): BinaryExpressionContext {
        return this.getRuleContext(0, BinaryExpressionContext)!;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterBinaryExpressionLabel) {
             listener.enterBinaryExpressionLabel(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitBinaryExpressionLabel) {
             listener.exitBinaryExpressionLabel(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitBinaryExpressionLabel) {
            return visitor.visitBinaryExpressionLabel(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}
export class AddSubtractExpressionContext extends ExpressionContext {
    public _left?: ExpressionContext;
    public _right?: ExpressionContext;
    public constructor(ctx: ExpressionContext) {
        super(ctx.parent, ctx.invokingState);
        super.copyFrom(ctx);
    }
    public expression(): ExpressionContext[];
    public expression(i: number): ExpressionContext | null;
    public expression(i?: number): ExpressionContext[] | ExpressionContext | null {
        if (i === undefined) {
            return this.getRuleContexts(ExpressionContext);
        }

        return this.getRuleContext(i, ExpressionContext);
    }
    public opPLUS(): OpPLUSContext | null {
        return this.getRuleContext(0, OpPLUSContext);
    }
    public opMINUS(): OpMINUSContext | null {
        return this.getRuleContext(0, OpMINUSContext);
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterAddSubtractExpression) {
             listener.enterAddSubtractExpression(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitAddSubtractExpression) {
             listener.exitAddSubtractExpression(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitAddSubtractExpression) {
            return visitor.visitAddSubtractExpression(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}
export class ComparisonExpressionContext extends ExpressionContext {
    public _left?: ExpressionContext;
    public _right?: ExpressionContext;
    public constructor(ctx: ExpressionContext) {
        super(ctx.parent, ctx.invokingState);
        super.copyFrom(ctx);
    }
    public expression(): ExpressionContext[];
    public expression(i: number): ExpressionContext | null;
    public expression(i?: number): ExpressionContext[] | ExpressionContext | null {
        if (i === undefined) {
            return this.getRuleContexts(ExpressionContext);
        }

        return this.getRuleContext(i, ExpressionContext);
    }
    public opEQUAL(): OpEQUALContext | null {
        return this.getRuleContext(0, OpEQUALContext);
    }
    public opNOT_EQUAL(): OpNOT_EQUALContext | null {
        return this.getRuleContext(0, OpNOT_EQUALContext);
    }
    public opGT(): OpGTContext | null {
        return this.getRuleContext(0, OpGTContext);
    }
    public opLT(): OpLTContext | null {
        return this.getRuleContext(0, OpLTContext);
    }
    public opGE(): OpGEContext | null {
        return this.getRuleContext(0, OpGEContext);
    }
    public opLE(): OpLEContext | null {
        return this.getRuleContext(0, OpLEContext);
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterComparisonExpression) {
             listener.enterComparisonExpression(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitComparisonExpression) {
             listener.exitComparisonExpression(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitComparisonExpression) {
            return visitor.visitComparisonExpression(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}
export class NewInstanceExpressionContext extends ExpressionContext {
    public constructor(ctx: ExpressionContext) {
        super(ctx.parent, ctx.invokingState);
        super.copyFrom(ctx);
    }
    public newInstance(): NewInstanceContext {
        return this.getRuleContext(0, NewInstanceContext)!;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterNewInstanceExpression) {
             listener.enterNewInstanceExpression(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitNewInstanceExpression) {
             listener.exitNewInstanceExpression(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitNewInstanceExpression) {
            return visitor.visitNewInstanceExpression(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}
export class IfExpressionContext extends ExpressionContext {
    public _trueExpr?: ExpressionContext;
    public _condition?: ExpressionContext;
    public _elifCondition?: ExpressionContext;
    public _falseExpr?: ExpressionContext;
    public constructor(ctx: ExpressionContext) {
        super(ctx.parent, ctx.invokingState);
        super.copyFrom(ctx);
    }
    public IF(): antlr.TerminalNode {
        return this.getToken(PythonParser.IF, 0)!;
    }
    public ELSE(): antlr.TerminalNode {
        return this.getToken(PythonParser.ELSE, 0)!;
    }
    public expression(): ExpressionContext[];
    public expression(i: number): ExpressionContext | null;
    public expression(i?: number): ExpressionContext[] | ExpressionContext | null {
        if (i === undefined) {
            return this.getRuleContexts(ExpressionContext);
        }

        return this.getRuleContext(i, ExpressionContext);
    }
    public ELIF(): antlr.TerminalNode[];
    public ELIF(i: number): antlr.TerminalNode | null;
    public ELIF(i?: number): antlr.TerminalNode | null | antlr.TerminalNode[] {
    	if (i === undefined) {
    		return this.getTokens(PythonParser.ELIF);
    	} else {
    		return this.getToken(PythonParser.ELIF, i);
    	}
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterIfExpression) {
             listener.enterIfExpression(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitIfExpression) {
             listener.exitIfExpression(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitIfExpression) {
            return visitor.visitIfExpression(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}
export class TermExpressionContext extends ExpressionContext {
    public constructor(ctx: ExpressionContext) {
        super(ctx.parent, ctx.invokingState);
        super.copyFrom(ctx);
    }
    public term(): TermContext {
        return this.getRuleContext(0, TermContext)!;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterTermExpression) {
             listener.enterTermExpression(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitTermExpression) {
             listener.exitTermExpression(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitTermExpression) {
            return visitor.visitTermExpression(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class OpPOWERContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public POWER(): antlr.TerminalNode {
        return this.getToken(PythonParser.POWER, 0)!;
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_opPOWER;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterOpPOWER) {
             listener.enterOpPOWER(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitOpPOWER) {
             listener.exitOpPOWER(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitOpPOWER) {
            return visitor.visitOpPOWER(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class OpMULTContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public MULT(): antlr.TerminalNode {
        return this.getToken(PythonParser.MULT, 0)!;
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_opMULT;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterOpMULT) {
             listener.enterOpMULT(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitOpMULT) {
             listener.exitOpMULT(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitOpMULT) {
            return visitor.visitOpMULT(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class OpDIVIDEContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public DIVIDE(): antlr.TerminalNode {
        return this.getToken(PythonParser.DIVIDE, 0)!;
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_opDIVIDE;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterOpDIVIDE) {
             listener.enterOpDIVIDE(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitOpDIVIDE) {
             listener.exitOpDIVIDE(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitOpDIVIDE) {
            return visitor.visitOpDIVIDE(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class OpPLUSContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public PLUS(): antlr.TerminalNode {
        return this.getToken(PythonParser.PLUS, 0)!;
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_opPLUS;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterOpPLUS) {
             listener.enterOpPLUS(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitOpPLUS) {
             listener.exitOpPLUS(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitOpPLUS) {
            return visitor.visitOpPLUS(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class OpMINUSContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public MINUS(): antlr.TerminalNode {
        return this.getToken(PythonParser.MINUS, 0)!;
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_opMINUS;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterOpMINUS) {
             listener.enterOpMINUS(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitOpMINUS) {
             listener.exitOpMINUS(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitOpMINUS) {
            return visitor.visitOpMINUS(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class OpEQUALContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public EQUAL(): antlr.TerminalNode {
        return this.getToken(PythonParser.EQUAL, 0)!;
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_opEQUAL;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterOpEQUAL) {
             listener.enterOpEQUAL(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitOpEQUAL) {
             listener.exitOpEQUAL(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitOpEQUAL) {
            return visitor.visitOpEQUAL(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class OpNOT_EQUALContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public NOT_EQUAL(): antlr.TerminalNode {
        return this.getToken(PythonParser.NOT_EQUAL, 0)!;
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_opNOT_EQUAL;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterOpNOT_EQUAL) {
             listener.enterOpNOT_EQUAL(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitOpNOT_EQUAL) {
             listener.exitOpNOT_EQUAL(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitOpNOT_EQUAL) {
            return visitor.visitOpNOT_EQUAL(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class OpGTContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public GT(): antlr.TerminalNode {
        return this.getToken(PythonParser.GT, 0)!;
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_opGT;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterOpGT) {
             listener.enterOpGT(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitOpGT) {
             listener.exitOpGT(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitOpGT) {
            return visitor.visitOpGT(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class OpLTContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public LT(): antlr.TerminalNode {
        return this.getToken(PythonParser.LT, 0)!;
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_opLT;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterOpLT) {
             listener.enterOpLT(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitOpLT) {
             listener.exitOpLT(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitOpLT) {
            return visitor.visitOpLT(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class OpGEContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public GE(): antlr.TerminalNode {
        return this.getToken(PythonParser.GE, 0)!;
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_opGE;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterOpGE) {
             listener.enterOpGE(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitOpGE) {
             listener.exitOpGE(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitOpGE) {
            return visitor.visitOpGE(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class OpLEContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public LE(): antlr.TerminalNode {
        return this.getToken(PythonParser.LE, 0)!;
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_opLE;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterOpLE) {
             listener.enterOpLE(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitOpLE) {
             listener.exitOpLE(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitOpLE) {
            return visitor.visitOpLE(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class BinaryOperatorContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_binaryOperator;
    }
    public override copyFrom(ctx: BinaryOperatorContext): void {
        super.copyFrom(ctx);
    }
}
export class OpORContext extends BinaryOperatorContext {
    public constructor(ctx: BinaryOperatorContext) {
        super(ctx.parent, ctx.invokingState);
        super.copyFrom(ctx);
    }
    public OR(): antlr.TerminalNode {
        return this.getToken(PythonParser.OR, 0)!;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterOpOR) {
             listener.enterOpOR(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitOpOR) {
             listener.exitOpOR(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitOpOR) {
            return visitor.visitOpOR(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}
export class OpMODContext extends BinaryOperatorContext {
    public constructor(ctx: BinaryOperatorContext) {
        super(ctx.parent, ctx.invokingState);
        super.copyFrom(ctx);
    }
    public MOD(): antlr.TerminalNode {
        return this.getToken(PythonParser.MOD, 0)!;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterOpMOD) {
             listener.enterOpMOD(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitOpMOD) {
             listener.exitOpMOD(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitOpMOD) {
            return visitor.visitOpMOD(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}
export class OpREF_NOT_EQUALContext extends BinaryOperatorContext {
    public constructor(ctx: BinaryOperatorContext) {
        super(ctx.parent, ctx.invokingState);
        super.copyFrom(ctx);
    }
    public REF_NOT_EQUAL(): antlr.TerminalNode {
        return this.getToken(PythonParser.REF_NOT_EQUAL, 0)!;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterOpREF_NOT_EQUAL) {
             listener.enterOpREF_NOT_EQUAL(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitOpREF_NOT_EQUAL) {
             listener.exitOpREF_NOT_EQUAL(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitOpREF_NOT_EQUAL) {
            return visitor.visitOpREF_NOT_EQUAL(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}
export class OpANDContext extends BinaryOperatorContext {
    public constructor(ctx: BinaryOperatorContext) {
        super(ctx.parent, ctx.invokingState);
        super.copyFrom(ctx);
    }
    public AND(): antlr.TerminalNode {
        return this.getToken(PythonParser.AND, 0)!;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterOpAND) {
             listener.enterOpAND(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitOpAND) {
             listener.exitOpAND(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitOpAND) {
            return visitor.visitOpAND(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}
export class OpREF_EQUALContext extends BinaryOperatorContext {
    public constructor(ctx: BinaryOperatorContext) {
        super(ctx.parent, ctx.invokingState);
        super.copyFrom(ctx);
    }
    public REF_EQUAL(): antlr.TerminalNode {
        return this.getToken(PythonParser.REF_EQUAL, 0)!;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterOpREF_EQUAL) {
             listener.enterOpREF_EQUAL(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitOpREF_EQUAL) {
             listener.exitOpREF_EQUAL(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitOpREF_EQUAL) {
            return visitor.visitOpREF_EQUAL(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class TermContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_term;
    }
    public override copyFrom(ctx: TermContext): void {
        super.copyFrom(ctx);
    }
}
export class IdentifierUseTermContext extends TermContext {
    public constructor(ctx: TermContext) {
        super(ctx.parent, ctx.invokingState);
        super.copyFrom(ctx);
    }
    public identifierUse(): IdentifierUseContext {
        return this.getRuleContext(0, IdentifierUseContext)!;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterIdentifierUseTerm) {
             listener.enterIdentifierUseTerm(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitIdentifierUseTerm) {
             listener.exitIdentifierUseTerm(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitIdentifierUseTerm) {
            return visitor.visitIdentifierUseTerm(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}
export class MethodCallTermContext extends TermContext {
    public constructor(ctx: TermContext) {
        super(ctx.parent, ctx.invokingState);
        super.copyFrom(ctx);
    }
    public methodCall(): MethodCallContext {
        return this.getRuleContext(0, MethodCallContext)!;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterMethodCallTerm) {
             listener.enterMethodCallTerm(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitMethodCallTerm) {
             listener.exitMethodCallTerm(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitMethodCallTerm) {
            return visitor.visitMethodCallTerm(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}
export class IndexedTermContext extends TermContext {
    public constructor(ctx: TermContext) {
        super(ctx.parent, ctx.invokingState);
        super.copyFrom(ctx);
    }
    public term(): TermContext {
        return this.getRuleContext(0, TermContext)!;
    }
    public index(): IndexContext {
        return this.getRuleContext(0, IndexContext)!;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterIndexedTerm) {
             listener.enterIndexedTerm(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitIndexedTerm) {
             listener.exitIndexedTerm(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitIndexedTerm) {
            return visitor.visitIndexedTerm(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}
export class LitValueTermContext extends TermContext {
    public constructor(ctx: TermContext) {
        super(ctx.parent, ctx.invokingState);
        super.copyFrom(ctx);
    }
    public litValue(): LitValueContext {
        return this.getRuleContext(0, LitValueContext)!;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterLitValueTerm) {
             listener.enterLitValueTerm(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitLitValueTerm) {
             listener.exitLitValueTerm(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitLitValueTerm) {
            return visitor.visitLitValueTerm(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}
export class DictionaryTermContext extends TermContext {
    public constructor(ctx: TermContext) {
        super(ctx.parent, ctx.invokingState);
        super.copyFrom(ctx);
    }
    public dictionary(): DictionaryContext {
        return this.getRuleContext(0, DictionaryContext)!;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterDictionaryTerm) {
             listener.enterDictionaryTerm(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitDictionaryTerm) {
             listener.exitDictionaryTerm(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitDictionaryTerm) {
            return visitor.visitDictionaryTerm(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}
export class UnaryExpressionTermContext extends TermContext {
    public constructor(ctx: TermContext) {
        super(ctx.parent, ctx.invokingState);
        super.copyFrom(ctx);
    }
    public unaryExpression(): UnaryExpressionContext {
        return this.getRuleContext(0, UnaryExpressionContext)!;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterUnaryExpressionTerm) {
             listener.enterUnaryExpressionTerm(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitUnaryExpressionTerm) {
             listener.exitUnaryExpressionTerm(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitUnaryExpressionTerm) {
            return visitor.visitUnaryExpressionTerm(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}
export class BracketedExpressionTermContext extends TermContext {
    public constructor(ctx: TermContext) {
        super(ctx.parent, ctx.invokingState);
        super.copyFrom(ctx);
    }
    public bracketedExpression(): BracketedExpressionContext {
        return this.getRuleContext(0, BracketedExpressionContext)!;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterBracketedExpressionTerm) {
             listener.enterBracketedExpressionTerm(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitBracketedExpressionTerm) {
             listener.exitBracketedExpressionTerm(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitBracketedExpressionTerm) {
            return visitor.visitBracketedExpressionTerm(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}
export class ChainableTermContext extends TermContext {
    public constructor(ctx: TermContext) {
        super(ctx.parent, ctx.invokingState);
        super.copyFrom(ctx);
    }
    public term(): TermContext {
        return this.getRuleContext(0, TermContext)!;
    }
    public DOT(): antlr.TerminalNode {
        return this.getToken(PythonParser.DOT, 0)!;
    }
    public chainable(): ChainableContext {
        return this.getRuleContext(0, ChainableContext)!;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterChainableTerm) {
             listener.enterChainableTerm(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitChainableTerm) {
             listener.exitChainableTerm(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitChainableTerm) {
            return visitor.visitChainableTerm(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}
export class TupleTermContext extends TermContext {
    public constructor(ctx: TermContext) {
        super(ctx.parent, ctx.invokingState);
        super.copyFrom(ctx);
    }
    public tuple(): TupleContext {
        return this.getRuleContext(0, TupleContext)!;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterTupleTerm) {
             listener.enterTupleTerm(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitTupleTerm) {
             listener.exitTupleTerm(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitTupleTerm) {
            return visitor.visitTupleTerm(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}
export class ThisInstanceTermContext extends TermContext {
    public constructor(ctx: TermContext) {
        super(ctx.parent, ctx.invokingState);
        super.copyFrom(ctx);
    }
    public thisInstance(): ThisInstanceContext {
        return this.getRuleContext(0, ThisInstanceContext)!;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterThisInstanceTerm) {
             listener.enterThisInstanceTerm(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitThisInstanceTerm) {
             listener.exitThisInstanceTerm(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitThisInstanceTerm) {
            return visitor.visitThisInstanceTerm(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}
export class ListTermContext extends TermContext {
    public constructor(ctx: TermContext) {
        super(ctx.parent, ctx.invokingState);
        super.copyFrom(ctx);
    }
    public list(): ListContext {
        return this.getRuleContext(0, ListContext)!;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterListTerm) {
             listener.enterListTerm(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitListTerm) {
             listener.exitListTerm(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitListTerm) {
            return visitor.visitListTerm(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class ChainableContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public identifierUse(): IdentifierUseContext | null {
        return this.getRuleContext(0, IdentifierUseContext);
    }
    public methodCall(): MethodCallContext | null {
        return this.getRuleContext(0, MethodCallContext);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_chainable;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterChainable) {
             listener.enterChainable(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitChainable) {
             listener.exitChainable(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitChainable) {
            return visitor.visitChainable(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class ThisInstanceContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public THIS_INSTANCE(): antlr.TerminalNode {
        return this.getToken(PythonParser.THIS_INSTANCE, 0)!;
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_thisInstance;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterThisInstance) {
             listener.enterThisInstance(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitThisInstance) {
             listener.exitThisInstance(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitThisInstance) {
            return visitor.visitThisInstance(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class BracketedExpressionContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public OPEN_BRACKET(): antlr.TerminalNode {
        return this.getToken(PythonParser.OPEN_BRACKET, 0)!;
    }
    public expression(): ExpressionContext {
        return this.getRuleContext(0, ExpressionContext)!;
    }
    public CLOSE_BRACKET(): antlr.TerminalNode {
        return this.getToken(PythonParser.CLOSE_BRACKET, 0)!;
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_bracketedExpression;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterBracketedExpression) {
             listener.enterBracketedExpression(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitBracketedExpression) {
             listener.exitBracketedExpression(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitBracketedExpression) {
            return visitor.visitBracketedExpression(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class UnaryExpressionContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public negateNumeric(): NegateNumericContext | null {
        return this.getRuleContext(0, NegateNumericContext);
    }
    public negateLogical(): NegateLogicalContext | null {
        return this.getRuleContext(0, NegateLogicalContext);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_unaryExpression;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterUnaryExpression) {
             listener.enterUnaryExpression(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitUnaryExpression) {
             listener.exitUnaryExpression(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitUnaryExpression) {
            return visitor.visitUnaryExpression(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class NegateNumericContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public MINUS(): antlr.TerminalNode {
        return this.getToken(PythonParser.MINUS, 0)!;
    }
    public term(): TermContext {
        return this.getRuleContext(0, TermContext)!;
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_negateNumeric;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterNegateNumeric) {
             listener.enterNegateNumeric(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitNegateNumeric) {
             listener.exitNegateNumeric(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitNegateNumeric) {
            return visitor.visitNegateNumeric(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class NegateLogicalContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public NOT(): antlr.TerminalNode {
        return this.getToken(PythonParser.NOT, 0)!;
    }
    public term(): TermContext {
        return this.getRuleContext(0, TermContext)!;
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_negateLogical;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterNegateLogical) {
             listener.enterNegateLogical(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitNegateLogical) {
             listener.exitNegateLogical(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitNegateLogical) {
            return visitor.visitNegateLogical(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class BinaryExpressionContext extends antlr.ParserRuleContext {
    public _left?: TermContext;
    public _right?: ExpressionContext;
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public binaryOperator(): BinaryOperatorContext {
        return this.getRuleContext(0, BinaryOperatorContext)!;
    }
    public term(): TermContext {
        return this.getRuleContext(0, TermContext)!;
    }
    public expression(): ExpressionContext {
        return this.getRuleContext(0, ExpressionContext)!;
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_binaryExpression;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterBinaryExpression) {
             listener.enterBinaryExpression(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitBinaryExpression) {
             listener.exitBinaryExpression(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitBinaryExpression) {
            return visitor.visitBinaryExpression(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class ListContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public OPEN_SQ_BRACKET(): antlr.TerminalNode {
        return this.getToken(PythonParser.OPEN_SQ_BRACKET, 0)!;
    }
    public expressionList(): ExpressionListContext {
        return this.getRuleContext(0, ExpressionListContext)!;
    }
    public CLOSE_SQ_BRACKET(): antlr.TerminalNode {
        return this.getToken(PythonParser.CLOSE_SQ_BRACKET, 0)!;
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_list;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterList) {
             listener.enterList(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitList) {
             listener.exitList(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitList) {
            return visitor.visitList(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class TupleContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public OPEN_BRACKET(): antlr.TerminalNode {
        return this.getToken(PythonParser.OPEN_BRACKET, 0)!;
    }
    public expressionList(): ExpressionListContext {
        return this.getRuleContext(0, ExpressionListContext)!;
    }
    public CLOSE_BRACKET(): antlr.TerminalNode {
        return this.getToken(PythonParser.CLOSE_BRACKET, 0)!;
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_tuple;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterTuple) {
             listener.enterTuple(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitTuple) {
             listener.exitTuple(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitTuple) {
            return visitor.visitTuple(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class DictionaryContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public OPEN_BRACE(): antlr.TerminalNode {
        return this.getToken(PythonParser.OPEN_BRACE, 0)!;
    }
    public kvpList(): KvpListContext {
        return this.getRuleContext(0, KvpListContext)!;
    }
    public CLOSE_BRACE(): antlr.TerminalNode {
        return this.getToken(PythonParser.CLOSE_BRACE, 0)!;
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_dictionary;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterDictionary) {
             listener.enterDictionary(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitDictionary) {
             listener.exitDictionary(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitDictionary) {
            return visitor.visitDictionary(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class KvpListContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public kvp(): KvpContext[];
    public kvp(i: number): KvpContext | null;
    public kvp(i?: number): KvpContext[] | KvpContext | null {
        if (i === undefined) {
            return this.getRuleContexts(KvpContext);
        }

        return this.getRuleContext(i, KvpContext);
    }
    public COMMA(): antlr.TerminalNode[];
    public COMMA(i: number): antlr.TerminalNode | null;
    public COMMA(i?: number): antlr.TerminalNode | null | antlr.TerminalNode[] {
    	if (i === undefined) {
    		return this.getTokens(PythonParser.COMMA);
    	} else {
    		return this.getToken(PythonParser.COMMA, i);
    	}
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_kvpList;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterKvpList) {
             listener.enterKvpList(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitKvpList) {
             listener.exitKvpList(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitKvpList) {
            return visitor.visitKvpList(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class KvpContext extends antlr.ParserRuleContext {
    public _key?: ExpressionContext;
    public _value?: ExpressionContext;
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public COLON(): antlr.TerminalNode {
        return this.getToken(PythonParser.COLON, 0)!;
    }
    public expression(): ExpressionContext[];
    public expression(i: number): ExpressionContext | null;
    public expression(i?: number): ExpressionContext[] | ExpressionContext | null {
        if (i === undefined) {
            return this.getRuleContexts(ExpressionContext);
        }

        return this.getRuleContext(i, ExpressionContext);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_kvp;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterKvp) {
             listener.enterKvp(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitKvp) {
             listener.exitKvp(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitKvp) {
            return visitor.visitKvp(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class MethodCallContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public methodName(): MethodNameContext {
        return this.getRuleContext(0, MethodNameContext)!;
    }
    public OPEN_BRACKET(): antlr.TerminalNode {
        return this.getToken(PythonParser.OPEN_BRACKET, 0)!;
    }
    public CLOSE_BRACKET(): antlr.TerminalNode {
        return this.getToken(PythonParser.CLOSE_BRACKET, 0)!;
    }
    public argList(): ArgListContext | null {
        return this.getRuleContext(0, ArgListContext);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_methodCall;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterMethodCall) {
             listener.enterMethodCall(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitMethodCall) {
             listener.exitMethodCall(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitMethodCall) {
            return visitor.visitMethodCall(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class NewInstanceContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public type(): TypeContext {
        return this.getRuleContext(0, TypeContext)!;
    }
    public OPEN_BRACKET(): antlr.TerminalNode {
        return this.getToken(PythonParser.OPEN_BRACKET, 0)!;
    }
    public CLOSE_BRACKET(): antlr.TerminalNode {
        return this.getToken(PythonParser.CLOSE_BRACKET, 0)!;
    }
    public argList(): ArgListContext | null {
        return this.getRuleContext(0, ArgListContext);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_newInstance;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterNewInstance) {
             listener.enterNewInstance(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitNewInstance) {
             listener.exitNewInstance(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitNewInstance) {
            return visitor.visitNewInstance(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class ParamDefContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public COLON(): antlr.TerminalNode {
        return this.getToken(PythonParser.COLON, 0)!;
    }
    public type(): TypeContext {
        return this.getRuleContext(0, TypeContext)!;
    }
    public identifierDef(): IdentifierDefContext | null {
        return this.getRuleContext(0, IdentifierDefContext);
    }
    public THIS_INSTANCE(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.THIS_INSTANCE, 0);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_paramDef;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterParamDef) {
             listener.enterParamDef(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitParamDef) {
             listener.exitParamDef(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitParamDef) {
            return visitor.visitParamDef(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class TypeGenericContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public typeName(): TypeNameContext {
        return this.getRuleContext(0, TypeNameContext)!;
    }
    public OPEN_SQ_BRACKET(): antlr.TerminalNode {
        return this.getToken(PythonParser.OPEN_SQ_BRACKET, 0)!;
    }
    public type_(): TypeContext[];
    public type_(i: number): TypeContext | null;
    public type_(i?: number): TypeContext[] | TypeContext | null {
        if (i === undefined) {
            return this.getRuleContexts(TypeContext);
        }

        return this.getRuleContext(i, TypeContext);
    }
    public CLOSE_SQ_BRACKET(): antlr.TerminalNode {
        return this.getToken(PythonParser.CLOSE_SQ_BRACKET, 0)!;
    }
    public COMMA(): antlr.TerminalNode[];
    public COMMA(i: number): antlr.TerminalNode | null;
    public COMMA(i?: number): antlr.TerminalNode | null | antlr.TerminalNode[] {
    	if (i === undefined) {
    		return this.getTokens(PythonParser.COMMA);
    	} else {
    		return this.getToken(PythonParser.COMMA, i);
    	}
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_typeGeneric;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterTypeGeneric) {
             listener.enterTypeGeneric(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitTypeGeneric) {
             listener.exitTypeGeneric(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitTypeGeneric) {
            return visitor.visitTypeGeneric(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class TypeFuncContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public FUNC_NAME(): antlr.TerminalNode {
        return this.getToken(PythonParser.FUNC_NAME, 0)!;
    }
    public OPEN_SQ_BRACKET(): antlr.TerminalNode[];
    public OPEN_SQ_BRACKET(i: number): antlr.TerminalNode | null;
    public OPEN_SQ_BRACKET(i?: number): antlr.TerminalNode | null | antlr.TerminalNode[] {
    	if (i === undefined) {
    		return this.getTokens(PythonParser.OPEN_SQ_BRACKET);
    	} else {
    		return this.getToken(PythonParser.OPEN_SQ_BRACKET, i);
    	}
    }
    public type_(): TypeContext[];
    public type_(i: number): TypeContext | null;
    public type_(i?: number): TypeContext[] | TypeContext | null {
        if (i === undefined) {
            return this.getRuleContexts(TypeContext);
        }

        return this.getRuleContext(i, TypeContext);
    }
    public CLOSE_SQ_BRACKET(): antlr.TerminalNode[];
    public CLOSE_SQ_BRACKET(i: number): antlr.TerminalNode | null;
    public CLOSE_SQ_BRACKET(i?: number): antlr.TerminalNode | null | antlr.TerminalNode[] {
    	if (i === undefined) {
    		return this.getTokens(PythonParser.CLOSE_SQ_BRACKET);
    	} else {
    		return this.getToken(PythonParser.CLOSE_SQ_BRACKET, i);
    	}
    }
    public COMMA(): antlr.TerminalNode[];
    public COMMA(i: number): antlr.TerminalNode | null;
    public COMMA(i?: number): antlr.TerminalNode | null | antlr.TerminalNode[] {
    	if (i === undefined) {
    		return this.getTokens(PythonParser.COMMA);
    	} else {
    		return this.getToken(PythonParser.COMMA, i);
    	}
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_typeFunc;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterTypeFunc) {
             listener.enterTypeFunc(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitTypeFunc) {
             listener.exitTypeFunc(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitTypeFunc) {
            return visitor.visitTypeFunc(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class TypeTupleContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public TUPLE(): antlr.TerminalNode {
        return this.getToken(PythonParser.TUPLE, 0)!;
    }
    public OPEN_SQ_BRACKET(): antlr.TerminalNode {
        return this.getToken(PythonParser.OPEN_SQ_BRACKET, 0)!;
    }
    public type_(): TypeContext[];
    public type_(i: number): TypeContext | null;
    public type_(i?: number): TypeContext[] | TypeContext | null {
        if (i === undefined) {
            return this.getRuleContexts(TypeContext);
        }

        return this.getRuleContext(i, TypeContext);
    }
    public CLOSE_SQ_BRACKET(): antlr.TerminalNode {
        return this.getToken(PythonParser.CLOSE_SQ_BRACKET, 0)!;
    }
    public COMMA(): antlr.TerminalNode[];
    public COMMA(i: number): antlr.TerminalNode | null;
    public COMMA(i?: number): antlr.TerminalNode | null | antlr.TerminalNode[] {
    	if (i === undefined) {
    		return this.getTokens(PythonParser.COMMA);
    	} else {
    		return this.getToken(PythonParser.COMMA, i);
    	}
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_typeTuple;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterTypeTuple) {
             listener.enterTypeTuple(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitTypeTuple) {
             listener.exitTypeTuple(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitTypeTuple) {
            return visitor.visitTypeTuple(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class LambdaContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public LAMBDA(): antlr.TerminalNode {
        return this.getToken(PythonParser.LAMBDA, 0)!;
    }
    public identifierList(): IdentifierListContext {
        return this.getRuleContext(0, IdentifierListContext)!;
    }
    public COLON(): antlr.TerminalNode {
        return this.getToken(PythonParser.COLON, 0)!;
    }
    public expression(): ExpressionContext {
        return this.getRuleContext(0, ExpressionContext)!;
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_lambda;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterLambda) {
             listener.enterLambda(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitLambda) {
             listener.exitLambda(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitLambda) {
            return visitor.visitLambda(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}


export class KeyWordsContext extends antlr.ParserRuleContext {
    public constructor(parent: antlr.ParserRuleContext | null, invokingState: number) {
        super(parent, invokingState);
    }
    public AS(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.AS, 0);
    }
    public DEF(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.DEF, 0);
    }
    public EXCEPT(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.EXCEPT, 0);
    }
    public INIT(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.INIT, 0);
    }
    public NONE(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.NONE, 0);
    }
    public PASS(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.PASS, 0);
    }
    public RAISE(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.RAISE, 0);
    }
    public ABC(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.ABC, 0);
    }
    public ENUM(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.ENUM, 0);
    }
    public TESTCASE(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.TESTCASE, 0);
    }
    public TUPLE(): antlr.TerminalNode | null {
        return this.getToken(PythonParser.TUPLE, 0);
    }
    public override get ruleIndex(): number {
        return PythonParser.RULE_keyWords;
    }
    public override enterRule(listener: PythonListener): void {
        if(listener.enterKeyWords) {
             listener.enterKeyWords(this);
        }
    }
    public override exitRule(listener: PythonListener): void {
        if(listener.exitKeyWords) {
             listener.exitKeyWords(this);
        }
    }
    public override accept<Result>(visitor: PythonVisitor<Result>): Result | null {
        if (visitor.visitKeyWords) {
            return visitor.visitKeyWords(this);
        } else {
            return visitor.visitChildren(this);
        }
    }
}
