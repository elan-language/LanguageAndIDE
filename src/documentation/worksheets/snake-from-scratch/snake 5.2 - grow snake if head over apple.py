# b22846a6fcc45789e8e8d14f093908888ec42a8a2be9908be6891b1095b6e20c Python with Elan 3.0.0-alpha valid

def main() -> None:
  head = 620 # variable definition
  snake = [698, 658, 659, 619, head] # variable definition
  direction = "d" # variable definition
  apple = randint(0, 1200) # variable definition
  while True:
    display(snake, apple)
    sleep_ms(150)
    key = getKey().lowerCase() # variable definition
    if isValid(key):
      direction = key # assignment
    # end if
    head = getAdjacentBlock(head, direction) # assignment
    snake.append(head)
    if head != apple:
      snake.removeAt(0)
    # end if
  # end while
# end main

def display(snake: list[int], apple: int) -> None: # procedure
  bg = BlockGraphics() # variable definition
  for segment in snake:
    bg.putBlockNo(segment, green)
  # end for
  bg.putBlockNo(apple, red)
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
