# 02499d52a91d874197e479b8c7cfb7709f51599dfbb4ae18dcc2c8fca4ab0d03 Python with Elan 3.0.0-alpha valid

width = 40

height = 30

def main() -> None:
  game = Game() # variable definition
  while game.isOn:
    game.clockTick(getKey())
    blocks = BlockGraphics() # variable definition
    game.updateBlocks(blocks)
    displayBlockGraphics(blocks)
    sleep_ms(150)
  # end while
  print(f"Game Over! Score: {game.score()}")
# end main

class Game :
  def __init__(self: Game) -> None:
    self._snake = Snake(620) # assignment
    self._currentDir = "d" # assignment
    self._apple = -1 # assignment
    self._newAppleNeeded = True # assignment
    self.isOn = True # assignment
  # end constructor

  _snake: Snake # private

  _currentDir: str # private

  _apple: int # private

  _newAppleNeeded: bool # private

  isOn: bool

  def newAppleIfNeeded(self: Game) -> None:
    while self._newAppleNeeded or self._snake.bodyCovers(self._apple):
      self._apple = randint(0, width*height - 1) # assignment
      self._newAppleNeeded = False # assignment
    # end while
  # end procedure

  def clockTick(self: Game, key: str) -> None:
    self.newAppleIfNeeded()
    self.setDirectionIfKeyPress(key)
    #  TODO 3502
    snake = self._snake # variable definition
    snake.moveHead(self._currentDir)
    if snake.bodyCovers(self._apple):
      self._newAppleNeeded = True # assignment
    elif not snake.dead:
      snake.moveTail()
    # end if
    if snake.dead:
      self.isOn = False # assignment
    # end if
  # end procedure

  def updateBlocks(self: Game, blocks: BlockGraphics) -> None:
    #  TODO 3502
    snake = self._snake # variable definition
    snake.addToBlocks(blocks)
    blocks.putBlockNo(self._apple, red)
  # end procedure

  def setDirectionIfKeyPress(self: Game, key: str) -> None:
    if not key.equals("") and "wasd".contains(key):
      self._currentDir = key # assignment
    # end if
  # end procedure

  def score(self: Game) -> int:
    return self._snake.length() - 2
  # end function

  def toString(self: Game) -> str:
    return "undefined"
  # end function

# end class

class Snake :
  def __init__(self: Snake, head: int) -> None:
    self.head = head # assignment
    self._body = [self.head - 1, self.head] # assignment
    self.dead = False # assignment
  # end constructor

  head: int

  _body: list[int] # private

  dead: bool

  def moveHead(self: Snake, dir: str) -> None:
    newCol = self.head % width # variable definition
    newRow = divAsInt(self.head, width) # variable definition
    if dir.equals("w"):
      newRow = newRow - 1 # assignment
    elif dir.equals("a"):
      newCol = newCol - 1 # assignment
    elif dir.equals("s"):
      newRow = newRow + 1 # assignment
    elif dir.equals("d"):
      newCol = newCol + 1 # assignment
    # end if
    self.head = -1 # assignment
    if (newCol >= 0) and (newCol < width) and (newRow >= 0) and (newRow < height):
      self.head = newRow*width + newCol # assignment
    # end if
    if (self.head == -1) or self._body.contains(self.head):
      self.dead = True # assignment
    else:
      #  3502
      body = self._body # variable definition
      body.append(self.head)
    # end if
  # end procedure

  def moveTail(self: Snake) -> None:
    # 3502
    body = self._body # variable definition
    body.removeAt(0)
  # end procedure

  def addToBlocks(self: Snake, blocks: BlockGraphics) -> None:
    for block in self._body:
      blocks.putBlockNo(block, green)
    # end for
  # end procedure

  def bodyCovers(self: Snake, sq: int) -> bool:
    return self._body.contains(sq)
  # end function

  def length(self: Snake) -> int:
    return self._body.length()
  # end function

  def toString(self: Snake) -> str:
    return f"a Snake"
  # end function

# end class

main()
