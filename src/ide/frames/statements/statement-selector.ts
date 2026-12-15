import { PasteableStatementsContext as PythonPasteableStatementsContext } from "../../../generated/python/PythonParser";
import { PasteableStatementsContext as RefLangPasteableStatementsContext } from "../../../generated/ref-lang/RefLangParser";
import { getParserByLanguage, getVisitorFrameByLanguage } from "../../compile-api/parser-helpers";
import { PythonVisitorFrame } from "../../compile-api/python-visitor-frame";
import { RefLangVisitorFrame } from "../../compile-api/ref-lang-visitor-frame";
import { AbstractSelector } from "../abstract-selector";
import { Frame } from "../frame-interfaces/frame";
import { FrameFactory } from "../frame-interfaces/frame-factory";
import { Parent } from "../frame-interfaces/parent";
import { Selector } from "../frame-interfaces/selector";
import { FrameType } from "../frame-type";
import { LanguagePython } from "../language-python";
import { LanguageRefLang } from "../language-ref-lang";
import { IfStatement } from "./if-statement";

export class StatementSelector extends AbstractSelector implements Selector {
  isStatement = true;
  private factory: FrameFactory;
  constructor(parent: Parent) {
    super(parent);
    this.factory = parent.getFactory();
  }

  override helpId(): string {
    return "StatementInstructions";
  }

  customiseStatementOptions(options: [FrameType, string, string, boolean][]): void {
    const throwFrame: [FrameType, string, string, boolean] = options.filter(
      (o) => o[0] === FrameType.throwStatement,
    )[0];
    throwFrame[1] = "r";
    throwFrame[2] = "<b>r</b>aise";
    const catchFrame: [FrameType, string, string, boolean] = options.filter(
      (o) => o[0] === FrameType.catchClause,
    )[0];
    catchFrame[1] = "x";
    catchFrame[2] = "e<b>x</b>cept";
    const elseIfFrame: [FrameType, string, string, boolean] = options.filter(
      (o) => o[0] === FrameType.elseIfClause,
    )[0];
    elseIfFrame[1] = "l";
    elseIfFrame[2] = "e<b>l</b>if";
  }

  defaultOptions(): [FrameType, string, string, boolean][] {
    const options: [FrameType, string, string, boolean][] = [
      [FrameType.assertStatement, "a", "<b>a</b>ssert", true],
      [FrameType.variableDefinition, "v", "<b>v</b>ariable definition", true],
      [FrameType.assignment, "=", "<b>=</b> assign existing variable", true],
      [FrameType.catchClause, "c", "e<b>x</b>cept clause", false],
      [FrameType.ifStatement, "i", "<b>i</b>f statement", true],
      [FrameType.elseClause, "e", "<b>e</b>lse clause", false],
      [FrameType.elseIfClause, "l", "e<b>l</b>if clause", false],
      [FrameType.whileLoop, "w", "<b>w</b>hile loop", true],
      [FrameType.forLoop, "f", "<b>f</b>or loop", true],
      [FrameType.procedureCall, "p", "<b>p</b>rocedure call", true],
      [FrameType.tryStatement, "t", "<b>t</b>ry statement", true],
      [FrameType.throwStatement, "r", "<b>r</b>aise exception", true],
      [FrameType.enumMemberDefinition, "m", "<b>m</b>ember", true],
      [
        FrameType.commentFrame,
        this.getCommentMarker(),
        `<b>${this.getCommentMarker()}</b> comment`,
        true,
      ],
    ];
    return options;
  }

  validWithinCurrentContext(type: FrameType, userEntry: boolean): boolean {
    const parent = this.getParent();
    let result = true;
    // First apply universal instruction-specific rules
    if (type === FrameType.elseIfClause) {
      result = this.isWithinThenOrElseIfClause() && parent.getLastChild() === this;
    } else if (type === FrameType.elseClause) {
      result =
        this.isWithinThenOrElseIfClause() &&
        parent.getLastChild() === this &&
        parent.getParent().getLastChild() === (parent as unknown as Frame) &&
        !(parent.getParent() as unknown as IfStatement).hasElseClause();
    } else if (type === FrameType.catchClause) {
      result =
        parent.frameType === FrameType.tryStatement || parent.frameType === FrameType.catchClause;
    } else if (type === FrameType.procedureCall) {
      result = !(
        this.isWithinAFunction(parent) ||
        this.isWithinATest() ||
        this.isWithinAConstructor()
      );
    } else if (type === FrameType.enumMemberDefinition) {
      result = this.isWithinAnEnum();
    } else if (type === FrameType.assertStatement) {
      result = this.isWithinATest();
    }
    //Then apply context-specific rules
    if (this.isWithinATest()) {
      result =
        type === FrameType.assertStatement ||
        type === FrameType.variableDefinition ||
        type === FrameType.commentFrame;
    } else if (this.isWithinAnEnum()) {
      result = type === FrameType.enumMemberDefinition;
    }
    // Then apply paradigm rules
    if (this.getParadigm().isFunctional() && userEntry) {
      if (this.isWithinAFunction(parent)) {
        result = type === FrameType.variableDefinition || type === FrameType.commentFrame;
      } else if (this.isWithinATest()) {
        result =
          type === FrameType.assertStatement ||
          type === FrameType.variableDefinition ||
          type === FrameType.commentFrame;
      }
    }
    return result;
  }

  private isWithinThenOrElseIfClause() {
    const parentType = this.getParent().frameType;
    return parentType === FrameType.thenClause || parentType === FrameType.elseIfClause;
  }

  private isWithinAFunction(givenParent: Parent): boolean {
    const parentType = givenParent.frameType;
    const isDirectlyWithinFunction =
      parentType === FrameType.globalFunction || parentType === FrameType.functionMethod;
    return isDirectlyWithinFunction
      ? true
      : givenParent.hasParent() && this.isWithinAFunction(givenParent.getParent());
  }

  private isWithinATest(): boolean {
    return this.getParent().frameType === FrameType.test;
  }

  private isWithinAnEnum(): boolean {
    return this.getParent().frameType === FrameType.enum;
  }

  private isWithinAConstructor(): boolean {
    const parentType = this.getParent().frameType;
    return parentType === FrameType.constructor;
  }

  outerHtmlTag: string = "el-statement";

  createFrame(type: FrameType, parent: Parent): Frame {
    const frame = this.factory.createFrame(type, parent);
    frame.setNewlyCreatedTrue();
    return frame;
  }

  visitPasteableStatements(
    visitor: PythonVisitorFrame | RefLangVisitorFrame,
    context: PythonPasteableStatementsContext | RefLangPasteableStatementsContext,
  ): Frame[] {
    if (this.language() === LanguagePython.Instance) {
      return (visitor as PythonVisitorFrame).visitPasteableStatements(
        context as PythonPasteableStatementsContext,
      );
    }
    if (this.language() === LanguageRefLang.Instance) {
      return (visitor as RefLangVisitorFrame).visitPasteableStatements(
        context as RefLangPasteableStatementsContext,
      );
    }
    return [];
  }

  parseFrames(code: string): Frame[] {
    const parser = getParserByLanguage(this.language(), code, this.getFile());
    const visitor = getVisitorFrameByLanguage(this.language(), this.getFile())!;
    const ctx = parser.pasteableStatements()!;
    return this.visitPasteableStatements(visitor, ctx);
  }
}
