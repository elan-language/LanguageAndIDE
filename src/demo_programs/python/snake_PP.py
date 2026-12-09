# db5c18e36a4bf414cefc4e23c6808218dee0315e032355cc6661cebe299a161e Python with Elan 3.0.0-alpha valid

def main() -> None:
  head = 620 # variable definition
  snake = [619, head] # variable definition
  direction = "d" # variable definition
  apple = -1 # variable definition
  gameOn = True # variable definition
  while gameOn:
    if apple == -1:
      apple = randint(0, 1200) # assignment
    # end if
    display(snake, apple)
    sleep_ms(150)
    key = getKey().lowerCase() # variable definition
    if isValid(key):
      direction = key # assignment
    # end if
    head = getAdjacentBlock(head, direction) # assignment
    if (head == -1) or snake.contains(head):
      gameOn = False # assignment
    # end if
    snake.append(head)
    if head == apple:
      apple = -1 # assignment
    else:
      snake.removeAt(0)
    # end if
  # end while
  print(f"Game Over! Score: {snake.length() - 2}")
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
  return (key != "") and ("wasd".contains(key))
# end function

class Test_isValid(unittest.TestCase):
 def test_isValid(self: Test_isValid) -> None:
  self.assertEqual(isValid("w"), True)
  self.assertEqual(isValid(""), False)
  self.assertEqual(isValid("x"), False)
# end test

def getAdjacentBlock(block: int, direction: str) -> int: # function
  adj = -1 # variable definition
  if (direction == "d") and ((block % 40) < 39):
    adj = block + 1 # assignment
  elif (direction == "s") and (block < 1160):
    adj = block + 40 # assignment
  elif (direction == "w") and (block > 39):
    adj = block - 40 # assignment
  elif (direction == "a") and ((block % 40) > 0):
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
  self.assertEqual(getAdjacentBlock(119, "d"), -1)
  self.assertEqual(getAdjacentBlock(600, "a"), -1)
  self.assertEqual(getAdjacentBlock(7, "w"), -1)
  self.assertEqual(getAdjacentBlock(1190, "s"), -1)
# end test

main()
