# 2c684946295d760c2b7ea3af089feab7d9460e39cbb659c01865bdde2d984221 Python with Elan 1.0.0-beta valid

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
