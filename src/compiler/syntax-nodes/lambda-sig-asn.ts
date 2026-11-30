import { AstNode } from "../../compiler/compiler-interfaces/ast-node";
import { ElanSymbol } from "../../compiler/compiler-interfaces/elan-symbol";
import { Scope } from "../../compiler/compiler-interfaces/scope";
import { SymbolType } from "../../compiler/compiler-interfaces/symbol-type";
import { getGlobalScope, isDefinitionScope } from "../../compiler/symbols/symbol-helpers";
import { UnknownType } from "../../compiler/symbols/unknown-type";
import { AstIdNode } from "../compiler-interfaces/ast-id-node";
import { FunctionType } from "../symbols/function-type";
import { ProcedureType } from "../symbols/procedure-type";
import { SymbolScope } from "../symbols/symbol-scope";
import { AbstractAstNode } from "./abstract-ast-node";
import { isAstIdNode } from "./ast-helpers";
import { IdentifierDefAsn } from "./identifier-def-asn";

export class LambdaSigAsn extends AbstractAstNode implements Scope, AstNode {
  constructor(
    private readonly parameters: IdentifierDefAsn[],
    public readonly fieldId: string,
    private readonly scope: Scope,
  ) {
    super();
  }

  index = 0;

  getParentScope(): Scope {
    return this.scope;
  }

  symbolType() {
    return UnknownType.Instance;
  }

  parameterNamesAndTypes(): [string[], SymbolType[]] {
    const names = this.parameters.map((p) => p.id);
    const types = this.parameters.map((p) => p.symbolType());
    return [names, types];
  }

  compile(): string {
    this.compileErrors = [];

    getGlobalScope(this.scope).addCompileErrors(this.compileErrors);

    return this.parameters.map((p) => p.compile()).join(", ");
  }

  resolveSymbol(id: string, caseSensitive: boolean, initialScope: Scope): ElanSymbol {
    const searchScope =
      isDefinitionScope(this.scope) || this.scope === initialScope
        ? this.scope.getParentScope()
        : this.scope;

    let argIndex = 0;
    for (const arg of this.parameters) {
      if (id === arg.id) {
        if (isAstIdNode(this.scope as unknown as AstNode)) {
          const methodId = (this.scope as unknown as AstIdNode).id;

          const methodDef = searchScope.resolveSymbol(methodId, caseSensitive, this.scope);

          const st = methodDef.symbolType();

          if (st instanceof ProcedureType || st instanceof FunctionType) {
            if (this.index < st.parameterTypes.length) {
              const matchingType = st.parameterTypes[this.index];

              if (matchingType instanceof FunctionType) {
                return {
                  symbolId: id,
                  symbolType: () => matchingType.parameterTypes[argIndex],
                  symbolScope: SymbolScope.parameter,
                  symbolIsType: false,
                };
              }
            }
          }
        }
      }
      argIndex++;
    }

    return searchScope.resolveSymbol(id, caseSensitive, this.scope);
  }

  symbolMatches(id: string, all: boolean, scope: Scope): ElanSymbol[] {
    const searchScope =
      isDefinitionScope(this.scope) || this.scope === scope
        ? this.scope.getParentScope()
        : this.scope;

    const matches = searchScope.symbolMatches(id, all, this.scope);
    const localMatches: ElanSymbol[] = [];

    // for (const p of this.parameters) {
    //   localMatches = localMatches.concat(p.symbolMatches(id, all, this));
    // }

    return localMatches.concat(matches);
  }

  toString() {
    const pp = this.parameters.map((p) => p.toString()).join(", ");

    return `${pp}`;
  }
}
