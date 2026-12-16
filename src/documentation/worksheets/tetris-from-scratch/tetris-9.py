# a03fcea8f96b147262648b732289bfa28004e72c714e025071d824d1a4e00fd8 Python with Elan 3.0.0-alpha valid

#  Tetris 9: Write and test squareAtBottomEdge

def main() -> None:
  bg = BlockGraphics() # variable
  drawBackground(bg)
  shape = [0, 1, 39, 40] # variable
  position = 17 # variable
  moving = True # variable
  while moving:
    drawShape(shape, position, green, bg)
    if squareAtBottomEdge(shape, position):
      moving = False
    else:
      sleep(0.2)
      drawShape(shape, position, black, bg)
      position = position + 40
    # end if
  # end while
# end main

def drawShape(shape: list[int], position: int, colour: int, bg: BlockGraphics) -> None: # procedure
  for blockNo in shape:
    bg.putBlockNo(blockNo + position, colour)
  # end for
  displayBlockGraphics(bg)
# end procedure

def drawBackground(bg: BlockGraphics) -> None: # procedure
  for row in range(0, 30):
    for col in range(0, 40):
      colour = 0x4472c4 # variable
      if col >= 10 and col <= 25:
        colour = black
      # end if
      bg.put(col, row, colour)
    # end for
  # end for
  displayBlockGraphics(bg)
# end procedure

def squareAtBottomEdge(shape: list[int], position: int) -> bool: # function
  result = False # variable
  for blockNo in shape:
    if blockNo + position > 1159:
      result = True
    # end if
  # end for
  return result
# end function

class Test_squareAtBottomEdge(unittest.TestCase):
 def test_squareAtBottomEdge(self: Test_squareAtBottomEdge) -> None:
  self.assertEqual(squareAtBottomEdge([0, 1, 39, 40], 620), False)
  self.assertEqual(squareAtBottomEdge([0, 1, 39, 40], 1159), True)
  self.assertEqual(squareAtBottomEdge([0, 1, 39, 40], 1160), True)
# end test

main()
