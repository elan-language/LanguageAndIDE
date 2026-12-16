import { SymbolType } from "../../../compiler/compiler-interfaces/symbol-type";
import { ClassType } from "../../../compiler/symbols/class-type";
import { FieldImpl } from "../fields/field-impl";
import { constantValueFieldSpec, identifierFieldSpec, typeFieldSpec } from "../fields/field-spec";
import { addPrivateToggleToContextMenu, togglePrivatePublic } from "../frame-helpers";
import { editorEvent } from "../frame-interfaces/editor-event";
import { Field } from "../frame-interfaces/field";
import { Parent } from "../frame-interfaces/parent";
import { PossiblyPrivateMember } from "../frame-interfaces/possibly-private-member";
import { FrameType } from "../frame-type";
import { SingleLineFrame } from "../single-line-frame";

export class Property extends SingleLineFrame implements PossiblyPrivateMember {
  frameType: FrameType = FrameType.property;
  isMember = true;
  isProperty = true;
  isAbstract = false;
  name: FieldImpl;
  type: FieldImpl;
  initialValue: FieldImpl;
  public isPrivate: boolean = false;
  constructor(parent: Parent, priv = false) {
    super(parent);
    this.name = new FieldImpl(this, identifierFieldSpec);
    this.type = new FieldImpl(this, typeFieldSpec);
    this.initialValue = new FieldImpl(this, constantValueFieldSpec);
    this.initialValue.setPlaceholder("<i>initial value</i>");
    this.initialValue.setOptional(true);
    this.isPrivate = priv;
    this.canHaveBreakPoint = false;
  }

  override helpDocument(): string {
    return "oopRef.html";
  }

  isOnAbstractClass(): boolean {
    return this.getParent().frameType === FrameType.abstractClass;
  }

  helpId(): string {
    return "property";
  }

  getFields(): Field[] {
    return [this.name, this.type, this.initialValue];
  }

  getIdPrefix(): string {
    return `${this.language().languageHtmlClass}_prop`;
  }

  override outerHtmlTag: string = "el-prop";

  isGlobalClass(st: SymbolType) {
    // todo rework when tests working
    return st instanceof ClassType && !st.typeOptions.isIndexable;
  }

  makePublic = () => {
    this.isPrivate = false;
    return true;
  };
  makePrivate = () => {
    this.isPrivate = true;
    return true;
  };
  getContextMenuItems() {
    const map = super.getContextMenuItems();
    addPrivateToggleToContextMenu(this, map);
    return map;
  }

  processKey(e: editorEvent): boolean {
    if (e.modKey.control && e.key === "p") {
      return togglePrivatePublic(this);
    }

    return super.processKey(e);
  }

  renderAsSource(): string {
    return `${super.renderAsSource()}\r
`;
  }
}
