import { AstNode } from "../../compiler/compiler-interfaces/ast-node";
import { FunctionType } from "../../compiler/symbols/function-type";
import { SymbolType } from "../compiler-interfaces/symbol-type";
import { AbstractAstNode } from "./abstract-ast-node";
import { LambdaSigAsn } from "./lambda-sig-asn";

export class LambdaAsn extends AbstractAstNode implements AstNode {
  constructor(
    public readonly signature: LambdaSigAsn,
    private readonly body: AstNode,
    public readonly fieldId: string,
  ) {
    super();
  }

  set index(value: number) {
    this.signature.index = value;
  }

  set enclosingmethodName(value: string) {
    this.signature.enclosingMethodName = value;
  }

  set precedingNode(value: AstNode) {
    this.signature.precedingNode = value;
  }

  set matches(value: Map<string, SymbolType>) {
    this.signature.matches = value;
  }

  compile(): string {
    this.compileErrors = [];

    return `async (${this.signature.compile()}) => ${this.body.compile()}`;
  }

  symbolType() {
    const [pn, pt] = this.signature.parameterNamesAndTypes();
    return new FunctionType(true, pn, pt, this.body.symbolType(), false, true, true);
  }

  toString() {
    return `lambda ${this.signature} => ${this.body}`;
  }
}
