# 3c3d40d858383d7d9b86c828228fcffd58c59b39026891092dd9817f1aac0553 Python with Elan 3.0.0-alpha valid

def main() -> None:
  head = 620 # variable definition
  snake = [698, 658, 659, 619, head] # variable definition
  while True:
    display(snake)
    sleep_ms(150)
    head = head + 1 # assignment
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

main()
