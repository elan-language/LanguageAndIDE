# 1533df17e84d233a86aa183519808f2c5fc6001ea9a22eecf15b6cb4f95e5a4b Python with Elan 1.0.0-beta valid

def main() -> None:
  blocks = BlockGraphics() # variable
  blocks.colourAll(black)
  blocks = createStart(blocks)
  for i in range(0, displayWidth + 1):
    x = randint(0, 39) # variable
    y = randint(0, 29) # variable
    p = Point(x, y) # variable
    existing = getValue(p, blocks) # variable
    setTo = (random() + 0.7).floor() # variable
    if okToSet(p, setTo, blocks):
      colour = white if setTo == 1 else black # variable
      blocks.put(p.x, p.y, colour)
    # end if
  # end for
  displayBlockGraphics(blocks)
  name = input("File name to save: ") # variable
  if name != "x":
    saveAsFile(name, blocks)
  # end if
# end main

displayWidth = 150

def saveAsFile(name: str, b: BlockGraphics) -> None: # procedure
  file = createFileForWriting(name) # variable
  for row in range(0, 30):
    line = "" # variable
    for col in range(0, 40):
      colour = b.get(col, row) # variable
      symbol = " " if colour == white else "X" # variable
      line = line + symbol
    # end for
    file.writeLine(line)
  # end for
  file.saveAndClose()
# end procedure

def createStart(b: BlockGraphics) -> BlockGraphics: # function
  b2 = b # variable
  for i in rangeInSteps(0, 16, 2):
    b2 = addRectangle(b2, i, i, 39 - 2*i, 29 - 2*i)
  # end for
  return b2
# end function

def addRectangle(b: BlockGraphics, startX: int, startY: int, width: int, depth: int) -> BlockGraphics: # function
  paint = white # variable
  b2 = b # variable
  for x in range(startX, startX + width + 1):
    b2 = b2.withPut(x, startY, paint)
    b2 = b2.withPut(x, startY + depth, paint)
  # end for
  for y in range(startY, startY + depth + 1):
    b2 = b2.withPut(startX, y, paint)
    b2 = b2.withPut(startX + width, y, paint)
  # end for
  return b2
# end function

# colour: 0 for black, 1 for white

def okToSet(p: Point, colour: int, g: BlockGraphics) -> bool: # function
  n = p.neighbouringPoints().map(lambda p : getValue(p, g)) # variable
  q1 = isValidQuadrant(n[0] + n[1]*2 + colour*4 + n[3]*8) # variable
  q2 = isValidQuadrant(n[1] + n[2]*2 + n[4]*4 + colour*8) # variable
  q3 = isValidQuadrant(colour + n[4]*2 + n[7]*4 + n[6]*8) # variable
  q4 = isValidQuadrant(n[3] + colour*2 + n[6]*4 + n[5]*8) # variable
  return q1 and q2 and q3 and q4
# end function

def getValue(p: Point, b: BlockGraphics) -> int: # function
  result = 0 # variable
  if (p.x > -1) and (p.x < 40) and (p.y > -1) and (p.y < 30):
    colour = b.get(p.x, p.y) # variable
    result = 0 if colour == black else 1
  # end if
  return result
# end function

def flip01(v: int) -> int: # function
  return 1 if v == 0 else 0
# end function

class Test_flip01(unittest.TestCase):
 def test_flip01(self: Test_flip01) -> None:
  self.assertEqual(flip01(0), 1)
  self.assertEqual(flip01(1), 0)
# end test

def isValidQuadrant(q: int) -> bool: # function
  return (q % 5) != 0
# end function

class Test_isValidQuadrant(unittest.TestCase):
 def test_isValidQuadrant(self: Test_isValidQuadrant) -> None:
  self.assertEqual(isValidQuadrant(0), False)
  self.assertEqual(isValidQuadrant(1), True)
  self.assertEqual(isValidQuadrant(2), True)
  self.assertEqual(isValidQuadrant(3), True)
  self.assertEqual(isValidQuadrant(4), True)
  self.assertEqual(isValidQuadrant(5), False)
  self.assertEqual(isValidQuadrant(6), True)
  self.assertEqual(isValidQuadrant(7), True)
  self.assertEqual(isValidQuadrant(8), True)
  self.assertEqual(isValidQuadrant(9), True)
  self.assertEqual(isValidQuadrant(10), False)
  self.assertEqual(isValidQuadrant(11), True)
  self.assertEqual(isValidQuadrant(12), True)
  self.assertEqual(isValidQuadrant(13), True)
  self.assertEqual(isValidQuadrant(14), True)
  self.assertEqual(isValidQuadrant(15), False)
# end test

class Point :
  def __init__(self: Point, x: int, y: int) -> None:
    self.x = x
    self.y = y
  # end constructor

  x: int

  y: int

  def toString(self: Point) -> str:
    return f"Point at {self.x}, {self.y}"
  # end function

  # Returns the 8 theoretically-neighbouring points, whether or not within bounds
  def neighbouringPoints(self: Point) -> list[Point]:
    x = self.x # variable
    y = self.y # variable
    return [Point(x - 1, y - 1), Point(x, y - 1), Point(x + 1, y - 1), Point(x - 1, y), Point(x + 1, y), Point(x - 1, y + 1), Point(x, y + 1), Point(x + 1, y + 1)]
  # end function

# end class

class Test_neighbouringPoints(unittest.TestCase):
 def test_neighbouringPoints(self: Test_neighbouringPoints) -> None:
  p = Point(0, 0) # variable
  n = p.neighbouringPoints() # variable
  expected = [Point(-1, -1), Point(0, -1), Point(1, -1), Point(-1, 0), Point(1, 0), Point(-1, 1), Point(0, 1), Point(1, 1)] # variable
  self.assertEqual(n, expected)
# end test

main()
