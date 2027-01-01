# ecccc97717fb0e7aa7ed715d81aab48d3f1d7d5ccf73b3d20992202ff211251c Python with Elan 1.0.0-beta valid

def main() -> None:
  li = [7, 1, 0, 4, 8, 3, 6] # variable
  print(li)
  inPlaceRippleSort(li)
  print(li)
# end main

def inPlaceRippleSort(li: list[int]) -> None:
  hasChanged = True # variable
  lastComp = li.len() - 2 # variable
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
