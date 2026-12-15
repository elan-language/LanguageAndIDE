# 8da295edf57831b44a51cc4c9fe764dde1d2a5389d39130df08ac93eff4c5822 Python with Elan 1.0.0-beta valid

def main() -> None:
  quit = False # variable
  while not quit:
    reply = input("t - for time now, q - to quit, or an integer value to convert") # variable
    if reply.upperCase() == "Q":
      quit = True
    elif reply.upperCase() == "T":
      now = divAsInt(clock(), 1000) # variable
      print(now)
      print(getDate(now))
    else:
      try:
        td = asInt(reply) # variable
        if td >= 0:
          print(getDate(td))
        # end if
      except ElanRuntimeError as e:

      # end try
    # end if
  # end while
# end main

def getDate(unixSecs: int) -> str: # function
  dt = dateTime(unixSecs) # variable
  hour = dt.item_0 # variable
  minute = dt.item_1 # variable
  second = dt.item_2 # variable
  days = dt.item_3 # variable
  year = dt.item_4 # variable
  weekday = dt.item_5 # variable
  z2 = "00" # variable
  h = padLwithZero(hour) # variable
  m = padLwithZero(minute) # variable
  s = padLwithZero(second) # variable
  startDays = getStartDays() # variable
  startDaysL = startDaysList(year, startDays) # variable
  month_day = monthDay(startDaysL, (days % startDays[12])) # variable
  month = month_day.item_0 # variable
  day = month_day.item_1 # variable
  dayName = getWeekdayName(weekday) # variable
  d = padLwithZero(day) # variable
  monthName = getMonthName(month) # variable
  return f"{dayName}, {d} {monthName} {year} {h}:{m}:{s} UTC"
# end function

class Test_getDate(unittest.TestCase):
 def test_getDate(self: Test_getDate) -> None:
  self.assertEqual(getDate(1774946991), "Tue, 31 Mar 2026 08:49:51 UTC")
# end test

def dateTime(unixSecs: int) -> tuple[int, int, int, int, int, int]: # function
  # get separate values from Unix time
  hour = (divAsInt(divAsInt(unixSecs, 60), 60) % 24) # variable
  minute = divAsInt(unixSecs, 60) % 60 # variable
  second = (unixSecs % 60) # variable
  # days and years from Unix epoch
  unixDay = divAsInt(unixSecs, daySecs) # variable
  years = ((unixDay + 1)/365.24).floor() # variable
  # this year and weekday
  year = unixYear + years # variable
  weekday = (unixDay + unixWeekday) % 7 # variable
  # day number (1-365 or 1-366) in this year
  day = dayInYear(year, unixDay) # variable
  return (hour, minute, second, day, year, weekday)
# end function

class Test_dateTime(unittest.TestCase):
 def test_dateTime(self: Test_dateTime) -> None:
  self.assertEqual(dateTime(1774946991), (8, 49, 51, 90, 2026, 2))
# end test

def dayInYear(year: int, unixDays: int) -> int: # function
  # unixDays start at 0, months, day numbers start at 1
  dayNumber = unixDays + 1 # variable
  if year > unixYear:
    # discount previous nominal years
    dayNumber = dayNumber - 365*(year - unixYear)
    # discount previous leap days
    for y in range(unixYear, year):
      if leap(y):
        dayNumber = dayNumber - 1
      # end if
    # end for
  # end if
  return dayNumber
# end function

class Test_dayInYear(unittest.TestCase):
 def test_dayInYear(self: Test_dayInYear) -> None:
  self.assertEqual(dayInYear(2025, 1), -20087)
# end test

def leap(year: int) -> bool: # function
  return (((year % 4) == 0) and ((year % 100) != 0)) or ((year % 400) == 0)
# end function

class Test_leap(unittest.TestCase):
 def test_leap(self: Test_leap) -> None:
  # normal cases
  self.assertEqual(leap(2025), False)
  self.assertEqual(leap(2024), True)
  # boundary cases
  self.assertEqual(leap(1900), False)
  self.assertEqual(leap(2000), True)
# end test

def monthDay(startDays: list[int], dayNumber: int) -> tuple[int, int]: # function
  # get month (1-12) & day (1-31) from dayNumber (1-365 or 1-366)
  month = 1 # variable
  day = 0 # variable
  monthFound = False # variable
  while monthFound == False:
    if (dayNumber < startDays[month]):
      monthFound = True
      day = dayNumber - startDays[month - 1] + 1
    else:
      month = month + 1
    # end if
  # end while
  return (month, day)
# end function

def startDaysList(year: int, startDays: list[int]) -> list[int]: # function
  # alter month start days if leap year
  startDaysL = getStartDays() # variable
  if leap(year):
    for m in range(2, 13):
      startDaysL = startDaysL.withPut(m, startDaysL[m] + 1)
    # end for
  # end if
  return startDaysL
# end function

# Unix epoch is 1970.01.01 00:00:00 Thursday

unixYear = 1970

unixWeekday = 4

daySecs = 86400

# day and month names, and day numbers

def getWeekdayName(weekDay: int) -> str: # function
  names = ["Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"] # variable
  return names[weekDay]
# end function

class Test_getWeekdayName(unittest.TestCase):
 def test_getWeekdayName(self: Test_getWeekdayName) -> None:
  self.assertEqual(getWeekdayName(0), "Sun")
  self.assertEqual(getWeekdayName(6), "Sat")
# end test

def getMonthName(month: int) -> str: # function
  names = ["Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"] # variable
  return names[month - 1]
# end function

class Test_getMonthName(unittest.TestCase):
 def test_getMonthName(self: Test_getMonthName) -> None:
  self.assertEqual(getMonthName(1), "Jan")
  self.assertEqual(getMonthName(12), "Dec")
# end test

def getStartDays() -> list[int]: # function
  return [1, 32, 60, 91, 121, 152, 182, 213, 244, 274, 305, 335, 366]
# end function

def padLwithZero(i: int) -> str: # function
  return pad("L", "00", i.toString())
# end function

class Test_padLwithZero(unittest.TestCase):
 def test_padLwithZero(self: Test_padLwithZero) -> None:
  self.assertEqual(padLwithZero(1), "01")
  self.assertEqual(padLwithZero(10), "10")
  self.assertEqual(padLwithZero(0), "00")
# end test

def pad(d: str, p: str, s: str) -> str: # function
  # d: L or R for pad left or right
  # p: output string pattern of pad characters and of length
  # s: variable string
  sR = s # variable
  if p.length() > s.length():
    if d.upperCase() == "L":
      ps = p + s # variable
      sR = ps.subString(ps.length() - p.length(), ps.length())
    elif d.upperCase() == "R":
      sR = (s + p).subString(0, p.length())
    # end if
  # end if
  return sR
# end function

main()
