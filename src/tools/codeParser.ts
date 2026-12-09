import * as antlr from "antlr4ng";
import { StdLib } from "../compiler/standard-library/std-lib";
import { PythonParser } from "../generated/python/PythonParser";
import { RefLangParser } from "../generated/ref-lang/RefLangParser";
import { transform } from "../ide/compile-api/ast-visitor";
import {
  getParserByLanguage,
  getVisitorFrameByLanguage,
  getVisitorHtmlByLanguage,
} from "../ide/compile-api/parser-helpers";
import { Transforms } from "../ide/compile-api/transforms";
import { AbstractFrame } from "../ide/frames/abstract-frame";
import { FileImpl } from "../ide/frames/file-impl";
import { CodeSource } from "../ide/frames/frame-interfaces/code-source";
import { Language } from "../ide/frames/frame-interfaces/language";
import { ParseErrorHolder } from "../ide/frames/frame-interfaces/parser-error-holder";
import { LanguageRefLang } from "../ide/frames/language-ref-lang";
import { Paradigm } from "../ide/frames/paradigm";
import { StubInputOutput } from "../ide/stub-input-output";
import { hash } from "../ide/util";
import { codeBlockEndTag, codeBlockTag, codeEndTag, codeTag } from "./parserConstants";

let documentationLogs: string[] = [];

export function log(l: string) {
  documentationLogs.push(l);
}

export function clearLogs() {
  documentationLogs = [];
}

export function writeLogs() {
  return documentationLogs.join("\n");
}

type TransformedCode = [string, string];

const counts = new Map<string, number>();

export function resetCounts() {
  counts.clear();
}

function _incrementCount(what: string) {
  if (counts.has(what)) {
    counts.set(what, counts.get(what)! + 1);
  } else {
    counts.set(what, 1);
  }
}

export function getCounts() {
  return counts;
}

function transforms(): Transforms {
  return {
    transform: transform,
  };
}

const stdLib = new StdLib(new StubInputOutput());
let fileImpl: FileImpl | undefined = undefined;

export function resetFile() {
  fileImpl = undefined;
}

function newFileImpl(): FileImpl {
  if (!fileImpl) {
    fileImpl = new FileImpl(hash, new Paradigm(""), "", transforms(), stdLib, false, true);
  }

  const cc = fileImpl.getChildren();

  for (const c of cc) {
    fileImpl.removeChild(c);
  }

  fileImpl.setLanguage(LanguageRefLang.Instance);
  fileImpl.updateAllParseStatus();
  fileImpl.parseError = undefined;

  return fileImpl;
}

const languages = [
  LanguageRefLang.Instance,
  //LanguagePython.Instance,
  // LanguageCS.Instance,
  // LanguageVB.Instance,
  // LanguageJava.Instance,
];

// export async function parseAs(
//   _what: string,
//   parserFunc: (f: FileImpl) => [
//     {
//       parseFrom(source: CodeSource): void;
//     },
//     {
//       textAsHtml(): Promise<string>;
//     },
//   ],
//   code: string,
//   failOnError: boolean,
//   delimiter?: string,
// ): Promise<TransformedCode | undefined> {
//   // const ms = Date.now();
//   // console.log(`    Parse as ${_what} '${code.trim()}'`);

//   const codeSource = new CodeSourceFromString(code + (delimiter ? delimiter : ""));
//   const file = newFileImpl();

//   try {
//     const [parser, renderer] = parserFunc(file);
//     parser.parseFrom(codeSource);

//     if (delimiter) {
//       codeSource.remove(delimiter);
//     }

//     if (
//       failOnError &&
//       (codeSource.getRemainingCode().trim() ||
//         (parser instanceof FileImpl && parser.readParseStatus() !== ParseStatus.valid))
//     ) {
//       // console.log(
//       //  `    Parse as ${_what} failed after ${Date.now() - ms}ms - ${(parser as FileImpl).parseError} - ${codeSource.getRemainingCode().trim()}`,
//       //);
//       return undefined;
//     }

//     file.removeAllSelectorsThatCanBe();
//     file.deselectAll();

//     const allCode: string[] = [];

//     for (const l of languages) {
//       file.setLanguage(l);
//       allCode.push(await renderer.textAsHtml());
//     }

//     incrementCount(_what);

//     //console.log(`    Parse as Type succeeded after ${Date.now() - ms}ms`);
//     return allCode as TransformedCode;
//   } catch (_e) {
//     //console.log(`    Parse as ${_what} failed after ${Date.now() - ms}ms`);
//     return undefined;
//   }
// }

