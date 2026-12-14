import { StdLib } from "../../../src/compiler/standard-library/std-lib";
import { CodeSourceFromString } from "../../../src/ide/frames/code-source-from-string";
import { FileImpl } from "../../../src/ide/frames/file-impl";
import { Paradigm } from "../../../src/ide/frames/paradigm";
import { StubInputOutput } from "../../../src/ide/stub-input-output";
import {
  assertObjectCodeExecutes,
  assertParses,
  assertStatusIsValid,
  testHash,
  testPythonHeader,
  transforms,
} from "../compiler-test-helpers";

suite("Python Precedence", () => {});
