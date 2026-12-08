import { StdLib } from "../../src/compiler/standard-library/std-lib";
import { FunctionMethod } from "../../src/ide/frames/class-members/function-method";
import { Property } from "../../src/ide/frames/class-members/property";
import { CommentFrame } from "../../src/ide/frames/comment-frame";
import { FileImpl } from "../../src/ide/frames/file-impl";
import { ConcreteClass } from "../../src/ide/frames/globals/concrete-class";
import { ConstantGlobal } from "../../src/ide/frames/globals/constant-global";
import { Enum } from "../../src/ide/frames/globals/enum";
import { GlobalFunction } from "../../src/ide/frames/globals/global-function";
import { GlobalProcedure } from "../../src/ide/frames/globals/global-procedure";
import { MainRoutine } from "../../src/ide/frames/globals/main-routine";
import { TestFrame } from "../../src/ide/frames/globals/test-frame";
import { Paradigm } from "../../src/ide/frames/paradigm";
import { Assignment } from "../../src/ide/frames/statements/assignment";
import { ElseClause } from "../../src/ide/frames/statements/else-clause";
import { ElseIfClause } from "../../src/ide/frames/statements/elseIf-clause";
import { EnumMemberDefinition } from "../../src/ide/frames/statements/enum-member-definition";
import { ForLoop } from "../../src/ide/frames/statements/forLoop";
import { IfStatement } from "../../src/ide/frames/statements/if-statement";
import { ProcedureCall } from "../../src/ide/frames/statements/procedureCall";
import { StatementSelector } from "../../src/ide/frames/statements/statement-selector";
import { ThrowStatement } from "../../src/ide/frames/statements/throw-statement";
import { TryStatement } from "../../src/ide/frames/statements/try-statement";
import { VariableDefinition } from "../../src/ide/frames/statements/variable-definition";
import { WhileLoop } from "../../src/ide/frames/statements/whileLoop";
import { StubInputOutput } from "../../src/ide/stub-input-output";
import { hash } from "../../src/ide/util";
import { transforms } from "../compiler/compiler-test-helpers";

export function T00_emptyFile() {
  const f = new FileImpl(hash, new Paradigm(""), "", transforms(), new StdLib(new StubInputOutput()), false);
  return f;
}

export function T01_helloWorld() {
  const f = new FileImpl(hash, new Paradigm(""), "", transforms(), new StdLib(new StubInputOutput()), false);
  const gs = f.getFirstSelectorAsDirectChild();
  const m = new MainRoutine(f);
  f.addChildBefore(m, gs);
  const ss = m.getFirstSelectorAsDirectChild();
  const comment = new CommentFrame(m);
  comment.text.setFieldToKnownValidText(`My first program`);
  m.addChildBefore(comment, ss);
  const pr = new ProcedureCall(m);
  pr.procRef.setFieldToKnownValidText('printNoLine("Hello World!")');
  m.addChildBefore(pr, ss);
  f.updateAllParseStatus();
  return f;
}

export function T02_comments() {
  const f = new FileImpl(hash, new Paradigm(""), "", transforms(), new StdLib(new StubInputOutput()), false);
  const gs = f.getFirstSelectorAsDirectChild();
  const gc = new CommentFrame(f);
  gc.text.setFieldToKnownValidText("# Comment 1");
  f.addChildBefore(gc, gs);
  const m = new MainRoutine(f);
  f.addChildBefore(m, gs);
  const ss = m.getFirstSelectorAsDirectChild();
  const sc2 = new CommentFrame(m);
  sc2.text.setFieldToKnownValidText("# Comment 2");
  m.addChildBefore(sc2, ss);
  f.updateAllParseStatus();
  return f;
}

