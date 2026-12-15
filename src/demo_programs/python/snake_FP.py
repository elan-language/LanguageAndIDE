# c4b9a7706772363668b307ff519b4d85089417733f84847f4e16698ed994c738 Python with Elan 1.0.0-beta valid

# Use the W,A,S,D keys to change Snake direction

width = 40

height = 30

def main() -> None:
  rnd = Random() # variable
  rnd.initialiseFromClock()
  game = Game(rnd) # variable
  while game.isOn:
    game = withNewApple(game) if game.apple == -1 else game
    blocks = BlockGraphics() # variable
    blocks = updateGraphics(game, blocks)
    displayBlockGraphics(blocks)
    sleep_ms(150)
    game = clockTick(game, getKey())
  # end while
  print(f"Game Over! Score: {score(game)}")
# end main

def clockTick(g: Game, k: str) -> Game: # function
  g2 = g if k == "" else g.with_key(k) # variable
  g3 = moveSnake(g2) # variable
  g4 = eatAppleIfPoss(g3) # variable
  return g4.with_isOn(False) if gameOver(g4) else g4
# end function

def updateGraphics(g: Game, bg: BlockGraphics) -> BlockGraphics: # function
  bg2 = g.body.reduce(bg, lambda b, bl : b.withPutBlockNo(bl, green)) # variable
  return bg2.withPutBlockNo(g.apple, red)
# end function

def score(g: Game) -> int: # function
  return g.body.length() - 1
# end function

def moveSnake(g: Game) -> Game: # function
  k = g.key # variable
  col = g.head % width # variable
  row = divAsInt(g.head, width) # variable
  newCol = col - 1 if k == "a" else (col + 1 if k == "d" else col) # variable
  newRow = row - 1 if k == "w" else (row + 1 if k == "s" else row) # variable
  inBounds = newCol >= 0 and newCol < width and newRow >= 0 and newRow < height # variable
  newHead = newRow*width + newCol if inBounds else -1 # variable
  return g.with_isOn(False) if newHead == -1 or selfCollision(newHead, g) else g.with_body(g.body.withAppend(newHead)).with_head(newHead)
# end function

def eatAppleIfPoss(g: Game) -> Game: # function
  return withNewApple(g) if headOverApple(g) else g.with_body(g.body.withRemoveAt(0))
# end function

def headOverApple(g: Game) -> bool: # function
  return g.head == g.apple
# end function

def gameOver(g: Game) -> bool: # function
  # TODO not currently checking for self-collision
  return hasHitEdge(g)
# end function

def selfCollision(newHead: int, g: Game) -> bool: # function
  return g.body.contains(newHead)
# end function

def hasHitEdge(g: Game) -> bool: # function
  return g.head == -1
# end function

def appleIsUnderBody(g: Game) -> bool: # function
  return g.body.contains(g.apple)
# end function

def withNewApple(g: Game) -> Game: # function
  apple2 = g.rnd.asInt(0, width*height - 1) # variable
  rnd2 = g.rnd.nextGen() # variable
  g2 = g.with_apple(apple2).with_rnd(rnd2) # variable
  return g2 if not appleIsUnderBody(g2) else withNewApple(g)
# end function

class Game :
  def __init__(self: Game, rnd: Random) -> None:
    self.head = 620
    self.body = [self.head - 1, self.head]
    self.key = "d"
    self.isOn = True
    self.apple = -1
    self.rnd = rnd
  # end constructor

  head: int

  body: list[int]

  apple: int

  isOn: bool

  rnd: Random

  key: str

  def toString(self: Game) -> str:
    return "a Game"
  # end function

  def with_head(self: Game, head: int) -> Game:
    return copyWith(self, "head", head)
  # end function

  def with_body(self: Game, body: list[int]) -> Game:
    return copyWith(self, "body", body)
  # end function

  def with_apple(self: Game, apple: int) -> Game:
    return copyWith(self, "apple", apple)
  # end function

  def with_isOn(self: Game, isOn: bool) -> Game:
    return copyWith(self, "isOn", isOn)
  # end function

  def with_rnd(self: Game, rnd: Random) -> Game:
    return copyWith(self, "rnd", rnd)
  # end function

  def with_key(self: Game, key: str) -> Game:
    return copyWith(self, "key", key)
  # end function

# end class

main()
