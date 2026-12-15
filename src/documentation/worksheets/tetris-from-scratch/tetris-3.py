# 023fa861301c2566e124ecdb7a14bc7a38d4f02f0d549ed8742cc22666dfb80f Python with Elan 3.0.0-alpha valid

#  Tetris 3: Refactor - factor out the drawBackground procedure  main

def main() -> None:
  bg = BlockGraphics() # variable definition
  drawBackground(bg)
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
