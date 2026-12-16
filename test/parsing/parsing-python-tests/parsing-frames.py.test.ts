import assert from "assert";

import { StdLib } from "../../../src/compiler/standard-library/std-lib";
import { CodeSourceFromString } from "../../../src/ide/frames/code-source-from-string";
import { FileImpl } from "../../../src/ide/frames/file-impl";
import { LanguagePython } from "../../../src/ide/frames/language-python";
import { Paradigm } from "../../../src/ide/frames/paradigm";
import { StubInputOutput } from "../../../src/ide/stub-input-output";
import { testPythonHeader, transforms } from "../../compiler/compiler-test-helpers";

export function fileImplForPython(): FileImpl {
  const file = new FileImpl(
    () => Promise.resolve("FFFF"),
    new Paradigm(""),
    "",
    transforms(),
    new StdLib(new StubInputOutput()),
    false,
    true,
  );
  file.setLanguage(LanguagePython.Instance);
  return file;
}

suite("Parsing Frames Python", async () => {
  test("parse Frames - header file", async () => {
    const code = `${testPythonHeader}

`;
    const source = new CodeSourceFromString(code);
    const fl = fileImplForPython();
    await fl.parseFrom(source);
    const elan = await fl.renderAsSource();
    assert.equal(elan, code.replaceAll("\n", "\r\n"));
  });

  test("parse Frames - constant only", async () => {
    const code = `${testPythonHeader}

pi = 3.142
`;
    const source = new CodeSourceFromString(code);
    const fl = fileImplForPython();
    await fl.parseFrom(source);
    const elan = await fl.renderAsSource();
    assert.equal(elan, code.replaceAll("\n", "\r\n"));
  });

  test("parse Frames - two constants", async () => {
    const code = `${testPythonHeader}

pi = 3.142

e = 2.718
`;
    const source = new CodeSourceFromString(code);
    const fl = fileImplForPython();
    await fl.parseFrom(source);
    const elan = await fl.renderAsSource();
    assert.equal(elan, code.replaceAll("\n", "\r\n"));
  });

  test("parse Frames - main only", async () => {
    const code = `${testPythonHeader}

def main() -> None:

# end main

main()
`;
    const source = new CodeSourceFromString(code);
    const fl = fileImplForPython();
    await fl.parseFrom(source);
    const elan = await fl.renderAsSource();
    assert.equal(elan, code.replaceAll("\n", "\r\n"));
  });

  test("parse Frames - hello world", async () => {
    const code = `${testPythonHeader}

# my comment

def main() -> None:
  # My first program
  printNoLine("Hello World!")
# end main

main()
`;
    const source = new CodeSourceFromString(code);
    const fl = fileImplForPython();
    await fl.parseFrom(source);
    if (fl.parseError) {
      throw new Error(fl.parseError);
    }
    const elan = await fl.renderAsSource();
    assert.equal(elan, code.replaceAll("\n", "\r\n"));
  });

  test("parse Frames - main with all single-line statements", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  name = 0 # variable
  a = 3 + 4
  raise ElanRuntimeError("message")
  signIn(rwp, password)
  printNoLine("Hello World!")
# end main

main()
`;
    const source = new CodeSourceFromString(code);
    const fl = fileImplForPython();
    await fl.parseFrom(source);
    const elan = await fl.renderAsSource();
    assert.equal(elan, code.replaceAll("\n", "\r\n"));
  });

  test("parse Frames - all globals except class", async () => {
    const code = `${testPythonHeader}

phi = 1.618

def main() -> None:

# end main

def signIn(password: str) -> None:

# end procedure

def hypotenuse(sideB: float, sideC: float) -> float:
  return 0.0
# end function

class Fruit(Enum):
  apple = 1
  orange = 2
  pear = 3
# end enum

main()
`;
    const source = new CodeSourceFromString(code);
    const fl = fileImplForPython();
    await fl.parseFrom(source);
    const elan = await fl.renderAsSource();
    assert.equal(elan, code.replaceAll("\n", "\r\n"));
  });

  test("parse Frames - class", async () => {
    const code = `${testPythonHeader}

class Player(Foo):
  def __init__(self: Player) -> None:
    self.score = 0
  # end constructor

  def toString(self: Player) -> str:
    return "undefined"
  # end function

  score: int

  def foo(self: Player) -> None:

  # end procedure

  def bar(self: Player) -> int:
    return 1
  # end function

# end class
`;
    const source = new CodeSourceFromString(code);
    const fl = fileImplForPython();
    await fl.parseFrom(source);
    const elan = await fl.renderAsSource();
    assert.equal(elan, code.replaceAll("\n", "\r\n"));
  });

  test("parse Frames - abstract class", async () => {
    const code = `${testPythonHeader}

class Foo(ABC):
  p1: int

  p2: int

  @abstractmethod
  def setP1(self: Foo, v: int) -> None:
    pass

  @abstractmethod
  def product(self: Foo) -> int:
    pass

# end class
`;
    const source = new CodeSourceFromString(code);
    const fl = fileImplForPython();
    await fl.parseFrom(source);
    const elan = await fl.renderAsSource();
    assert.equal(elan, code.replaceAll("\n", "\r\n"));
  });

  test("parse Frames - with method", async () => {
    const code = `${testPythonHeader}

class Player(Foo):
  def __init__(self: Player) -> None:
    self.score = 0
  # end constructor

  def toString(self: Player) -> str:
    return ""
  # end function

  score: int

  def with_score(self: Player, score: int) -> Player:
    return copyWith(self, "score", score)
  # end function

# end class
`;
    const source = new CodeSourceFromString(code);
    const fl = fileImplForPython();
    await fl.parseFrom(source);
    const elan = await fl.renderAsSource();
    assert.equal(elan, code.replaceAll("\n", "\r\n"));
  });

  test("parse Frames - else with and without if", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  if true:

  elif true:

  else:

  # end if
# end main

main()
`;
    const source = new CodeSourceFromString(code);
    const fl = fileImplForPython();
    await fl.parseFrom(source);
    const elan = await fl.renderAsSource();
    assert.equal(elan, code.replaceAll("\n", "\r\n"));
  });

  test("parse Frames - try catch", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  try:
    print("")
  except ElanRuntimeError as e:
    print("")
  # end try
# end main

main()
`;
    const source = new CodeSourceFromString(code);
    const fl = fileImplForPython();
    await fl.parseFrom(source);
    const elan = await fl.renderAsSource();
    assert.equal(elan, code.replaceAll("\n", "\r\n"));
  });

  test("abstract class can contain concrete property", async () => {
    const code = `${testPythonHeader}

class Card(ABC):
  value: int

  @abstractmethod
  def product(self: Card) -> int:
    pass

# end class
`;
    const source = new CodeSourceFromString(code);
    const fl = fileImplForPython();
    await fl.parseFrom(source);
    const elan = await fl.renderAsSource();
    assert.equal(elan, code.replaceAll("\n", "\r\n"));
  });

  test("abstract class can contain concrete method", async () => {
    const code = `${testPythonHeader}

class Card(ABC):
  def bar(self: Card) -> int:
    return 0
  # end function

  @abstractmethod
  def product(self: Card) -> int:
    pass

# end class
`;
    const source = new CodeSourceFromString(code);
    const fl = fileImplForPython();
    await fl.parseFrom(source);
    const elan = await fl.renderAsSource();
    assert.equal(elan, code.replaceAll("\n", "\r\n"));
  });

  test("#367 abstract class cannot contain constructor", async () => {
    const code = `${testPythonHeader}

class Card(ABC):
  __init__(self: Card) -> None:

  # end constructor

  @abstractmethod
  def product(self: Foo) -> int:
    pass
	  
 # end class
`;
    const source = new CodeSourceFromString(code);
    const fl = fileImplForPython();
    await fl.parseFrom(source);
    assert.equal(fl.parseError === "invalid", true);
  });
  test("#942 private members", async () => {
    const code = `${testPythonHeader}

class Foo :
  def __init__(self: Foo) -> None:
    self.bar = 0
  # end constructor

  def toString(self: Foo) -> str:
    return ""
  # end function

  bar: int # private

# end class
`;
    const source = new CodeSourceFromString(code);
    const fl = fileImplForPython();
    await fl.parseFrom(source);
    const elan = await fl.renderAsSource();
    assert.equal(elan, code.replaceAll("\n", "\r\n"));
  });
});
