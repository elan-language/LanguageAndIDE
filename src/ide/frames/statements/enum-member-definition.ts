import { FieldImpl } from "../fields/field-impl";
import { enumMemberNameFieldSpec } from "../fields/field-spec";
import { Field } from "../frame-interfaces/field";
import { Parent } from "../frame-interfaces/parent";
import { Statement } from "../frame-interfaces/statement";
import { FrameType } from "../frame-type";
import { SingleLineFrame } from "../single-line-frame";

export class EnumMemberDefinition extends SingleLineFrame implements Statement {
  frameType: FrameType = FrameType.enumMemberDefinition;

  memberName: FieldImpl;

  constructor(parent: Parent) {
    super(parent);
    this.memberName = new FieldImpl(this, enumMemberNameFieldSpec);
  }
  isStatement: boolean = true;

  override helpId(): string {
    return "enumMemberDefinition";
  }

  getFields(): Field[] {
    return [this.memberName];
  }

  getIdPrefix(): string {
    return `${this.language().languageHtmlClass}_var`;
  }
}
