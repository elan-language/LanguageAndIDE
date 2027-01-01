# 278972654888e1b10bdb0409a3c2af889f62d97e53622f56242e0a1db7ee9e1a Python with Elan 1.0.0-beta valid

def main() -> None:
  t = Turtle() # variable
  t.placeAt(-100, 75)
  t.turnToHeading(90)
  for i in rangeInSteps(150, -1, -5):
    t.move(i)
    t.turn(90)
    sleep(0.3)
  # end for
# end main

main()
