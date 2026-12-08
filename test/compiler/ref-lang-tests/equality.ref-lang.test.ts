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
  testRefLangHeader,
  transforms,
} from "../compiler-test-helpers";

suite("Equality", () => {
  ignore_test("Pass_DifferentInstancesWithSameValuesAreValueEqual", async () => {
    const code = `${testRefLangHeader}

main
  variable x set to new Foo(7, "Apple")
  variable y set to new Foo(7, "Orange")
  variable z set to new Foo(7, "Orange")
  call printNoLine(x.equals(x))
  call printNoLine(x.equals(y))
  call printNoLine(y.equals(z))
end main

class Foo
    constructor(p1 as Float, p2 as String)
        assign this.p1 to p1
        assign this.p2 to p2
    end constructor

    property p1 as Float set to 0
    property p2 as String set to ""

    procedure setP1(v as Float)
        assign this.p1 to v
    end procedure

    function toString() returns String
      return $"{this.p1} {this.p2}"
    end function
end class`;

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
    return \`\${await _stdlib.toString(this.p1)} \${await _stdlib.toString(this.p2)}\`;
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
    const code = `${testRefLangHeader}

main
  variable x set to new Foo(7, "Apple")
  variable y set to x
  call y.setP1(3)
  variable z set to new Foo(8, "Orange")
  call printNoLine(x.equals(x))
  call printNoLine(x.equals(y))
  call printNoLine(x.equals(z))
end main

class Foo
  constructor(p1 as Int, p2 as String)
    assign this.p1 to p1
    assign this.p2 to p2
  end constructor

  property p1 as Int set to 0
  property p2 as String set to ""

  procedure setP1(v as Int)
    assign this.p1 to v
  end procedure

  function toString() returns String
    return this.p1.toString() + " " + this.p2
  end function
end class`;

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
    return (await _stdlib.toString(this.p1)) + " " + this.p2;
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
    const code = `${testRefLangHeader}

main
  variable x set to new Foo()
  call printNoLine((x.p1).equals(x.p1))
end main

class Foo
  constructor()
  end constructor
  function toString() returns String
    return ""
  end function

  property p1 as Func<of Int => Int>
end class`;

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
    const code = `${testRefLangHeader}

main
  variable f1 set to new Foo(1)
  variable f2 set to new Foo(2)
  variable l1 set to [f1, f2]
  variable l2 set to [f1, f2]
  call printNoLine(l1.equals(l2))
  variable l3 set to [f2, f1]
  call printNoLine(l1.equals(l3))
  variable l4 set to [new Foo(1), new Foo(2)]
  call printNoLine( l4.equals(l1))
  call l4[0].setP(3)
  call printNoLine(l4.equals(l1))
end main

class Foo
  constructor(p as Int)
    assign this.p to p
  end constructor
  function toString() returns String
    return ""
  end function

  property p as Int set to 0

  procedure setP(value as Int)
    assign this.p to value
  end procedure

end class`;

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
    const code = `${testRefLangHeader}

main
  variable f1 set to new Foo(1)
  variable f2 set to new Foo(2)
  variable l1 set to [f1, f2]
  variable l2 set to [f1, f2]
  call printNoLine(l1.equals(l2))
  variable l3 set to [f2, f1]
  call printNoLine(l1.equals(l3))
  variable l4 set to [new Foo(1), new Foo(2)]
  call printNoLine( l4.equals(l1))
end main

class Foo
  constructor(p as Int)
    assign this.p to p
  end constructor

  property p as Int set to 0

  function toString() returns String
    return ""
  end function

end class`;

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
    const code = `${testRefLangHeader}

main
  variable s1 set to "str"
  variable s2 set to "str2"
  variable s3 set to "str"
  call printNoLine(s1 is s2)
  call printNoLine(s1 is s1)
  call printNoLine(s1 is s3)
end main`;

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
    const code = `${testRefLangHeader}

main
  variable l1 set to [1, 2, 3]
  variable l2 set to [4, 5]
  variable l3 set to [1, 2, 3]
  call printNoLine(l1 is l2)
  call printNoLine(l1 is l1)
  call printNoLine(l1 is l3)
end main`;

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
    const code = `${testRefLangHeader}

main
  variable d1 set to ["a":1, "b":2, "c":3]
  variable d2 set to ["a":4, "b":5]
  variable d3 set to ["a":1, "b":2, "c":3]
  call printNoLine(d1 is d2)
  call printNoLine(d1 is d1)
  call printNoLine(d1 is d3)
end main`;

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
    const code = `${testRefLangHeader}

main
  variable s1 set to "str"
  variable s2 set to "str2"
  variable s3 set to "str"
  call printNoLine(s1 isnt s2)
  call printNoLine(s1 isnt s1)
  call printNoLine(s1 isnt s3)
end main`;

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
    const code = `${testRefLangHeader}

main
  variable l1 set to [1, 2, 3]
  variable l2 set to [4, 5]
  variable l3 set to [1, 2, 3]
  call printNoLine(l1 isnt l2)
  call printNoLine(l1 isnt l1)
  call printNoLine(l1 isnt l3)
end main`;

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
    const code = `${testRefLangHeader}

main
  variable d1 set to ["a":1, "b":2, "c":3]
  variable d2 set to ["a":4, "b":5]
  variable d3 set to ["a":1, "b":2, "c":3]
  call printNoLine(d1 isnt d2)
  call printNoLine(d1 isnt d1)
  call printNoLine(d1 isnt d3)
end main`;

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
    const code = `${testRefLangHeader}

main
  variable x set to new Foo()
  variable y set to new Foo()
  call printNoLine(x is y)
end main

class Foo
  constructor()
  end constructor
  function toString() returns String
    return ""
  end function

  property p1 as Int set to 0
end class`;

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
    const code = `${testRefLangHeader}

main
  variable x set to new Foo()
  variable y set to new Foo()
  variable l1 set to [x, y]
  variable l2 set to [x, y]
  call printNoLine(x is y)
end main

class Foo
  constructor()
  end constructor
  function toString() returns String
    return ""
  end function

  property p1 as Int set to 0
end class`;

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
