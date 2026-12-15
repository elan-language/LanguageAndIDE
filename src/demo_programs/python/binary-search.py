# b977539cbaf767f74657554de66278f1486f594e2dbdcaea02dfddb3627e49bc Python with Elan 1.0.0-beta valid

def main() -> None:
  fruit = ["apple", "avocado", "banana", "blueberry", "cherry", "fig", "grape", "kiwi", "lemon", "lychee", "mango", "orange", "papaya", "peach", "pear", "pineapple", "plum", "raspberry", "strawberry", "watermelon"] # variable
  done = False # variable
  while not done:
    wanted = input("What type of fruit do you want ('x' to exit)? ") # variable
    if wanted == "x":
      done = True
    else:
      result = binarySearch(fruit, wanted) # variable
      if result:
        print(f" {wanted}")
      else:
        print(f" {wanted}")
      # end if
    # end if
  # end while
# end main

def binarySearch(li: list[str], item: str) -> bool: # function
  result = False # variable
  if li.length() > 0:
    mid = divAsInt(li.length(), 2) # variable
    value = li[mid] # variable
    if item == value:
      result = True
    elif item.isBefore(value):
      result = binarySearch(li.subList(0, mid), item)
    else:
      result = binarySearch(li.subList(mid + 1, li.length()), item)
    # end if
  # end if
  return result
# end function

class Test_binarySearch(unittest.TestCase):
 def test_binarySearch(self: Test_binarySearch) -> None:
  li1 = ["lemon", "lime", "orange"] # variable
  self.assertEqual(binarySearch(li1, "lemon"), True)
  self.assertEqual(binarySearch(li1, "lime"), True)
  self.assertEqual(binarySearch(li1, "orange"), True)
  self.assertEqual(binarySearch(li1, "pear"), False)
  li2 = ["lemon", "orange"] # variable
  self.assertEqual(binarySearch(li2, "lemon"), True)
  self.assertEqual(binarySearch(li2, "orange"), True)
  self.assertEqual(binarySearch(li2, "pear"), False)
  li3 = ["lemon"] # variable
  self.assertEqual(binarySearch(li3, "lemon"), True)
  self.assertEqual(binarySearch(li3, "lime"), False)
  li4 = list[str]() # variable
  self.assertEqual(binarySearch(li4, "pear"), False)
# end test

main()
