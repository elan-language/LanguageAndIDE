import assert from "assert";
import { processInnerCode } from "../../src/tools/codeParser";
import { processCode } from "../../src/tools/markupParser";
import {
  codeBlockEndTag,
  codeBlockTag,
  codeEndTag,
  codeTag,
} from "../../src/tools/parserConstants";
import { ignore_test } from "../compiler/compiler-test-helpers";
suite("process code", () => {
  //   ignore_test("process documentation", async () => {
  //     clearLogs();
  //     const rootdir = `${__dirname}/../../..`;
  //     const path = `${rootdir}/src/documentation/`;
  //     const testDocs = getDocs(path).map((fn) => `${path}${fn}`);
  //     const results = await processDocumentation(testDocs);
  //     let failure = false;

  //     for (const [_fileName, contents] of results) {
  //       if (contents.includes("Code does not parse")) {
  //         failure = true;
  //       }
  //     }

  //     // for (const [what, count] of getCounts().entries()) {
  //     //   console.log(`Parse ${what}: ${count} times`);
  //     // }

  //     if (failure) {
  //       assert.fail(writeLogs());
  //     }
  //   }).timeout(20000);

  ignore_test("process file with header", async () => {
    const code = `# 39dadda3dc0838303aa6ec281b404d197527891272e1abb29369f83f5974a6de RefLang with Elan 3.0.0-alpha valid
`;

    const actual = await processInnerCode(code);

    assert.strictEqual(actual.startsWith("<el-header"), true);
  });

  test("process file", async () => {
    const code = `def main() -> None:
  di = createDictionary([("alpha", 1), ("beta", 2), ("gamma", 3)]) # variable definition
  print(di["beta"])
# end main

def createDictionary(kvps : list[tuple(str, int)]) -> dict[str, int]
  d = dict[str, int]() # variable definition
  return kvps.reduce(d, lambda d, kvp : d.withPut(kvp.item_0, kvp.item_1))
# end function`;

    const actual = await processInnerCode(code);

    assert.strictEqual(actual.startsWith("<el-main"), true);
  });

  test("process statement", async () => {
    const code = `for col in range(0, 40):
  for row in range(0, 30):
    cell = black if random() > 0.5 else white # variable definition
    grid[col][row] = cell # assignment
  # end for
# end for`;

    const actual = await processInnerCode(code);

    assert.strictEqual(actual.startsWith("<el-statement"), true);
  });

  test("process constructor", async () => {
    const code = `def __init__(self: Name) -> None:
  self.p1 = 1 # assignment
# end constructor`;

    const actual = await processInnerCode(code);

    assert.strictEqual(actual.startsWith("<el-constructor"), true);
  });

  test("process expression", async () => {
    const code = `a + b`;

    const actual = await processInnerCode(code);

    assert.strictEqual(actual.startsWith("<el-id"), true);
  });

  test("process main", async () => {
    const code = `def main() -> None:
  r = 2.0 # variable definition
  print(f"area = {(pi*r*r).round(2)}")
# end main`;

    const actual = await processInnerCode(code);

    assert.strictEqual(actual.startsWith("<el-main"), true);
  });

  test("process main1", async () => {
    const code = `def main() -> None:
  for n in range(50, 73):
    np = pow(2, n).floor() # variable definition
    printTab(n.toString().length(), $"{n}")
    printTab(30 - np.toString().length(), f"{np}\n")
  # end for
# end main`;

    const actual = await processInnerCode(code);

    assert.strictEqual(actual.startsWith("<el-main"), true);
  });

  test("process return", async () => {
    const code = `return 1`;

    const actual = await processInnerCode(code);

    assert.strictEqual(actual.startsWith("<el-statement"), true);
  });

  test("process keyword1", async () => {
    const code = `raise`;

    const actual = await processInnerCode(code);

    assert.strictEqual(actual.startsWith("<el-kw"), true);
  });

  test("process keyword2", async () => {
    const code = `while`;

    const actual = await processInnerCode(code);

    assert.strictEqual(actual.startsWith("<el-kw"), true);
  });

  test("process identifier1", async () => {
    const code = `foo`;

    const actual = await processInnerCode(code);

    assert.strictEqual(actual.startsWith("<el-id"), true);
  });

  test("process identifier2", async () => {
    const code = `foo()`;

    const actual = await processInnerCode(code);

    assert.strictEqual(actual.startsWith("<el-method"), true);
  });

  test("process type1", async () => {
    const code = `int`;

    const actual = await processInnerCode(code);

    assert.strictEqual(actual.startsWith("<el-type"), true);
  });

  test("process function1", async () => {
    const code = `def hex(n : int) -> str:
  return ""
# end function`;

    const actual = await processInnerCode(code);

    assert.strictEqual(actual.startsWith("<el-func"), true);
  });

  test("process function", async () => {
    const code = `def hex(n : int) -> str:
  h = "" # variable definition
  if n &lt; 1:
    h = "0" # assignment
  else:
    m = n # variable definition
  # end if
  return h
# end function

def hexDigit(i : int) -> str:
  return "0123456789abcdef".subString(i, i + 1)
#end function`;

    const actual = await processInnerCode(code);

    assert.strictEqual(actual.startsWith("<el-func"), true);
  });

  test("process member function", async () => {
    const code = `def hex(self : Foo, n : int) -> str:
  return "" 
# end function`;

    const actual = await processInnerCode(code);

    assert.strictEqual(actual.startsWith("<el-func"), true);
  });

  test("process abstract member function", async () => {
    const code = `@abstractmethod
def hex(self : Foo, n : int) -> str:
  pass`;

    const actual = await processInnerCode(code);

    assert.strictEqual(actual.startsWith("<el-func"), true);
  });

  test("process type2", async () => {
    const code = `list[int]`;

    const actual = await processInnerCode(code);

    assert.strictEqual(actual.startsWith("<el-type"), true);
  });

  test("process expression2", async () => {
    const code = `mark[something] + "2" + mark[something]`;

    const actual = await processInnerCode(code);

    assert.strictEqual(actual.startsWith("<el-id"), true);
  });

  test("process parameter", async () => {
    const code = `bubbles : list[CircleVG]`;

    const actual = await processInnerCode(code);

    assert.strictEqual(actual.startsWith("<el-id"), true);
  });

  test("process call statement", async () => {
    const code = `moveGrowBurst(bubbles)`;

    const actual = await processInnerCode(code);

    assert.strictEqual(actual.startsWith("<el-method"), true);
  });

  test("process comment", async () => {
    const code = `# `;

    const actual = await processInnerCode(code);

    assert.strictEqual(actual.startsWith("<el-global><el-comment"), true);
  });

  test("process lambda", async () => {
    const code = `lambda n : n.point.equals(p)`;

    const actual = await processInnerCode(code);

    assert.strictEqual(actual.startsWith("<el-kw"), true);
  });

  test("process copy", async () => {
    const code = `def withHead(head : Square) -> Game:
  return copyWith(this, "head", head)
# end function`;

    const actual = await processInnerCode(code);

    assert.strictEqual(actual.startsWith("<el-func"), true);
  });

  test("process procedure", async () => {
    const code = `def updateSnake(currentDirRef : AsRef[Direction], tailRef : AsRef[list[int]], headRef : AsRef[list[int]], body : list[list[int]]) -> None:
  head = headRef.value() # variable definition
  tail = tailRef.value() # variable definition
  currentDir = currentDirRef.value() # variable definition
  currentDir = directionByKey(currentDir, getKey()) # assignment
  tailRef.put(body[0])
  body.append(head)
  headRef.put(getAdjacentSquare(head, currentDir))
  currentDirRef.put(currentDir)
# end procedure`;

    const actual = await processInnerCode(code);

    assert.strictEqual(actual.startsWith("<el-proc"), true);
  });

  ignore_test("process wrapped expression", async () => {
    const code = `<code>
  mark[something] + "2" + mark[something]
</code>`;

    const actual = await processCode(code, codeTag, codeEndTag);

    const expected = `<code><span class="refLang"><el-id>mark</el-id>[<el-id>something</el-id>] + "<el-lit>2</el-lit>" + <el-id>mark</el-id>[<el-id>something</el-id>]</span>
<span class="python"><el-id>mark</el-id>[<el-id>something</el-id>] + "<el-lit>2</el-lit>" + <el-id>mark</el-id>[<el-id>something</el-id>]</span>
<span class="cs"><el-id>mark</el-id>[<el-id>something</el-id>] + "<el-lit>2</el-lit>" + <el-id>mark</el-id>[<el-id>something</el-id>]</span>
<span class="vb"><el-id>mark</el-id>[<el-id>something</el-id>] + "<el-lit>2</el-lit>" + <el-id>mark</el-id>[<el-id>something</el-id>]</span>
<span class="java"><el-id>mark</el-id>[<el-id>something</el-id>] + "<el-lit>2</el-lit>" + <el-id>mark</el-id>[<el-id>something</el-id>]</span></code>`;

    assert.strictEqual(actual, expected);
  });

  ignore_test("process wrapped test", async () => {
    const code = `<codeblock>
  test ranges
    variable mark set to "00000"
    variable i set to 3
    variable expression set to mark[something] + "2" + mark[something]
    assert expression evaluates to "00020"
  end test
</codeblock>`;

    const actual = await processCode(code, codeBlockTag, codeBlockEndTag);

    assert.strictEqual(actual.startsWith(`<codeblock><div class="refLang"><el-test`), true);
  });

  ignore_test("process multiple code", async () => {
    const code = `<code>new</code>
<code>Int</code>`;

    const actual = await processCode(code, codeTag, codeEndTag);

    const expected = `<code><span class="refLang"><el-kw>new</el-kw></span>
<span class="python"><el-kw>new</el-kw></span>
<span class="cs"><el-kw>new</el-kw></span>
<span class="vb"><el-kw>new</el-kw></span>
<span class="java"><el-kw>new</el-kw></span></code>
<code><span class="refLang"><el-type>Int</el-type></span>
<span class="python"><el-type>int</el-type></span>
<span class="cs"><el-type>int</el-type></span>
<span class="vb"><el-type>Integer</el-type></span>
<span class="java"><el-type>int</el-type></span></code>`;

    assert.strictEqual(actual, expected);
  });

  ignore_test("process multiple codeblock", async () => {
    const code = `<codeblock>new</codeblock>
<codeblock>Int</codeblock>`;

    const actual = await processCode(code, codeBlockTag, codeBlockEndTag);

    const expected = `<codeblock><div class="refLang"><el-kw>new</el-kw></div>
<div class="python"><el-kw>new</el-kw></div>
<div class="cs"><el-kw>new</el-kw></div>
<div class="vb"><el-kw>new</el-kw></div>
<div class="java"><el-kw>new</el-kw></div></codeblock>
<codeblock><div class="refLang"><el-type>Int</el-type></div>
<div class="python"><el-type>int</el-type></div>
<div class="cs"><el-type>int</el-type></div>
<div class="vb"><el-type>Integer</el-type></div>
<div class="java"><el-type>int</el-type></div></codeblock>`;

    assert.strictEqual(actual, expected);
  });
});
