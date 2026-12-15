# 196c274e719528e1e9ae1f61c41bbee4f517060a0d8a88bfcbb9ce6542ceeb45 Python with Elan 3.0.0-alpha valid

#  Tetris 8: Move the shape down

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

main()