//  function parseAsKeyword(code: string): TransformedCode | undefined {
//   // const ms = Date.now();
//   const trimmed = code.trim();
//   // console.log(`    Parse as keyword '${trimmed}'`);
//   if (_matchesElanKeyword(trimmed)) {
//     _incrementCount("Keyword");
//     // console.log(`    Parse as keyword succeeded after ${Date.now() - ms}ms`);
//     return [
//       `<el-kw>${trimmed}</el-kw>`,
//       `<el-kw>${trimmed}</el-kw>`,
//     ];
//   }
//   // console.log(`    Parse as keyword failed after ${Date.now() - ms}ms`);
//   return undefined;
// }

/*
function TypeParserAndRender(file: FileImpl): [FieldImpl, { textAsHtml(): Promise<string> }] {
  const fr = new FieldImpl(new GlobalFunction(file), typeFieldSpec);
  return [fr, { textAsHtml: async () => fr.textAsHtml() }];
}

function StatementParserAndRender(
  file: FileImpl,
): [StatementSelector, { textAsHtml(): Promise<string> }] {
  const mf = new MainRoutine(file);
  const ss = new StatementSelector(mf);
  return [ss, { textAsHtml: async () => mf.getChildren()[0].renderAsHtml() }];
}

function FunctionStatementParserAndRender(
  file: FileImpl,
): [StatementSelector, { textAsHtml(): Promise<string> }] {
  const gf = new GlobalFunction(file);
  const ss = new StatementSelector(gf);
  return [ss, { textAsHtml: async () => gf.getChildren()[0].renderAsHtml() }];
}

function FunctionParserAndRender(
  file: FileImpl,
): [AbstractSelector, { textAsHtml(): Promise<string> }] {
  const gs = new GlobalSelector(file);
  file.getChildren().push(gs);
  const ss = file.getFirstSelectorAsDirectChild();

  return [ss, { textAsHtml: async () => file.getChildren()[0].renderAsHtml() }];
}

function MainParserAndRender(
  file: FileImpl,
): [AbstractSelector, { textAsHtml(): Promise<string> }] {
  const ss = new GlobalSelector(file);
  return [ss, { textAsHtml: async () => file.getChildren()[0].renderAsHtml() }];
}

function MemberParserAndRender(
  file: FileImpl,
): [AbstractSelector, { textAsHtml(): Promise<string> }] {
  const cc = new ConcreteClass(file);
  const ms = new MemberSelector(cc);
  return [ms, { textAsHtml: async () => cc.getChildren()[1].renderAsHtml() }];
}

function AbstractMemberParserAndRender(
  file: FileImpl,
): [AbstractSelector, { textAsHtml(): Promise<string> }] {
  const cc = new AbstractClass(file);
  const ms = new MemberSelector(cc);
  return [ms, { textAsHtml: async () => cc.getChildren()[0].renderAsHtml() }];
}

function ExpressionrParserAndRender(
  file: FileImpl,
): [FieldImpl, { textAsHtml(): Promise<string> }] {
  const mf = new MainRoutine(file);
  const ls = new VariableDefinition(mf);
  const expr = new FieldImpl(ls, expressionFieldSpec);

  return [expr, { textAsHtml: async () => expr.textAsHtml() }];
}

function ParameterParserAndRender(file: FileImpl): [FieldImpl, { textAsHtml(): Promise<string> }] {
  const gf = new GlobalFunction(file);
  const pp = new FieldImpl(gf, paramListFieldSpec);

  return [pp, { textAsHtml: async () => pp.textAsHtml() }];
}

function LambdaParserAndRender(_file: FileImpl): [FieldImpl, { textAsHtml(): Promise<string> }] {
  throw new Error("Not implemented");
  // Old code:
  // const ss = new ProcedureCall(file);
  // const args = ss.args;

  // return [args, { textAsHtml: async () => args.textAsHtml() }];
}

function FileWithHeaderParserAndRender(
  file: FileImpl,
): [FileImpl, { textAsHtml(): Promise<string> }] {
  file.getChildren().push(file.newChildSelector());
  return [file, { textAsHtml: async () => await file.renderAsHtml(false) }];
} */

export function FileParserAndRender(file: FileImpl): [
  {
    parseFrom(source: CodeSource): void;
  },
  { textAsHtml(): Promise<string> },
] {
  file.getChildren().push(file.newChildSelector());

  return [
    { parseFrom: (source: CodeSource) => file.parseBodyFrom(source) },
    { textAsHtml: async () => await file.renderAsHtml(false) },
  ];
}

async function failedToParse(code: string) {
  log(` - Failed to parse code: '${code}'`);
  return languages.map(() => `Code does not parse as Elan.`) as TransformedCode;
}

// Parse Keyword: 56 times
// Parse Expression: 133 times
// Parse Statement: 14 times
// Parse Type: 6 times
// Parse Function: 10 times
// Parse File: 25 times

class ErrorCollector implements ParseErrorHolder {
  errors: string[] = [];

  addParseError(error: string): void {
    this.errors.push(error);
  }
}

