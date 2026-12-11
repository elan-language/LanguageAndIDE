import { AstNode } from "../../compiler/compiler-interfaces/ast-node";
import { Scope } from "../../compiler/compiler-interfaces/scope";
import { EnumType } from "../../compiler/symbols/enum-type";
import { AssignableAsn } from "../../compiler/syntax-nodes/assignable-asn";
import { BinaryExpressionAsn } from "../../compiler/syntax-nodes/binary-expression-asn";
import { BoolTypeNameAsn } from "../../compiler/syntax-nodes/bool-type-name-asn";
import { BracketedExpressionAsn } from "../../compiler/syntax-nodes/bracketed-expression-asn";
import { CsvAsn } from "../../compiler/syntax-nodes/csv-asn";
import { DictTypeNameAsn } from "../../compiler/syntax-nodes/dict-type-name-asn";
import { DictionaryAsn } from "../../compiler/syntax-nodes/dictionary-asn";
import { EmptyAsn } from "../../compiler/syntax-nodes/empty-asn";
import { EnumValueAsn } from "../../compiler/syntax-nodes/enum-value-asn";
import { IdentifierListAsn } from "../../compiler/syntax-nodes/fields/identifier-list-asn";
import { ParamListAsn } from "../../compiler/syntax-nodes/fields/param-list-asn";
import { FloatTypeNameAsn } from "../../compiler/syntax-nodes/float-type-name-asn";
import { FuncTypeNameAsn } from "../../compiler/syntax-nodes/func-type-name-asn";
import { IdentifierDefAsn } from "../../compiler/syntax-nodes/identifier-def-asn";
import { IdentifierUseAsn } from "../../compiler/syntax-nodes/identifier-use-asn";
import { IfExpressionAsn } from "../../compiler/syntax-nodes/if-expression-asn";
import { IndexAsn } from "../../compiler/syntax-nodes/index-asn";
import { IntTypeNameAsn } from "../../compiler/syntax-nodes/int-type-name-asn";
import { InterpolatedAsn } from "../../compiler/syntax-nodes/interpolated-asn";
import { KvpAsn } from "../../compiler/syntax-nodes/kvp-asn";
import { LambdaAsn } from "../../compiler/syntax-nodes/lambda-asn";
import { LambdaSigAsn } from "../../compiler/syntax-nodes/lambda-sig-asn";
import { ListAsn } from "../../compiler/syntax-nodes/list-asn";
import { ListTypeNameAsn } from "../../compiler/syntax-nodes/list-type-name-asn";
import { LitBooleanAsn } from "../../compiler/syntax-nodes/lit-boolean-asn";
import { LitFloatAsn } from "../../compiler/syntax-nodes/lit-float-asn";
import { LitIntAsn } from "../../compiler/syntax-nodes/lit-int-asn";
import { LitStringAsn } from "../../compiler/syntax-nodes/lit-string-asn";
import { MethodCallAsn } from "../../compiler/syntax-nodes/method-call-asn";
import { NewInstanceAsn } from "../../compiler/syntax-nodes/new-instance-asn";
import { OperationSymbol } from "../../compiler/syntax-nodes/operation-symbol";
import { ParamDefAsn } from "../../compiler/syntax-nodes/param-def-asn";
import { SegmentedStringAsn } from "../../compiler/syntax-nodes/segmented-string-asn";
import { StringTypeNameAsn } from "../../compiler/syntax-nodes/string-type-name-asn";
import { ThisInstanceAsn } from "../../compiler/syntax-nodes/this-instance-asn";
import { TupleAsn } from "../../compiler/syntax-nodes/tuple-asn";
import { TupleTypeNameAsn } from "../../compiler/syntax-nodes/tuple-type-name-asn";
import { TypeAsn } from "../../compiler/syntax-nodes/type-asn";
import { TypeNameAsn } from "../../compiler/syntax-nodes/type-name-asn";
import { UnaryExprAsn } from "../../compiler/syntax-nodes/unary-expr-asn";
import {
  AddSubtractExpressionContext,
  AndExpressionContext,
  ArgListContext,
  BinaryExpressionContext,
  BracketedExpressionContext,
  ChainableTermContext,
  ComparisonExpressionContext,
  DictionaryContext,
  EnumMemberDefContext,
  EnumMemberNameContext,
  EnumMemberUseContext,
  ExpressionContext,
  IdentifierDefContext,
  IdentifierListContext,
  IdentifierUseContext,
  IfExpressionContext,
  IndexContext,
  IndexedAssignableContext,
  IndexedTermContext,
  InterpolatedStringContext,
  InterpolatedStringExpressionContext,
  InterpolatedStringTextContext,
  KvpContext,
  LambdaContext,
  ListContext,
  LitBinaryContext,
  LitBooleanContext,
  LitFloatContext,
  LitHexContext,
  LitIntegerContext,
  LitStringContext,
  MethodCallContext,
  MethodNameContext,
  MultDivModExpressionContext,
  NegateLogicalContext,
  NegateNumericContext,
  NewInstanceContext,
  OrExpressionContext,
  ParamDefContext,
  ParamListContext,
  PowerExpressionContext,
  SimpleAssignableContext,
  TestNameContext,
  ThisAssignableContext,
  ThisInstanceContext,
  TupleContext,
  TypeFuncContext,
  TypeGenericContext,
  TypeNameContext,
  TypeTupleContext,
} from "../../generated/python/PythonParser";
import { PythonVisitor } from "../../generated/python/PythonVisitor";
import { Language } from "../frames/frame-interfaces/language";
import { getArgs, getParamDefs, getTypes } from "./parser-helpers";

