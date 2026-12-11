import { TerminalNode } from "antlr4ng";
import { TerminalSymbol } from "../../compiler/syntax-nodes/terminal-symbol";
import {
  AddSubtractExpressionContext,
  AndExpressionContext,
  ArgListContext,
  BinaryExpressionContext,
  BinaryOperatorContext,
  BracketedExpressionContext,
  ChainableTermContext,
  CommentTextContext,
  ComparisonExpressionContext,
  DictionaryContext,
  EnumContext,
  EnumMemberDefContext,
  EnumMemberNameContext,
  EnumMemberUseContext,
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
  LitBooleanContext,
  LitFloatContext,
  LitIntContext,
  MemberParamListContext,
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
  TestNameContext,
  ThisAssignableContext,
  ThisInstanceContext,
  TupleContext,
  TypeContext,
  TypeFuncContext,
  TypeGenericContext,
  TypeNameContext,
  TypeTupleContext,
} from "../../generated/python/PythonParser";
import { PythonVisitor } from "../../generated/python/PythonVisitor";
import { Language } from "../frames/frame-interfaces/language";
import {
  getArgs,
  getExpressions,
  getFilteredTypes,
  getFuncTypes,
  getKVPs,
  getParamDefs,
  visitTypeHelper,
} from "./parser-helpers";
import { OperationSymbol } from "../../compiler/syntax-nodes/operation-symbol";

export class PythonVisitorSource extends PythonVisitor<string> {
  constructor(private readonly language: Language) {
    super();
  }

  override visitTypeTuple = (ctx: TypeTupleContext) =>
    `tuple[${getFilteredTypes(this, ctx).join(", ")}]`;

  override visitIntTypeName = (_ctx: TypeNameContext) =>
    this.language.mapTerminalSymbol(TerminalSymbol.IntName);
  override visitFloatTypeName = (_ctx: TypeNameContext) =>
    this.language.mapTerminalSymbol(TerminalSymbol.FloatName);
  override visitBoolTypeName = (_ctx: TypeNameContext) =>
    this.language.mapTerminalSymbol(TerminalSymbol.BoolName);
  override visitStringTypeName = (_ctx: TypeNameContext) =>
    this.language.mapTerminalSymbol(TerminalSymbol.StringName);
  override visitListTypeName = (_ctx: TypeNameContext) =>
    this.language.mapTerminalSymbol(TerminalSymbol.ListName);
  override visitDictTypeName = (_ctx: TypeNameContext) =>
    this.language.mapTerminalSymbol(TerminalSymbol.DictionaryName);
  override visitUdtTypeName = (ctx: TypeNameContext) => ctx.getText();

  override visitTypeGeneric = (ctx: TypeGenericContext) =>
    `${this.visit(ctx.typeName())}[${getFilteredTypes(this, ctx).join(", ")}]`;

  override visitTypeFunc = (ctx: TypeFuncContext) => {
    const [inTypes, returnType] = getFuncTypes(this, ctx);
    return `Callable[[${inTypes}], ${returnType}]`;
  };

  override visitType = (context: TypeContext) => visitTypeHelper<string>(this, context);

  override visitParamList = (ctx: ParamListContext) =>
    `${getParamDefs<string>(this, ctx).join(", ")}`;

  override visitIdentifierDef = (ctx: IdentifierDefContext) => ctx.standardName().getText();

  override visitIdentifierUse = (ctx: IdentifierUseContext) => ctx.standardName().getText();

  override visitMethodName = (ctx: MethodNameContext) => ctx.standardName().getText();

  override visitParamDef = (ctx: ParamDefContext) =>
    `${this.visit(ctx.identifierDef() ?? ctx.THIS_INSTANCE()!)}: ${this.visit(ctx.type())}`;

  override visitTestName = (ctx: TestNameContext) => ctx.NAME_STARTING_TEST_().getText();

  override visitCommentText = (ctx: CommentTextContext) => ctx.getText();

