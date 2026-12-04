# d77a38533ef83f0384acfbbddc1ed18c23df167be3d2b71681b667abf5647305 Python with Elan 3.0.0-alpha valid

def main() -> None:
  rng = Random() # variable definition
  rng.initialiseFromClock()
  grid = initialGrid(rng) # variable definition
  while True:
    displayBlockGraphics(grid)
    grid = nextGeneration(grid) # assignment
    sleep_ms(50)
  # end while
# end main

def initialGrid(rng: Random) -> BlockGraphics: # function
  grid = BlockGraphics() # variable definition
  cells = range(0, 1199) # variable definition
  return cells.reduce((grid, rng), initialCell).item_0
# end function

def initialCell(acc: tuple[BlockGraphics, Random], cell: int) -> tuple[BlockGraphics, Random]: # function
  bg = acc.item_0 # variable definition
  rng = acc.item_1 # variable definition
  colour = blackOrWhite(rng) # variable definition
  return (bg.withPutBlockNo(cell, colour), rng.nextGen())
# end function

class Test_initialGrid(unittest.TestCase):
 def test_initialGrid(self: Test_initialGrid) -> None:
  grid = initialGrid(Random()) # variable definition
  self.assertEqual(grid.get(0, 0), black)
  self.assertEqual(grid.get(1, 0), white)
  self.assertEqual(grid.get(2, 0), black)
  self.assertEqual(grid.get(0, 1), white)
  self.assertEqual(grid.get(1, 1), black)
  self.assertEqual(grid.get(2, 1), white)
  self.assertEqual(grid.get(0, 2), black)
  self.assertEqual(grid.get(1, 2), white)
  self.assertEqual(grid.get(2, 2), black)
# end test

def blackOrWhite(rng: Random) -> int: # function
  return white if rng.asFloat() > 0.5 else black
# end function

class Test_blackOrWhite(unittest.TestCase):
 def test_blackOrWhite(self: Test_blackOrWhite) -> None:
  rng0 = Random() # variable definition
  rng1 = rng0.nextGen() # variable definition
  rng2 = rng1.nextGen() # variable definition
  rng3 = rng2.nextGen() # variable definition
  self.assertEqual(blackOrWhite(rng0), black)
  self.assertEqual(blackOrWhite(rng1), white)
  self.assertEqual(blackOrWhite(rng2), black)
  self.assertEqual(blackOrWhite(rng3), black)
# end test

def x(cell: int) -> int: # function
  return cell % 40
# end function

def y(cell: int) -> int: # function
  return divAsInt(cell, 40)
# end function

def cellNo(x: int, y: int) -> int: # function
  return y*40 + x
# end function

def north(cell: int) -> int: # function
  x = x(cell) # variable definition
  y = y(cell) # variable definition
  y2 = 29 if y == 0 else y - 1 # variable definition
  return cellNo(x, y2)
# end function

class Test_north(unittest.TestCase):
 def test_north(self: Test_north) -> None:
  self.assertEqual(north(124), 84)
  self.assertEqual(north(0), 1160)
  self.assertEqual(north(39), 1199)
  self.assertEqual(north(1199), 1159)
  self.assertEqual(north(1160), 1120)
# end test

def south(cell: int) -> int: # function
  x = x(cell) # variable definition
  y = y(cell) # variable definition
  y2 = 0 if y == 29 else y + 1 # variable definition
  return cellNo(x, y2)
# end function

class Test_south(unittest.TestCase):
 def test_south(self: Test_south) -> None:
  self.assertEqual(south(124), 164)
  self.assertEqual(south(0), 40)
  self.assertEqual(south(39), 79)
  self.assertEqual(south(1199), 39)
  self.assertEqual(south(1160), 0)
# end test

def east(cell: int) -> int: # function
  x = x(cell) # variable definition
  y = y(cell) # variable definition
  x2 = 0 if x == 39 else x + 1 # variable definition
  return cellNo(x2, y)
# end function

class Test_east(unittest.TestCase):
 def test_east(self: Test_east) -> None:
  self.assertEqual(east(124), 125)
  self.assertEqual(east(0), 1)
  self.assertEqual(east(39), 0)
  self.assertEqual(east(1199), 1160)
  self.assertEqual(east(1160), 1161)
# end test

def west(cell: int) -> int: # function
  x = x(cell) # variable definition
  y = y(cell) # variable definition
  x2 = 39 if x == 0 else x - 1 # variable definition
  return cellNo(x2, y)
# end function

class Test_west(unittest.TestCase):
 def test_west(self: Test_west) -> None:
  self.assertEqual(west(124), 123)
  self.assertEqual(west(0), 39)
  self.assertEqual(west(39), 38)
  self.assertEqual(west(1199), 1198)
  self.assertEqual(west(1160), 1199)
# end test

def northEast(cell: int) -> int: # function
  return north(east(cell))
# end function

