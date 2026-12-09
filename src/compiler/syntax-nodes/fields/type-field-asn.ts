import { AstIdNode } from "../../../compiler/compiler-interfaces/ast-id-node";
import { AstNode } from "../../../compiler/compiler-interfaces/ast-node";
import { getId } from "../../compile-rules";
import { AbstractAstNode } from "../abstract-ast-node";
import { EmptyAsn } from "../empty-asn";

export class TypeFieldAsn extends AbstractAstNode implements AstIdNode {
  constructor(readonly fieldId: string) {
    super();
  }

  get id() {
    return getId(this.type);
  }

  type: AstNode = EmptyAsn.Instance;

  compile(): string {
    this.compileErrors = [];
    return this.type.compile();
  }

  symbolType() {
    return this.type.symbolType();
  }
}
