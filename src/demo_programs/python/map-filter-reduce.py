# 633513da70fb0ebfa500ff13a66a05a3bb015358c19f0d2f9f732e9bff7c15a0 Python with Elan 1.0.0-beta valid

class Test_Map_Filter_Reduce(unittest.TestCase):
 def test_Map_Filter_Reduce(self: Test_Map_Filter_Reduce) -> None:
  nums = [2.22, 5.37, 8.97, 7.53, 8.2, 9.43, 7.74, 7.03, 9.62, 2.5] # variable
  self.assertEqual(nums.filter(lessThan5), [2.22, 2.5])
  self.assertEqual(nums.map(cube), [10.94, 154.85, 721.73, 426.96, 551.37, 838.56, 463.68, 347.43, 890.28, 15.63])
  self.assertEqual(nums.reduce(1.0, product).floor(), 81480107)
  self.assertEqual(nums.filter(lessThan5).map(inverse), [0.45, 0.4])
  self.assertEqual(nums.filter(lessThan5).map(inverse).map(asString).reduce("results: ", concat), "results: 0.45|0.4|")
# end test

def lessThan5(n: float) -> bool:
  return n < 5
# end function

def cube(n: float) -> float:
  return pow(n, 3).round(2)
# end function

def inverse(n: float) -> float:
  return (1/n).round(2)
# end function

def asString(n: float) -> str:
  return f"{n}|"
# end function

def product(x: float, y: float) -> float:
  return (x*y)
# end function

def concat(a: str, b: str) -> str:
  return a + b
# end function
