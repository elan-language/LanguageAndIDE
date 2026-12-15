import { AstNode } from "../../compiler/compiler-interfaces/ast-node";
import { Scope } from "../../compiler/compiler-interfaces/scope";
import { FileImpl } from "../frames/file-impl";
import { Field } from "../frames/frame-interfaces/field";
import { Frame } from "../frames/frame-interfaces/frame";

export interface Transforms {
  frameVisitorCompiler(
    node: FileImpl | Frame | Field | undefined,
    fieldId: string,
    scope: Scope,
  ): AstNode;
}
