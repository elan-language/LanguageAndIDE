# b9612455976dd531eb4a8e6548cc4629ed001181e1c5cc5043be4c44ebc9dba7 Python with Elan 3.0.0-alpha valid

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
  adj = -1 # variable definition
  if direction == "d":
    adj = block + 1 # assignment
  elif direction == "s":
    adj = block + 40 # assignment
  elif direction == "w":
    adj = block - 40 # assignment
  elif direction == "a":
    adj = block - 1 # assignment
  # end if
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
