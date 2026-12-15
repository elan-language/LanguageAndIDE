# 754a4826e360344ebd594e8becaaa68f2f6bf608393e16680a8eeda152877c71 Python with Elan 3.0.0-alpha valid

def main() -> None:
  bg = BlockGraphics() # variable definition
  snake = [698, 658, 659, 619, 620] # variable definition
  for segment in snake:
    bg.putBlockNo(segment, green)
  # end for
  displayBlockGraphics(bg)
# end main

main()