export function T03_mainWithAllStatements(): FileImpl {
  const f = new FileImpl(hash, new Paradigm(""), "", transforms(), new StdLib(new StubInputOutput()), false);
  const gs = f.getFirstSelectorAsDirectChild();
  const m = new MainRoutine(f);
  f.addChildBefore(m, gs);
  const ssm = m.getFirstSelectorAsDirectChild();
  const v = new VariableDefinition(m);
  m.addChildBefore(v, ssm);
  const s = new Assignment(m);
  s.assignable.setFieldToKnownValidText("a");
  s.expr.setFieldToKnownValidText("3 + 4");
  m.addChildBefore(s, ssm);
  const t = new ThrowStatement(m);
  m.addChildBefore(t, ssm);
  const ca = new ProcedureCall(m);
  ca.procRef.setFieldToKnownValidText("signIn(rwp, password)");
  m.addChildBefore(ca, ssm);
  const w = new WhileLoop(m);
  w.condition.setFieldToKnownValidText("newGame");
  m.addChildBefore(w, ssm);
  const ea = new ForLoop(m);
  ea.variable.setFieldToKnownValidText("letter");
  ea.iter.setFieldToKnownValidText(`"Charlie Duke"`);
  m.addChildBefore(ea, ssm);
  const if1 = new IfStatement(m);
  if1.condition.setFieldToKnownValidText("y > 4");
  m.addChildBefore(if1, ssm);
  const if2 = new IfStatement(m);
  m.addChildBefore(if2, ssm);
  if2.condition.setFieldToKnownValidText("y > 4");
  const ss2 = if2.getFirstSelectorAsDirectChild();
  const el1 = new ElseClause(if2);
  if2.addChildBefore(el1, ss2);
  if2.addChildBefore(new StatementSelector(if2), el1);
  const if3 = new IfStatement(m);
  m.addChildBefore(if3, ssm);
  const ss_if3 = if3.getFirstSelectorAsDirectChild();
  if3.condition.setFieldToKnownValidText("y > 4");
  const el2 = new ElseIfClause(if3);
  el2.condition.setFieldToKnownValidText("y > 10");
  if3.addChildBefore(el2, ss_if3);
  if3.addChildBefore(new ElseClause(if3), ss_if3);
  const tr = new TryStatement(m);
  m.addChildBefore(tr, ssm);
  f.updateAllParseStatus();
  return f;
} 

export function SelectMainById(f: FileImpl) {
  f.getById("main1").select(true, false);
}

export function SelectStatementById(f: FileImpl) {
  f.getById("for21").select(true, false);
}

export function ExpandAll(f: FileImpl) {
  f.expandCollapseAll();
}

export function CollapseAll(f: FileImpl) {
  f.expandCollapseAll();
}

export function T04_allGlobalsExceptClass(): FileImpl {
  const f = new FileImpl(hash, new Paradigm(""), "", transforms(), new StdLib(new StubInputOutput()), false);
  const gs = f.getFirstSelectorAsDirectChild();
  const con = new ConstantGlobal(f);
  con.name.setFieldToKnownValidText("phi");
  con.value.setFieldToKnownValidText("1.618");
  f.addChildBefore(con, gs);
  const main = new MainRoutine(f);
  f.addChildBefore(main, gs);
  const proc = new GlobalProcedure(f);
  proc.name.setFieldToKnownValidText("signIn");
  f.addChildBefore(proc, gs);
  const func = new GlobalFunction(f);
  func.name.setFieldToKnownValidText("hypotenuse");
  func.params.setFieldToKnownValidText("sideB as Float, sideC as Float");
  func.returnType.setFieldToKnownValidText("Float");
  f.addChildBefore(func, gs);
  const enu = new Enum(f);
  enu.name.setFieldToKnownValidText("Fruit");
  const member1 = new EnumMemberDefinition(enu);
  member1.memberName.setFieldToKnownValidText("apple");
  enu.addChildAfter(enu.getFirstChild(), member1);
  const member2 = new EnumMemberDefinition(enu);
  member2.memberName.setFieldToKnownValidText("orange");
  enu.addChildAfter(enu.getFirstChild(), member2);
 const member3 = new EnumMemberDefinition(enu);
  member3.memberName.setFieldToKnownValidText("pear");
  enu.addChildAfter(enu.getFirstChild(), member3);
  f.addChildBefore(enu, gs);
  const test = new TestFrame(f);
  test.testName.setFieldToKnownValidText("test1");
  f.addChildBefore(test, gs);
  f.updateAllParseStatus();
  return f;
}

