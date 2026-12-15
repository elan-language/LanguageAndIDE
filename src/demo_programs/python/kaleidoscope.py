# 11966c93617c23da8fa4f0b684a976ffdd7ffee6a2d8f8a2f77f5220006c45bd Python with Elan 1.0.0-beta valid

def main() -> None:
  blocks = BlockGraphics() # variable
  while True:
    x = randint(0, 19) # variable
    y = randint(0, 14) # variable
    colour = randint(0, (pow(2, 24) - 1).floor()) # variable
    blocks.put(20 + x, 15 - y, colour)
    blocks.put(20 + x, 15 + y, colour)
    blocks.put(20 - x, 15 - y, colour)
    blocks.put(20 - x, 15 + y, colour)
    displayBlockGraphics(blocks)
  # end while
# end main

main()
