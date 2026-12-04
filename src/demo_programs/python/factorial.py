# Python with Elan 3.0.0-alpha

def main() -> None:
  for n in range(1, 21):
    print(f"{n}! is {factorial(n)}")

def factorial(n: int) -> int: # function
  return 1 if n < 2 else n*factorial(n - 1))

def test_factorial(self: Test_factorial) -> None:
  self.assertEqual(factorial(2), 2)
  self.assertEqual(factorial(3), 6)
  self.assertEqual(factorial(7), 5040)
  self.assertEqual(factorial(10), 3628800)

main()