  override visitLitInteger = (ctx: LitIntContext) => (this.visitChildren(ctx) ?? "").toLowerCase();
  override visitLitBinary = (ctx: LitIntContext) => (this.visitChildren(ctx) ?? "").toLowerCase();
  override visitLitHex = (ctx: LitIntContext) => (this.visitChildren(ctx) ?? "").toLowerCase();

  override visitLitFloat = (ctx: LitFloatContext) => (this.visitChildren(ctx) ?? "").toLowerCase();

  override visitLitBooleanTrue = (_ctx: LitBooleanContext) =>
    this.language.mapTerminalSymbol(TerminalSymbol.True);

  override visitLitBooleanFalse = (_ctx: LitBooleanContext) =>
    this.language.mapTerminalSymbol(TerminalSymbol.False);

  override visitArgList = (ctx: ArgListContext) => `${getArgs<string>(this, ctx).join(", ")}`;

  override visitMethodCall = (ctx: MethodCallContext) => {
    const argList = ctx.argList();
    const args = argList ? this.visit(argList) : "";
    const name = this.visit(ctx.methodName());
    return `${name}(${args})`;
  };

  override visitIndex = (ctx: IndexContext) => {
    const expr = this.visit(ctx.expression()) ?? "";
    return `[${expr}]`;
  };

  override visitOpEQUAL = (_ctx: BinaryOperatorContext) =>
    this.language.mapOperationSymbol(OperationSymbol.Equals);
  override visitOpNOT_EQUAL = (_ctx: BinaryOperatorContext) =>
    this.language.mapOperationSymbol(OperationSymbol.NotEquals);
  override visitOpREF_EQUAL = (_ctx: BinaryOperatorContext) =>
    this.language.mapOperationSymbol(OperationSymbol.RefEquals);
  override visitOpREF_NOT_EQUAL = (_ctx: BinaryOperatorContext) =>
    this.language.mapOperationSymbol(OperationSymbol.RefNotEquals);
  override visitOpGT = (_ctx: BinaryOperatorContext) =>
    this.language.mapOperationSymbol(OperationSymbol.GT);
  override visitOpLT = (_ctx: BinaryOperatorContext) =>
    this.language.mapOperationSymbol(OperationSymbol.LT);
  override visitOpGE = (_ctx: BinaryOperatorContext) =>
    this.language.mapOperationSymbol(OperationSymbol.GTE);
  override visitOpLE = (_ctx: BinaryOperatorContext) =>
    this.language.mapOperationSymbol(OperationSymbol.LTE);
  override visitOpMULT = (_ctx: BinaryOperatorContext) =>
    this.language.mapOperationSymbol(OperationSymbol.Multiply);
  override visitOpDIVIDE = (_ctx: BinaryOperatorContext) =>
    this.language.mapOperationSymbol(OperationSymbol.Divide);
  override visitOpPLUS = (_ctx: BinaryOperatorContext) =>
    this.language.mapOperationSymbol(OperationSymbol.Add);
  override visitOpMINUS = (_ctx: BinaryOperatorContext) =>
    this.language.mapOperationSymbol(OperationSymbol.Minus);
  override visitOpAND = (_ctx: BinaryOperatorContext) =>
    this.language.mapOperationSymbol(OperationSymbol.And);
  override visitOpOR = (_ctx: BinaryOperatorContext) =>
    this.language.mapOperationSymbol(OperationSymbol.Or);
  override visitOpMOD = (_ctx: BinaryOperatorContext) =>
    this.language.mapOperationSymbol(OperationSymbol.Mod);
  override visitOpPOWER = (_ctx: BinaryOperatorContext) =>
    this.language.mapOperationSymbol(OperationSymbol.Power);

  override visitPowerExpression = (ctx: PowerExpressionContext) =>
    `${this.visit(ctx._left!)}${this.visit(ctx.opPOWER())}${this.visit(ctx._right!)}`;