export class PythonVisitorCompiler extends PythonVisitor<AstNode> {
  constructor(
    private readonly language: Language,
    private scope: Scope,
    private readonly fieldId: string,
  ) {
    super();
  }

  precedingNode: AstNode = EmptyAsn.Instance;

  override visitIdentifierDef = (ctx: IdentifierDefContext) =>
    new IdentifierDefAsn(ctx.standardName().getText(), this.fieldId, this.scope);

  override visitIdentifierUse = (ctx: IdentifierUseContext) =>
    new IdentifierUseAsn(
      ctx.standardName().getText(),
      this.precedingNode,
      this.fieldId,
      this.scope,
    );

  override visitSimpleAssignable = (ctx: SimpleAssignableContext) =>
    new AssignableAsn(
      this.visit(ctx.identifierUse())!,
      EmptyAsn.Instance,
      [],
      this.fieldId,
      this.scope,
    );

  override visitThisAssignable = (ctx: ThisAssignableContext) =>
    new AssignableAsn(
      this.visit(ctx.identifierUse())!,
      new ThisInstanceAsn(this.fieldId, this.scope),
      [],
      this.fieldId,
      this.scope,
    );

  override visitIndexedAssignable = (ctx: IndexedAssignableContext) => {
    const assignable = this.visit(ctx.assignable()) as AssignableAsn;
    assignable.indices.push(this.visit(ctx.index())!);
    return assignable;
  };

  override visitMethodName = (ctx: MethodNameContext) =>
    new IdentifierDefAsn(ctx.standardName().getText(), this.fieldId, this.scope);

  override visitTestName = (ctx: TestNameContext) =>
    new IdentifierDefAsn(ctx.NAME_STARTING_TEST_().getText(), this.fieldId, this.scope);

  // typeName
  override visitIntTypeName = (_ctx: TypeNameContext) =>
    new IntTypeNameAsn(this.language, this.fieldId);

  override visitFloatTypeName = (_ctx: TypeNameContext) =>
    new FloatTypeNameAsn(this.language, this.fieldId);

  override visitBoolTypeName = (_ctx: TypeNameContext) =>
    new BoolTypeNameAsn(this.language, this.fieldId);

  override visitStringTypeName = (_ctx: TypeNameContext) =>
    new StringTypeNameAsn(this.language, this.fieldId);

