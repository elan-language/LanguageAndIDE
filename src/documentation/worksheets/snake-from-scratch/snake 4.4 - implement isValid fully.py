# 2ea2baffa4e957a8f61e703486a44ba0ae5b3ca91e9d24d93eb91c4d490b6cd3 Python with Elan 3.0.0-alpha valid

def main() -> None:
  head = 620 # variable definition
  snake = [698, 658, 659, 619, head] # variable definition
  direction = "d" # variable definition
  while True:
    display(snake)
    sleep_ms(150)
    key = getKey().lowerCase() # variable definition
    if isValid(key):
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

def isValid(key: str) -> bool: # function
  return key != "" and "wasd".contains(key)
# end function

class Test_isValid(unittest.TestCase):
 def test_isValid(self: Test_isValid) -> None:
  self.assertEqual(isValid("w"), True)
  self.assertEqual(isValid(""), False)
  self.assertEqual(isValid("x"), False)
# end test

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
