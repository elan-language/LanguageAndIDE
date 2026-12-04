# ce91f93a16cb7f7b2462da5df9ad393b1e0099ae06cadf7ba817b121db8e2d6e Python with Elan 3.0.0-alpha valid

# Use the W,A,S,D keys to change Snake direction

width = 40

height = 30

def main() -> None:
  rnd = Random() # variable definition
  rnd.initialiseFromClock()
  game = Game(rnd) # variable definition
  while game.isOn:
    game = withNewApple(game) if game.apple == -1 else game # assignment
    blocks = BlockGraphics() # variable definition
    blocks = updateGraphics(game, blocks) # assignment
    displayBlockGraphics(blocks)
    sleep_ms(150)
    game = clockTick(game, getKey()) # assignment
  # end while
  print(f"Game Over! Score: {score(game)}")
# end main

def clockTick(g: Game, k: str) -> Game: # function
  g2 = g if k.equals("") else g.with_key(k) # variable definition
  g3 = moveSnake(g2) # variable definition
  g4 = eatAppleIfPoss(g3) # variable definition
  return g4.with_isOn(False) if gameOver(g4) else g4
# end function

def updateGraphics(g: Game, bg: BlockGraphics) -> BlockGraphics: # function
  bg2 = g.body.reduce(bg, lambda b, bl : b.withPutBlockNo(bl, green)) # variable definition
  return bg2.withPutBlockNo(g.apple, red)
# end function

def score(g: Game) -> int: # function
  return g.body.length() - 1
# end function

def moveSnake(g: Game) -> Game: # function
  k = g.key # variable definition
  col = g.head % width # variable definition
  row = divAsInt(g.head, width) # variable definition
  newCol = col - 1 if k.equals("a") else (col + 1 if k.equals("d") else col) # variable definition
  newRow = row - 1 if k.equals("w") else (row + 1 if k.equals("s") else row) # variable definition
  inBounds = (newCol >= 0) and (newCol < width) and (newRow >= 0) and (newRow < height) # variable definition
  newHead = newRow*width + newCol if inBounds else -1 # variable definition
  return g.with_isOn(False) if (newHead == -1) or selfCollision(newHead, g) else g.with_body(g.body.withAppend(newHead)).with_head(newHead)
# end function

def eatAppleIfPoss(g: Game) -> Game: # function
  return withNewApple(g) if headOverApple(g) else g.with_body(g.body.withRemoveAt(0))
# end function

def headOverApple(g: Game) -> bool: # function
  return g.head.equals(g.apple)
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
  apple2 = g.rnd.asInt(0, width*height - 1) # variable definition
  rnd2 = g.rnd.nextGen() # variable definition
  g2 = g.with_apple(apple2).with_rnd(rnd2) # variable definition
  return g2 if not appleIsUnderBody(g2) else withNewApple(g)
# end function

class Game :
  def __init__(self: Game, rnd: Random) -> None:
    self.head = 620 # assignment
    self.body = [self.head - 1, self.head] # assignment
    self.key = "d" # assignment
    self.isOn = True # assignment
    self.apple = -1 # assignment
    self.rnd = rnd # assignment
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