class Test_northEast(unittest.TestCase):
 def test_northEast(self: Test_northEast) -> None:
  self.assertEqual(northEast(124), 85)
  self.assertEqual(northEast(0), 1161)
  self.assertEqual(northEast(39), 1160)
  self.assertEqual(northEast(1199), 1120)
  self.assertEqual(northEast(1160), 1121)
# end test

def northWest(cell: int) -> int: # function
  return north(west(cell))
# end function

class Test_northWest(unittest.TestCase):
 def test_northWest(self: Test_northWest) -> None:
  self.assertEqual(northWest(124), 83)
  self.assertEqual(northWest(0), 1199)
  self.assertEqual(northWest(39), 1198)
  self.assertEqual(northWest(1199), 1158)
  self.assertEqual(northWest(1160), 1159)
# end test

def southEast(cell: int) -> int: # function
  return south(east(cell))
# end function

class Test_southEast(unittest.TestCase):
 def test_southEast(self: Test_southEast) -> None:
  self.assertEqual(southEast(124), 165)
  self.assertEqual(southEast(0), 41)
  self.assertEqual(southEast(39), 40)
  self.assertEqual(southEast(1199), 0)
  self.assertEqual(southEast(1160), 1)
# end test

def southWest(cell: int) -> int: # function
  return south(west(cell))
# end function

class Test_southWest(unittest.TestCase):
 def test_southWest(self: Test_southWest) -> None:
  self.assertEqual(southWest(124), 163)
  self.assertEqual(southWest(0), 79)
  self.assertEqual(southWest(39), 78)
  self.assertEqual(southWest(1199), 38)
  self.assertEqual(southWest(1160), 39)
# end test

def neighbourCells(c: int) -> list[int]: # function
  return [northWest(c), north(c), northEast(c), west(c), east(c), southWest(c), south(c), southEast(c)]
# end function

class Test_neighbourCells(unittest.TestCase):
 def test_neighbourCells(self: Test_neighbourCells) -> None:
  self.assertEqual(neighbourCells(124), [83, 84, 85, 123, 125, 163, 164, 165])
# end test

def liveNeighbours(grid: BlockGraphics, cell: int) -> int: # function
  neighbours = neighbourCells(cell) # variable definition
  return neighbours.filter(lambda c : grid.getBlockNo(c) == black).length()
# end function

class Test_liveNeighbours(unittest.TestCase):
 def test_liveNeighbours(self: Test_liveNeighbours) -> None:
  grid = initialGrid(Random()) # variable definition
  live = liveNeighbours(grid, 41) # variable definition
  self.assertEqual(live, 4)
# end test

def willLive(cell: int, liveNeighbours: int) -> bool: # function
  return ((cell == black) and (liveNeighbours > 1) and (liveNeighbours < 4)) or ((cell == white) and (liveNeighbours == 3))
# end function

class Test_willLive(unittest.TestCase):
 def test_willLive(self: Test_willLive) -> None:
  self.assertEqual(willLive(white, 0), False)
  self.assertEqual(willLive(white, 1), False)
  self.assertEqual(willLive(white, 2), False)
  self.assertEqual(willLive(white, 3), True)
  self.assertEqual(willLive(white, 4), False)
  self.assertEqual(willLive(white, 5), False)
  self.assertEqual(willLive(white, 6), False)
  self.assertEqual(willLive(white, 7), False)
  self.assertEqual(willLive(white, 8), False)
  self.assertEqual(willLive(black, 0), False)
  self.assertEqual(willLive(black, 1), False)
  self.assertEqual(willLive(black, 2), True)
  self.assertEqual(willLive(black, 3), True)
  self.assertEqual(willLive(black, 4), False)
  self.assertEqual(willLive(black, 5), False)
  self.assertEqual(willLive(black, 6), False)
  self.assertEqual(willLive(black, 7), False)
  self.assertEqual(willLive(black, 8), False)
# end test

def nextCellValue(grid: BlockGraphics, cell: int) -> int: # function
  live = willLive(grid.getBlockNo(cell), liveNeighbours(grid, cell)) # variable definition
  return black if live else white
# end function

def updateCellValue(oldGrid: BlockGraphics, newGrid: BlockGraphics, cell: int) -> BlockGraphics: # function
  return newGrid.withPutBlockNo(cell, nextCellValue(oldGrid, cell))
# end function

class Test_nextCellValue(unittest.TestCase):
 def test_nextCellValue(self: Test_nextCellValue) -> None:
  grid = initialGrid(Random()) # variable definition
  nxt = nextCellValue(grid, 41) # variable definition
  self.assertEqual(nxt, white)
# end test

def nextGeneration(oldGrid: BlockGraphics) -> BlockGraphics: # function
  emptyGrid = BlockGraphics() # variable definition
  return range(0, 1199).reduce(emptyGrid, lambda newGrid, c : updateCellValue(oldGrid, newGrid, c))
# end function

main()
