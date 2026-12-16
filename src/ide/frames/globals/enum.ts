import { FieldImpl } from "../fields/field-impl";
import { typeNameFieldSpec } from "../fields/field-spec";
import { Field } from "../frame-interfaces/field";
import { File } from "../frame-interfaces/file";
import { GlobalFrame } from "../frame-interfaces/global-frame";
import { FrameType } from "../frame-type";
import { FrameWithStatements } from "../frame-with-statements";

export class Enum extends FrameWithStatements implements GlobalFrame {
  frameType: FrameType = FrameType.enum;
  isGlobal = true;
  name: FieldImpl;
  file: File;
  constructor(parent: File) {
    super(parent);
    this.file = parent;
    this.name = new FieldImpl(this, typeNameFieldSpec);
    this.name.setPlaceholder("<i>Name</i>");
    this.canHaveBreakPoint = false;
  }

  protected setClasses() {
    super.setClasses();
    this.pushClass(true, "multiline");
  }

  helpId(): string {
    return "enum";
  }

  getFields(): Field[] {
    return [this.name];
  }
  getIdPrefix(): string {
    return `${this.language().languageHtmlClass}_enum`;
  }

  override outerHtmlTag: string = "el-enum";

  indent(): string {
    return "";
  }
}
