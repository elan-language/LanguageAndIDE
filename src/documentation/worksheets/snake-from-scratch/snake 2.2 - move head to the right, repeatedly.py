# ba051a8ca3d0b5db9b0c9360b698a4b1ee615638aa2716db4af9873e9fbb66c7 Python with Elan 3.0.0-alpha valid

def main() -> None:
  bg = BlockGraphics() # variable
  head = 620 # variable
  snake = [698, 658, 659, 619, head] # variable
  while True:
    for segment in snake:
      bg.putBlockNo(segment, green)
    # end for
    displayBlockGraphics(bg)
    head = head + 1
    snake.append(head)
  # end while
# end main

main()
