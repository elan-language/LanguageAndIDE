import { Statement } from "../../../ide/frames/frame-interfaces/statement";
import { getId } from "../../compile-rules";
import { AstNode } from "../../compiler-interfaces/ast-node";
import { Scope } from "../../compiler-interfaces/scope";
import { SymbolScope } from "../../symbols/symbol-scope";
import { BreakpointAsn } from "../breakpoint-asn";
import { EmptyAsn } from "../empty-asn";

export class EnumMemberDefAsn extends BreakpointAsn implements AstNode, Statement {
  constructor(fieldId: string, scope: Scope) {
    super(fieldId, scope);
  }

  isStatement = true;

  symbolIsType: boolean = false;

  identifierDef: AstNode = EmptyAsn.Instance;

  get symbolId() {
    return getId(this.identifierDef);
  }

  get symbolScope() {
    return SymbolScope.program;
  }

  compile(): string {
    return "";
  }
}
