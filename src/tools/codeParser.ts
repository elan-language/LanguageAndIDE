import * as antlr from "antlr4ng";
import { StdLib } from "../compiler/standard-library/std-lib";
import { PythonParser } from "../generated/python/PythonParser";
import { frameVisitorCompiler } from "../ide/compile-api/frame-visitor-compiler";
import {
  getParserByLanguage,
  getVisitorFrameByLanguage,
  getVisitorHtmlByLanguage,
} from "../ide/compile-api/parser-helpers";
import { Transforms } from "../ide/compile-api/transforms";
import { AbstractFrame } from "../ide/frames/abstract-frame";
import { FileImpl } from "../ide/frames/file-impl";
import { CodeSource } from "../ide/frames/frame-interfaces/code-source";
import { ParseErrorHolder } from "../ide/frames/frame-interfaces/parser-error-holder";
import { LanguagePython } from "../ide/frames/language-python";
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
    frameVisitorCompiler: frameVisitorCompiler,
  };
}

const stdLib = new StdLib(new StubInputOutput());
let fileImpl: FileImpl | undefined = undefined;

export function resetFile() {
  fileImpl = undefined;
}

function newFileImpl(): FileImpl {
  fileImpl = new FileImpl(hash, new Paradigm(""), "", transforms(), stdLib, false, true);

  const cc = fileImpl.getChildren();

  for (const c of cc) {
    fileImpl.removeChild(c);
  }

  fileImpl.setLanguage(LanguagePython.Instance);
  fileImpl.updateAllParseStatus();
  fileImpl.parseError = undefined;

  return fileImpl;
}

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
  return "DOES NOT PARSE " + code;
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
  asFrame: boolean,
  parse: (parser: PythonParser) => antlr.ParserRuleContext,
) {
  const holder = new ErrorCollector();
  const parser = getParserByLanguage(LanguagePython.Instance, code, holder) as PythonParser;

  const context = parse(parser);

  if (parser.numberOfSyntaxErrors === 0) {
    let transformedCode = "";

    try {
      if (asFrame) {
        const file = newFileImpl();
        file.setLanguage(LanguagePython.Instance);
        const visitor = getVisitorFrameByLanguage(LanguagePython.Instance, file);
        const ff = visitor.visit(context);
        if (ff instanceof FileImpl) {
          ff.removeAllSelectorsThatCanBe();
          ff.deselectAll();
          transformedCode = await ff.renderAsHtml(false);
        }
        if (ff instanceof AbstractFrame) {
          ff.getFile().removeAllSelectorsThatCanBe();
          ff.deselectAll();
          transformedCode = ff.renderAsHtml();
        }
      } else {
        const visitor = getVisitorHtmlByLanguage(LanguagePython.Instance);
        transformedCode = visitor.visit(context) ?? "";
      }
    } catch {
      console.warn(holder.errors.join("\n"));
      transformedCode = "REQUIRES MANUAL TRANSLATION " + code;
    }

    return transformedCode.trim();
  }

  return undefined;
}

async function parseAs(
  code: string,
  asFrame: boolean,
  parse: (parser: PythonParser) => antlr.ParserRuleContext,
) {
  return await parseAsLanguage(code, asFrame, parse);
}

export async function processInnerCode(code: string): Promise<string> {
  code = (code.startsWith("#") ? code : code.trim()) + "\n";
  code = code.replaceAll("&lt;", "<").replaceAll("&gt;", ">");
  const _hasHeader = code.includes("guest default_profile valid");
  const keyword = code.trim().split(" ").length === 1;
  return (
    (keyword && (await parseAs(code, false, (p: PythonParser) => p.keyWords()))) ||
    (await parseAs(code, true, (p: PythonParser) => p.file())) ||
    (await parseAs(code, true, (p: PythonParser) => p.global())) ||
    (await parseAs(code, false, (p: PythonParser) => p.expressionList())) ||
    (await parseAs(code, false, (p: PythonParser) => p.identifierList())) ||
    (await parseAs(code, true, (p: PythonParser) => p.selectableStatement())) ||
    (await parseAs(code, true, (p: PythonParser) => p.returnStatement())) ||
    (await parseAs(code, true, (p: PythonParser) => p.constructorMember())) ||
    (await parseAs(code, true, (p: PythonParser) => p.selectableMember())) ||
    (await parseAs(code, false, (p: PythonParser) => p.paramList())) ||
    (await parseAs(code, false, (p: PythonParser) => p.argList())) ||
    (await parseAs(code, false, (p: PythonParser) => p.type_())) ||
    failedToParse(code)
  );
}

function ct(tag: string) {
  switch (tag) {
    case codeTag:
      return `<code class="python">`;
    case codeEndTag:
      return "</code>";
    case codeBlockTag:
      return `<codeblock class="python">\n`;
    case codeBlockEndTag:
      return "\n</codeblock>";
  }
  return tag;
}

export async function processElanCode(codeAndTag: string, startTag: string, endTag: string) {
  // const ms = Date.now();
  // console.log(`Processing Code`);

  const s = codeAndTag.indexOf(startTag) + startTag.length;
  const e = codeAndTag.indexOf(endTag);
  const code = codeAndTag.slice(s, e);

  // console.log(`  Processing Code '${code}' after ${Date.now() -ms}ms`)

  const pCode = await processInnerCode(code);

  // console.log(`  Complete Processing Code '${code}' after ${Date.now() - ms}ms`);

  return `${ct(startTag)}${pCode}${ct(endTag)}`;
}
