# 4721f9afd1c7bbc430c151ae397beec825edb5909ddb8d011bf39222ffd69bd3 Python with Elan 1.0.0-beta valid

def main() -> None:
  blocks = BlockGraphics() # variable
  x = 20 # variable
  y = 15 # variable
  while True:
    blocks.put(x, y, red)
    displayBlockGraphics(blocks)
    blocks.put(x, y, black)
    direction = randint(0, 3) # variable
    if direction == 0:
      x = min([x + 1, 39])
    elif direction == 1:
      x = max([x - 1, 0])
    elif direction == 2:
      y = min([y + 1, 29])
    elif direction == 3:
      y = max([y - 1, 0])
    # end if
  # end while
# end main

main()