export function T05_classes() {
  const f = new FileImpl(hash, new Paradigm(""), "", transforms(), new StdLib(new StubInputOutput()), false);
  const gs = f.getFirstSelectorAsDirectChild();
  const cl1 = new ConcreteClass(f);
  const ms = cl1.getFirstSelectorAsDirectChild();
  f.addChildBefore(cl1, gs);
  cl1.name.setFieldToKnownValidText("Player");
  const p1 = new Property(cl1);
  cl1.addChildBefore(p1, ms);
  p1.name.setFieldToKnownValidText("score");
  p1.type.setFieldToKnownValidText("Int");

  const cl2 = new ConcreteClass(f);
  const ms2 = cl2.getFirstSelectorAsDirectChild();
  cl2.inheritance.setFieldToKnownValidText("inherits Foo");
  f.addChildBefore(cl2, gs);
  cl2.name.setFieldToKnownValidText("Card");
  const p2 = new Property(cl2);
  cl2.addChildBefore(p2, ms2);
  p2.name.setFieldToKnownValidText("value");
  p2.type.setFieldToKnownValidText("Int");
  p2.isPrivate = true;
  const m1 = new FunctionMethod(cl2);
  cl2.addChildBefore(m1, ms2);
  m1.name.setFieldToKnownValidText("reset");
  m1.params.setFieldToKnownValidText("");
  m1.returnType.setFieldToKnownValidText("Player");
  f.updateAllParseStatus();
  return f;
}

export function T09_emptyMainAndClassWithGlobalSelector() {
  const f = new FileImpl(hash, new Paradigm(""), "", transforms(), new StdLib(new StubInputOutput()), false);
  const gs = f.getFirstSelectorAsDirectChild();
  f.addChildBefore(new MainRoutine(f), gs);
  f.addChildBefore(new ConcreteClass(f), gs);
  f.updateAllParseStatus();
  return f;
}

export function getTestFrame(fn: string): FileImpl {
  try {
    return eval(`${fn}()`);
  } catch (_e) {
    return new FileImpl(hash, new Paradigm(""), "", transforms(), new StdLib(new StubInputOutput()), false);
  }
}

export function oneConstant(): FileImpl {
  const file = new FileImpl(hash, new Paradigm(""), "", transforms(), new StdLib(new StubInputOutput()), false);
  const globSel = file.getFirstChild();
  const con = new ConstantGlobal(file);
  file.addChildBefore(con, globSel);
  con.name.setFieldToKnownValidText("phi");
  con.value.setFieldToKnownValidText("1.618");
  file.updateAllParseStatus();
  return file;
}

export function emptyMainOnly(prof = ""): FileImpl {
  const file = new FileImpl(hash, new Paradigm(prof), "", transforms(), new StdLib(new StubInputOutput()), false);
  const globSel = file.getFirstChild();
  const main = new MainRoutine(file);
  file.addChildBefore(main, globSel);
  file.updateAllParseStatus();
  return file;
}

export function emptyFunctionOnly(): FileImpl {
  const file = new FileImpl(hash, new Paradigm(""), "", transforms(), new StdLib(new StubInputOutput()), false);
  const globSel = file.getFirstChild();
  const fun = new GlobalFunction(file);
  file.addChildBefore(fun, globSel);
  file.updateAllParseStatus();
  return file;
}

export function twoConstants(): FileImpl {
  const file = new FileImpl(hash, new Paradigm(""), "", transforms(), new StdLib(new StubInputOutput()), false);
  const globSel = file.getFirstChild();
  const con1 = new ConstantGlobal(file);
  file.addChildBefore(con1, globSel);
  con1.name.setFieldToKnownValidText("phi");
  con1.value.setFieldToKnownValidText("1.618");
  const con2 = new ConstantGlobal(file);
  file.addChildAfter(con2, con1);
  con2.name.setFieldToKnownValidText("c");
  con2.value.setFieldToKnownValidText("299792458");
  file.updateAllParseStatus();
  return file;
}

export function classWithConstructor(): FileImpl {
  const file = new FileImpl(hash, new Paradigm(""), "", transforms(), new StdLib(new StubInputOutput()), false);
  const globSel = file.getFirstChild();
  const cls = new ConcreteClass(file);
  file.addChildBefore(cls, globSel); 
  file.updateAllParseStatus();
  return file;
}
