# 606e01bcfe8bbb881a570ee0c1c6270ac92c979d84dfe1217031a1e450662004 Python with Elan 1.0.0-beta valid

def main() -> None:
  blocks = BlockGraphics() # variable definition
  while True:
    x = randint(0, 19) # variable definition
    y = randint(0, 14) # variable definition
    colour = randint(0, (pow(2, 24) - 1).floor()) # variable definition
    blocks.put(20 + x, 15 - y, colour)
    blocks.put(20 + x, 15 + y, colour)
    blocks.put(20 - x, 15 - y, colour)
    blocks.put(20 - x, 15 + y, colour)
    displayBlockGraphics(blocks)
  # end while
# end main

main()
