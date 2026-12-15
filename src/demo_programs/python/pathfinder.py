# a90e4a0f3d67b4441e388652b6cfbfdcf52c420edd52376a5cde5bd190135667 Python with Elan 1.0.0-beta valid

def main() -> None:
  start = Point(5, 5) # variable
  destination = Point(34, 24) # variable
  percentRocks = inputIntBetween("Enter % rocks (0-100): ", 0, 100) # variable
  clearPrintedText()
  rocks = list[Point]() # variable
  nodes = list[Node]() # variable
  createRocksAndNodes(percentRocks, rocks, nodes, start, destination)
  gr = initialiseGraphics(start, destination, rocks) # variable
  displayBlockGraphics(gr)
  solver = Solver(nodes, start, destination) # variable
  while True:
    k = inputStringFromOptions(algPrompt, ["a", "d", "h"]) # variable
    clearPrintedText()
    alg = getAlgFromLetter(k) # variable
    runSolver(gr, start, destination, rocks, solver, alg)
  # end while
# end main

def runSolver(gr: BlockGraphics, start: Point, destination: Point, rocks: list[Point], solver: Solver, alg: Algorithm) -> None: # procedure
  solver.initialise(alg)
  gr2 = initialiseGraphics(start, destination, rocks) # variable
  while solver.running:
    solver.visitNextPoint()
    gr2 = addVisited(gr2, solver.getLastVisited())
    displayBlockGraphics(gr2)
    sleep_ms(0)
  # end while
  if solver.getLastVisited().equals(destination):
    rl = solver.getRouteAndLength() # variable
    route = rl.item_0 # variable
    length = rl.item_1 # variable
    gr2 = addRoute(gr2, route)
    displayBlockGraphics(gr2)
    printNoLine(f"Length of route: {length.round(2)} ")
  else:
    printNoLine("No path found. ")
  # end if
# end procedure

def createRocksAndNodes(percentRocks: int, rocks: list[Point], nodes: list[Node], start: Point, dest: Point) -> None: # procedure
  for x in range(0, 40):
    for y in range(1, 30):
      p = Point(x, y) # variable
      if p.equals(start):
        nodes.append(Node(p, 0, p.minDistTo(dest)))
      elif p.equals(dest):
        nodes.append(Node(p, infinity, 0))
      elif random() < divAsFloat(percentRocks, 100):
        rocks.append(p)
      else:
        nodes.append(Node(p, infinity, p.minDistTo(dest)))
      # end if
    # end for
  # end for
# end procedure

def initialiseGraphics(start: Point, dest: Point, rocks: list[Point]) -> BlockGraphics: # function
  gr = BlockGraphics() # variable
  for rock in rocks:
    gr = gr.withPut(rock.x, rock.y, black)
  # end for
  gr = gr.withPut(start.x, start.y, green)
  gr = gr.withPut(dest.x, dest.y, red)
  return gr
# end function

def withPut(graphics: list[list[int]], x: int, y: int, colour: int) -> list[list[int]]: # function
  return graphics.withPut(x, graphics[x].withPut(y, colour))
# end function

def addVisited(gr: BlockGraphics, visited: Point) -> BlockGraphics: # function
  return gr.withPut(visited.x, visited.y, lightBlue)
# end function

def addRoute(gr: BlockGraphics, route: list[Point]) -> BlockGraphics: # function
  gr2 = gr # variable
  for p in route:
    gr2 = gr2.withPut(p.x, p.y, orange)
  # end for
  start = route[0] # variable
  dest = route[route.length() - 1] # variable
  gr2 = gr2.withPut(start.x, start.y, green)
  gr2 = gr2.withPut(dest.x, dest.y, red)
  return gr2
# end function

class Solver :
  def __init__(self: Solver, nodes: list[Node], start: Point, destination: Point) -> None:
    self.nodes = nodes
    self.start = start
    self.destination = destination
    self.current = Node(emptyPoint(), 0, 0)
    self.alg = Algorithm.dijkstra
    self.running = False
  # end constructor

  def toString(self: Solver) -> str:
    return "A Solver"
  # end function

  nodes: list[Node]

  start: Point

  destination: Point

  current: Node

  alg: Algorithm

  running: bool

  # TODO can this go into the constructor ?
  def initialise(self: Solver, alg: Algorithm) -> None:
    self.alg = alg
    self.current = Node(self.start, 0, infinity)
    self.running = True
    for node in self.nodes:
      node.setDistanceFromStart(infinity)
      node.setVia(emptyPoint())
      node.setVisited(False)
    # end for
  # end procedure

  def visitNextPoint(self: Solver) -> None:
    self.updateNeighbours()
    self.current = self.nextNodeToVisit()
    if self.current.isEmpty or self.current.point.equals(self.destination):
      self.running = False
    else:
      current = self.current # variable
      current.setVisited(True)
    # end if
  # end procedure

  def updateNeighbours(self: Solver) -> None:
    distToCurrent = self.current.distFromStart # variable
    currentPoint = self.current.point # variable
    for neighbour in self.currentNeighbours():
      distViaCurrent = distToCurrent + currentPoint.minDistTo(neighbour.point) # variable
      if distViaCurrent < neighbour.distFromStart:
        neighbour.setVia(currentPoint)
        neighbour.setDistanceFromStart(distViaCurrent)
      # end if
    # end for
  # end procedure

  def currentNeighbours(self: Solver) -> list[Node]:
    currentNode = self.current # variable
    currentPoint = currentNode.point # variable
    neighbours = list[Node]() # variable
    for p in currentPoint.neighbouringPoints():
      node = self.getNodeFor(p) # variable
      point = node.point # variable
      if not point.isEmpty:
        neighbours = neighbours.withAppend(node)
      # end if
    # end for
    return neighbours
  # end function

  def getNodeFor(self: Solver, p: Point) -> Node:
    matches = self.nodes.filter(lambda n : n.point.equals(p)) # variable
    return matches.head() if matches.length() == 1 else emptyNode()
  # end function

  def getLastVisited(self: Solver) -> Point:
    return self.current.point
  # end function

  def nextNodeToVisit(self: Solver) -> Node:
    lowestCostSoFar = infinity # variable
    lowestCostNode = emptyNode() # variable
    possibilities = self.nodes.filter(lambda nd : (not nd.visited) and (nd.distFromStart < infinity)) # variable
    for nd in possibilities:
      cost = self.calculateCost(nd) # variable
      if cost < lowestCostSoFar:
        lowestCostSoFar = cost
        lowestCostNode = nd
      # end if
    # end for
    return lowestCostNode
  # end function

  def calculateCost(self: Solver, node: Node) -> float:
    cost = 0.0 # variable
    fromStart = node.distFromStart # variable
    estToDest = node.estDistToDest # variable
    if self.alg == Algorithm.dijkstra:
      cost = fromStart
    elif self.alg == Algorithm.aStar:
      cost = fromStart + estToDest
    elif self.alg == Algorithm.heuristic:
      cost = estToDest
    # end if
    return cost
  # end function

  def getRouteAndLength(self: Solver) -> tuple[list[Point], float]:
    route = [self.destination] # variable
    length = 0.0 # variable
    node = self.getNodeFor(self.destination) # variable
    while not node.point.equals(self.start):
      previous = node.via # variable
      p = node.point # variable
      length = length + p.minDistTo(previous)
      route = route.withInsert(0, previous)
      node = self.getNodeFor(previous)
    # end while
    return (route, length)
  # end function

