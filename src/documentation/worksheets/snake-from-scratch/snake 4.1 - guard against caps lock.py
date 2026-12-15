# c9b71d76fef8b8e7f0b6174a10e882c05a9cf41d08182160b3a413d0b12e4eb7 Python with Elan 3.0.0-alpha valid

def main() -> None:
  head = 620 # variable definition
  snake = [698, 658, 659, 619, head] # variable definition
  direction = "d" # variable definition
  while True:
    display(snake)
    sleep_ms(150)
    key = getKey().lowerCase() # variable definition
    if key != "":
      direction = key # assignment
    # end if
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
