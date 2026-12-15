# 392390396e9719c379d8e1dcf957ccd68df8c848cae517fe284d3a03bce2b9df Python with Elan 3.0.0-alpha valid

def main() -> None:
  head = 620 # variable definition
  snake = [698, 658, 659, 619, head] # variable definition
  direction = "d" # variable definition
  while True:
    display(snake)
    sleep_ms(150)
    head = getAdjacentBlock(head, direction) # assignment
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

def getAdjacentBlock(block: int, direction: str) -> int: # function
  adj = block + 1 # variable definition
  return adj
# end function

class Test_getAdjacentBlock(unittest.TestCase):
 def test_getAdjacentBlock(self: Test_getAdjacentBlock) -> None:
  self.assertEqual(getAdjacentBlock(621, "w"), 581)
  self.assertEqual(getAdjacentBlock(621, "a"), 620)
  self.assertEqual(getAdjacentBlock(621, "s"), 661)
  self.assertEqual(getAdjacentBlock(621, "d"), 622)
# end test

main()