async function parseAsLanguage(
  code: string,
  language: Language,
  asFrame: boolean,
  parse: (parser: PythonParser | RefLangParser) => antlr.ParserRuleContext,
) {
  const holder = new ErrorCollector();
  const parser = getParserByLanguage(LanguageRefLang.Instance, code, holder);

  const context = parse(parser);

  if (parser.numberOfSyntaxErrors === 0) {
    if (asFrame) {
      const file = newFileImpl();
      const visitor = getVisitorFrameByLanguage(language, file);
      const ff = visitor.visit(context);
      if (ff instanceof FileImpl) {
        return await ff.renderAsHtml(false);
      }
      if (ff instanceof AbstractFrame) {
        return ff.renderAsHtml();
      }
    } else {
      const visitor = getVisitorHtmlByLanguage(language);
      return visitor.visit(context) ?? "";
    }
  }

  console.warn(holder.errors.join("\n"));

  return "";
}

async function parseAs(
  code: string,
  asFrame: boolean,
  parse: (parser: PythonParser | RefLangParser) => antlr.ParserRuleContext,
) {
  const transformedCode: string[] = [];
  for (const l of languages) {
    transformedCode.push(await parseAsLanguage(code, l, asFrame, parse));
  }

  if (transformedCode.every((tc) => tc)) {
    return transformedCode as TransformedCode;
  }
  return undefined;
}

export async function processInnerCode(code: string): Promise<TransformedCode> {
  code = (code.startsWith("#") ? code : code.trim()) + "\n";
  code = code.replaceAll("&lt;", "<").replaceAll("&gt;", ">");
  const _hasHeader = code.includes("guest default_profile valid");
  const keyword = code.trim().split(" ").length === 1;
  //throw new Error("Needs re-writing to use ANTLR");
  return (
    (keyword && (await parseAs(code, false, (p: PythonParser | RefLangParser) => p.keyWords()))) ||
    (await parseAs(code, true, (p: PythonParser | RefLangParser) => p.global())) ||
    (await parseAs(code, true, (p: PythonParser | RefLangParser) => p.selectableStatement())) ||
    (await parseAs(code, true, (p: PythonParser | RefLangParser) => p.returnStatement())) ||
    (await parseAs(code, true, (p: PythonParser | RefLangParser) => p.constructorMember())) ||
    (await parseAs(code, true, (p: PythonParser | RefLangParser) => p.selectableMember())) ||
    (await parseAs(code, true, (p: PythonParser | RefLangParser) => p.file())) ||
    (await parseAs(code, false, (p: PythonParser | RefLangParser) => p.expression())) ||
    //(await parseAs("Statement", StatementParserAndRender, code, true)) ||
    //(await parseAs("Function", FunctionParserAndRender, code, true)) ||
    //(await parseAs("FunctionStatement", FunctionStatementParserAndRender, code, true)) ||
    //(await parseAs("Main", MainParserAndRender, code, true)) ||
    //(await parseAs("Member", MemberParserAndRender, code, true)) ||
    //(await parseAs("AbstractMember", AbstractMemberParserAndRender, code, true)) ||
    //(await parseAs("Parameter", ParameterParserAndRender, code.trim(), true, ")")) ||
    //(await parseAs("Lambda", LambdaParserAndRender, code.trim(), true, ")")) ||
    //(hasHeader
    //  ? await parseAs("FileWithHeader", FileWithHeaderParserAndRender, code, true)
    //  : await parseAs("File", FileParserAndRender, code, true)) ||
    failedToParse(code)
  );
}

function ct(tag: string) {
  switch (tag) {
    case codeTag:
      return "<code>";
    case codeEndTag:
      return "</code>";
    case codeBlockTag:
      return "<codeblock>";
    case codeBlockEndTag:
      return "</codeblock>";
  }
  return tag;
}

function lt(tag: string, start: boolean) {
  switch (tag) {
    case codeTag:
      return start ? "<span" : "</span>";
    case codeBlockTag:
      return start ? "<div" : "</div>";
  }
  return tag;
}

export async function processElanCode(codeAndTag: string, startTag: string, endTag: string) {
  // const ms = Date.now();
  // console.log(`Processing Elan Code`);

  const s = codeAndTag.indexOf(startTag) + startTag.length;
  const e = codeAndTag.indexOf(endTag);
  const code = codeAndTag.slice(s, e);

  // console.log(`  Processing Elan Code '${code}' after ${Date.now() -ms}ms`)

  const processed: string[] = [];

  const pCode = await processInnerCode(code);
  let index = 0;

  for (const l of languages) {
    const cc = pCode[index++];
    processed.push(
      `${lt(startTag, true)} class="${l.languageHtmlClass}">${cc}${lt(startTag, false)}`,
    );
  }

  const joiner = startTag === codeBlockTag ? "\n" : "";

  // console.log(`  Complete Processing Elan Code '${code}' after ${Date.now() - ms}ms`);

  return `${ct(startTag)}${processed.join(joiner)}${ct(endTag)}`;
}
