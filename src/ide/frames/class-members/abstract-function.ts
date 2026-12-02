import { FieldImpl } from "../fields/field-impl";
import { methodNameFieldSpec, paramListFieldSpec, typeFieldSpec } from "../fields/field-spec";
import { singleIndent } from "../frame-helpers";
import { Field } from "../frame-interfaces/field";
import { MemberFrame } from "../frame-interfaces/member-frame";
import { Parent } from "../frame-interfaces/parent";
import { FrameType } from "../frame-type";
import { SingleLineFrame } from "../single-line-frame";

export class AbstractFunction extends SingleLineFrame implements MemberFrame {
  frameType: FrameType = FrameType.abstractFunction;
  isAbstract = true;
  isMember: boolean = true;
  isPrivate = false;
  public name: FieldImpl;
  public params: FieldImpl;
  public returnType: FieldImpl;
  hrefForFrameHelp: string = "oopRef.html#Abstract_function";

  constructor(parent: Parent) {
    super(parent);
    this.name = new FieldImpl(this, methodNameFieldSpec);
    this.params = new FieldImpl(this, paramListFieldSpec);
    this.returnType = new FieldImpl(this, typeFieldSpec);
    this.canHaveBreakPoint = false;
  }
  isOnAbstractClass(): boolean {
    return this.isAbstract;
  }

  override helpDocument(): string {
    return "oopRef.html";
  }

  override helpId(): string {
    return "abstract_function";
  }

  getFields(): Field[] {
    return [this.name, this.params, this.returnType];
  }

  getIdPrefix(): string {
    return `${this.language().languageHtmlClass}_func`;
  }

  public override indent(): string {
    return singleIndent();
  }

  override outerHtmlTag: string = "el-func";

  renderAsSource(): string {
    return `${super.renderAsSource()}\r
`;
  }
}
