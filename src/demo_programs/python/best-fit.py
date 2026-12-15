# fb597b33fe8ee1491e4d0d87c45d81a15f434e1ed841c77124d70fce47e4c9b4 Python with Elan 1.0.0-beta valid

def bestFitLine(points: list[Point]) -> tuple[float, float]: # function
  sumX = points.sumBy(lambda p : p.x) # variable
  sumXsq = points.sumBy(lambda p : p.x*p.x) # variable
  sumY = points.sumBy(lambda p : p.y) # variable
  sumXY = points.sumBy(lambda p : p.x*p.y) # variable
  n = points.length() # variable
  a = (sumY*sumXsq - sumX*sumXY)/(n*sumXsq - sumX*sumX) # variable
  b = (n*sumXY - sumX*sumY)/(n*sumXsq - sumX*sumX) # variable
  return (a, b)
# end function

def newPoint(x: float, y: float) -> Point: # function
  return Point(x, y)
# end function

class Point :
  def __init__(self: Point, x: float, y: float) -> None:
    self.x = x
    self.y = y
  # end constructor

  x: float

  y: float

  def toString(self: Point) -> str:
    return f"Point {self.x}, {self.y}"
  # end function

# end class

class Test_bestFit(unittest.TestCase):
 def test_bestFit(self: Test_bestFit) -> None:
  l1 = [newPoint(0.71, 1.12), newPoint(3.56, 5.36), newPoint(7.83, 9.04)] # variable
  a_b = bestFitLine(l1) # variable
  a = a_b.item_0 # variable
  b = a_b.item_1 # variable
  self.assertEqual(a.round(3), 0.766)
  self.assertEqual(b.round(3), 1.093)
# end test

class Test_bestFit_empty(unittest.TestCase):
 def test_bestFit_empty(self: Test_bestFit_empty) -> None:
  l1 = list[Point]() # variable
  a_b = bestFitLine(l1) # variable
  # NaN means 'Not A Number"
  self.assertEqual(a_b.toString(), "(NaN, NaN)")
# end test
