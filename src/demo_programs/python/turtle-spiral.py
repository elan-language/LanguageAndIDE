# f98b832db59590513db358f3b079799c9128f1cb7cb654417c36d7afaae0f3ab Python with Elan 1.0.0-beta valid

def main() -> None:
  t = Turtle() # variable
  t.placeAt(-100, 75)
  t.turnToHeading(90)
  for i in rangeInSteps(150, -1, -5):
    t.move(i)
    t.turn(90)
    sleep_ms(300)
  # end for
# end main

main()
