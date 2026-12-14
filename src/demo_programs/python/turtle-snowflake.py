# 7c0d3d492491591c0ff3a54343956c71b3a60883fe6b8dd2a947ed71bd420745 Python with Elan 3.0.0-alpha valid

def main() -> None:
  t = Turtle() # variable definition
  t.placeAt(-50, 30)
  t.turn(90)
  for i in range(1, 4):
    drawSide(side, t)
    t.turn(120)
  # end for
# end main

def drawSide(length: float, t: Turtle) -> None: # procedure
  if length > 1:
    third = length/3 # variable definition
    drawSide(third, t)
    t.turn(-60)
    drawSide(third, t)
    t.turn(120)
    drawSide(third, t)
    t.turn(-60)
    drawSide(third, t)
  else:
    t.move(length)
  # end if
# end procedure

side = 100

main()
