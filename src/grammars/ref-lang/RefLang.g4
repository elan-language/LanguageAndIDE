


grammar RefLang;

options {
    tokenVocab = RefLang_Lexer;
}

file: global* NL* EOF;

pasteableGlobals: global+;

// Globals
global:
    main
    | function
    | test
    | procedure
    | constant
    | enum
    | concreteClass
    | abstractClass
    | comment
;

main:
    GHOSTED_BLOCK_START? MAIN NL ordinaryStatement* END MAIN NL
;

function:
    GHOSTED_BLOCK_START? FUNCTION methodName OPEN_BRACKET paramList? CLOSE_BRACKET RETURNS type NL (
        ordinaryStatement
    )* /* statements with side-effects prevented by editor and/or compiler */ returnStatement END
        FUNCTION NL
;

test:
    GHOSTED_BLOCK_START? TEST testName NL testStatement* END TEST NL
;

testStatement: assert | variableDefinition | comment;

procedure:
    GHOSTED_BLOCK_START? PROCEDURE methodName OPEN_BRACKET paramList? CLOSE_BRACKET NL
        ordinaryStatement* END PROCEDURE NL
;

constant:
    GHOSTED_LINE? CONSTANT identifierDef SET TO constantValue NL
;
enum: GHOSTED_BLOCK_START? ENUM typeName identifierList NL;

concreteClass:
    GHOSTED_BLOCK_START? CLASS classTypeName = typeName (
        INHERITS inheritsTypeName = typeName
    )? NL constructorMember concreteClassMember* END CLASS NL
;

concreteClassMember:
    property
    | functionMethod
    | procedureMethod
    | comment
;

abstractClass:
    GHOSTED_BLOCK_START? ABSTRACT CLASS classTypeName = typeName (
        INHERITS inheritsTypeName = typeName
    )? NL abstractClassMember* END CLASS NL
;

abstractClassMember:
    property
    | functionMethod
    | procedureMethod
    | abstractFunction
    | abstractProcedure
    | comment
;

comment: GHOSTED_LINE? commentText NL;

commentText: COMMENT;

// Statements
pasteableStatements: selectableStatement+;

selectableStatement:
    variableDefinition
    | assert
    | assignment
    | ifStatement
    | elseIfClause
    | elseClause
    | whileLoop
    | forLoop
    | procedureCall
    | tryStatement
    | catchClause
    | throwStatement
    | comment
;
// thenClause and tryClause not included because they can't be selected & hence not cut/copy/pasted

ordinaryStatement:
    variableDefinition
    | assignment
    | ifStatement
    | whileLoop
    | forLoop
    | procedureCall
    | tryStatement
    | throwStatement
    | comment
;

variableDefinition:
    GHOSTED_LINE? VARIABLE identifierDef SET TO expression NL
;
assignment: GHOSTED_LINE? ASSIGN assignable TO expression NL;

ifStatement:
    GHOSTED_BLOCK_START? IF condition = expression THEN NL thenClause elseIfClause* elseClause? END
        IF NL
;
thenClause: ordinaryStatement*;

elseIfClause:
    GHOSTED_BLOCK_START? ELIF expression THEN NL ordinaryStatement*
;

elseClause: GHOSTED_BLOCK_START? ELSE NL ordinaryStatement*;

whileLoop:
    GHOSTED_BLOCK_START? WHILE condition = expression NL ordinaryStatement* END WHILE NL
;

forLoop:
    GHOSTED_BLOCK_START? FOR identifierDef IN expression NL ordinaryStatement* END FOR NL
;

procedureCall: GHOSTED_LINE? CALL term NL;

tryStatement:
    GHOSTED_BLOCK_START? TRY NL tryClause catchClause+ END TRY NL
;
tryClause: ordinaryStatement*;
catchClause:
    GHOSTED_BLOCK_START? CATCH identifierDef AS typeName NL ordinaryStatement*
;

throwStatement: GHOSTED_LINE? THROW typeName errorMessage NL;

errorMessage: litString | interpolatedString | identifierUse;

assert:
    GHOSTED_LINE? ASSERT assertActual EVALUATES TO assertExpected NL
;

returnStatement: RETURN expression NL; // not ghostable

// Members
pasteableMembers: selectableMember+;

selectableMember:
    property
    | functionMethod
    | procedureMethod
    | abstractFunction
    | abstractProcedure
; // Does not (currently) include constructor

constructorMember:
    GHOSTED_BLOCK_START? CONSTRUCTOR OPEN_BRACKET paramList? CLOSE_BRACKET NL ordinaryStatement* END
        CONSTRUCTOR NL
;

property:
    GHOSTED_LINE? PRIVATE? PROPERTY identifierDef AS type (
        SET TO constantValue
    )? NL
;

functionMethod:
    GHOSTED_BLOCK_START? PRIVATE? FUNCTION methodName OPEN_BRACKET paramList? CLOSE_BRACKET RETURNS
        type NL (ordinaryStatement)* returnStatement END FUNCTION NL
;

procedureMethod:
    GHOSTED_BLOCK_START? PRIVATE? PROCEDURE methodName OPEN_BRACKET paramList? CLOSE_BRACKET NL
        ordinaryStatement* END PROCEDURE NL
;

abstractFunction:
    GHOSTED_BLOCK_START? ABSTRACT FUNCTION methodName OPEN_BRACKET paramList? CLOSE_BRACKET RETURNS
        type NL
