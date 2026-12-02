import { PasteableMembersContext as PythonPasteableMembersContext } from "../../../generated/python/PythonParser";
import { PasteableMembersContext as RefLangPasteableMembersContext } from "../../../generated/ref-lang/RefLangParser";
import { getParserByLanguage, getVisitorFrameByLanguage } from "../../compile-api/parser-helpers";
import { PythonVisitorFrame } from "../../compile-api/python-visitor-frame";
import { RefLangVisitorFrame } from "../../compile-api/ref-lang-visitor-frame";
import { AbstractSelector } from "../abstract-selector";
import { singleIndent } from "../frame-helpers";
import { Frame } from "../frame-interfaces/frame";
import { FrameFactory } from "../frame-interfaces/frame-factory";
import { MemberFrame } from "../frame-interfaces/member-frame";
import { Parent } from "../frame-interfaces/parent";
import { FrameType } from "../frame-type";
import { LanguagePython } from "../language-python";
import { LanguageRefLang } from "../language-ref-lang";

export class MemberSelector extends AbstractSelector implements MemberFrame {
  isMember: boolean = true;
  isAbstract = false;
  isPrivate = false;
  private factory: FrameFactory;

  constructor(parent: Parent) {
    super(parent);
    this.factory = parent.getFactory();
  }
  isOnAbstractClass(): boolean {
    throw new Error("Should not be called");
  }

  override helpId(): string {
    return "MemberInstructions";
  }

  defaultOptions(): [FrameType, string, string, boolean][] {
    return [
      [FrameType.property, "p", "<b>p</b>roperty", true],
      [FrameType.procedureMethod, "c", "pro<b>c</b>edure method", true],
      [FrameType.functionMethod, "f", "<b>f</b>unction method", true],
      [FrameType.abstractProcedure, "", "abstract procedure", true],
      [FrameType.abstractFunction, "", "abstract function", true],
      [
        FrameType.commentFrame,
        this.getCommentMarker(),
        `<b>${this.getCommentMarker()}</b> comment`,
        true,
      ],
    ];
  }

  isWithinAbstractClass(): boolean {
    return this.getParent().frameType === FrameType.abstractClass;
  }

  validWithinCurrentContext(type: FrameType, userEntry: boolean): boolean {
    let result = true;
    if (type === FrameType.abstractFunction || type === FrameType.abstractProcedure) {
      result = this.isWithinAbstractClass();
    } else if (type === FrameType.procedureMethod) {
      result = !(this.getParadigm().isFunctional() && userEntry);
    }
    return result;
  }

  outerHtmlTag: string = "el-member";

  indent(): string {
    return singleIndent();
  }

  createFrame(type: FrameType, parent: Parent): Frame {
    const frame = this.factory.createFrame(type, parent);
    frame.setNewlyCreatedTrue();
    return frame;
  }

  visitPasteableMembers(
    visitor: PythonVisitorFrame | RefLangVisitorFrame,
    context: PythonPasteableMembersContext | RefLangPasteableMembersContext,
  ): Frame[] {
    if (this.language() === LanguagePython.Instance) {
      return (visitor as PythonVisitorFrame).visitPasteableMembers(
        context as PythonPasteableMembersContext,
      );
    }
    if (this.language() === LanguageRefLang.Instance) {
      return (visitor as RefLangVisitorFrame).visitPasteableMembers(
        context as RefLangPasteableMembersContext,
      );
    }
    return [];
  }

  parseFrames(code: string): Frame[] {
    const parser = getParserByLanguage(this.language(), code, this.getFile());
    const visitor = getVisitorFrameByLanguage(this.language(), this.getFile())!;
    const ctx = parser.pasteableMembers()!;
    return this.visitPasteableMembers(visitor, ctx);
  }
}