  override visitMultDivModExpression = (ctx: MultDivModExpressionContext) => {
    let op = "";
    if (ctx.opMULT()) {
      op = this.visit(ctx.opMULT()!)!;
    } else if (ctx.opDIVIDE()) {
      op = this.visit(ctx.opDIVIDE()!)!;
    } else {
      op = this.visit(ctx.opMOD()!)!;
    }
    return `${this.visit(ctx._left!)}${op}${this.visit(ctx._right!)}`;
  };

  override visitAddSubtractExpression = (ctx: AddSubtractExpressionContext) => {
    const op = ctx.opPLUS() ? this.visit(ctx.opPLUS()!) : this.visit(ctx.opMINUS()!);
    return `${this.visit(ctx._left!)}${op}${this.visit(ctx._right!)}`;
  };

  override visitComparisonExpression = (ctx: ComparisonExpressionContext) => {
    let op = "";
    if (ctx.opEQUAL()) {
      op = this.visit(ctx.opEQUAL()!)!;
    } else if (ctx.opNOT_EQUAL()) {
      op = this.visit(ctx.opNOT_EQUAL()!)!;
    } else if (ctx.opGT()) {
      op = this.visit(ctx.opGT()!)!;
    } else if (ctx.opLT()) {
      op = this.visit(ctx.opLT()!)!;
    } else if (ctx.opGE()) {
      op = this.visit(ctx.opGE()!)!;
    } else {
      op = this.visit(ctx.opLE()!)!;
    }
    return `${this.visit(ctx._left!)}${op}${this.visit(ctx._right!)}`;
  };

  override visitAndExpression = (ctx: AndExpressionContext) =>
    `${this.visit(ctx._left!)}${this.visit(ctx.opAND())}${this.visit(ctx._right!)}`;

   override visitOrExpression = (ctx: OrExpressionContext) =>
    `${this.visit(ctx._left!)}${this.visit(ctx.opOR())}${this.visit(ctx._right!)}`;

  override visitBinaryExpression = (ctx: BinaryExpressionContext) =>
    `${this.visit(ctx.term())}${this.visit(ctx.binaryOperator())}${this.visit(ctx.expression())}`;

  override visitNegateNumeric = (ctx: NegateNumericContext) =>
    `${this.visit(ctx.MINUS())}${this.visit(ctx.term())}`;

  override visitNegateLogical = (ctx: NegateLogicalContext) => {
    let not = ctx.NOT().getText();
    if (/^[A-Za-z]+$/.test(not)) {
      not = `${not} `;
    }
    return `${not}${this.visit(ctx.term())}`;
  };

  override visitBracketedExpression = (ctx: BracketedExpressionContext) =>
    `(${this.visit(ctx.expression())})`;

  override visitLambda = (ctx: LambdaContext) => {
    const lambda = this.visit(ctx.LAMBDA()) ?? "";
    const params = ctx.identifierList() ? this.visit(ctx.identifierList()!) : "";
    return `${lambda} ${params} : ${this.visit(ctx.expression())}`;
  };

  override visitIfExpression = (ctx: IfExpressionContext) => {
    const condition = this.visit(ctx._condition!);
    const exprIfTrue = this.visit(ctx._trueExpr!);
    const exprIfFalse = this.visit(ctx._falseExpr!);
    return `${exprIfTrue} if ${condition} else ${exprIfFalse}`;
  };

  override visitNewInstance = (ctx: NewInstanceContext) =>
    `${this.visit(ctx.type())}(${ctx.argList() ? this.visit(ctx.argList()!) : ""})`;

  override visitList = (ctx: ListContext) =>
    `[${getExpressions<string>(this, ctx.expressionList()).join(", ")}]`;

  override visitTuple = (ctx: TupleContext) =>
    `(${getExpressions<string>(this, ctx.expressionList()).join(", ")})`;

