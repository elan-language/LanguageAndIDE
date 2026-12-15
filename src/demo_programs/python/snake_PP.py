# bee0788b3e6336c4b59289cd7aadcbe7393349677a28aa16ee738c4d3d205ba5 Python with Elan 1.0.0-beta valid

def main() -> None:
  head = 620 # variable
  snake = [619, head] # variable
  direction = "d" # variable
  apple = -1 # variable
  gameOn = True # variable
  while gameOn:
    if apple == -1:
      apple = randint(0, 1200)
    # end if
    display(snake, apple)
    sleep_ms(150)
    key = getKey().lowerCase() # variable
    if isValid(key):
      direction = key
    # end if
    head = getAdjacentBlock(head, direction)
    if (head == -1) or snake.contains(head):
      gameOn = False
    # end if
    snake.append(head)
    if head == apple:
      apple = -1
    else:
      snake.removeAt(0)
    # end if
  # end while
  print(f"Game Over! Score: {snake.length() - 2}")
# end main

def display(snake: list[int], apple: int) -> None: # procedure
  bg = BlockGraphics() # variable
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
  adj = -1 # variable
  if direction == "d" and block % 40 < 39:
    adj = block + 1
  elif direction == "s" and block < 1160:
    adj = block + 40
  elif direction == "w" and block > 39:
    adj = block - 40
  elif direction == "a" and block % 40 > 0:
    adj = block - 1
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
