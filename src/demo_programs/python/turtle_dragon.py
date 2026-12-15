# d8da45c3bd08e7f0eec2cdc573c0f3c196baaf5c0eb59836cf0a3c02677c3f4f Python with Elan 1.0.0-beta valid

def main() -> None:
  order = inputIntBetween("Enter order of dragon [1..12]: ", 1, 12) # variable
  clearPrintedText()
  print(f"Dragon of order {order}")
  side = (75/pow(sqrt(2), order)) # variable
  corner = side/12.0/cos(45) # variable
  turns = left # variable
  for i in range(1, order + 1):
    turns = setTurns(turns)
  # end for
  t = Turtle() # variable
  setupTurtle(t, order)
  drawDragon(t, order, turns, side, corner)
# end main

left = "1"

right = "0"

def drawDragon(t: Turtle, order: int, turns: str, side: float, corner: float) -> None: # procedure
  p = (200.0/order).floor() # variable
  turnI = 0 # variable
  for turn in turns:
    turnI = (-45 if turn == left else 45)
    t.turn(turnI)
    t.move(corner)
    t.turn(turnI)
    t.move(side)
    sleep_ms(p)
  # end for
  t.penUp()
  t.hide()
# end procedure

def setupTurtle(t: Turtle, order: int) -> None: # procedure
  t.turnToHeading(180 + order*45)
  t.placeAt(-40, 20)
  t.penColour(red)
  t.penWidth(10.0/order)
  t.penDown()
  t.show()
# end procedure

def setTurns(turns: str) -> str: # function
  turnsR = turns + left + reflect(turns) # variable
  # turnsR[0..turnsR.length() - 1]
  return turnsR.subString(0, turnsR.length() - 1)
# end function

def reflect(s: str) -> str: # function
  sR = "" # variable
  for i in range(1, s.length() + 1):
    inverse = right if (s[i - 1]) == left else left # variable
    sR = inverse + sR
  # end for
  return sR
# end function

class Test_setTurns(unittest.TestCase):
 def test_setTurns(self: Test_setTurns) -> None:
  self.assertEqual(setTurns("1"), "11")
  self.assertEqual(setTurns("11"), "1110")
  self.assertEqual(setTurns("110"), "110110")
  self.assertEqual(setTurns("1101100"), "11011001110010")
# end test

class Test_reflect(unittest.TestCase):
 def test_reflect(self: Test_reflect) -> None:
  self.assertEqual(reflect("110"), "100")
  self.assertEqual(reflect("00001"), "01111")
# end test

main()
