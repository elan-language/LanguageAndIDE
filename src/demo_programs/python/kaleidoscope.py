# 2264d21d617cee3dcaf380bd5474fb8a15c7bd8d4cd45f5a0b9afedff48d4347 Python with Elan 1.0.0-beta valid

def main() -> None:
  blocks = BlockGraphics() # variable
  while True:
    x = randint(0, 19) # variable
    y = randint(0, 14) # variable
    colour = randint(0, 2**24 - 1) # variable
    blocks.put(20 + x, 15 - y, colour)
    blocks.put(20 + x, 15 + y, colour)
    blocks.put(20 - x, 15 - y, colour)
    blocks.put(20 - x, 15 + y, colour)
    displayBlockGraphics(blocks)
  # end while
# end main

main()
