# f31db53da2c353bb3c7d31160e939315a144f5259b8d3e5ca722cc758a751bdc Python with Elan 1.0.0-beta valid

def main() -> None:
  t = Turtle() # variable
  t.placeAt(-50, 30)
  t.turn(90)
  for i in range(1, 4):
    drawSide(side, t)
    t.turn(120)
  # end for
# end main

def drawSide(length: float, t: Turtle) -> None:
  if length > 1:
    third = length/3 # variable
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
