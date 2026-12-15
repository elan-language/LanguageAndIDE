# 9612bcb69c89d05203fafc95700fa9cabad7e88255ea5fc40732d7bf75155f3a Python with Elan 3.0.0-alpha valid

#  Tetris 6: Erase the shape after a short pause

def main() -> None:
  bg = BlockGraphics() # variable definition
  drawBackground(bg)
  shape = [0, 1, 39, 40] # variable definition
  position = 17 # variable definition
  for blockNo in shape:
    bg.putBlockNo(blockNo + position, green)
  # end for
  displayBlockGraphics(bg)
  sleep(0.2)
  for blockNo in shape:
    bg.putBlockNo(blockNo + position, black)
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