# end class

def emptyNode() -> Node: # function
  return Node(emptyPoint(), 0, 0)
# end function

class Node :
  def __init__(self: Node, p: Point, distFromStart: float, estDistToDest: float) -> None:
    if p.isEmpty:
      self.isEmpty = True
    # end if
    self.point = p
    self.visited = False
    self.distFromStart = distFromStart
    self.via = emptyPoint()
    self.estDistToDest = estDistToDest
    self.isEmpty = False
  # end constructor

  point: Point

  visited: bool

  distFromStart: float

  via: Point

  estDistToDest: float

  isEmpty: bool

  def setVisited(self: Node, value: bool) -> None:
    self.visited = value
  # end procedure

  def setDistanceFromStart(self: Node, d: float) -> None:
    self.distFromStart = d
  # end procedure

  def setVia(self: Node, p: Point) -> None:
    self.via = p
  # end procedure

  def toString(self: Node) -> str:
    return f"[{self.point.toString()} {self.visited} {self.distFromStart}]"
  # end function

# end class

def emptyPoint() -> Point: # function
  return Point(-1, -1)
# end function

class Point :
  def __init__(self: Point, x: int, y: int) -> None:
    self.isEmpty = False
    self.x = x
    self.y = y
    if (x < 0) or (y < 0):
      self.isEmpty = True
    # end if
  # end constructor

  def minDistTo(self: Point, p: Point) -> float:
    return sqrt(pow((p.x - self.x), 2) + pow((p.y - self.y), 2))
  # end function

  def isAdjacentTo(self: Point, p: Point) -> bool:
    return (self.minDistTo(p) == 1) or (self.minDistTo(p).round(4) == sqrt(2).round(4))
  # end function

  # Returns the 8 theoretically-neighbouring points, whether or not within bounds
  def neighbouringPoints(self: Point) -> list[Point]:
    return [Point(self.x - 1, self.y - 1), Point(self.x, self.y - 1), Point(self.x + 1, self.y - 1), Point(self.x - 1, self.y), Point(self.x + 1, self.y), Point(self.x - 1, self.y + 1), Point(self.x, self.y + 1), Point(self.x + 1, self.y + 1)]
  # end function

  x: int

  y: int

  isEmpty: bool

  def equals(self: Point, p: Point) -> bool:
    return (p.x == self.x) and (p.y == self.y)
  # end function

  def toString(self: Point) -> str:
    return f"{self.x},{self.y}"
  # end function

# end class

class Algorithm(Enum):
dijkstra = 1
aStar = 2
heuristic = 3
# end enum

# 'infinity' need only be larger than longest possible route

infinity = 2000.0

algPrompt = "Enter 'a' for A-star, 'd' for Dijkstra, 'h' for Heuristic"

lightBlue = 0x80abff

orange = 0xe97132

def getAlgFromLetter(letter: str) -> Algorithm: # function
  alg = Algorithm.heuristic # variable
  if letter == "a":
    alg = Algorithm.aStar
  elif letter == "d":
    alg = Algorithm.dijkstra
  # end if
  return alg
# end function

class Test_getAlgFromLetter(unittest.TestCase):
 def test_getAlgFromLetter(self: Test_getAlgFromLetter) -> None:
  self.assertEqual(getAlgFromLetter("a"), Algorithm.aStar)
  self.assertEqual(getAlgFromLetter("h"), Algorithm.heuristic)
  self.assertEqual(getAlgFromLetter("d"), Algorithm.dijkstra)
# end test

class Test_point(unittest.TestCase):
 def test_point(self: Test_point) -> None:
  p = Point(0, 0) # variable
  n = p.neighbouringPoints() # variable
  expected = [Point(-1, -1), Point(0, -1), Point(1, -1), Point(-1, 0), Point(1, 0), Point(-1, 1), Point(0, 1), Point(1, 1)] # variable
  self.assertEqual(n, expected)
# end test

main()
