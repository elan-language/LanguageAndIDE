# ea29952254cdd04f1cb983f952808eb5ce00977bdcf70f2f1e6480f34411be09 Python with Elan 3.0.0-alpha valid

def main() -> None:
  head = 620 # variable definition
  snake = [698, 658, 659, 619, head] # variable definition
  while True:
    bg = BlockGraphics() # variable definition
    for segment in snake:
      bg.putBlockNo(segment, green)
    # end for
    displayBlockGraphics(bg)
    sleep_ms(150)
    head = head + 1 # assignment
    snake.append(head)
    snake.removeAt(0)
  # end while
# end main

main()
