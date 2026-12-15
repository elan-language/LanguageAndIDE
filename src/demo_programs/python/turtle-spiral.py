# 8c1b656fb27de91880c1ab020766e692544a1715a11909fe509e60664c8a335f Python with Elan 1.0.0-beta valid

def main() -> None:
  t = Turtle() # variable definition
  t.placeAt(-100, 75)
  t.turnToHeading(90)
  for i in rangeInSteps(150, -1, -5):
    t.move(i)
    t.turn(90)
    sleep_ms(300)
  # end for
# end main

main()
