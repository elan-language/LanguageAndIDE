# 71201cdc667ef06e4ecc79b3c444dd32b16eb65840df2fc31883ea4d18b23ffb Python with Elan 1.0.0-beta valid

def main() -> None:
  x = 1 # variable
  while x > 0:
    x = inputInt("Enter a starting number (0 to quit)")
    # Array of the values we have seen so far
    p = [x] # variable
    # capture the max value so we can scale the graph
    max = x # variable
    while x > 1:
      # Collatz sequence
      if (x % 2) == 0:
        x = divAsInt(x, 2)
      else:
        x = x*3 + 1
      # end if
      if x > max:
        max = x
      # end if
      p.append(x)
      # draw what we have got so far, scaled to the canvas
      vg = createVectorGraphics() # variable
      for i in range(0, p.length() - 1):
        vg = vg.withAppend((LineVG()).withX1(scx(i, p)).withY1(scy(p[i], max)).withX2(scx(i + 1, p)).withY2(scy(p[i + 1], max)).withStrokeWidth(1))
      # end for
      displayVectorGraphics(vg)
      print(x)
      sleep_ms(100)
    # end while
  # end while
  print("Finished")
# end main

# scale x.  We pass in p just to get its length

def scx(i: int, p: list[int]) -> float: # function
  return divAsFloat(i*100, p.length())
# end function

# scale y

# subtract from 70 because y increases down the canvas

# subtract 1 so that 1 is always at the same place on the canvas

def scy(pi: int, max: int) -> float: # function
  return 70 - divAsFloat((pi - 1)*65, (max - 1))
# end function

grey = 0x808080

main()