  override visitListTypeName = (_ctx: TypeNameContext) =>
    new ListTypeNameAsn(this.language, this.fieldId, this.scope);

  override visitDictTypeName = (_ctx: TypeNameContext) =>
    new DictTypeNameAsn(this.language, this.fieldId, this.scope);

  override visitUdtTypeName = (ctx: TypeNameContext) =>
    new TypeNameAsn(ctx.getText(), this.fieldId, this.scope);

  // constantValue

  override visitLitBooleanTrue = (_ctx: LitBooleanContext) => new LitBooleanAsn(true, this.fieldId);

  override visitLitBooleanFalse = (_ctx: LitBooleanContext) =>
    new LitBooleanAsn(false, this.fieldId);

  override visitLitInteger = (ctx: LitIntegerContext) =>
    new LitIntAsn(ctx.LITERAL_INTEGER().getText(), false, false, this.fieldId);

  override visitLitBinary = (ctx: LitBinaryContext) =>
    new LitIntAsn(ctx.LITERAL_BINARY().getText().replace("0b", ""), true, false, this.fieldId);

  override visitLitHex = (ctx: LitHexContext) =>
    new LitIntAsn(ctx.LITERAL_HEX().getText().replace("0x", ""), false, true, this.fieldId);

  override visitLitFloat = (ctx: LitFloatContext) => new LitFloatAsn(ctx.getText(), this.fieldId);

  override visitLitString = (ctx: LitStringContext) =>
    new LitStringAsn(ctx.getText(), this.fieldId);

  override visitArgList = (ctx: ArgListContext) => new CsvAsn(getArgs(this, ctx), this.fieldId);

  override visitParamList = (ctx: ParamListContext) =>
    new ParamListAsn(getParamDefs(this, ctx), this.fieldId, this.scope);

  override visitIdentifierList = (ctx: IdentifierListContext) => {
    const identifierDefs = ctx.identifierDef().map((id) => this.visit(id)!);
    return new IdentifierListAsn(identifierDefs, this.fieldId, this.scope);
  };

  override visitEnumMemberDef = (ctx: EnumMemberDefContext) => {
    return this.visit(ctx.enumMemberName()!)!;
  };

  // type: typeTuple | typeName | typeGeneric | typeFunc;
  override visitTypeTuple = (ctx: TypeTupleContext) =>
    new TypeAsn(
      new TupleTypeNameAsn(this.language, this.fieldId, this.scope),

      getTypes(this, ctx),
      this.fieldId,
      this.scope,
    );

  override visitTypeGeneric = (ctx: TypeGenericContext) =>
    new TypeAsn(this.visit(ctx.typeName())!, getTypes(this, ctx), this.fieldId, this.scope);

  override visitTypeFunc = (ctx: TypeFuncContext) =>
    new TypeAsn(
      new FuncTypeNameAsn(this.language, this.fieldId, this.scope),
      getTypes(this, ctx),
      this.fieldId,
      this.scope,
    );

  override visitEnumMemberUse = (ctx: EnumMemberUseContext) =>
    new EnumValueAsn(
      this.visit(ctx.enumMemberName())!,
      new EnumType(ctx.typeName().getText()),
      this.fieldId,
      this.scope,
    );

  override visitEnumMemberName = (ctx: EnumMemberNameContext) =>
    new IdentifierDefAsn(ctx.getText(), this.fieldId, this.scope);

  override visitParamDef = (ctx: ParamDefContext) => {
    const idDef = ctx.identifierDef();
    if (idDef) {
      return new ParamDefAsn(
        this.visit(ctx.identifierDef() ?? ctx.THIS_INSTANCE()!)!,
        this.visit(ctx.type())!,
        this.fieldId,
        this.scope,
      );
    }
    return EmptyAsn.Instance;
  };

  override visitIndex = (ctx: IndexContext) => {
    const pn = this.precedingNode; // so not reset by expression

    return new IndexAsn(
      this.visit(ctx.expression()) ?? EmptyAsn.Instance,
      pn,
      this.fieldId,
      this.scope,
    );
  };