  override visitDictionary = (ctx: DictionaryContext) =>
    `{${getKVPs<string>(this, ctx.kvpList()).join(", ")}}`;

  override visitKvp = (ctx: KvpContext) =>
    `${this.visit(ctx.expression(0)!)}:${this.visit(ctx.expression(1)!)}`;

  // override visitTerm = (ctx: TermContext) =>
  //   ctx.DOT()
  //     ? `${this.visit(ctx.term()!)}.${this.visit(ctx.chainable()!)}`
  //     : ctx.term()
  //       ? `${this.visit(ctx.term()!)}${this.visit(ctx.index()!)}`
  //       : (this.visitChildren(ctx) ?? "");

  // override visitAssignable = (ctx: AssignableContext) => {
  //   if (ctx.THIS_INSTANCE()) {
  //     return `${this.visit(ctx.THIS_INSTANCE()!)}${this.visit(ctx.DOT()!)}${this.visit(ctx.identifierUse()!)}`;
  //   } else if (ctx.index()) {
  //     return `${this.visit(ctx.assignable()!)}${this.visit(ctx.index()!)}`;
  //   } else {
  //     return this.visitChildren(ctx)!;
  //   }
  // };

  override visitIdentifierList = (ctx: IdentifierListContext) => {
    const ids = ctx.identifierDef().map((id) => this.visit(id)!);
    return ids.join(", ");
  };
  override visitIndexedTerm = (ctx: IndexedTermContext) =>
    `${this.visit(ctx.term())}${this.visit(ctx.index())}`;

  override visitChainableTerm = (ctx: ChainableTermContext) =>
    `${this.visit(ctx.term())}.${this.visit(ctx.chainable())}`;

  override visitThisInstance = (_ctx: ThisInstanceContext) =>
    this.language.mapTerminalSymbol(TerminalSymbol.ThisInstance);

  override visitThisAssignable = (ctx: ThisAssignableContext) =>
    `${this.language.mapTerminalSymbol(TerminalSymbol.ThisInstance)}${this.visit(ctx.DOT()!)}${this.visit(ctx.identifierUse()!)}`;

  override visitIndexedAssignable = (ctx: IndexedAssignableContext) =>
    `${this.visit(ctx.assignable()!)}${this.visit(ctx.index()!)}`;

  override visitInterpolatedStringExpression = (ctx: InterpolatedStringExpressionContext) => {
    return "{" + this.visit(ctx.expression())! + "}";
  };

  override visitInterpolatedString = (ctx: InterpolatedStringContext) => {
    const s = ctx
      .segment()
      .map((s) => this.visit(s))
      .join("");
    return 'f"' + s + '"';
  };

  override visitInterpolatedStringText = (ctx: InterpolatedStringTextContext) => {
    const txt = ctx
      .Grapheme()
      .map((g) => this.visit(g))
      .join("");
    return txt ?? "";
  };

  override visitTerminal(ctx: TerminalNode) {
    return ctx.getText();
  }

  override visitMemberParamList = (ctx: MemberParamListContext) => {
    const classType = this.visit(ctx.type());
    const additionalParams = ctx.paramList() ? `, ${this.visit(ctx.paramList()!)}` : "";
    return `self: ${classType}${additionalParams}`;
  };

  override visitEnum = (ctx: EnumContext) => {
    const members = ctx.enumMemberDef().map((m, index) => `${this.visit(m)!} = ${index + 1}`);
    return members.join("\n");
  };

  override visitEnumMemberDef = (ctx: EnumMemberDefContext) => {
    return `${this.visit(ctx.enumMemberName())}.${this.visit(ctx.enumMemberName())}`;
  };

  override visitEnumMemberName = (ctx: EnumMemberNameContext) => `${ctx.getText()}`;

  override visitEnumMemberUse = (ctx: EnumMemberUseContext) =>
    `${this.visit(ctx.typeName())}.${this.visit(ctx.enumMemberName())}`;
}
