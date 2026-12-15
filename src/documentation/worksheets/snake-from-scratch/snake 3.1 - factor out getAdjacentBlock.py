# 1141b30658c79f165310067c68e0f668adbb74049fe730a11d967ab82a7bd961 Python with Elan 3.0.0-alpha valid

def main() -> None:
  head = 620 # variable definition
  snake = [698, 658, 659, 619, head] # variable definition
  while True:
    display(snake)
    sleep_ms(150)
    head = getAdjacentBlock(head) # assignment
    snake.append(head)
    snake.removeAt(0)
  # end while
# end main

def display(snake: list[int]) -> None: # procedure
  bg = BlockGraphics() # variable definition
  for segment in snake:
    bg.putBlockNo(segment, green)
  # end for
  displayBlockGraphics(bg)
# end procedure

def getAdjacentBlock(block: int) -> int: # function
  adj = block + 1 # variable definition
  return adj
# end function

main()