  // expression

  override visitNewInstanceExpression = (ctx: ExpressionContext) => {
    this.precedingNode = EmptyAsn.Instance;
    return this.visitChildren(ctx)!;
  };

  override visitTermExpression = (ctx: ExpressionContext) => {
    this.precedingNode = EmptyAsn.Instance;
    return this.visitChildren(ctx)!;
  };

  override visitBinaryExpressionLabel = (ctx: ExpressionContext) => {
    this.precedingNode = EmptyAsn.Instance;
    return this.visitChildren(ctx)!;
  };

  override visitIfExpression = (ctx: IfExpressionContext) => {
    const condition = this.visit(ctx._condition!)!;
    const trueExpression = this.visit(ctx._trueExpr!)!;
    const falseExpression = this.visit(ctx._falseExpr!)!;
    return new IfExpressionAsn(
      condition,
      trueExpression,
      falseExpression,
      this.fieldId,
      this.scope,
    );
  };

  override visitNewInstance = (ctx: NewInstanceContext) =>
    new NewInstanceAsn(
      this.visit(ctx.type())!,
      getArgs(this, ctx.argList()),
      this.fieldId,
      this.scope,
    );

  // unary expression
  override visitNegateLogical = (ctx: NegateLogicalContext) =>
    new UnaryExprAsn(
      OperationSymbol.Not,
      this.visit(ctx.term())!,
      this.fieldId,
      this.scope,
      this.language,
    );

  override visitNegateNumeric = (ctx: NegateNumericContext) =>
    new UnaryExprAsn(
      OperationSymbol.Minus,
      this.visit(ctx.term())!,
      this.fieldId,
      this.scope,
      this.language,
    );

  override visitIndexedTerm = (ctx: IndexedTermContext) => {
    this.precedingNode = this.visit(ctx.term())!;
    return this.visit(ctx.index()!)!;
  };

  override visitChainableTerm = (ctx: ChainableTermContext) => {
    this.precedingNode = this.visit(ctx.term())!;
    return this.visit(ctx.chainable()!)!;
  };

  override visitThisInstance = (_ctx: ThisInstanceContext) =>
    new ThisInstanceAsn(this.fieldId, this.scope);

  override visitBracketedExpression = (ctx: BracketedExpressionContext) =>
    new BracketedExpressionAsn(this.visit(ctx.expression())!, this.fieldId);

  override visitPowerExpression = (ctx: PowerExpressionContext) =>
    new BinaryExpressionAsn(
      ctx.opPOWER().getText(),
      this.visit(ctx._left!)!,
      this.visit(ctx._right!)!,
      this.fieldId,
      this.scope,
      this.language,
    );

  override visitMultDivModExpression = (ctx: MultDivModExpressionContext) => {
    let op = "";
    if (ctx.opMULT()) {
      op = ctx.opMULT()!.getText();
    } else if (ctx.opDIVIDE()) {
      op = ctx.opDIVIDE()!.getText();
    } else {
      op = ctx.opMOD()!.getText();
    }
    return new BinaryExpressionAsn(
      op,
      this.visit(ctx._left!)!,
      this.visit(ctx._right!)!,
      this.fieldId,
      this.scope,
      this.language,
    );
  };

  override visitAddSubtractExpression = (ctx: AddSubtractExpressionContext) =>
    new BinaryExpressionAsn(
      ctx.opPLUS() ? ctx.opPLUS()!.getText() : ctx.opMINUS()!.getText(),
      this.visit(ctx._left!)!,
      this.visit(ctx._right!)!,
      this.fieldId,
      this.scope,
      this.language,
    );

