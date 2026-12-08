import { StdLib } from "../../../src/compiler/standard-library/std-lib";
import { CodeSourceFromString, FileImpl } from "../../../src/ide/frames/file-impl";
import { Paradigm } from "../../../src/ide/frames/paradigm";
import { StubInputOutput } from "../../../src/ide/stub-input-output";
import {
  assertDoesNotCompile,
  assertObjectCodeExecutes,
  assertObjectCodeIs,
  assertParses,
  assertStatusIsValid,
  ignore_test,
  testHash,
  testPythonHeader,
  transforms,
} from "../compiler-test-helpers";

suite("Python Equality", () => {
  test("Pass_DifferentInstancesWithSameValuesAreValueEqual", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  x = Foo(7, "Apple") # variable definition
  y = Foo(7, "Orange") # variable definition
  z = Foo(7, "Orange") # variable definition
  printNoLine(x.equals(x)) 
  printNoLine(x.equals(y)) 
  printNoLine(y.equals(z)) 
# end main

class Foo: # concrete class

  def __init__(self: Foo, p1: float, p2: str) -> None:
    self.p1 = p1 # assignment
    self.p2 = p2 # assignment
  # end constructor

  p1: float = 0

  p2: str = ""

  def setP1(self: Foo, v: float) -> None:
    self.p1 = v # assignment
  # end procedure

  def toString(self: Foo) -> str:
    return self.p1.toString() + self.p2
  # end function

# end class

main()
`;

    const objectCode = `let system; let _stdlib; let _tests = []; export function _inject(l,s) { system = l; _stdlib = s; }; export async function program() {
const global = new class {};
async function main() {
  let x = system.initialise(await new Foo()._initialise(7, "Apple"));
  let y = system.initialise(await new Foo()._initialise(7, "Orange"));
  let z = system.initialise(await new Foo()._initialise(7, "Orange"));
  await _stdlib.printNoLine(_stdlib.equals(x, x));
  await _stdlib.printNoLine(_stdlib.equals(x, y));
  await _stdlib.printNoLine(_stdlib.equals(y, z));
}

class Foo {

  async _initialise(p1, p2) {
    this.p1 = p1;
    this.p2 = p2;
    return this;
  }

  p1 = 0;

  p2 = "";

  async setP1(v) {
    this.p1 = v;
  }

  async toString() {
    return (await _stdlib.toString(this.p1)) + this.p2;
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
    await assertObjectCodeExecutes(fileImpl, "truefalsetrue");
  });

  test("Pass_ActuallyTheSameReference", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  x = Foo(7, "Apple") # variable definition
  y = x # variable definition
  y.setP1(3) 
  z = Foo(8, "Orange") # variable definition
  printNoLine(x.equals(x)) 
  printNoLine(x.equals(y)) 
  printNoLine(x.equals(z)) 
# end main

class Foo: # concrete class

  def __init__(self: Foo, p1: int, p2: str) -> None:
    self.p1 = p1 # assignment
    self.p2 = p2 # assignment
  # end constructor

  p1:int = 0

  p2: str = ""

  def setP1(self: Foo, v: int) -> None:
    self.p1 = v # assignment
  # end procedure

  def toString(self: Foo) -> str:
    return self.p1.toString() + self.p2
  # end function

# end class

main()
`;

    const objectCode = `let system; let _stdlib; let _tests = []; export function _inject(l,s) { system = l; _stdlib = s; }; export async function program() {
const global = new class {};
async function main() {
  let x = system.initialise(await new Foo()._initialise(7, "Apple"));
  let y = x;
  await y.setP1(3);
  let z = system.initialise(await new Foo()._initialise(8, "Orange"));
  await _stdlib.printNoLine(_stdlib.equals(x, x));
  await _stdlib.printNoLine(_stdlib.equals(x, y));
  await _stdlib.printNoLine(_stdlib.equals(x, z));
}

class Foo {

  async _initialise(p1, p2) {
    this.p1 = p1;
    this.p2 = p2;
    return this;
  }

  p1 = 0;

  p2 = "";

  async setP1(v) {
    this.p1 = v;
  }

  async toString() {
    return (await _stdlib.toString(this.p1)) + this.p2;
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
    await assertObjectCodeExecutes(fileImpl, "truetruefalse");
  });

  ignore_test("Fail_CompareLambdas", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  x = Foo() # variable definition
  printNoLine((x.p1).equals(x.p1)) 
# end main

class Foo: # concrete class

  def __init__(self: Foo) -> None:

  # end constructor

  def toString(self: Foo) -> str:
    return ""
  # end function

  p1: Callable[[int]int]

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
    assertDoesNotCompile(fileImpl, [
      "Library or class function 'p1' cannot be used without bracketsErrorMessages.html#NotGlobalFunctionRefCompileError",
      "Library or class function 'p1' cannot be used without bracketsErrorMessages.html#NotGlobalFunctionRefCompileError",
      "Library or class function 'p1' cannot be used without bracketsErrorMessages.html#NotGlobalFunctionRefCompileError",
    ]);
  });

  test("Pass_ListValueEquality1", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  f1 = Foo(1) # variable definition
  f2 = Foo(2) # variable definition
  l1 = [f1, f2] # variable definition
  l2 = [f1, f2] # variable definition
  printNoLine(l1.equals(l2)) 
  l3 = [f2, f1] # variable definition
  printNoLine(l1.equals(l3)) 
  l4 = [Foo(1), Foo(2)] # variable definition
  printNoLine(l4.equals(l1)) 
  l4[0].setP(3) 
  printNoLine(l4.equals(l1)) 
# end main

class Foo: # concrete class

  def __init__(self: Foo, p: int) -> None:
    self.p = p # assignment
  # end constructor

  def toString(self: Foo) -> str:
    return ""
  # end function

  p:int = 0

  def setP(self: Foo, value: int) -> None:
    self.p = value # assignment
  # end procedure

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

    const objectCode = `let system; let _stdlib; let _tests = []; export function _inject(l,s) { system = l; _stdlib = s; }; export async function program() {
const global = new class {};
async function main() {
  let f1 = system.initialise(await new Foo()._initialise(1));
  let f2 = system.initialise(await new Foo()._initialise(2));
  let l1 = system.list([f1, f2]);
  let l2 = system.list([f1, f2]);
  await _stdlib.printNoLine(_stdlib.equals(l1, l2));
  let l3 = system.list([f2, f1]);
  await _stdlib.printNoLine(_stdlib.equals(l1, l3));
  let l4 = system.list([system.initialise(await new Foo()._initialise(1)), system.initialise(await new Foo()._initialise(2))]);
  await _stdlib.printNoLine(_stdlib.equals(l4, l1));
  await system.safeIndex(l4, 0).setP(3);
  await _stdlib.printNoLine(_stdlib.equals(l4, l1));
}

class Foo {

  async _initialise(p) {
    this.p = p;
    return this;
  }

  async toString() {
    return "";
  }

  p = 0;

  async setP(value) {
    this.p = value;
  }

}
return [main, _tests];}`;

    assertParses(fileImpl);
    assertStatusIsValid(fileImpl);
    assertObjectCodeIs(fileImpl, objectCode);
    await assertObjectCodeExecutes(fileImpl, "truefalsetruefalse");
  });

  test("Pass_ListValueEquality2", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  f1 = Foo(1) # variable definition
  f2 = Foo(2) # variable definition
  l1 = [f1, f2] # variable definition
  l2 = [f1, f2] # variable definition
  printNoLine(l1.equals(l2)) 
  l3 = [f2, f1] # variable definition
  printNoLine(l1.equals(l3)) 
  l4 = [Foo(1), Foo(2)] # variable definition
  printNoLine(l4.equals(l1)) 
# end main

class Foo: # concrete class

  def __init__(self: Foo, p: int) -> None:
    self.p = p # assignment
  # end constructor

  p:int = 0

  def toString(self: Foo) -> str:
    return ""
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

    const objectCode = `let system; let _stdlib; let _tests = []; export function _inject(l,s) { system = l; _stdlib = s; }; export async function program() {
const global = new class {};
async function main() {
  let f1 = system.initialise(await new Foo()._initialise(1));
  let f2 = system.initialise(await new Foo()._initialise(2));
  let l1 = system.list([f1, f2]);
  let l2 = system.list([f1, f2]);
  await _stdlib.printNoLine(_stdlib.equals(l1, l2));
  let l3 = system.list([f2, f1]);
  await _stdlib.printNoLine(_stdlib.equals(l1, l3));
  let l4 = system.list([system.initialise(await new Foo()._initialise(1)), system.initialise(await new Foo()._initialise(2))]);
  await _stdlib.printNoLine(_stdlib.equals(l4, l1));
}

class Foo {

  async _initialise(p) {
    this.p = p;
    return this;
  }

  p = 0;

  async toString() {
    return "";
  }

}
return [main, _tests];}`;

    assertParses(fileImpl);
    assertStatusIsValid(fileImpl);
    assertObjectCodeIs(fileImpl, objectCode);
    await assertObjectCodeExecutes(fileImpl, "truefalsetrue");
  });

  test("Pass_ValueEqualityString", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  s1 = "str" # variable definition
  s2 = "str2" # variable definition
  s3 = "str" # variable definition
  printNoLine(s1 == s2)
  printNoLine(s1 == s1)
  printNoLine(s1 == s3)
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

    const objectCode = `let system; let _stdlib; let _tests = []; export function _inject(l,s) { system = l; _stdlib = s; }; export async function program() {
const global = new class {};
async function main() {
  let s1 = "str";
  let s2 = "str2";
  let s3 = "str";
  await _stdlib.printNoLine(s1 === s2);
  await _stdlib.printNoLine(s1 === s1);
  await _stdlib.printNoLine(s1 === s3);
}
return [main, _tests];}`;

    assertParses(fileImpl);
    assertStatusIsValid(fileImpl);
    assertObjectCodeIs(fileImpl, objectCode);
    await assertObjectCodeExecutes(fileImpl, "falsetruetrue");
  });

  test("Pass_ValueEqualityList", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  l1 = [1, 2, 3] # variable definition
  l2 = [4, 5] # variable definition
  l3 = [1, 2, 3] # variable definition
  printNoLine(l1 == l2)
  printNoLine(l1 == l1)
  printNoLine(l1 == l3)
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

    const objectCode = `let system; let _stdlib; let _tests = []; export function _inject(l,s) { system = l; _stdlib = s; }; export async function program() {
const global = new class {};
async function main() {
  let l1 = system.list([1, 2, 3]);
  let l2 = system.list([4, 5]);
  let l3 = system.list([1, 2, 3]);
  await _stdlib.printNoLine(system.objectEquals(l1, l2));
  await _stdlib.printNoLine(system.objectEquals(l1, l1));
  await _stdlib.printNoLine(system.objectEquals(l1, l3));
}
return [main, _tests];}`;

    assertParses(fileImpl);
    assertStatusIsValid(fileImpl);
    assertObjectCodeIs(fileImpl, objectCode);
    await assertObjectCodeExecutes(fileImpl, "falsetruetrue");
  });

  test("Pass_ValueEqualityDictionary", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  d1 = {"a":1, "b":2, "c":3} # variable definition
  d2 = {"a":4, "b":5} # variable definition
  d3 = {"a":1, "b":2, "c":3} # variable definition
  printNoLine(d1 == d2)
  printNoLine(d1 == d1)
  printNoLine(d1 == d3)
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

    const objectCode = `let system; let _stdlib; let _tests = []; export function _inject(l,s) { system = l; _stdlib = s; }; export async function program() {
const global = new class {};
async function main() {
  let d1 = system.dictionary([["a", 1], ["b", 2], ["c", 3]]);
  let d2 = system.dictionary([["a", 4], ["b", 5]]);
  let d3 = system.dictionary([["a", 1], ["b", 2], ["c", 3]]);
  await _stdlib.printNoLine(system.objectEquals(d1, d2));
  await _stdlib.printNoLine(system.objectEquals(d1, d1));
  await _stdlib.printNoLine(system.objectEquals(d1, d3));
}
return [main, _tests];}`;

    assertParses(fileImpl);
    assertStatusIsValid(fileImpl);
    assertObjectCodeIs(fileImpl, objectCode);
    await assertObjectCodeExecutes(fileImpl, "falsetruetrue");
  });

  test("Pass_ValueInEqualityString", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  s1 = "str" # variable definition
  s2 = "str2" # variable definition
  s3 = "str" # variable definition
  printNoLine(s1 != s2)
  printNoLine(s1 != s1)
  printNoLine(s1 != s3)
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

    const objectCode = `let system; let _stdlib; let _tests = []; export function _inject(l,s) { system = l; _stdlib = s; }; export async function program() {
const global = new class {};
async function main() {
  let s1 = "str";
  let s2 = "str2";
  let s3 = "str";
  await _stdlib.printNoLine(s1 !== s2);
  await _stdlib.printNoLine(s1 !== s1);
  await _stdlib.printNoLine(s1 !== s3);
}
return [main, _tests];}`;

    assertParses(fileImpl);
    assertStatusIsValid(fileImpl);
    assertObjectCodeIs(fileImpl, objectCode);
    await assertObjectCodeExecutes(fileImpl, "truefalsefalse");
  });

  test("Pass_ValueInEqualityList", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  l1 = [1, 2, 3] # variable definition
  l2 = [4, 5] # variable definition
  l3 = [1, 2, 3] # variable definition
  printNoLine(l1 != l2)
  printNoLine(l1 != l1)
  printNoLine(l1 != l3)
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

    const objectCode = `let system; let _stdlib; let _tests = []; export function _inject(l,s) { system = l; _stdlib = s; }; export async function program() {
const global = new class {};
async function main() {
  let l1 = system.list([1, 2, 3]);
  let l2 = system.list([4, 5]);
  let l3 = system.list([1, 2, 3]);
  await _stdlib.printNoLine(!system.objectEquals(l1, l2));
  await _stdlib.printNoLine(!system.objectEquals(l1, l1));
  await _stdlib.printNoLine(!system.objectEquals(l1, l3));
}
return [main, _tests];}`;

    assertParses(fileImpl);
    assertStatusIsValid(fileImpl);
    assertObjectCodeIs(fileImpl, objectCode);
    await assertObjectCodeExecutes(fileImpl, "truefalsefalse");
  });

  test("Pass_ValueInEqualityDictionary", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  d1 = {"a":1, "b":2, "c":3} # variable definition
  d2 = {"a":4, "b":5} # variable definition
  d3 = {"a":1, "b":2, "c":3} # variable definition
  printNoLine(d1 != d2)
  printNoLine(d1 != d1)
  printNoLine(d1 != d3)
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

    const objectCode = `let system; let _stdlib; let _tests = []; export function _inject(l,s) { system = l; _stdlib = s; }; export async function program() {
const global = new class {};
async function main() {
  let d1 = system.dictionary([["a", 1], ["b", 2], ["c", 3]]);
  let d2 = system.dictionary([["a", 4], ["b", 5]]);
  let d3 = system.dictionary([["a", 1], ["b", 2], ["c", 3]]);
  await _stdlib.printNoLine(!system.objectEquals(d1, d2));
  await _stdlib.printNoLine(!system.objectEquals(d1, d1));
  await _stdlib.printNoLine(!system.objectEquals(d1, d3));
}
return [main, _tests];}`;

    assertParses(fileImpl);
    assertStatusIsValid(fileImpl);
    assertObjectCodeIs(fileImpl, objectCode);
    await assertObjectCodeExecutes(fileImpl, "truefalsefalse");
  });

  test("Fail_CompareUDT", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  x = Foo() # variable definition
  y = Foo() # variable definition
  printNoLine(x == y) 
# end main

class Foo: # concrete class

  def __init__(self: Foo) -> None:

  # end constructor

  p1: int = 0 # property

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
    assertDoesNotCompile(fileImpl, [
      "Can only compare value types with an operator. To compare reference types define your own methodErrorMessages.html#compile_error",
    ]);
  });

  test("Fail_CompareListOfUDT", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  x = Foo() # variable definition
  y = Foo() # variable definition
  l1 = [x, y] # variable definition
  l2 = [x, y] # variable definition
  printNoLine(x == y) 
# end main

class Foo: # concrete class

  def __init__(self: Foo) -> None:

  # end constructor

  p1: int = 0 # property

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
    assertDoesNotCompile(fileImpl, [
      "Can only compare value types with an operator. To compare reference types define your own methodErrorMessages.html#compile_error",
    ]);
  });
});
