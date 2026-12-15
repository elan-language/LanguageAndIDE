# 27f9c62691625c5de4cd0a06b65868ed4bc36773f99d98fcd899799ae6728d3a Python with Elan 3.0.0-alpha valid

def main() -> None:
  bg = BlockGraphics() # variable definition
  head = 620 # variable definition
  snake = [698, 658, 659, 619, head] # variable definition
  for segment in snake:
    bg.putBlockNo(segment, green)
  # end for
  displayBlockGraphics(bg)
# end main

main()