  override visitComparisonExpression = (ctx: ComparisonExpressionContext) => {
    let op = "";
    if (ctx.opEQUAL()) {
      op = ctx.opEQUAL()!.getText();
    } else if (ctx.opNOT_EQUAL()) {
      op = ctx.opNOT_EQUAL()!.getText();
    } else if (ctx.opGT()) {
      op = ctx.opGT()!.getText();
    } else if (ctx.opLT()) {
      op = ctx.opLT()!.getText();
    } else if (ctx.opGE()) {
      op = ctx.opGE()!.getText();
    } else if (ctx.opLE()) {
      op = ctx.opLE()!.getText();
    }
    return new BinaryExpressionAsn(
      op,
      this.visit(ctx._left!)!,
      this.visit(ctx._right!)!,
      this.fieldId,
      this.scope,
      this.language,
    );
  };

    override visitAndExpression = (ctx: AndExpressionContext) =>
    new BinaryExpressionAsn(
      ctx.opAND().getText(),
      this.visit(ctx._left!)!,
      this.visit(ctx._right!)!,
      this.fieldId,
      this.scope,
      this.language,
    );

    override visitOrExpression = (ctx: OrExpressionContext) =>
    new BinaryExpressionAsn(
      ctx.opOR().getText(),
      this.visit(ctx._left!)!,
      this.visit(ctx._right!)!,
      this.fieldId,
      this.scope,
      this.language,
    );

  override visitBinaryExpression = (ctx: BinaryExpressionContext) =>
    new BinaryExpressionAsn(
      ctx.binaryOperator().getText(),
      this.visit(ctx.term())!,
      this.visit(ctx.expression())!,
      this.fieldId,
      this.scope,
      this.language,
    );

  override visitList = (ctx: ListContext) => {
    const items = ctx
      .expressionList()
      .expression()
      .map((e) => this.visit(e))
      .filter((e) => e) as AstNode[];
    return new ListAsn(items, this.fieldId, this.scope);
  };

  override visitTuple = (ctx: TupleContext) => {
    const items = ctx
      .expressionList()
      .expression()
      .map((e) => this.visit(e))
      .filter((e) => e) as AstNode[];
    return new TupleAsn(items, this.fieldId);
  };

  override visitDictionary = (ctx: DictionaryContext) => {
    const items = ctx
      .kvpList()
      .kvp()
      .map((e) => this.visit(e))
      .filter((e) => e) as KvpAsn[];
    return new DictionaryAsn(items, this.language, this.fieldId, this.scope);
  };

  override visitKvp = (ctx: KvpContext) =>
    new KvpAsn(this.visit(ctx._key!)!, this.visit(ctx._value!)!, this.fieldId);

  override visitMethodCall = (ctx: MethodCallContext) => {
    const pn = this.precedingNode;

    return new MethodCallAsn(
      this.visit(ctx.methodName())!,
      getArgs(this, ctx.argList()),
      pn,
      this.fieldId,
      this.scope,
    );
  };

  override visitLambda = (ctx: LambdaContext) => {
    const parameters = (ctx
      .identifierList()
      ?.identifierDef()
      .map((p) => this.visit(p)) ?? []) as IdentifierDefAsn[];

    const currentScope = this.scope;

    const signature = new LambdaSigAsn(parameters, this.fieldId, currentScope);

    this.scope = signature;

    const lambda = new LambdaAsn(signature, this.visit(ctx.expression())!, this.fieldId);

    this.scope = currentScope;
    return lambda;
  };

  override visitInterpolatedString = (ctx: InterpolatedStringContext) => {
    const segments = ctx
      .segment()
      .map((c) => this.visit(c))
      .filter((s) => s !== null) as AstNode[];

    return new SegmentedStringAsn(segments, this.fieldId);
  };

  override visitInterpolatedStringText = (ctx: InterpolatedStringTextContext) => {
    const txt = ctx
      .Grapheme()
      .map((g) => g.getText())
      .join("");
    return new LitStringAsn(txt, this.fieldId);
  };

  override visitInterpolatedStringExpression = (ctx: InterpolatedStringExpressionContext) =>
    new InterpolatedAsn(this.visit(ctx.expression())!, this.language, this.fieldId, this.scope);
}
