# 9569bc393b967549e494532043e67479a828635a3680016d552b0c85635cb6cc Python with Elan 3.0.0-alpha valid

def factorial(n: int) -> int: # function
  return 1 if n < 2 else n*factorial(n - 1)
# end function

class Test_factorial(unittest.TestCase):
 def test_factorial(self: Test_factorial) -> None:
  self.assertEqual(factorial(2), 2)
  self.assertEqual(factorial(3), 6)
  self.assertEqual(factorial(7), 5040)
  self.assertEqual(factorial(10), 3628800)
  # edge cases:
  self.assertEqual(factorial(1), 1)
  self.assertEqual(factorial(0), 1)
# end test

def sum(li: list[float]) -> float: # function
  return 0.0 if li.length() == 0 else li.head() + sum(li.tail())
# end function

class Test_sum(unittest.TestCase):
 def test_sum(self: Test_sum) -> None:
  li = [3.1, 5.02, 4, 7.73, 9.9] # variable definition
  self.assertEqual(sum(li).round(2), 29.75)
  # edge cases: empty, and one element lists
  le = list[float]() # variable definition
  self.assertEqual(sum(le), 0)
  l1 = [0.6] # variable definition
  self.assertEqual(sum(l1), 0.6)
# end test

def reverse(li: list[float]) -> list[float]: # function
  return li if li.length() < 2 else reverse(li.tail()).withAppend(li.head())
# end function

class Test_reverse(unittest.TestCase):
 def test_reverse(self: Test_reverse) -> None:
  l = [3.1, 5.02, 4, 7.73, 9.9] # variable definition
  self.assertEqual(reverse(l), [9.9, 7.73, 4, 5.02, 3.1])
  # edge cases: empty, and one element lists
  le = list[float]() # variable definition
  self.assertEqual(reverse(le), le)
  l1 = [0.6] # variable definition
  self.assertEqual(reverse(l1), l1)
# end test
