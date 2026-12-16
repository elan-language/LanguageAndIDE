import { StdLib } from "../../../src/compiler/standard-library/std-lib";
import { CodeSourceFromString, FileImpl } from "../../../src/ide/frames/file-impl";
import { Paradigm } from "../../../src/ide/frames/paradigm";
import { StubInputOutput } from "../../../src/ide/stub-input-output";
import {
  assertDoesNotCompile,
  assertObjectCodeDoesNotExecute,
  assertObjectCodeExecutes,
  assertObjectCodeIs,
  assertParses,
  assertStatusIsValid,
  testHash,
  testPythonHeader,
  transforms,
} from "../compiler-test-helpers";

suite("Python Vector Graphics", () => {
  test("Fail_CannotCreateAbstractClass", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  svg = VectorGraphic() # variable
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
      "VectorGraphic must be concrete to create instance.ErrorMessages.html#compile_error",
    ]);
  });

  test("Pass_useCreateVectorGraphics", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  vg = createVectorGraphics() # variable
  circ = (CircleVG()).withCentreX(50).withCentreY(50).withRadius(10).withFillColour(red).withStrokeWidth(1) # variable
  vg2 = vg.withAppend(circ) # variable
  printNoLine(vg2.vectorGraphicsAsHtml()) 
# end main

main()
`;

    const objectCode = `let system; let _stdlib; let _tests = []; export function _inject(l,s) { system = l; _stdlib = s; }; export async function program() {
const global = new class {};
async function main() {
  let vg = (await _stdlib.createVectorGraphics());
  let circ = (system.initialise(await new _stdlib.CircleVG()._initialise())).withCentreX(50).withCentreY(50).withRadius(10).withFillColour(_stdlib.red).withStrokeWidth(1);
  let vg2 = vg.withAppend(circ);
  await _stdlib.printNoLine(_stdlib.vectorGraphicsAsHtml(vg2));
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
    await assertObjectCodeExecutes(
      fileImpl,
      `<svg width="100%" height="100%" xmlns="http://www.w3.org/2000/svg">
<circle cx="50%" cy="66.66666666666667%" r="11.25%" stroke="#000000" stroke-width="0.3%" fill="#ff0000"/>
</svg>
`,
    );
  });

  test("Pass_AppendUsingFunction", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  vg = list[VectorGraphic]() # variable
  circ = (CircleVG()).withCentreX(50).withCentreY(50).withRadius(10).withFillColour(red).withStrokeWidth(1) # variable
  vg2 = vg.withAppend(circ) # variable
  printNoLine(vg2.vectorGraphicsAsHtml()) 
# end main

main()
`;

    const objectCode = `let system; let _stdlib; let _tests = []; export function _inject(l,s) { system = l; _stdlib = s; }; export async function program() {
const global = new class {};
async function main() {
  let vg = system.initialise(await new _stdlib.List()._initialise());
  let circ = (system.initialise(await new _stdlib.CircleVG()._initialise())).withCentreX(50).withCentreY(50).withRadius(10).withFillColour(_stdlib.red).withStrokeWidth(1);
  let vg2 = vg.withAppend(circ);
  await _stdlib.printNoLine(_stdlib.vectorGraphicsAsHtml(vg2));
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
    await assertObjectCodeExecutes(
      fileImpl,
      `<svg width="100%" height="100%" xmlns="http://www.w3.org/2000/svg">
<circle cx="50%" cy="66.66666666666667%" r="11.25%" stroke="#000000" stroke-width="0.3%" fill="#ff0000"/>
</svg>
`,
    );
  });

  test("Pass_AppendUsingProcedure", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  vg = list[VectorGraphic]() # variable
  circ = (CircleVG()).withCentreX(50).withCentreY(50).withRadius(10).withFillColour(red).withStrokeWidth(1) # variable
  vg.append(circ) 
  printNoLine(vg.vectorGraphicsAsHtml()) 
# end main

main()
`;

    const objectCode = `let system; let _stdlib; let _tests = []; export function _inject(l,s) { system = l; _stdlib = s; }; export async function program() {
const global = new class {};
async function main() {
  let vg = system.initialise(await new _stdlib.List()._initialise());
  let circ = (system.initialise(await new _stdlib.CircleVG()._initialise())).withCentreX(50).withCentreY(50).withRadius(10).withFillColour(_stdlib.red).withStrokeWidth(1);
  vg.append(circ);
  await _stdlib.printNoLine(_stdlib.vectorGraphicsAsHtml(vg));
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
    await assertObjectCodeExecutes(
      fileImpl,
      `<svg width="100%" height="100%" xmlns="http://www.w3.org/2000/svg">
<circle cx="50%" cy="66.66666666666667%" r="11.25%" stroke="#000000" stroke-width="0.3%" fill="#ff0000"/>
</svg>
`,
    );
  });

  test("Pass_SetPropertyOnVG", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  vg = list[VectorGraphic]() # variable
  circ = CircleVG() # variable
  vg.append(circ) 
  circ.setRadius(20) 
  circ.setCentreX(30) 
  circ.setCentreY(40) 
  circ.setFillColour(blue) 
  circ.setStrokeColour(yellow) 
  circ.setStrokeWidth(2) 
  line = LineVG() # variable
  vg.append(line) 
  line.setX1(10) 
  line.setY1(15) 
  line.setX2(20) 
  line.setY2(30) 
  line.setStrokeColour(blue) 
  line.setStrokeWidth(3) 
  rect = RectangleVG() # variable
  vg.append(rect) 
  rect.setX(10) 
  rect.setY(15) 
  rect.setWidth(20) 
  rect.setHeight(30) 
  rect.setFillColour(green) 
  rect.setStrokeColour(blue) 
  rect.setStrokeWidth(3) 
  printNoLine(vg.vectorGraphicsAsHtml()) 
# end main

main()
`;

    const objectCode = `let system; let _stdlib; let _tests = []; export function _inject(l,s) { system = l; _stdlib = s; }; export async function program() {
const global = new class {};
async function main() {
  let vg = system.initialise(await new _stdlib.List()._initialise());
  let circ = system.initialise(await new _stdlib.CircleVG()._initialise());
  vg.append(circ);
  circ.setRadius(20);
  circ.setCentreX(30);
  circ.setCentreY(40);
  circ.setFillColour(_stdlib.blue);
  circ.setStrokeColour(_stdlib.yellow);
  circ.setStrokeWidth(2);
  let line = system.initialise(await new _stdlib.LineVG()._initialise());
  vg.append(line);
  line.setX1(10);
  line.setY1(15);
  line.setX2(20);
  line.setY2(30);
  line.setStrokeColour(_stdlib.blue);
  line.setStrokeWidth(3);
  let rect = system.initialise(await new _stdlib.RectangleVG()._initialise());
  vg.append(rect);
  rect.setX(10);
  rect.setY(15);
  rect.setWidth(20);
  rect.setHeight(30);
  rect.setFillColour(_stdlib.green);
  rect.setStrokeColour(_stdlib.blue);
  rect.setStrokeWidth(3);
  await _stdlib.printNoLine(_stdlib.vectorGraphicsAsHtml(vg));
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
    await assertObjectCodeExecutes(
      fileImpl,
      `<svg width="100%" height="100%" xmlns="http://www.w3.org/2000/svg">
<circle cx="30%" cy="53.333333333333336%" r="22.5%" stroke="#ffff00" stroke-width="0.6%" fill="#0000ff"/>
<line x1="10%" y1="20%" x2="20%" y2="40%" stroke="#0000ff" stroke-width="0.8999999999999999%"/>
<rect x="10%" y="20%" width="20%" height="40%" stroke="#0000ff" stroke-width="0.8999999999999999%" fill="#008000"/>
</svg>
`,
    );
  });

  test("Pass_WithSetPropertyOnVG", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  vg = list[VectorGraphic]() # variable
  circ = CircleVG() # variable
  circ = circ.withRadius(20)
  circ = circ.withCentreX(30)
  circ = circ.withCentreY(40)
  circ = circ.withFillColour(blue)
  circ = circ.withStrokeColour(yellow)
  circ = circ.withStrokeWidth(2)
  vg = vg.withAppend(circ)
  line = LineVG() # variable
  line = line.withX1(10)
  line = line.withY1(15)
  line = line.withX2(20)
  line = line.withY2(30)
  line = line.withStrokeColour(blue)
  line = line.withStrokeWidth(3)
  vg = vg.withAppend(line)
  rect = RectangleVG() # variable
  rect = rect.withX(10)
  rect = rect.withY(15)
  rect = rect.withWidth(20)
  rect = rect.withHeight(30)
  rect = rect.withFillColour(green)
  rect = rect.withStrokeColour(blue)
  rect = rect.withStrokeWidth(3)
  vg = vg.withAppend(rect)
  printNoLine(vg.vectorGraphicsAsHtml()) 
# end main

main()
`;

    const objectCode = `let system; let _stdlib; let _tests = []; export function _inject(l,s) { system = l; _stdlib = s; }; export async function program() {
const global = new class {};
async function main() {
  let vg = system.initialise(await new _stdlib.List()._initialise());
  let circ = system.initialise(await new _stdlib.CircleVG()._initialise());
  circ = circ.withRadius(20);
  circ = circ.withCentreX(30);
  circ = circ.withCentreY(40);
  circ = circ.withFillColour(_stdlib.blue);
  circ = circ.withStrokeColour(_stdlib.yellow);
  circ = circ.withStrokeWidth(2);
  vg = vg.withAppend(circ);
  let line = system.initialise(await new _stdlib.LineVG()._initialise());
  line = line.withX1(10);
  line = line.withY1(15);
  line = line.withX2(20);
  line = line.withY2(30);
  line = line.withStrokeColour(_stdlib.blue);
  line = line.withStrokeWidth(3);
  vg = vg.withAppend(line);
  let rect = system.initialise(await new _stdlib.RectangleVG()._initialise());
  rect = rect.withX(10);
  rect = rect.withY(15);
  rect = rect.withWidth(20);
  rect = rect.withHeight(30);
  rect = rect.withFillColour(_stdlib.green);
  rect = rect.withStrokeColour(_stdlib.blue);
  rect = rect.withStrokeWidth(3);
  vg = vg.withAppend(rect);
  await _stdlib.printNoLine(_stdlib.vectorGraphicsAsHtml(vg));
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
    await assertObjectCodeExecutes(
      fileImpl,
      `<svg width="100%" height="100%" xmlns="http://www.w3.org/2000/svg">
<circle cx="30%" cy="53.333333333333336%" r="22.5%" stroke="#ffff00" stroke-width="0.6%" fill="#0000ff"/>
<line x1="10%" y1="20%" x2="20%" y2="40%" stroke="#0000ff" stroke-width="0.8999999999999999%"/>
<rect x="10%" y="20%" width="20%" height="40%" stroke="#0000ff" stroke-width="0.8999999999999999%" fill="#008000"/>
</svg>
`,
    );
  });

  test("Pass_ReadPropertyOnObject", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  circ = (CircleVG()).withCentreX(50).withCentreY(50).withRadius(10).withFillColour(red).withFillColour(black).withStrokeWidth(1) # variable
  printNoLine(circ.centreX) 
# end main

main()
`;

    const objectCode = `let system; let _stdlib; let _tests = []; export function _inject(l,s) { system = l; _stdlib = s; }; export async function program() {
const global = new class {};
async function main() {
  let circ = (system.initialise(await new _stdlib.CircleVG()._initialise())).withCentreX(50).withCentreY(50).withRadius(10).withFillColour(_stdlib.red).withFillColour(_stdlib.black).withStrokeWidth(1);
  await _stdlib.printNoLine(circ.centreX);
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
    await assertObjectCodeExecutes(fileImpl, `50`);
  });

  test("Pass_TransparentFill", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  vg = list[VectorGraphic]() # variable
  circ = (CircleVG()).withCentreX(50).withCentreY(50).withRadius(10).withFillColour(transparent).withStrokeWidth(1) # variable
  vg2 = vg.withAppend(circ) # variable
  printNoLine(vg2.vectorGraphicsAsHtml()) 
# end main

main()
`;

    const objectCode = `let system; let _stdlib; let _tests = []; export function _inject(l,s) { system = l; _stdlib = s; }; export async function program() {
const global = new class {};
async function main() {
  let vg = system.initialise(await new _stdlib.List()._initialise());
  let circ = (system.initialise(await new _stdlib.CircleVG()._initialise())).withCentreX(50).withCentreY(50).withRadius(10).withFillColour(_stdlib.transparent).withStrokeWidth(1);
  let vg2 = vg.withAppend(circ);
  await _stdlib.printNoLine(_stdlib.vectorGraphicsAsHtml(vg2));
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
    await assertObjectCodeExecutes(
      fileImpl,
      `<svg width="100%" height="100%" xmlns="http://www.w3.org/2000/svg">
<circle cx="50%" cy="66.66666666666667%" r="11.25%" stroke="#000000" stroke-width="0.3%" fill="none"/>
</svg>
`,
    );
  });

  test("Pass_StrokeCannotBeTransparent", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  vg = list[VectorGraphic]() # variable
  circ = (CircleVG()).withCentreX(50).withCentreY(50).withRadius(10).withStrokeColour(transparent).withStrokeWidth(1) # variable
  vg.append(circ) 
  printNoLine(vg.vectorGraphicsAsHtml()) 
# end main

main()
`;

    const objectCode = `let system; let _stdlib; let _tests = []; export function _inject(l,s) { system = l; _stdlib = s; }; export async function program() {
const global = new class {};
async function main() {
  let vg = system.initialise(await new _stdlib.List()._initialise());
  let circ = (system.initialise(await new _stdlib.CircleVG()._initialise())).withCentreX(50).withCentreY(50).withRadius(10).withStrokeColour(_stdlib.transparent).withStrokeWidth(1);
  vg.append(circ);
  await _stdlib.printNoLine(_stdlib.vectorGraphicsAsHtml(vg));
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
    await assertObjectCodeDoesNotExecute(
      fileImpl,
      `strokeColour cannot be transparent (negative value)`,
    );
  });

  test("Pass_colourCannotBeLargerThanFFFFFF", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  vg = list[VectorGraphic]() # variable
  circ = (CircleVG()).withCentreX(50).withCentreY(50).withRadius(10).withFillColour(white + 1).withStrokeWidth(1) # variable
  vg.append(circ) 
  printNoLine(vg.vectorGraphicsAsHtml()) 
# end main

main()
`;

    const objectCode = `let system; let _stdlib; let _tests = []; export function _inject(l,s) { system = l; _stdlib = s; }; export async function program() {
const global = new class {};
async function main() {
  let vg = system.initialise(await new _stdlib.List()._initialise());
  let circ = (system.initialise(await new _stdlib.CircleVG()._initialise())).withCentreX(50).withCentreY(50).withRadius(10).withFillColour(_stdlib.white + 1).withStrokeWidth(1);
  vg.append(circ);
  await _stdlib.printNoLine(_stdlib.vectorGraphicsAsHtml(vg));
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
    await assertObjectCodeDoesNotExecute(
      fileImpl,
      `colour must be in the range 0x0 to 0xffffff (0 to 16777215)`,
    );
  });
  test("Pass_Image", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  vg = list[VectorGraphic]() # variable
  i = ImageVG("https://elan-language.github.io/LanguageAndIDE/images/Debug.png") # variable
  i = i.withX(50).withY(50).withWidth(50).withHeight(50)
  vg.append(i) 
  printNoLine(vg.vectorGraphicsAsHtml()) 
# end main

main()
`;

    const objectCode = `let system; let _stdlib; let _tests = []; export function _inject(l,s) { system = l; _stdlib = s; }; export async function program() {
const global = new class {};
async function main() {
  let vg = system.initialise(await new _stdlib.List()._initialise());
  let i = system.initialise(await new _stdlib.ImageVG()._initialise("https://elan-language.github.io/LanguageAndIDE/images/Debug.png"));
  i = i.withX(50).withY(50).withWidth(50).withHeight(50);
  vg.append(i);
  await _stdlib.printNoLine(_stdlib.vectorGraphicsAsHtml(vg));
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
    await assertObjectCodeExecutes(
      fileImpl,
      `<svg width="100%" height="100%" xmlns="http://www.w3.org/2000/svg">
<image x="50%" y="66.66666666666667%" width="50" height="66.66666666666667" href="https://elan-language.github.io/LanguageAndIDE/images/Debug.png" title="" alt=""/>
</svg>
`,
    );
  });

  test("Pass_propertyAccess", async () => {
    const code = `${testPythonHeader}

def main() -> None:
  c = CircleVG() # variable
  x = c.centreX # variable
  printNoLine(x) 
# end main

main()
`;

    const objectCode = `let system; let _stdlib; let _tests = []; export function _inject(l,s) { system = l; _stdlib = s; }; export async function program() {
const global = new class {};
async function main() {
  let c = system.initialise(await new _stdlib.CircleVG()._initialise());
  let x = c.centreX;
  await _stdlib.printNoLine(x);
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
    await assertObjectCodeExecutes(fileImpl, `50`);
  });
});
