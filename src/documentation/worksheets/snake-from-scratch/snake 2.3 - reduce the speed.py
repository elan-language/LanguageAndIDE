# b49566d3fc21939b9b5507243522b55576621cbf1d36e5c49731ac67b08359f7 Python with Elan 3.0.0-alpha valid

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
  # end while
# end main

main()
