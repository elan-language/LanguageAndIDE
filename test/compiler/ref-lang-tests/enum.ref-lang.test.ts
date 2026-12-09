import { StdLib } from "../../../src/compiler/standard-library/std-lib";
import { CodeSourceFromString, FileImpl } from "../../../src/ide/frames/file-impl";
import { LanguageRefLang } from "../../../src/ide/frames/language-ref-lang";
import { Paradigm } from "../../../src/ide/frames/paradigm";
import { StubInputOutput } from "../../../src/ide/stub-input-output";
import {
  assertCompiles,
  assertDoesNotCompile,
  assertDoesNotParse,
  assertObjectCodeExecutes,
  assertObjectCodeIs,
  assertParses,
  assertStatusIsValid,
  newFileImpl,
  testHash,
  testRefLangHeader,
  transforms,
} from "../compiler-test-helpers";

suite("Enum", () => {
  test("Pass_PrintValues", async () => {
    const code = `${testRefLangHeader}

main
  call printNoLine(enumToString(Fruit.apple))
  call printNoLine(enumToString(Fruit.orange))
  call printNoLine(enumToString(Fruit.pear))
end main

enum Fruit
  apple
  orange
  pear
end enum`;

    const objectCode = `let system; let _stdlib; let _tests = []; export function _inject(l,s) { system = l; _stdlib = s; }; export async function program() {
const Fruit = {
  _default : "apple", apple : "apple", orange : "orange", pear : "pear"
};

const global = new class {};
async function main() {
  await _stdlib.printNoLine((await _stdlib.enumToString(Fruit.apple)));
  await _stdlib.printNoLine((await _stdlib.enumToString(Fruit.orange)));
  await _stdlib.printNoLine((await _stdlib.enumToString(Fruit.pear)));
}
return [main, _tests];}`;

    const fileImpl = newFileImpl(LanguageRefLang.Instance);
    await fileImpl.parseFrom(new CodeSourceFromString(code));

    assertParses(fileImpl);
    assertStatusIsValid(fileImpl);
    assertObjectCodeIs(fileImpl, objectCode);
    await assertObjectCodeExecutes(fileImpl, "appleorangepear");
  });

  test("Pass_useInVariable", async () => {
    const code = `${testRefLangHeader}

main
  variable x set to Fruit.apple
  assign x to Fruit.pear
  call printNoLine(enumToString(x))
end main

enum Fruit
  apple
  orange
  pear
end enum
`;

    const objectCode = `let system; let _stdlib; let _tests = []; export function _inject(l,s) { system = l; _stdlib = s; }; export async function program() {
const Fruit = {
  _default : "apple", apple : "apple", orange : "orange", pear : "pear"
};

const global = new class {};
async function main() {
  let x = Fruit.apple;
  x = Fruit.pear;
  await _stdlib.printNoLine((await _stdlib.enumToString(x)));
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
    await assertObjectCodeExecutes(fileImpl, "pear");
  });

  test("Pass_variableNameSameAsType", async () => {
    const code = `${testRefLangHeader}

main
  variable fruit set to Fruit.apple
end main

enum Fruit
  apple
  orange
  pear
end enum
`;

    const objectCode = `let system; let _stdlib; let _tests = []; export function _inject(l,s) { system = l; _stdlib = s; }; export async function program() {
const Fruit = {
  _default : "apple", apple : "apple", orange : "orange", pear : "pear"
};

const global = new class {};
async function main() {
  let fruit = Fruit.apple;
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
    await assertObjectCodeExecutes(fileImpl, "");
  });

  test("Pass_useAsType", async () => {
    const code = `${testRefLangHeader}

main
  variable x set to Fruit.apple
  variable y set to x
  call printNoLine(enumToString(y))
end main

enum Fruit
  apple
  orange
  pear
end enum
`;

    const objectCode = `let system; let _stdlib; let _tests = []; export function _inject(l,s) { system = l; _stdlib = s; }; export async function program() {
const Fruit = {
  _default : "apple", apple : "apple", orange : "orange", pear : "pear"
};

const global = new class {};
async function main() {
  let x = Fruit.apple;
  let y = x;
  await _stdlib.printNoLine((await _stdlib.enumToString(y)));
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
    await assertObjectCodeExecutes(fileImpl, "apple");
  });

  test("Pass_passAsArgument", async () => {
    const code = `${testRefLangHeader}

main
  call printNoLine(isFavourite(Fruit.apple))
  call printNoLine(isFavourite(Fruit.pear))
end main

enum Fruit
  apple
  orange
  pear
end enum

function isFavourite(f as Fruit) returns Boolean
  return f is Fruit.pear
end function
`;

    const objectCode = `let system; let _stdlib; let _tests = []; export function _inject(l,s) { system = l; _stdlib = s; }; export async function program() {
const Fruit = {
  _default : "apple", apple : "apple", orange : "orange", pear : "pear"
};

const global = new class {};
async function main() {
  await _stdlib.printNoLine((await global.isFavourite(Fruit.apple)));
  await _stdlib.printNoLine((await global.isFavourite(Fruit.pear)));
}

async function isFavourite(f) {
  return f === Fruit.pear;
}
global["isFavourite"] = isFavourite;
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
    await assertObjectCodeExecutes(fileImpl, "falsetrue");
  });

  test("Pass_returnFromFunction", async () => {
    const code = `${testRefLangHeader}

main
  call printNoLine(firstFruit() is Fruit.apple)
end main

enum Fruit
  apple
  orange
  pear
end enum

function firstFruit() returns Fruit
  return Fruit.apple
end function
`;

    const objectCode = `let system; let _stdlib; let _tests = []; export function _inject(l,s) { system = l; _stdlib = s; }; export async function program() {
const Fruit = {
  _default : "apple", apple : "apple", orange : "orange", pear : "pear"
};

const global = new class {};
async function main() {
  await _stdlib.printNoLine((await global.firstFruit()) === Fruit.apple);
}

async function firstFruit() {
  return Fruit.apple;
}
global["firstFruit"] = firstFruit;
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
    await assertObjectCodeExecutes(fileImpl, "true");
  });

  test("Pass_equality", async () => {
    const code = `${testRefLangHeader}

main
  variable x set to Fruit.apple
  call printNoLine(x is Fruit.apple)
  call printNoLine(x is Fruit.pear)
end main

enum Fruit
  apple
  orange
  pear
end enum
`;

    const objectCode = `let system; let _stdlib; let _tests = []; export function _inject(l,s) { system = l; _stdlib = s; }; export async function program() {
const Fruit = {
  _default : "apple", apple : "apple", orange : "orange", pear : "pear"
};

const global = new class {};
async function main() {
  let x = Fruit.apple;
  await _stdlib.printNoLine(x === Fruit.apple);
  await _stdlib.printNoLine(x === Fruit.pear);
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
    await assertObjectCodeExecutes(fileImpl, "truefalse");
  });

  test("Pass_InInterpolatedString", async () => {
    const code = `${testRefLangHeader}

main
  variable a set to $"Eat more {enumToString(Fruit.apple)}s!"
  call printNoLine(a)
end main

enum Fruit
  apple
  orange
  pear
end enum
`;

    const objectCode = `let system; let _stdlib; let _tests = []; export function _inject(l,s) { system = l; _stdlib = s; }; export async function program() {
const Fruit = {
  _default : "apple", apple : "apple", orange : "orange", pear : "pear"
};

const global = new class {};
async function main() {
  let a = \`Eat more \${await _stdlib.toString((await _stdlib.enumToString(Fruit.apple)))}s!\`;
  await _stdlib.printNoLine(a);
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
    await assertObjectCodeExecutes(fileImpl, "Eat more apples!");
  });

  test("Fail_coercionToString", async () => {
    const code = `${testRefLangHeader}

main
  variable a set to "Eat more " + Fruit.apple
  call printNoLine(a)
end main

enum Fruit
  apple
  orange
  pear
end enum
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
      "Incompatible types. Expected: Float or Int, Provided: String.ErrorMessages.html#TypesCompileError",
      "Incompatible types. Expected: Float or Int, Provided: Fruit.ErrorMessages.html#TypesCompileError",
    ]);
  });

  test("Fail_InvalidTypeName", async () => {
    const code = `${testRefLangHeader}

main
  print ($)
end main

enum fruit apple, orange, pear`;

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

  test("differentMemberNameFormats", async () => {
    const code = `${testRefLangHeader}

main
  call printNoLine(enumToString(Fruit.Apple))
  call printNoLine(enumToString(Fruit._orange))
  call printNoLine(enumToString(Fruit.PEAR))
end main

enum Fruit
  apple
  orange
  PEAR
end enum`;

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
    assertCompiles(fileImpl);
    assertObjectCodeExecutes(fileImpl, "appleorangePEAR");
  });

  test("Fail_AssigningIntsToValuesInRefLang", async () => {
    const code = `${testRefLangHeader}

main
end main

enum Fruit
  apple = 1
  orange = 2
  pear = 3
end enum;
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

  test("Fail_coercionToInt", async () => {
    const code = `${testRefLangHeader}

main
  variable a set to 1
  assign a to Fruit.apple
end main

enum Fruit
  apple
  orange
  pear
end enum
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
      "Incompatible types. Expected: Int, Provided: Fruit.ErrorMessages.html#TypesCompileError",
    ]);
  });

  test("Fail_undefinedEnum", async () => {
    const code = `${testRefLangHeader}

main
  call printNoLine(Fruit.apple)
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

    assertParses(fileImpl);
    assertDoesNotCompile(fileImpl, ["'Fruit' is not defined.ErrorMessages.html#compile_error"]);
  });

  test("Fail_undefinedEnumValue", async () => {
    const code = `${testRefLangHeader}

main
  call printNoLine(Fruit.kiwi)
end main

enum Fruit
  apple
  orange
  pear
end enum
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
    assertDoesNotCompile(fileImpl, ["'kiwi' is not defined.ErrorMessages.html#compile_error"]);
  });

  test("Fail_UseOfKeywordAsName", async () => {
    const code = `${testRefLangHeader}

main

end main

enum if apple, orange, pear`;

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

  test("Fail_UseOfKeywordAsValue", async () => {
    const code = `${testRefLangHeader}

main

end main

enum Fruit
  apple
  orange
  if
end enum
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

  test("Fail_UseOfReservedWordAsValue", async () => {
    const code = `${testRefLangHeader}

main

end main

enum Fruit
  apple
  orange
  function
end enum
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

  test("Fail_DuplicateNames", async () => {
    const code = `${testRefLangHeader}

main

end main

enum Fruit
  banana
  kiwi
end enum

enum Fruit
  apple
  orange
  pear
end enum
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
      "Name 'Fruit' not unique in scope.ErrorMessages.html#compile_error",
    ]);
  });

  test("Fail_DuplicateValues", async () => {
    const code = `${testRefLangHeader}

main

end main

enum Fruit
  apple
  orange
  pear
  orange
end enum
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
      "Name 'orange' not unique in scope.ErrorMessages.html#compile_error",
    ]);
  });

  test("Fail_PrintValues", async () => {
    const code = `${testRefLangHeader}

main
  call printNoLine(Fruit.apple)
  call printNoLine(Fruit.orange)
  call printNoLine(Fruit.pear)
end main

enum Fruit
  apple
  orange
  pear
end enum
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
      "Argument types. Expected: item (AnyExceptEnum), Provided: Fruit.ErrorMessages.html#compile_error",
    ]);
  });

  test("Fail_NotEnumValue", async () => {
    const code = `${testRefLangHeader}

main
  call printNoLine(enumToString("Fruit.apple"))
end main

enum Fruit
  apple
  orange
  pear
end enum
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
      "Argument types. Expected: enum value (AnyEnum), Provided: String.ErrorMessages.html#compile_error",
    ]);
  });
});
