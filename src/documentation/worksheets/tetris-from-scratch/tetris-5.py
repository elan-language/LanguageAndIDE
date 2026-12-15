# c4d9e8fa4f150ebe8f4632c0696e02af564c2b855c134df7d601a29344cb11c3 Python with Elan 3.0.0-alpha valid

#  Tetris 5: Redefine shape using relative positions and add a position variable  main

def main() -> None:
  bg = BlockGraphics() # variable definition
  drawBackground(bg)
  shape = [0, 1, 39, 40] # variable definition
  position = 17 # variable definition
  for blockNo in shape:
    bg.putBlockNo(blockNo + position, green)
  # end for
  displayBlockGraphics(bg)
# end main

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
