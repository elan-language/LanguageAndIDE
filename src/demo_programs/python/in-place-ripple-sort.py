# 1b5dfdce59e9672b3e65c369ca7b2d0afa4f0dfc7205416a90d8cd8e15371587 Python with Elan 1.0.0-beta valid

def main() -> None:
  li = [7, 1, 0, 4, 8, 3, 6] # variable
  print(li)
  inPlaceRippleSort(li)
  print(li)
# end main

def inPlaceRippleSort(li: list[int]) -> None: # procedure
  hasChanged = True # variable
  lastComp = li.length() - 2 # variable
  while hasChanged == True:
    hasChanged = False
    for i in range(0, lastComp + 1):
      if li[i] > li[i + 1]:
        temp = li[i] # variable
        li[i] = li[i + 1]
        li[i + 1] = temp
        hasChanged = True
      # end if
    # end for
    lastComp = lastComp - 1
  # end while
# end procedure

main()
