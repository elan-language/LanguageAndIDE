import { StdLib } from "../../../src/compiler/standard-library/std-lib";
import { CodeSourceFromString, FileImpl } from "../../../src/ide/frames/file-impl";
import { Paradigm } from "../../../src/ide/frames/paradigm";
import { StubInputOutput } from "../../../src/ide/stub-input-output";
import {
  assertDoesNotCompile,
  assertDoesNotParse,
  assertObjectCodeDoesNotExecute,
  assertObjectCodeExecutes,
  assertObjectCodeIs,
  assertParses,
  assertStatusIsValid,
  ignore_test,
  testHash,
  testPythonHeader,
  transforms,
} from "../compiler-test-helpers";

suite("Python Procedure Statement", () => {
  test("Pass_BasicOperationIncludingPrint", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  printNoLine(1) 
  foo() 
  printNoLine(3) 
# end main

def foo() -> None: # procedure
  printNoLine(2) 
# end procedure

main()
`;

    const objectCode = `let system; let _stdlib; let _tests = []; export function _inject(l,s) { system = l; _stdlib = s; }; export async function program() {
const global = new class {};
async function main() {
  await _stdlib.printNoLine(1);
  await foo();
  await _stdlib.printNoLine(3);
}

async function foo() {
  await _stdlib.printNoLine(2);
}
global["foo"] = foo;
return [main, _tests];}`;

    const fileImpl = new FileImpl(
      testHash,
      new Paradigm(""),
      "",
      transforms(),
      new StdLib(new StubInputOutput()),
      false,
      true,
    );
    await fileImpl.parseFrom(new CodeSourceFromString(code));

    assertParses(fileImpl);
    assertStatusIsValid(fileImpl);
    assertObjectCodeIs(fileImpl, objectCode);
    await assertObjectCodeExecutes(fileImpl, "123");
  });

  test("Pass_PassingInListsUsingShortFormTypeNames", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  a = [1, 2] # variable
  b = [3, 4] # variable
  foo(a, b) 
# end main

def foo(x: list[int], y: list[int]) -> None: # procedure
  printNoLine(x) 
  printNoLine(y) 
# end procedure

main()
`;

    const objectCode = `let system; let _stdlib; let _tests = []; export function _inject(l,s) { system = l; _stdlib = s; }; export async function program() {
const global = new class {};
async function main() {
  let a = system.list([1, 2]);
  let b = system.list([3, 4]);
  await foo(a, b);
}

async function foo(x, y) {
  await _stdlib.printNoLine(x);
  await _stdlib.printNoLine(y);
}
global["foo"] = foo;
return [main, _tests];}`;

    const fileImpl = new FileImpl(
      testHash,
      new Paradigm(""),
      "",
      transforms(),
      new StdLib(new StubInputOutput()),
      false,
      true,
    );
    await fileImpl.parseFrom(new CodeSourceFromString(code));

    assertParses(fileImpl);
    assertStatusIsValid(fileImpl);
    assertObjectCodeIs(fileImpl, objectCode);
    await assertObjectCodeExecutes(fileImpl, "[1, 2][3, 4]");
  });

  test("Pass_ExternalCall", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  sleep(0.001) 
  printNoLine(1) 
# end main

main()
`;

    const objectCode = `let system; let _stdlib; let _tests = []; export function _inject(l,s) { system = l; _stdlib = s; }; export async function program() {
const global = new class {};
async function main() {
  await _stdlib.sleep(0.001);
  await _stdlib.printNoLine(1);
}
return [main, _tests];}`;

    const fileImpl = new FileImpl(
      testHash,
      new Paradigm(""),
      "",
      transforms(),
      new StdLib(new StubInputOutput()),
      false,
      true,
    );
    await fileImpl.parseFrom(new CodeSourceFromString(code));

    assertParses(fileImpl);
    assertStatusIsValid(fileImpl);
    assertObjectCodeIs(fileImpl, objectCode);
    await assertObjectCodeExecutes(fileImpl, "1");
  });

  test("Pass_WithParamsPassingVariables", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  a = 2 # variable
  b = "hello" # variable
  foo(a, b) 
# end main

def foo(a: float, b: str) -> None: # procedure
  printNoLine(a) 
  printNoLine(b) 
# end procedure

main()
`;

    const objectCode = `let system; let _stdlib; let _tests = []; export function _inject(l,s) { system = l; _stdlib = s; }; export async function program() {
const global = new class {};
async function main() {
  let a = 2;
  let b = "hello";
  await foo(a, b);
}

async function foo(a, b) {
  await _stdlib.printNoLine(a);
  await _stdlib.printNoLine(b);
}
global["foo"] = foo;
return [main, _tests];}`;

    const fileImpl = new FileImpl(
      testHash,
      new Paradigm(""),
      "",
      transforms(),
      new StdLib(new StubInputOutput()),
      false,
      true,
    );
    await fileImpl.parseFrom(new CodeSourceFromString(code));

    assertParses(fileImpl);
    assertStatusIsValid(fileImpl);
    assertObjectCodeIs(fileImpl, objectCode);
    await assertObjectCodeExecutes(fileImpl, "2hello");
  });

  test("Pass_ReferenceTypesCanBeMutated", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  a = [2, 3] # variable
  changeFirst(a) 
  printNoLine(a) 
# end main

def changeFirst(a: list[int]) -> None: # procedure
  a[0] = 5
# end procedure

main()
`;

    const objectCode = `let system; let _stdlib; let _tests = []; export function _inject(l,s) { system = l; _stdlib = s; }; export async function program() {
const global = new class {};
async function main() {
  let a = system.list([2, 3]);
  await changeFirst(a);
  await _stdlib.printNoLine(a);
}

async function changeFirst(a) {
  system.safeSet(a, 5, [0]);
}
global["changeFirst"] = changeFirst;
return [main, _tests];}`;

    const fileImpl = new FileImpl(
      testHash,
      new Paradigm(""),
      "",
      transforms(),
      new StdLib(new StubInputOutput()),
      false,
      true,
    );
    await fileImpl.parseFrom(new CodeSourceFromString(code));

    assertParses(fileImpl);
    assertStatusIsValid(fileImpl);
    assertObjectCodeIs(fileImpl, objectCode);
    await assertObjectCodeExecutes(fileImpl, "[5, 3]");
  });

  test("Pass_WithParamsPassingLiteralsOrExpressions", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  a = 1 # variable
  foo(a + 1, "hello") 
# end main

def foo(a: int, b: str) -> None: # procedure
  printNoLine(a) 
  printNoLine(b) 
# end procedure

main()
`;

    const objectCode = `let system; let _stdlib; let _tests = []; export function _inject(l,s) { system = l; _stdlib = s; }; export async function program() {
const global = new class {};
async function main() {
  let a = 1;
  await foo(a + 1, "hello");
}

async function foo(a, b) {
  await _stdlib.printNoLine(a);
  await _stdlib.printNoLine(b);
}
global["foo"] = foo;
return [main, _tests];}`;

    const fileImpl = new FileImpl(
      testHash,
      new Paradigm(""),
      "",
      transforms(),
      new StdLib(new StubInputOutput()),
      false,
      true,
    );
    await fileImpl.parseFrom(new CodeSourceFromString(code));

    assertParses(fileImpl);
    assertStatusIsValid(fileImpl);
    assertObjectCodeIs(fileImpl, objectCode);
    await assertObjectCodeExecutes(fileImpl, "2hello");
  });

  test("Pass_NestedCalls", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  foo() 
  printNoLine(3) 
# end main

def foo() -> None: # procedure
  printNoLine(1) 
  bar() 
# end procedure

def bar() -> None: # procedure
  printNoLine(2) 
# end procedure

main()
`;

    const objectCode = `let system; let _stdlib; let _tests = []; export function _inject(l,s) { system = l; _stdlib = s; }; export async function program() {
const global = new class {};
async function main() {
  await foo();
  await _stdlib.printNoLine(3);
}

async function foo() {
  await _stdlib.printNoLine(1);
  await bar();
}
global["foo"] = foo;

async function bar() {
  await _stdlib.printNoLine(2);
}
global["bar"] = bar;
return [main, _tests];}`;

    const fileImpl = new FileImpl(
      testHash,
      new Paradigm(""),
      "",
      transforms(),
      new StdLib(new StubInputOutput()),
      false,
      true,
    );
    await fileImpl.parseFrom(new CodeSourceFromString(code));

    assertParses(fileImpl);
    assertStatusIsValid(fileImpl);
    assertObjectCodeIs(fileImpl, objectCode);
    await assertObjectCodeExecutes(fileImpl, "123");
  });

  test("Pass_RepeatedCallToProcedureWithLiteralArgument", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  square(3) 
  square(5) 
# end main

def square(x: int) -> None: # procedure
  printNoLine(x*x) 
# end procedure

main()
`;

    const objectCode = `let system; let _stdlib; let _tests = []; export function _inject(l,s) { system = l; _stdlib = s; }; export async function program() {
const global = new class {};
async function main() {
  await square(3);
  await square(5);
}

async function square(x) {
  await _stdlib.printNoLine(x * x);
}
global["square"] = square;
return [main, _tests];}`;

    const fileImpl = new FileImpl(
      testHash,
      new Paradigm(""),
      "",
      transforms(),
      new StdLib(new StubInputOutput()),
      false,
      true,
    );
    await fileImpl.parseFrom(new CodeSourceFromString(code));

    assertParses(fileImpl);
    assertStatusIsValid(fileImpl);
    assertObjectCodeIs(fileImpl, objectCode);
    await assertObjectCodeExecutes(fileImpl, "925");
  });

  test("Pass_Recursion", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  foo(3) 
# end main

def foo(a: int) -> None: # procedure
  if a > 0:
    printNoLine(a) 
    b = a - 1 # variable
    foo(b) 
  # end if
# end procedure

main()
`;

    const objectCode = `let system; let _stdlib; let _tests = []; export function _inject(l,s) { system = l; _stdlib = s; }; export async function program() {
const global = new class {};
async function main() {
  await foo(3);
}

async function foo(a) {
  if (a > 0) {
    await _stdlib.printNoLine(a);
    let b = a - 1;
    await foo(b);
  }
}
global["foo"] = foo;
return [main, _tests];}`;

    const fileImpl = new FileImpl(
      testHash,
      new Paradigm(""),
      "",
      transforms(),
      new StdLib(new StubInputOutput()),
      false,
      true,
    );
    await fileImpl.parseFrom(new CodeSourceFromString(code));

    assertParses(fileImpl);
    assertStatusIsValid(fileImpl);
    assertObjectCodeIs(fileImpl, objectCode);
    await assertObjectCodeExecutes(fileImpl, "321");
  });

  ignore_test("Pass_ProcedureMethodMayCallOtherClassProcedureViaProperty", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  f = Foo() # variable
  f.length() 
# end main

class Foo: # concrete class

  def __init__(self: Foo) -> None:
    self.p1 = Bar()
  # end constructor

  p1: Bar

  def length(self: Foo) -> None:
    p1 = self.p1 # variable
    p1.length(2) 
  # end procedure

  def toString(self: Foo) -> str:
    return ""
  # end function

# end class

class Bar: # concrete class

  def __init__(self: Bar) -> None:
    self.p1 = 5
  # end constructor

  p1: float = 0

  def length(self: Bar, plus: float) -> None:
    printNoLine(self.p1 + plus) 
  # end procedure

  def toString(self: Bar) -> str:
    return ""
  # end function

# end class

main()
`;

    const objectCode = `let system; let _stdlib; let _tests = []; export function _inject(l,s) { system = l; _stdlib = s; }; export async function program() {
const global = new class {};
async function main() {
  let f = system.initialise(await new Foo()._initialise());
  await f.length();
}

class Foo {

  async _initialise() {
    this.p1 = system.initialise(await new Bar()._initialise());
    return this;
  }

  p1;

  async length() {
    let p1 = this.p1;
    await p1.length(2);
  }

  async toString() {
    return "";
  }

}

class Bar {

  async _initialise() {
    this.p1 = 5;
    return this;
  }

  p1 = 0;

  async length(plus) {
    await _stdlib.printNoLine(this.p1 + plus);
  }

  async toString() {
    return "";
  }

}
return [main, _tests];}`;

    const fileImpl = new FileImpl(
      testHash,
      new Paradigm(""),
      "",
      transforms(),
      new StdLib(new StubInputOutput()),
      false,
      true,
    );
    await fileImpl.parseFrom(new CodeSourceFromString(code));

    assertParses(fileImpl);
    assertStatusIsValid(fileImpl);
    assertObjectCodeIs(fileImpl, objectCode);
    await assertObjectCodeExecutes(fileImpl, "7");
  });

  test("Fail_CallingUndeclaredProc", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  bar() 
# end main

main()
`;

    const fileImpl = new FileImpl(
      testHash,
      new Paradigm(""),
      "",
      transforms(),
      new StdLib(new StubInputOutput()),
      false,
      true,
    );
    await fileImpl.parseFrom(new CodeSourceFromString(code));

    assertParses(fileImpl);
    assertDoesNotCompile(fileImpl, ["'bar' is not defined.ErrorMessages.html#compile_error"]);
  });

  test("Fail_TypeSpecifiedBeforeParamName", async () => {
    const code = `${testPythonHeader}

def foo(int a) -> None: # procedure

# end procedure

main()
`;

    const fileImpl = new FileImpl(
      testHash,
      new Paradigm(""),
      "",
      transforms(),
      new StdLib(new StubInputOutput()),
      false,
      true,
    );
    await fileImpl.parseFrom(new CodeSourceFromString(code));
    assertDoesNotParse(fileImpl);
  });

  test("Fail_CannotCallMain", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  printNoLine(1) 
  foo() 
  printNoLine(3) 
# end main

def foo() -> None: # procedure
  main() 
# end procedure

main()
`;

    const fileImpl = new FileImpl(
      testHash,
      new Paradigm(""),
      "",
      transforms(),
      new StdLib(new StubInputOutput()),
      false,
      true,
    );
    await fileImpl.parseFrom(new CodeSourceFromString(code));

    assertDoesNotParse(fileImpl);
  });

  test("Fail_PassingUnnecessaryParameter", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  printNoLine(1) 
  foo(3) 
  printNoLine(3) 
# end main

def foo() -> None: # procedure
  printNoLine(2) 
# end procedure

main()
`;

    const fileImpl = new FileImpl(
      testHash,
      new Paradigm(""),
      "",
      transforms(),
      new StdLib(new StubInputOutput()),
      false,
      true,
    );
    await fileImpl.parseFrom(new CodeSourceFromString(code));

    assertParses(fileImpl);
    assertDoesNotCompile(fileImpl, [
      "Too many argument(s). Expected: none.ErrorMessages.html#compile_error",
    ]);
  });

  test("Fail_PassingTooFewParams", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  a = 1 # variable
  foo(a + 1) 
# end main

def foo(a: int, b: str) -> None: # procedure
  printNoLine(a) 
  printNoLine(b) 
# end procedure

main()
`;

    const fileImpl = new FileImpl(
      testHash,
      new Paradigm(""),
      "",
      transforms(),
      new StdLib(new StubInputOutput()),
      false,
      true,
    );
    await fileImpl.parseFrom(new CodeSourceFromString(code));

    assertParses(fileImpl);
    assertDoesNotCompile(fileImpl, [
      "Missing argument(s). Expected: a (int), b (str).ErrorMessages.html#compile_error",
    ]);
  });

  test("Fail_ExtensionParameterCount", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  a = [1] # variable
  a.append() 
  a.append(1, 2) 
# end main

main()
`;

    const fileImpl = new FileImpl(
      testHash,
      new Paradigm(""),
      "",
      transforms(),
      new StdLib(new StubInputOutput()),
      false,
      true,
    );
    await fileImpl.parseFrom(new CodeSourceFromString(code));

    assertParses(fileImpl);
    assertDoesNotCompile(fileImpl, [
      "Missing argument(s). Expected: value (int).ErrorMessages.html#compile_error",
      "Too many argument(s). Expected: value (int).ErrorMessages.html#compile_error",
    ]);
  });

  test("Fail_PassingWrongType", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  foo(1, 2) 
# end main

def foo(a: int, b: str) -> None: # procedure
  printNoLine(a) 
  printNoLine(b) 
# end procedure

main()
`;

    const fileImpl = new FileImpl(
      testHash,
      new Paradigm(""),
      "",
      transforms(),
      new StdLib(new StubInputOutput()),
      false,
      true,
    );
    await fileImpl.parseFrom(new CodeSourceFromString(code));

    assertParses(fileImpl);
    assertDoesNotCompile(fileImpl, [
      "Argument types. Expected: a (int), b (str), Provided: int, int.ErrorMessages.html#compile_error",
    ]);
  });

  test("Fail_UnterminatedRecursion", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  foo(3) 
# end main

def foo(a: int) -> None: # procedure
  foo(a) 
# end procedure

main()
`;

    const fileImpl = new FileImpl(
      testHash,
      new Paradigm(""),
      "",
      transforms(),
      new StdLib(new StubInputOutput()),
      false,
      true,
    );
    await fileImpl.parseFrom(new CodeSourceFromString(code));

    assertParses(fileImpl);
    assertStatusIsValid(fileImpl);
    await assertObjectCodeDoesNotExecute(fileImpl, "Maximum call stack size exceeded");
  });

  test("Fail_CannotCallPrintAsAProcedure", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  printNoLine(""Hello World!"") 
# end main

main()
`;

    const fileImpl = new FileImpl(
      testHash,
      new Paradigm(""),
      "",
      transforms(),
      new StdLib(new StubInputOutput()),
      false,
      true,
    );
    await fileImpl.parseFrom(new CodeSourceFromString(code));

    assertDoesNotParse(fileImpl);
  });

  test("Fail_ParameterCount", async () => {
    const code = `${testPythonHeader}

def f(p: float) -> None: # procedure

# end procedure

def main() -> None:
  f(1, 2) 
  f() 
# end main

main()
`;

    const fileImpl = new FileImpl(
      testHash,
      new Paradigm(""),
      "",
      transforms(),
      new StdLib(new StubInputOutput()),
      false,
      true,
    );
    await fileImpl.parseFrom(new CodeSourceFromString(code));

    assertParses(fileImpl);
    assertDoesNotCompile(fileImpl, [
      "Too many argument(s). Expected: p (float).ErrorMessages.html#compile_error",
      "Missing argument(s). Expected: p (float).ErrorMessages.html#compile_error",
    ]);
  });

  test("Fail_ParameterType", async () => {
    const code = `${testPythonHeader}

def f(p: int) -> None: # procedure

# end procedure

def main() -> None:
  f(True) 
  f(1.0) 
# end main

main()
`;

    const fileImpl = new FileImpl(
      testHash,
      new Paradigm(""),
      "",
      transforms(),
      new StdLib(new StubInputOutput()),
      false,
      true,
    );
    await fileImpl.parseFrom(new CodeSourceFromString(code));

    assertParses(fileImpl);
    assertDoesNotCompile(fileImpl, [
      "Argument types. Expected: p (int), Provided: bool.ErrorMessages.html#compile_error",
      "Argument types. Expected: p (int), Provided: float.ErrorMessages.html#compile_error",
    ]);
  });

  test("Fail_ReferenceTypeParamMayNotBeReassigned", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  a = [2, 3] # variable
  changeAll(a) 
  printNoLine(a) 
# end main

def changeAll(a: list[int]) -> None: # procedure
  a = [1, 2, 3]
# end procedure

main()
`;

    const fileImpl = new FileImpl(
      testHash,
      new Paradigm(""),
      "",
      transforms(),
      new StdLib(new StubInputOutput()),
      false,
      true,
    );
    await fileImpl.parseFrom(new CodeSourceFromString(code));

    assertParses(fileImpl);
    assertStatusIsValid(fileImpl);
    assertDoesNotCompile(fileImpl, [
      "May not reassign the parameter 'a'.ErrorMessages.html#compile_error",
    ]);
  });

  test("Fai_ListParamMayNotBeReassigned", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  a = [2, 3] # variable
  changeAll(a) 
  printNoLine(a) 
# end main

def changeAll(a: list[int]) -> None: # procedure
  a = [1, 2, 3]
# end procedure

main()
`;

    const fileImpl = new FileImpl(
      testHash,
      new Paradigm(""),
      "",
      transforms(),
      new StdLib(new StubInputOutput()),
      false,
      true,
    );
    await fileImpl.parseFrom(new CodeSourceFromString(code));

    assertParses(fileImpl);
    assertStatusIsValid(fileImpl);
    assertDoesNotCompile(fileImpl, [
      "May not reassign the parameter 'a'.ErrorMessages.html#compile_error",
    ]);
  });

  test("Fail_ValueTypeParamMayNotBeReassigned", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  a = 4 # variable
  changeValue(a) 
  printNoLine(a) 
# end main

def changeValue(a: int) -> None: # procedure
  a = 3
# end procedure

main()
`;

    const fileImpl = new FileImpl(
      testHash,
      new Paradigm(""),
      "",
      transforms(),
      new StdLib(new StubInputOutput()),
      false,
      true,
    );
    await fileImpl.parseFrom(new CodeSourceFromString(code));

    assertParses(fileImpl);
    assertStatusIsValid(fileImpl);
    assertDoesNotCompile(fileImpl, [
      "May not reassign the parameter 'a'.ErrorMessages.html#compile_error",
    ]);
  });

  test("Fail_ParameterUnknownType", async () => {
    const code = `${testPythonHeader}

def main() -> None:

# end main

def changeValue(a: Bar) -> None: # procedure

# end procedure

main()
`;

    const fileImpl = new FileImpl(
      testHash,
      new Paradigm(""),
      "",
      transforms(),
      new StdLib(new StubInputOutput()),
      false,
      true,
    );
    await fileImpl.parseFrom(new CodeSourceFromString(code));

    assertParses(fileImpl);
    assertStatusIsValid(fileImpl);
    assertDoesNotCompile(fileImpl, ["'Bar' is not defined.ErrorMessages.html#compile_error"]);
  });

  test("Fail_UseOfKeywordAsName", async () => {
    const code = `${testPythonHeader}

def main() -> None:

# end main

def if() -> None: # procedure

# end procedure

main()
`;

    const fileImpl = new FileImpl(
      testHash,
      new Paradigm(""),
      "",
      transforms(),
      new StdLib(new StubInputOutput()),
      false,
      true,
    );
    await fileImpl.parseFrom(new CodeSourceFromString(code));
    assertDoesNotParse(fileImpl);
  });

  test("Fail_UseOfReservedwordAsName", async () => {
    const code = `${testPythonHeader}

def main() -> None:

# end main

def if(a: int) -> None: # procedure

# end procedure

main()
`;

    const fileImpl = new FileImpl(
      testHash,
      new Paradigm(""),
      "",
      transforms(),
      new StdLib(new StubInputOutput()),
      false,
      true,
    );
    await fileImpl.parseFrom(new CodeSourceFromString(code));
    assertDoesNotParse(fileImpl);
  });

  test("Fail_UseOfLangTypeAsName", async () => {
    const code = `${testPythonHeader}

def main() -> None:

# end main

def list(a: int) -> None: # procedure

# end procedure

main()
`;

    const fileImpl = new FileImpl(
      testHash,
      new Paradigm(""),
      "",
      transforms(),
      new StdLib(new StubInputOutput()),
      false,
      true,
    );
    await fileImpl.parseFrom(new CodeSourceFromString(code));
    assertDoesNotParse(fileImpl);
  });

  test("Fail_UseOfKeywordAsParamName", async () => {
    const code = `${testPythonHeader}

def main() -> None:

# end main

def fun(if as int) -> None: # procedure

# end procedure

main()
`;

    const fileImpl = new FileImpl(
      testHash,
      new Paradigm(""),
      "",
      transforms(),
      new StdLib(new StubInputOutput()),
      false,
      true,
    );
    await fileImpl.parseFrom(new CodeSourceFromString(code));

    assertDoesNotParse(fileImpl);
  });

  test("Fail_UseOfReservedwordAsParamName", async () => {
    const code = `${testPythonHeader}

def main() -> None:

# end main

def fun(while: int) -> None: # procedure

# end procedure

main()
`;

    const fileImpl = new FileImpl(
      testHash,
      new Paradigm(""),
      "",
      transforms(),
      new StdLib(new StubInputOutput()),
      false,
      true,
    );
    await fileImpl.parseFrom(new CodeSourceFromString(code));
    assertDoesNotParse(fileImpl);
  });

  test("Fail_NotUniqueName", async () => {
    const code = `${testPythonHeader}

def foo() -> None: # procedure

# end procedure

def foo() -> None: # procedure

# end procedure

main()
`;

    const fileImpl = new FileImpl(
      testHash,
      new Paradigm(""),
      "",
      transforms(),
      new StdLib(new StubInputOutput()),
      false,
      true,
    );
    await fileImpl.parseFrom(new CodeSourceFromString(code));

    assertParses(fileImpl);
    assertStatusIsValid(fileImpl);
    assertDoesNotCompile(fileImpl, [
      "Name 'foo' not unique in scope.ErrorMessages.html#compile_error",
    ]);
  });

  test("Fail_NotUniqueParameterName", async () => {
    const code = `${testPythonHeader}

def foo(a: int, b: str, a: int) -> None: # procedure

# end procedure
`;

    const fileImpl = new FileImpl(
      testHash,
      new Paradigm(""),
      "",
      transforms(),
      new StdLib(new StubInputOutput()),
      false,
      true,
    );
    await fileImpl.parseFrom(new CodeSourceFromString(code));

    assertParses(fileImpl);
    assertStatusIsValid(fileImpl);
    assertDoesNotCompile(fileImpl, [
      "Name 'a' not unique in scope.ErrorMessages.html#compile_error",
    ]);
  });

  // triage: dependent upon sorting out value/reference equality
  ignore_test("Fail_OperatorsAndProcedures", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  a = p2.equals(p2) # variable
  b = p1 + p2 # variable
  c = -p1 # variable
# end main

def p1() -> None: # procedure

# end procedure

def p2() -> None: # procedure

# end procedure

main()
`;

    const fileImpl = new FileImpl(
      testHash,
      new Paradigm(""),
      "",
      transforms(),
      new StdLib(new StubInputOutput()),
      false,
      true,
    );
    await fileImpl.parseFrom(new CodeSourceFromString(code));

    assertParses(fileImpl);
    assertDoesNotCompile(fileImpl, [
      "Cannot do equality operations on Procedures or Functions.LangRef.html#CannotCompareProcFunc",
      "Incompatible types. Expected: float or int, Provided: Procedure ().ErrorMessages.html#TypesCompileError",
      "Incompatible types. Expected: float or int, Provided: Procedure ().ErrorMessages.html#TypesCompileError",
    ]);
  });

  test("Fail_ProcedureInExpression", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  a = [1, 2] # variable
  a = a.append(3)
# end main

main()
`;

    const fileImpl = new FileImpl(
      testHash,
      new Paradigm(""),
      "",
      transforms(),
      new StdLib(new StubInputOutput()),
      false,
      true,
    );
    await fileImpl.parseFrom(new CodeSourceFromString(code));

    assertParses(fileImpl);
    assertDoesNotCompile(fileImpl, [
      "Cannot call procedure 'append' within an expression.ErrorMessages.html#compile_error",
      "Incompatible types. Expected: list[int], Provided: Procedure (int).ErrorMessages.html#TypesCompileError",
    ]);
  });

  test("Fail_IncorrectScope", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  f = Foo() # variable
  f.bar() 
# end main

class Foo: # concrete class

  def __init__(self: Foo) -> None:

  # end constructor

  def toString(self: Foo) -> str:
    return "undefined"
  # end function

# end class

def bar() -> None: # procedure

# end procedure

main()
`;

    const fileImpl = new FileImpl(
      testHash,
      new Paradigm(""),
      "",
      transforms(),
      new StdLib(new StubInputOutput()),
      false,
      true,
    );
    await fileImpl.parseFrom(new CodeSourceFromString(code));

    assertParses(fileImpl);
    assertDoesNotCompile(fileImpl, [
      "'bar' is not defined for type 'Foo'.ErrorMessages.html#compile_error",
    ]);
  });

  test("Fail_noMatchingExtension2", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  s = "hello" # variable
  s.reverse() 
# end main

main()
`;

    const fileImpl = new FileImpl(
      testHash,
      new Paradigm(""),
      "",
      transforms(),
      new StdLib(new StubInputOutput()),
      false,
      true,
    );
    await fileImpl.parseFrom(new CodeSourceFromString(code));

    assertParses(fileImpl);
    assertStatusIsValid(fileImpl);
    assertDoesNotCompile(fileImpl, [
      "'reverse' is not defined for type 'str'.ErrorMessages.html#compile_error",
    ]);
  });

  test("Fail_onUndefined", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  s.reverse() 
# end main

main()
`;

    const fileImpl = new FileImpl(
      testHash,
      new Paradigm(""),
      "",
      transforms(),
      new StdLib(new StubInputOutput()),
      false,
      true,
    );
    await fileImpl.parseFrom(new CodeSourceFromString(code));

    assertParses(fileImpl);
    assertStatusIsValid(fileImpl);
    assertDoesNotCompile(fileImpl, ["'s' is not defined.ErrorMessages.html#compile_error"]);
  });

  test("Fail_ParameterNameClash1", async () => {
    const code = `${testPythonHeader}

def foo(foo: int) -> None: # procedure

# end procedure

main()
`;

    const fileImpl = new FileImpl(
      testHash,
      new Paradigm(""),
      "",
      transforms(),
      new StdLib(new StubInputOutput()),
      false,
      true,
    );
    await fileImpl.parseFrom(new CodeSourceFromString(code));

    assertParses(fileImpl);
    assertStatusIsValid(fileImpl);
    assertDoesNotCompile(fileImpl, [
      "Parameter 'foo' may not have the same name as the method in which it is defined.ErrorMessages.html#compile_error",
    ]);
  });

  test("Fail_ParameterNameClash2", async () => {
    const code = `${testPythonHeader}

def foo(a: int, foo: int) -> None: # procedure

# end procedure
`;

    const fileImpl = new FileImpl(
      testHash,
      new Paradigm(""),
      "",
      transforms(),
      new StdLib(new StubInputOutput()),
      false,
      true,
    );
    await fileImpl.parseFrom(new CodeSourceFromString(code));

    assertParses(fileImpl);
    assertStatusIsValid(fileImpl);
    assertDoesNotCompile(fileImpl, [
      "Parameter 'foo' may not have the same name as the method in which it is defined.ErrorMessages.html#compile_error",
    ]);
  });
});
