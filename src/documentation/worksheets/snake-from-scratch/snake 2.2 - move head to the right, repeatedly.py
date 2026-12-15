# ba051a8ca3d0b5db9b0c9360b698a4b1ee615638aa2716db4af9873e9fbb66c7 Python with Elan 3.0.0-alpha valid

def main() -> None:
  bg = BlockGraphics() # variable definition
  head = 620 # variable definition
  snake = [698, 658, 659, 619, head] # variable definition
  while True:
    for segment in snake:
      bg.putBlockNo(segment, green)
    # end for
    displayBlockGraphics(bg)
    head = head + 1 # assignment
    snake.append(head)
  # end while
# end main

main()
