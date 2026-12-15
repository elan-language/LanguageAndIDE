# 276c5644372bed168ee3fc46b17304dfadc0c3603f460bc8b775a0b9e471b107 Python with Elan 3.0.0-alpha valid

#  Tetris 4: Define a shape as a list of blockNumbers and draw it  main

def main() -> None:
  bg = BlockGraphics() # variable definition
  drawBackground(bg)
  shape = [620, 621, 659, 660] # variable definition
  for blockNo in shape:
    bg.putBlockNo(blockNo, green)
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
