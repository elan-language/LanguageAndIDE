import { AstNode } from "../../compiler/compiler-interfaces/ast-node";
import { ElanSymbol } from "../../compiler/compiler-interfaces/elan-symbol";
import { Scope } from "../../compiler/compiler-interfaces/scope";
import { SymbolType } from "../../compiler/compiler-interfaces/symbol-type";
import { getGlobalScope, isDefinitionScope } from "../../compiler/symbols/symbol-helpers";
import { UnknownType } from "../../compiler/symbols/unknown-type";
import { FunctionType } from "../symbols/function-type";
import { ProcedureType } from "../symbols/procedure-type";
import { SymbolScope } from "../symbols/symbol-scope";
import { AbstractAstNode } from "./abstract-ast-node";
import { containsGenericType, generateType, getCurrentScope } from "./ast-helpers";
import { EmptyAsn } from "./empty-asn";
import { IdentifierDefAsn } from "./identifier-def-asn";

export class LambdaSigAsn extends AbstractAstNode implements Scope, AstNode {
  constructor(
    private readonly parameters: IdentifierDefAsn[],
    public readonly fieldId: string,
    private readonly scope: Scope,
  ) {
    super();
  }

  precedingNode: AstNode = EmptyAsn.Instance;

  indexInEnclosingMethod = 0;

  enclosingMethodName = "";

  matches: Map<string, SymbolType> | undefined;

  getParentScope(): Scope {
    return this.scope;
  }

  symbolType() {
    return UnknownType.Instance;
  }

  parameterNamesAndTypes(): [string[], SymbolType[]] {
    const names = this.parameters.map((p) => p.id);
    const types = names.map((n) => this.resolveSymbol(n, false, this).symbolType());
    return [names, types];
  }

  compile(): string {
    this.compileErrors = [];

    getGlobalScope(this.scope).addCompileErrors(this.compileErrors);

    return this.parameters.map((p) => p.compile()).join(", ");
  }

  resolveSymbol(id: string, caseSensitive: boolean, _initialScope: Scope): ElanSymbol {
    const methodScope = getCurrentScope(this.precedingNode, this.scope);

    let argIndex = 0;
    for (const arg of this.parameters) {
      if (id === arg.id) {
        const enclosingMethodDef = methodScope.resolveSymbol(
          this.enclosingMethodName,
          caseSensitive,
          this.scope,
        );

        const enclosingMethodSymbolType = enclosingMethodDef.symbolType();

        if (
          enclosingMethodSymbolType instanceof ProcedureType ||
          enclosingMethodSymbolType instanceof FunctionType
        ) {
          if (this.indexInEnclosingMethod < enclosingMethodSymbolType.parameterTypes.length) {
            const matchingFuncType =
              enclosingMethodSymbolType.parameterTypes[this.indexInEnclosingMethod];

            if (matchingFuncType instanceof FunctionType) {
              let parameterTypes = matchingFuncType.parameterTypes;

              if (parameterTypes.some((pt) => containsGenericType(pt)) && this.matches) {
                parameterTypes = parameterTypes.map((pt) => generateType(pt, this.matches!));
              }

              const parameterType = parameterTypes[argIndex] ?? UnknownType.Instance;

              return {
                symbolId: id,
                symbolType: () => parameterType,
                symbolScope: SymbolScope.parameter,
                symbolIsType: false,
              };
            }
          }
        }
      }
      argIndex++;
    }

    return this.scope.resolveSymbol(id, caseSensitive, this.scope);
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
