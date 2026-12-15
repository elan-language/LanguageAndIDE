# 387ef34e4231df6020fa2d947a33cd954fe91c46d27289dec40af9f0978b0662 Python with Elan 3.0.0-alpha valid

#  Tetris 2: Narrow the playing space with borders

def main() -> None:
  bg = BlockGraphics() # variable definition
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
# end main

main()
