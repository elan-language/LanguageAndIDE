# 1634cbabaa76a9614307e2ee5ec8e1be4084bb0d18fceca29e546e1449e40db4 Python with Elan 1.0.0-beta valid

# Acknowledgements:

# https://mathworld.wolfram.com/JuliaSet.html

# Implemented in Elan by Charles Wicksteed

def main() -> None:
  p = Coords() # variable
  while True:
    vg = allpoints(p) # variable
    displayVectorGraphics(vg)
    p.checkkeys()
    print(f"x = {p.jx} y = {p.jy}")
  # end while
# end main

def allpoints(p: Coords) -> list[VectorGraphic]: # function
  vg2 = createVectorGraphics() # variable
  for xp in range(0, width):
    for yp in range(0, height):
      # scale and centre
      n = onepoint((xp - width/2.0)/p.scale - p.xoff, (yp - height/2.0)/p.scale - p.yoff, nmax, p) # variable
      # colour depends on how many iterations were done for that point
      col = 0xffffff if n == nmax else ((n*0x010201) % 0xffffff) # variable
      rect = (RectangleVG()).withX(xp/2.0).withY(yp/2.0).withWidth(0.5).withHeight(0.5).withFillColour(col).withStrokeColour(col).withStrokeWidth(0.25) # variable
      vg2 = vg2.withAppend(rect)
    # end for
  # end for
  return vg2
# end function

def onepoint(x: float, y: float, maxnum: int, p: Coords) -> int: # function
  done = False # variable
  a = x # variable
  b = y # variable
  i = 0 # variable
  while not done:
    c = 2*a*b # variable
    a = (a*a - b*b) + p.jx
    b = c + p.jy
    i = i + 1
    if i >= maxnum or a*a + b*b > 4:
      done = True
    # end if
  # end while
  return i
# end function

class Coords :
  def __init__(self: Coords) -> None:
    # number of cells per unit distance on complex plane
    self.scale = 100
    # centered on the screen to start
    self.xoff = 0
    self.yoff = 0
    # Julia set parameters
    self.jx = -0.512
    self.jy = 0.521
  # end constructor

  def toString(self: Coords) -> str:
    return "a Coords"
  # end function

  scale: float

  xoff: float

  yoff: float

  jx: float

  jy: float

  # Arrow keys move the virtual camera
  # eg Arrow Up moves the image down
  def checkkeys(self: Coords) -> None:
    panstep = 10/self.scale # variable
    jstep = 0.001 # variable
    # save some CPU by not recalculating until a parameter has been changed
    changed = False # variable
    while not changed:
      k = getKey() # variable
      # loop because more than one key may have been pressed
      while k != "":
        if k == "z":
          self.scale = self.scale*1.2
        elif k == "x":
          self.scale = self.scale/1.2
        elif k == "ArrowUp":
          self.yoff = self.yoff + panstep
        elif k == "ArrowDown":
          self.yoff = self.yoff - panstep
        elif k == "ArrowLeft":
          self.xoff = self.xoff + panstep
        elif k == "ArrowRight":
          self.xoff = self.xoff - panstep
        elif k == "g":
          self.jx = self.jx + jstep
        elif k == "j":
          self.jx = self.jx - jstep
        elif k == "y":
          self.jy = self.jy + jstep
        elif k == "h":
          self.jy = self.jy - jstep
        else:
          # ignore erroneous key presses
        # end if
        # there is no harm in recalculating even if an invalid key was pressed
        changed = True
        # another key may have been pressed
        k = getKey()
      # end while
      sleep_ms(10)
    # end while
  # end procedure

# end class

class Test_one(unittest.TestCase):
 def test_one(self: Test_one) -> None:
  p = Coords() # variable
  self.assertEqual(onepoint(0, 0, 100, p), 100)
  self.assertEqual(onepoint(0.5, 0.5, 100, p), 3)
# end test

width = 200

height = 150

nmax = 360

main()