;
abstractProcedure:
    GHOSTED_BLOCK_START? ABSTRACT PROCEDURE methodName OPEN_BRACKET paramList? CLOSE_BRACKET NL
;
// END Frames

// START Fields
standardName:  NAME_STARTING_LC | NAME_STARTING_UNDERSCORE;
identifierDef: standardName;
identifierUse: standardName;
assignable:
    identifierUse                     # simpleAssignable
    | THIS_INSTANCE DOT identifierUse # thisAssignable
    | assignable index                # indexedAssignable
;

methodName: standardName;
testName: NAME_STARTING_TEST_;
typeName:     INT_NAME           # intTypeName
    | FLOAT_NAME       # floatTypeName
    | BOOL_NAME        # boolTypeName
    | STRING_NAME      # stringTypeName
    | LIST_NAME        # listTypeName
    | DICT_NAME        # dictTypeName
    | NAME_STARTING_UC # udtTypeName
;

constantValue: litBoolean | litInt | litFloat | litString;

argList: argument (COMMA argument)*;
argument: lambda | expression;
paramList: paramDef (COMMA paramDef)*;
identifierList: identifierDef (COMMA identifierDef)*;
expressionList: expression (COMMA expression)*;

type: typeTuple | typeName | typeGeneric | typeFunc;

assertActual: expression;
assertExpected: expression;

// END Fields

// START SubNodes
litValue:
    litBoolean
    | litInt
    | litFloat
    | litString
    | interpolatedString
    | enumValue
;

litBoolean: TRUE # litBooleanTrue | FALSE # litBooleanFalse;

litInt:
    LITERAL_INTEGER  # litInteger
    | LITERAL_BINARY # litBinary
    | LITERAL_HEX    # litHex
;

litFloat: LITERAL_FLOAT;
litString: LITERAL_STRING;

interpolatedString:
    START_INTERPOLATED_STRING segment* DOUBLE_QUOTES
;

segment: interpolatedStringText | interpolatedStringExpression;

interpolatedStringText: Grapheme+;

interpolatedStringExpression: OPEN_BRACE expression CLOSE_BRACE;

enumValue: typeName DOT identifierUse;

index: OPEN_SQ_BRACKET expression CLOSE_SQ_BRACKET;

expression:
    newInstance        # newInstanceExpression
    | term             # termExpression
    | binaryExpression # binaryExpressionLabel
    | IF_ OPEN_BRACKET condition = expression COMMA trueExpr = expression COMMA falseExpr =
        expression CLOSE_BRACKET # ifExpression
;

term:
    thisInstance          # thisInstanceTerm
    | bracketedExpression # bracketedExpressionTerm
    | unaryExpression     # unaryExpressionTerm
    | litValue            # litValueTerm
    | list                # listTerm
    | dictionary          # dictionaryTerm
    | tuple               # tupleTerm
    | identifierUse       # identifierUseTerm
    | methodCall          # methodCallTerm
    | term index          # indexedTerm
    | term DOT chainable  # chainableTerm
;

chainable: identifierUse | methodCall;

thisInstance: THIS_INSTANCE;
bracketedExpression: OPEN_BRACKET expression CLOSE_BRACKET;
unaryExpression: negateNumeric | negateLogical;
negateNumeric: MINUS term;
negateLogical: NOT term;

binaryExpression:
    left = term binaryOperator right = expression
; // ? expression binaryOperator expression ?

list: OPEN_SQ_BRACKET expressionList CLOSE_SQ_BRACKET;

tuple: OPEN_BRACKET expressionList CLOSE_BRACKET;

dictionary: OPEN_SQ_BRACKET kvpList CLOSE_SQ_BRACKET;
kvpList: kvp (COMMA kvp)*;
kvp: key = expression COLON value = expression;

methodCall: methodName OPEN_BRACKET argList? CLOSE_BRACKET;

binaryOperator:
    EQUAL       # opEQUAL
    | NOT_EQUAL # opNOT_EQUAL
    | EQUAL     # opREF_EQUAL
    | NOT_EQUAL # opREF_NOT_EQUAL
    | GT        # opGT
    | LT        # opLT
    | GE        # opGE
    | LE        # opLE
    | MULT      # opMULT
    | DIVIDE    # opDIVIDE
    | PLUS      # opPLUS
    | MINUS     # opMINUS
    | AND       # opAND
    | OR        # opOR
    | MOD       # opMOD
    | POWER     # opPOWER
;

newInstance: NEW type OPEN_BRACKET argList? CLOSE_BRACKET;

paramDef: identifierDef AS type;

typeGeneric: typeName LT OF type (COMMA type)* GT;

typeFunc: FUNC_NAME LT OF type (COMMA type)* ARROW type GT;

typeTuple: OPEN_BRACKET type (COMMA type)+ CLOSE_BRACKET;

lambda: LAMBDA identifierList ARROW expression;
// END SubNodes

keyWords:
    ABSTRACT
    | ASSERT
    | ASSIGN
    | BE
    | CALL
    | CATCH
    | CONSTANT
    | CONSTRUCTOR
    | COPY
    | DIV
    | END
    | EVALUATES
    | FROM
    | FUNCTION
    | INHERITS
    | LET
    | NEW
    | OF
    | PRIVATE
    | PROCEDURE
    | PROPERTY
    | RETURNS
    | SET
    | STEP
    | TEST
    | THEN
    | THROW
    | TO
    | VARIABLE
;