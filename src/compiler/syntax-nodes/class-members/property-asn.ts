import { AstNode } from "../../../compiler/compiler-interfaces/ast-node";
import { Class } from "../../../compiler/compiler-interfaces/class";
import { Scope } from "../../../compiler/compiler-interfaces/scope";
import { SymbolType } from "../../../compiler/compiler-interfaces/symbol-type";
import { ClassType } from "../../../compiler/symbols/class-type";
import { getClassScope, getGlobalScope } from "../../../compiler/symbols/symbol-helpers";
import { SymbolScope } from "../../../compiler/symbols/symbol-scope";
import {
  getId,
  mustBeCompatibleNode,
  mustBeKnownSymbolType,
  mustBeUniqueNameInScope,
} from "../../compile-rules";
import { Member } from "../../compiler-interfaces/member";
import { Property } from "../../compiler-interfaces/property";
import { BreakpointAsn } from "../breakpoint-asn";
import { EmptyAsn } from "../empty-asn";

export class PropertyAsn extends BreakpointAsn implements Property, Member {
  constructor(fieldId: string, scope: Scope) {
    super(fieldId, scope);
  }

  isProperty = true;

  isMember = true;
  isAbstract = false;
  private = false;

  symbolIsType: boolean = false;

  identifierDef: AstNode = EmptyAsn.Instance;
  type: AstNode = EmptyAsn.Instance;
  constantValue: AstNode = EmptyAsn.Instance;

  getClass(): Class {
    return this.getParentScope() as Class;
  }

  isInitialisedInline() {
    return this.constantValue !== EmptyAsn.Instance;
  }

  isGlobalClass(st: SymbolType) {
    // todo rework when tests working
    return st instanceof ClassType && !st.typeOptions.isIndexable;
  }

  compile(): string {
    this.compileErrors = [];
    const pName = this.identifierDef.compile();
    const st = this.type.symbolType();

    mustBeUniqueNameInScope(pName, getClassScope(this), this.compileErrors, this.fieldId);

    mustBeKnownSymbolType(st, getId(this.type), this.compileErrors, this.fieldId);

    mustBeCompatibleNode(
      this.identifierDef,
      this.constantValue,
      this.compileErrors,
      this.fieldId,
      this.scope,
    );

    getGlobalScope(this.scope).addCompileErrors(this.compileErrors);

    if (this.isGlobalClass(st) || this.constantValue === EmptyAsn.Instance) {
      return `${this.indent()}${pName};\r\n`;
    }

    return `${this.indent()}${pName} = ${this.constantValue.compile()};\r\n`;
  }

  get symbolId() {
    return getId(this.identifierDef);
  }

  symbolType() {
    return this.type.symbolType();
  }

  get symbolScope(): SymbolScope {
    return SymbolScope.member;
  }

  public initCode() {
    const tst = this.symbolType();
    if (!this.isGlobalClass(tst)) {
      return `["${getId(this.identifierDef)}", ${tst.initialValue}]`;
    }
    return "";
  }
}
