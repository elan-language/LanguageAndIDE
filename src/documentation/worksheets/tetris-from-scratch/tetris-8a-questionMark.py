# a766fe6069c9f5d61ba9595cb8fef4591370335a92c3032373cf5040e9828db2 Python with Elan 3.0.0-alpha valid

#  Tetris 9: Write and test emptyAndWithinBounds

def main() -> None:
  bg = BlockGraphics() # variable definition
  drawBackground(bg)
  shape = [0, 1, 39, 40] # variable definition
  position = 17 # variable definition
  moving = True # variable definition
  while moving:
    drawShape(shape, position, green, bg)
    sleep(0.2)
    drawShape(shape, position, black, bg)
    position = position + 40 # assignment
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
      colour = 0x4472c4 # variable definition
      if col >= 10 and col <= 25:
        colour = black # assignment
      # end if
      bg.put(col, row, colour)
    # end for
  # end for
  displayBlockGraphics(bg)
# end procedure

def emptyAndWithinBounds(blockNo: int, bg: BlockGraphics) -> bool: # function
  return blockNo < 1200 and bg.getBlockNo(blockNo) == black
# end function

class Test_emptyAndWithinBounds(unittest.TestCase):
 def test_emptyAndWithinBounds(self: Test_emptyAndWithinBounds) -> None:
  bg = BlockGraphics().withPutBlockNo(971, green).withPutBlockNo(735, black) # variable definition
  self.assertEqual(emptyAndWithinBounds(735, bg), True)
  self.assertEqual(emptyAndWithinBounds(971, bg), False)
  self.assertEqual(emptyAndWithinBounds(1218, bg), False)
# end test

main()
