# dc76728c5e09cd3312bf6a082f2bd7c59bb153f1f5d8896522e358df226685fa Python with Elan 3.0.0-alpha valid

#  Tetris 1: Paint display black

def main() -> None:
  bg = BlockGraphics() # variable definition
  for row in range(0, 30):
    for col in range(0, 40):
      bg.put(col, row, black)
    # end for
  # end for
  displayBlockGraphics(bg)
# end main

main()
