import { StdLib } from "../../../src/compiler/standard-library/std-lib";
import { CodeSourceFromString, FileImpl } from "../../../src/ide/frames/file-impl";
import { Paradigm } from "../../../src/ide/frames/paradigm";
import { StubInputOutput } from "../../../src/ide/stub-input-output";
import {
  assertDoesNotCompile,
  assertDoesNotParse,
  assertObjectCodeExecutes,
  assertObjectCodeIs,
  assertParses,
  assertStatusIsValid,
  testHash,
  testPythonHeader,
  transforms,
} from "../compiler-test-helpers";

suite("Python Conditional Expressions", () => {
  //response to #3694
  test("Pass_right_association", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  printNoLine(1 + 2 if False else 4) 
  printNoLine(" ")
  printNoLine(11 if True else 22 if False else 33)
# end main

main()
`;

    const objectCode = `let system; let _stdlib; let _tests = []; export function _inject(l,s) { system = l; _stdlib = s; }; export async function program() {
const global = new class {};
async function main() {
  await _stdlib.printNoLine((false ? 1 + 2 : 4));
  await _stdlib.printNoLine(" ");
  await _stdlib.printNoLine((true ? 11 : (false ? 22 : 33)));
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
    await assertObjectCodeExecutes(fileImpl, "4 11");
  });

  test("Pass_InFunction", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  printNoLine(grade(90)) 
  printNoLine(grade(70)) 
  printNoLine(grade(50)) 
  printNoLine(grade(30)) 
# end main

def grade(score: float) -> str: # function
  return "Distinction" if score > 80 else "Merit" if score > 60 else "Pass" if score > 40 else "Fail" 
# end function

main()
`;

    const objectCode = `let system; let _stdlib; let _tests = []; export function _inject(l,s) { system = l; _stdlib = s; }; export async function program() {
const global = new class {};
async function main() {
  await _stdlib.printNoLine((await global.grade(90)));
  await _stdlib.printNoLine((await global.grade(70)));
  await _stdlib.printNoLine((await global.grade(50)));
  await _stdlib.printNoLine((await global.grade(30)));
}

async function grade(score) {
  return (score > 80 ? "Distinction" : (score > 60 ? "Merit" : (score > 40 ? "Pass" : "Fail")));
}
global["grade"] = grade;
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
    await assertObjectCodeExecutes(fileImpl, "DistinctionMeritPassFail");
  });

  test("Pass_InVariableDeclaration", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  score = 70 # variable
  grade = "Distinction" if score > 80 else "Merit" if score > 60 else "Pass" if score > 40 else "Fail"  # variable
  printNoLine(grade) 
# end main

main()
`;

    const objectCode = `let system; let _stdlib; let _tests = []; export function _inject(l,s) { system = l; _stdlib = s; }; export async function program() {
const global = new class {};
async function main() {
  let score = 70;
  let grade = (score > 80 ? "Distinction" : (score > 60 ? "Merit" : (score > 40 ? "Pass" : "Fail")));
  await _stdlib.printNoLine(grade);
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
    await assertObjectCodeExecutes(fileImpl, "Merit");
  });

  test("Pass_InExpression", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  score = 70 # variable
  score = score + 1 if score == 70 else 2
  printNoLine(score) 
# end main

main()
`;

    const objectCode = `let system; let _stdlib; let _tests = []; export function _inject(l,s) { system = l; _stdlib = s; }; export async function program() {
const global = new class {};
async function main() {
  let score = 70;
  score = (score === 70 ? score + 1 : 2);
  await _stdlib.printNoLine(score);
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
    await assertObjectCodeExecutes(fileImpl, "71");
  });

  test("Pass_MostPreciseType1", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  score = 70.1 # variable
  score = 60.1 if True else 60
  printNoLine(score) 
# end main

main()
`;

    const objectCode = `let system; let _stdlib; let _tests = []; export function _inject(l,s) { system = l; _stdlib = s; }; export async function program() {
const global = new class {};
async function main() {
  let score = 70.1;
  score = (true ? 60.1 : 60);
  await _stdlib.printNoLine(score);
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
    await assertObjectCodeExecutes(fileImpl, "60.1");
  });

  test("Pass_MostPreciseType2", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  score = 70.1 # variable
  score = 60 if False else 60.1
  printNoLine(score) 
# end main

main()
`;

    const objectCode = `let system; let _stdlib; let _tests = []; export function _inject(l,s) { system = l; _stdlib = s; }; export async function program() {
const global = new class {};
async function main() {
  let score = 70.1;
  score = (false ? 60 : 60.1);
  await _stdlib.printNoLine(score);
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
    await assertObjectCodeExecutes(fileImpl, "60.1");
  });

  test("Pass_CommonSuperClass1", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  score = cast(Bar()) # variable
  score = Bar() if False else cast(Bar())
  printNoLine(score) 
# end main

class Foo(ABC): # abstract class


# end class

class Bar(Foo): # concrete class

  def __init__(self: Bar) -> None:

  # end constructor

  def toString(self: Bar) -> str:
    return "a Bar"
  # end function

# end class

def cast(bar: Foo) -> Foo: # function
  return bar
# end function

main()
`;

    const objectCode = `let system; let _stdlib; let _tests = []; export function _inject(l,s) { system = l; _stdlib = s; }; export async function program() {
const global = new class {};
async function main() {
  let score = (await global.cast(system.initialise(await new Bar()._initialise())));
  score = (false ? system.initialise(await new Bar()._initialise()) : (await global.cast(system.initialise(await new Bar()._initialise()))));
  await _stdlib.printNoLine(score);
}

class Foo {

}

class Bar extends Foo {

  async _initialise() {

    return this;
  }

  async toString() {
    return "a Bar";
  }

}

async function cast(bar) {
  return bar;
}
global["cast"] = cast;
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
    await assertObjectCodeExecutes(fileImpl, "a Bar");
  });

  test("Pass_CommonSuperClass2", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  score = cast(Bar()) # variable
  score = cast(Bar()) if False else Bar()
  printNoLine(score) 
# end main

class Foo(ABC): # abstract class


# end class

class Bar(Foo): # concrete class

  def __init__(self: Bar) -> None:

  # end constructor

  def toString(self: Bar) -> str:
    return "a Bar"
  # end function

# end class

def cast(bar: Foo) -> Foo: # function
  return bar
# end function

main()
`;

    const objectCode = `let system; let _stdlib; let _tests = []; export function _inject(l,s) { system = l; _stdlib = s; }; export async function program() {
const global = new class {};
async function main() {
  let score = (await global.cast(system.initialise(await new Bar()._initialise())));
  score = (false ? (await global.cast(system.initialise(await new Bar()._initialise()))) : system.initialise(await new Bar()._initialise()));
  await _stdlib.printNoLine(score);
}

class Foo {

}

class Bar extends Foo {

  async _initialise() {

    return this;
  }

  async toString() {
    return "a Bar";
  }

}

async function cast(bar) {
  return bar;
}
global["cast"] = cast;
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
    await assertObjectCodeExecutes(fileImpl, "a Bar");
  });

  test("Fail_EndIf", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  printNoLine(grade(90)) 
  printNoLine(grade(70)) 
  printNoLine(grade(50)) 
  printNoLine(grade(30)) 
# end main

def grade(score: int) -> : # function
  return 
# end function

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

  test("Fail_NotBooleanCondition", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  a = 2 if 5 else 7 # variable
  printNoLine(a) 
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
      "Condition of 'if' expression does not evaluate to a bool.ErrorMessages.html#compile_error",
    ]);
  });

  test("Fail_BranchesDifferentTypes", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  a = "five" if True else 7 # variable
  printNoLine(a) 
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
      "Cannot determine common type between int and str.ErrorMessages.html#TernaryCompileError",
    ]);
  });

  test("Fail_MostPreciseType1", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  a = 10 # variable
  a = 0.5 if True else 10
  printNoLine(a) 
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
      "Incompatible types. Expected: int, Provided: float.ErrorMessages.html#TypesCompileError",
    ]);
  });

  test("Fail_MostPreciseType2", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  a = 10 # variable
  a = 10 if True else 0.5
  printNoLine(a) 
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
      "Incompatible types. Expected: int, Provided: float.ErrorMessages.html#TypesCompileError",
    ]);
  });

  test("Fail_NoCommonSuperClass1", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  score = Bar() # variable
  score = Foo() if False else Bar()
  printNoLine(score) 
# end main

class Foo: # concrete class

  def __init__(self: Foo) -> None:

  # end constructor

  def toString(self: Foo) -> str:
    return "undefined"
  # end function

# end class

class Bar: # concrete class

  def __init__(self: Bar) -> None:

  # end constructor

  def toString(self: Bar) -> str:
    return "undefined"
  # end function

# end class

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
      "Cannot determine common type between Bar and Foo.ErrorMessages.html#TernaryCompileError",
      "Incompatible types. Expected: Bar, Provided: Foo.ErrorMessages.html#TypesCompileError",
    ]);
  });

  test("Fail_NoCommonSuperClass2", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  score = Bar() # variable
  score = Bar() if False else Foo()
  printNoLine(score) 
# end main

class Foo: # concrete class

  def __init__(self: Foo) -> None:

  # end constructor

  def toString(self: Foo) -> str:
    return "undefined"
  # end function

# end class

class Bar: # concrete class

  def __init__(self: Bar) -> None:

  # end constructor

  def toString(self: Bar) -> str:
    return "undefined"
  # end function

# end class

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
      "Cannot determine common type between Foo and Bar.ErrorMessages.html#TernaryCompileError",
    ]);
  });

  test("Fail_CannotAssignToBaseClass1", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  score = Bar() # variable
  score =  Bar() if False else cast(Bar())
  printNoLine(score) 
# end main

class Foo(ABC): # abstract class


# end class

class Bar(Foo): # concrete class

  def __init__(self: Bar) -> None:

  # end constructor

  def toString(self: Bar) -> str:
    return "undefined"
  # end function

# end class

def cast(bar: Foo) -> Foo: # function
  return bar
# end function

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
      "Incompatible types. Expected: Bar, Provided: Foo.ErrorMessages.html#TypesCompileError",
    ]);
  });

  test("Fail_CannotAssignToBaseClass2", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  score = Bar() # variable
  score = cast(Bar()) if False else Bar()
  printNoLine(score) 
# end main

class Foo(ABC): # abstract class


# end class

class Bar(Foo): # concrete class

  def __init__(self: Bar) -> None:

  # end constructor

  def toString(self: Bar) -> str:
    return "undefined"
  # end function

# end class

def cast(bar: Foo) -> Foo: # function
  return bar
# end function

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
      "Incompatible types. Expected: Bar, Provided: Foo.ErrorMessages.html#TypesCompileError",
    ]);
  });
});
