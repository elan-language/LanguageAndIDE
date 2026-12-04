# ffff Python with Elan 3.0.0-alpha valid

# Wordle Solver: in 'hard' mode (every attempt must be a valid possible answer)

# Works only for the 2,309 words that may be set by the official online Wordle

# Mark each letter of program's attempt word with:

# * for in-place match (Green)

# + for out-of-place match (Yellow)

# _ (underscore) for no match (Grey) e.g.

# RAISE

# _*_+_

def main() -> None:
  possible = allValidAnswers.split(" ") # variable definition
  mark = "" # variable definition
  attempt = "RAISE" # variable definition
  while not mark.equals("*****"):
    inp = input("" + attempt) # input statement
    mark = inp # assignment
    possible = possibleAnswersAfterAttempt(possible, attempt, mark) # assignment
    attempt = bestAttempt(possible) # assignment
  # end while
# end main

def isGreen(attempt: str, target: str, n: int) -> bool: # function
  return target[n].equals(attempt[n])
# end function

def setChar(word: str, n: int, newChar: str) -> str: # function
  return word.subString(0, n) + newChar + word.subString(n + 1, word.length())
# end function

def setAttemptIfGreen(attempt: str, target: str, n: int) -> str: # function
  return target if isGreen(attempt else n), setChar(attempt, n, "*"), attempt)
# end function

def setTargetIfGreen(attempt: str, target: str, n: int) -> str: # function
  return target if isGreen(attempt else n), setChar(target, n, "."), target)
# end function

def evaluateGreens(attempt: str, target: str) -> list[str]: # function
  return range(0, 5).reduce([attempt, target], lambda a, x: [setAttemptIfGreen(a[0], a[1], x), setTargetIfGreen(a[0], a[1], x)])
# end function

def isYellow(attempt: str, target: str, n: int) -> bool: # function
  return target.contains(attempt[n])
# end function

def setAttemptIfYellow(attempt: str, target: str, n: int) -> str: # function
  return attempt if attempt[n].equals("*") else if_(isYellow(attempt, target, n), setChar(attempt, n, "+"), setChar(attempt, n, "_")))
# end function

def isAlreadyMarkedGreen(attempt: str, n: int) -> bool: # function
  return attempt[n].equals("*")
# end function

def setTargetIfYellow(attempt: str, target: str, n: int) -> str: # function
  return n) if isAlreadyMarkedGreen(attempt else target, if_(isYellow(attempt, target, n), setChar(target, target.indexOf(attempt[n]), "."), target))
# end function

def evaluateYellows(attempt: str, target: str) -> list[str]: # function
  return range(0, 5).reduce([attempt, target], lambda a, x: [setAttemptIfYellow(a[0], a[1], x), setTargetIfYellow(a[0], a[1], x)])
# end function

def markAttempt(attempt: str, target: str) -> str: # function
  greens = evaluateGreens(attempt, target) # variable definition
  markedAttempt = evaluateYellows(greens[0], greens[1]) # variable definition
  return markedAttempt[0]
# end function

def possibleAnswersAfterAttempt(prior: list[str], attempt: str, mark: str) -> list[str]: # function
  return prior.filter(lambda w: markAttempt(attempt, w).equals(mark))
# end function

def maxWordCountRemainingAfterAttempt(possAnswers: list[str], attempt: str) -> int: # function
  d = Dictionary[str, int]() # variable definition
  d2 = possAnswers.reduce(d, lambda dd, answer: incrementCount(dd, answer, attempt)) # variable definition
  keys = d2.keys() # variable definition
  return keys.reduce(0, lambda maxSoFar, mark: d2[mark] if d2[mark] > maxSoFar else maxSoFar))
# end function

def incrementCount(d: Dictionary[str, int], possAnswer: str, attempt: str) -> Dictionary[str, int]: # function
  mark = markAttempt(attempt, possAnswer) # variable definition
  keys = d.keys() # variable definition
  count = d[mark] if keys.contains(mark) else 0) # variable definition
  return d.withPut(mark, count + 1)
# end function

def allRemainingWordCounts(possAnswers: list[str]) -> list[WordCount]: # function
  return possAnswers.map(lambda w: WordCount(w, maxWordCountRemainingAfterAttempt(possAnswers, w)))
# end function

def betterOf(wc1: WordCount, wc2: WordCount, possAnswers: list[str]) -> WordCount: # function
  isBetter = wc2.count < wc1.count # variable definition
  isEqualAndPossAnswer = (wc2.count == wc1.count) and possAnswers.contains(wc2.word) # variable definition
  return wc2 if isBetter or isEqualAndPossAnswer else wc1)
# end function

def bestAttempt(possAnswers: list[str]) -> str: # function
  wordCounts = allRemainingWordCounts(possAnswers) # variable definition
  best = wordCounts.reduce(wordCounts.head(), lambda bestSoFar, newWord: betterOf(bestSoFar, newWord, possAnswers)) # variable definition
  return best.word
# end function

class WordCount: # concrete class

  def __init__(self: WordCount, word: str, count: int) -> None:
    self.word = word # assignment
    self.count = count # assignment
  # end constructor

  word: str # property

  count: int # property

  def toString(self: WordCount) -> str:
    return f"{self.word} {self.count}"
  # end function

# end class

# 2309 words

allValidAnswers = "ABACK ABASE ABATE ABBEY ABBOT ABHOR ABIDE ABLED ABODE ABORT ABOUT ABOVE ABUSE ABYSS ACORN ACRID ACTOR ACUTE ADAGE ADAPT ADEPT ADMIN ADMIT ADOBE ADOPT ADORE ADORN ADULT AFFIX AFIRE AFOOT AFOUL AFTER AGAIN AGAPE AGATE AGENT AGILE AGING AGLOW AGONY AGREE AHEAD AIDER AISLE ALARM ALBUM ALERT ALGAE ALIBI ALIEN ALIGN ALIKE ALIVE ALLAY ALLEY ALLOT ALLOW ALLOY ALOFT ALONE ALONG ALOOF ALOUD ALPHA ALTAR ALTER AMASS AMAZE AMBER AMBLE AMEND AMISS AMITY AMONG AMPLE AMPLY AMUSE ANGEL ANGER ANGLE ANGRY ANGST ANIME ANKLE ANNEX ANNOY ANNUL ANODE ANTIC ANVIL AORTA APART APHID APING APNEA APPLE APPLY APRON APTLY ARBOR ARDOR ARENA ARGUE ARISE ARMOR AROMA AROSE ARRAY ARROW ARSON ARTSY ASCOT ASHEN ASIDE ASKEW ASSAY ASSET ATOLL ATONE ATTIC AUDIO AUDIT AUGUR AUNTY AVAIL AVERT AVIAN AVOID AWAIT AWAKE AWARD AWARE AWASH AWFUL AWOKE AXIAL AXIOM AXION AZURE BACON BADGE BADLY BAGEL BAGGY BAKER BALER BALMY BANAL BANJO BARGE BARON BASAL BASIC BASIL BASIN BASIS BASTE BATCH BATHE BATON BATTY BAWDY BAYOU BEACH BEADY BEARD BEAST BEECH BEEFY BEFIT BEGAN BEGAT BEGET BEGIN BEGUN BEING BELCH BELIE BELLE BELLY BELOW BENCH BERET BERRY BERTH BESET BETEL BEVEL BEZEL BIBLE BICEP BIDDY BIGOT BILGE BILLY BINGE BINGO BIOME BIRCH BIRTH BISON BITTY BLACK BLADE BLAME BLAND BLANK BLARE BLAST BLAZE BLEAK BLEAT BLEED BLEEP BLEND BLESS BLIMP BLIND BLINK BLISS BLITZ BLOAT BLOCK BLOKE BLOND BLOOD BLOOM BLOWN BLUER BLUFF BLUNT BLURB BLURT BLUSH BOARD BOAST BOBBY BONEY BONGO BONUS BOOBY BOOST BOOTH BOOTY BOOZE BOOZY BORAX BORNE BOSOM BOSSY BOTCH BOUGH BOULE BOUND BOWEL BOXER BRACE BRAID BRAIN BRAKE BRAND BRASH BRASS BRAVE BRAVO BRAWL BRAWN BREAD BREAK BREED BRIAR BRIBE BRICK BRIDE BRIEF BRINE BRING BRINK BRINY BRISK BROAD BROIL BROKE BROOD BROOK BROOM BROTH BROWN BRUNT BRUSH BRUTE BUDDY BUDGE BUGGY BUGLE BUILD BUILT BULGE BULKY BULLY BUNCH BUNNY BURLY BURNT BURST BUSED BUSHY BUTCH BUTTE BUXOM BUYER BYLAW CABAL CABBY CABIN CABLE CACAO CACHE CACTI CADDY CADET CAGEY CAIRN CAMEL CAMEO CANAL CANDY CANNY CANOE CANON CAPER CAPUT CARAT CARGO CAROL CARRY CARVE CASTE CATCH CATER CATTY CAULK CAUSE CAVIL CEASE CEDAR CELLO CHAFE CHAFF CHAIN CHAIR CHALK CHAMP CHANT CHAOS CHARD CHARM CHART CHASE CHASM CHEAP CHEAT CHECK CHEEK CHEER CHESS CHEST CHICK CHIDE CHIEF CHILD CHILI CHILL CHIME CHINA CHIRP CHOCK CHOIR CHOKE CHORD CHORE CHOSE CHUCK CHUMP CHUNK CHURN CHUTE CIDER CIGAR CINCH CIRCA CIVIC CIVIL CLACK CLAIM CLAMP CLANG CLANK CLASH CLASP CLASS CLEAN CLEAR CLEAT CLEFT CLERK CLICK CLIFF CLIMB CLING CLINK CLOAK CLOCK CLONE CLOSE CLOTH CLOUD CLOUT CLOVE CLOWN CLUCK CLUED CLUMP CLUNG COACH COAST COBRA COCOA COLON COLOR COMET COMFY COMIC COMMA CONCH CONDO CONIC COPSE CORAL CORER CORNY COUCH COUGH COULD COUNT COUPE COURT COVEN COVER COVET COVEY COWER COYLY CRACK CRAFT CRAMP CRANE CRANK CRASH CRASS CRATE CRAVE CRAWL CRAZE CRAZY CREAK CREAM CREDO CREED CREEK CREEP CREME CREPE CREPT CRESS CREST CRICK CRIED CRIER CRIME CRIMP CRISP CROAK CROCK CRONE CRONY CROOK CROSS CROUP CROWD CROWN CRUDE CRUEL CRUMB CRUMP CRUSH CRUST CRYPT CUBIC CUMIN CURIO CURLY CURRY CURSE CURVE CURVY CUTIE CYBER CYCLE CYNIC DADDY DAILY DAIRY DAISY DALLY DANCE DANDY DATUM DAUNT DEALT DEATH DEBAR DEBIT DEBUG DEBUT DECAL DECAY DECOR DECOY DECRY DEFER DEIGN DEITY DELAY DELTA DELVE DEMON DEMUR DENIM DENSE DEPOT DEPTH DERBY DETER DETOX DEUCE DEVIL DIARY DICEY DIGIT DILLY DIMLY DINER DINGO DINGY DIODE DIRGE DIRTY DISCO DITCH DITTO DITTY DIVER DIZZY DODGE DODGY DOGMA DOING DOLLY DONOR DONUT DOPEY DOUBT DOUGH DOWDY DOWEL DOWNY DOWRY DOZEN DRAFT DRAIN DRAKE DRAMA DRANK DRAPE DRAWL DRAWN DREAD DREAM DRESS DRIED DRIER DRIFT DRILL DRINK DRIVE DROIT DROLL DRONE DROOL DROOP DROSS DROVE DROWN DRUID DRUNK DRYER DRYLY DUCHY DULLY DUMMY DUMPY DUNCE DUSKY DUSTY DUTCH DUVET DWARF DWELL DWELT DYING EAGER EAGLE EARLY EARTH EASEL EATEN EATER EBONY ECLAT EDICT EDIFY EERIE EGRET EIGHT EJECT EKING ELATE ELBOW ELDER ELECT ELEGY ELFIN ELIDE ELITE ELOPE ELUDE EMAIL EMBED EMBER EMCEE EMPTY ENACT ENDOW ENEMA ENEMY ENJOY ENNUI ENSUE ENTER ENTRY ENVOY EPOCH EPOXY EQUAL EQUIP ERASE ERECT ERODE ERROR ERUPT ESSAY ESTER ETHER ETHIC ETHOS ETUDE EVADE EVENT EVERY EVICT EVOKE EXACT EXALT EXCEL EXERT EXILE EXIST EXPEL EXTOL EXTRA EXULT EYING FABLE FACET FAINT FAIRY FAITH FALSE FANCY FANNY FARCE FATAL FATTY FAULT FAUNA FAVOR FEAST FECAL FEIGN FELLA FELON FEMME FEMUR FENCE FERAL FERRY FETAL FETCH FETID FETUS FEVER FEWER FIBER FICUS FIELD FIEND FIERY FIFTH FIFTY FIGHT FILER FILET FILLY FILMY FILTH FINAL FINCH FINER FIRST FISHY FIXER FIZZY FJORD FLACK FLAIL FLAIR FLAKE FLAKY FLAME FLANK FLARE FLASH FLASK FLECK FLEET FLESH FLICK FLIER FLING FLINT FLIRT FLOAT FLOCK FLOOD FLOOR FLORA FLOSS FLOUR FLOUT FLOWN FLUFF FLUID FLUKE FLUME FLUNG FLUNK FLUSH FLUTE FLYER FOAMY FOCAL FOCUS FOGGY FOIST FOLIO FOLLY FORAY FORCE FORGE FORGO FORTE FORTH FORTY FORUM FOUND FOYER FRAIL FRAME FRANK FRAUD FREAK FREED FREER FRESH FRIAR FRIED FRILL FRISK FRITZ FROCK FROND FRONT FROST FROTH FROWN FROZE FRUIT FUDGE FUGUE FULLY FUNGI FUNKY FUNNY FUROR FURRY FUSSY FUZZY GAFFE GAILY GAMER GAMMA GAMUT GASSY GAUDY GAUGE GAUNT GAUZE GAVEL GAWKY GAYER GAYLY GAZER GECKO GEEKY GEESE GENIE GENRE GHOST GHOUL GIANT GIDDY GIPSY GIRLY GIRTH GIVEN GIVER GLADE GLAND GLARE GLASS GLAZE GLEAM GLEAN GLIDE GLINT GLOAT GLOBE GLOOM GLORY GLOSS GLOVE GLYPH GNASH GNOME GODLY GOING GOLEM GOLLY GONAD GONER GOODY GOOEY GOOFY GOOSE GORGE GOUGE GOURD GRACE GRADE GRAFT GRAIL GRAIN GRAND GRANT GRAPE GRAPH GRASP GRASS GRATE GRAVE GRAVY GRAZE GREAT GREED GREEN GREET GRIEF GRILL GRIME GRIMY GRIND GRIPE GROAN GROIN GROOM GROPE GROSS GROUP GROUT GROVE GROWL GROWN GRUEL GRUFF GRUNT GUARD GUAVA GUESS GUEST GUIDE GUILD GUILE GUILT GUISE GULCH GULLY GUMBO GUMMY GUPPY GUSTO GUSTY GYPSY HABIT HAIRY HALVE HANDY HAPPY HARDY HAREM HARPY HARRY HARSH HASTE HASTY HATCH HATER HAUNT HAUTE HAVEN HAVOC HAZEL HEADY HEARD HEART HEATH HEAVE HEAVY HEDGE HEFTY HEIST HELIX HELLO HENCE HERON HILLY HINGE HIPPO HIPPY HITCH HOARD HOBBY HOIST HOLLY HOMER HONEY HONOR HORDE HORNY HORSE HOTEL HOTLY HOUND HOUSE HOVEL HOVER HOWDY HUMAN HUMID HUMOR HUMPH HUMUS HUNCH HUNKY HURRY HUSKY HUSSY HUTCH HYDRO HYENA HYMEN HYPER ICILY ICING IDEAL IDIOM IDIOT IDLER IDYLL IGLOO ILIAC IMAGE IMBUE IMPEL IMPLY INANE INBOX INCUR INDEX INEPT INERT INFER INGOT INLAY INLET INNER INPUT INTER INTRO IONIC IRATE IRONY ISLET ISSUE ITCHY IVORY JAUNT JAZZY JELLY JERKY JETTY JEWEL JIFFY JOINT JOIST JOKER JOLLY JOUST JUDGE JUICE JUICY JUMBO JUMPY JUNTA JUNTO JUROR KAPPA KARMA KAYAK KEBAB KHAKI KINKY KIOSK KITTY KNACK KNAVE KNEAD KNEED KNEEL KNELT KNIFE KNOCK KNOLL KNOWN KOALA KRILL LABEL LABOR LADEN LADLE LAGER LANCE LANKY LAPEL LAPSE LARGE LARVA LASSO LATCH LATER LATHE LATTE LAUGH LAYER LEACH LEAFY LEAKY LEANT LEAPT LEARN LEASE LEASH LEAST LEAVE LEDGE LEECH LEERY LEFTY LEGAL LEGGY LEMON LEMUR LEPER LEVEL LEVER LIBEL LIEGE LIGHT LIKEN LILAC LIMBO LIMIT LINEN LINER LINGO LIPID LITHE LIVER LIVID LLAMA LOAMY LOATH LOBBY LOCAL LOCUS LODGE LOFTY LOGIC LOGIN LOOPY LOOSE LORRY LOSER LOUSE LOUSY LOVER LOWER LOWLY LOYAL LUCID LUCKY LUMEN LUMPY LUNAR LUNCH LUNGE LUPUS LURCH LURID LUSTY LYING LYMPH LYRIC MACAW MACHO MACRO MADAM MADLY MAFIA MAGIC MAGMA MAIZE MAJOR MAKER MAMBO MAMMA MAMMY MANGA MANGE MANGO MANGY MANIA MANIC MANLY MANOR MAPLE MARCH MARRY MARSH MASON MASSE MATCH MATEY MAUVE MAXIM MAYBE MAYOR MEALY MEANT MEATY MECCA MEDAL MEDIA MEDIC MELEE MELON MERCY MERGE MERIT MERRY METAL METER METRO MICRO MIDGE MIDST MIGHT MILKY MIMIC MINCE MINER MINIM MINOR MINTY MINUS MIRTH MISER MISSY MOCHA MODAL MODEL MODEM MOGUL MOIST MOLAR MOLDY MONEY MONTH MOODY MOOSE MORAL MORON MORPH MOSSY MOTEL MOTIF MOTOR MOTTO MOULT MOUND MOUNT MOURN MOUSE MOUTH MOVER MOVIE MOWER MUCKY MUCUS MUDDY MULCH MUMMY MUNCH MURAL MURKY MUSHY MUSIC MUSKY MUSTY MYRRH NADIR NAIVE NANNY NASAL NASTY NATAL NAVAL NAVEL NEEDY NEIGH NERDY NERVE NEVER NEWER NEWLY NICER NICHE NIECE NIGHT NINJA NINNY NINTH NOBLE NOBLY NOISE NOISY NOMAD NOOSE NORTH NOSEY NOTCH NOVEL NUDGE NURSE NUTTY NYLON NYMPH OAKEN OBESE OCCUR OCEAN OCTAL OCTET ODDER ODDLY OFFAL OFFER OFTEN OLDEN OLDER OLIVE OMBRE OMEGA ONION ONSET OPERA OPINE OPIUM OPTIC ORBIT ORDER ORGAN OTHER OTTER OUGHT OUNCE OUTDO OUTER OUTGO OVARY OVATE OVERT OVINE OVOID OWING OWNER OXIDE OZONE PADDY PAGAN PAINT PALER PALSY PANEL PANIC PANSY PAPAL PAPER PARER PARKA PARRY PARSE PARTY PASTA PASTE PASTY PATCH PATIO PATSY PATTY PAUSE PAYEE PAYER PEACE PEACH PEARL PECAN PEDAL PENAL PENCE PENNE PENNY PERCH PERIL PERKY PESKY PESTO PETAL PETTY PHASE PHONE PHONY PHOTO PIANO PICKY PIECE PIETY PIGGY PILOT PINCH PINEY PINKY PINTO PIPER PIQUE PITCH PITHY PIVOT PIXEL PIXIE PIZZA PLACE PLAID PLAIN PLAIT PLANE PLANK PLANT PLATE PLAZA PLEAD PLEAT PLIED PLIER PLUCK PLUMB PLUME PLUMP PLUNK PLUSH POESY POINT POISE POKER POLAR POLKA POLYP POOCH POPPY PORCH POSER POSIT POSSE POUCH POUND POUTY POWER PRANK PRAWN PREEN PRESS PRICE PRICK PRIDE PRIED PRIME PRIMO PRINT PRIOR PRISM PRIVY PRIZE PROBE PRONE PRONG PROOF PROSE PROUD PROVE PROWL PROXY PRUDE PRUNE PSALM PUBIC PUDGY PUFFY PULPY PULSE PUNCH PUPIL PUPPY PUREE PURER PURGE PURSE PUSHY PUTTY PYGMY QUACK QUAIL QUAKE QUALM QUARK QUART QUASH QUASI QUEEN QUEER QUELL QUERY QUEST QUEUE QUICK QUIET QUILL QUILT QUIRK QUITE QUOTA QUOTE QUOTH RABBI RABID RACER RADAR RADII RADIO RAINY RAISE RAJAH RALLY RALPH RAMEN RANCH RANDY RANGE RAPID RARER RASPY RATIO RATTY RAVEN RAYON RAZOR REACH REACT READY REALM REARM REBAR REBEL REBUS REBUT RECAP RECUR RECUT REEDY REFER REFIT REGAL REHAB REIGN RELAX RELAY RELIC REMIT RENAL RENEW REPAY REPEL REPLY RERUN RESET RESIN RETCH RETRO RETRY REUSE REVEL REVUE RHINO RHYME RIDER RIDGE RIFLE RIGHT RIGID RIGOR RINSE RIPEN RIPER RISEN RISER RISKY RIVAL RIVER RIVET ROACH ROAST ROBIN ROBOT ROCKY RODEO ROGER ROGUE ROOMY ROOST ROTOR ROUGE ROUGH ROUND ROUSE ROUTE ROVER ROWDY ROWER ROYAL RUDDY RUDER RUGBY RULER RUMBA RUMOR RUPEE RURAL RUSTY SADLY SAFER SAINT SALAD SALLY SALON SALSA SALTY SALVE SALVO SANDY SANER SAPPY SASSY SATIN SATYR SAUCE SAUCY SAUNA SAUTE SAVOR SAVOY SAVVY SCALD SCALE SCALP SCALY SCAMP SCANT SCARE SCARF SCARY SCENE SCENT SCION SCOFF SCOLD SCONE SCOOP SCOPE SCORE SCORN SCOUR SCOUT SCOWL SCRAM SCRAP SCREE SCREW SCRUB SCRUM SCUBA SEDAN SEEDY SEGUE SEIZE SEMEN SENSE SEPIA SERIF SERUM SERVE SETUP SEVEN SEVER SEWER SHACK SHADE SHADY SHAFT SHAKE SHAKY SHALE SHALL SHALT SHAME SHANK SHAPE SHARD SHARE SHARK SHARP SHAVE SHAWL SHEAR SHEEN SHEEP SHEER SHEET SHEIK SHELF SHELL SHIED SHIFT SHINE SHINY SHIRE SHIRK SHIRT SHOAL SHOCK SHONE SHOOK SHOOT SHORE SHORN SHORT SHOUT SHOVE SHOWN SHOWY SHREW SHRUB SHRUG SHUCK SHUNT SHUSH SHYLY SIEGE SIEVE SIGHT SIGMA SILKY SILLY SINCE SINEW SINGE SIREN SISSY SIXTH SIXTY SKATE SKIER SKIFF SKILL SKIMP SKIRT SKULK SKULL SKUNK SLACK SLAIN SLANG SLANT SLASH SLATE SLEEK SLEEP SLEET SLEPT SLICE SLICK SLIDE SLIME SLIMY SLING SLINK SLOOP SLOPE SLOSH SLOTH SLUMP SLUNG SLUNK SLURP SLUSH SLYLY SMACK SMALL SMART SMASH SMEAR SMELL SMELT SMILE SMIRK SMITE SMITH SMOCK SMOKE SMOKY SMOTE SNACK SNAIL SNAKE SNAKY SNARE SNARL SNEAK SNEER SNIDE SNIFF SNIPE SNOOP SNORE SNORT SNOUT SNOWY SNUCK SNUFF SOAPY SOBER SOGGY SOLAR SOLID SOLVE SONAR SONIC SOOTH SOOTY SORRY SOUND SOUTH SOWER SPACE SPADE SPANK SPARE SPARK SPASM SPAWN SPEAK SPEAR SPECK SPEED SPELL SPELT SPEND SPENT SPERM SPICE SPICY SPIED SPIEL SPIKE SPIKY SPILL SPILT SPINE SPINY SPIRE SPITE SPLAT SPLIT SPOIL SPOKE SPOOF SPOOK SPOOL SPOON SPORE SPORT SPOUT SPRAY SPREE SPRIG SPUNK SPURN SPURT SQUAD SQUAT SQUIB STACK STAFF STAGE STAID STAIN STAIR STAKE STALE STALK STALL STAMP STAND STANK STARE STARK START STASH STATE STAVE STEAD STEAK STEAL STEAM STEED STEEL STEEP STEER STEIN STERN STICK STIFF STILL STILT STING STINK STINT STOCK STOIC STOKE STOLE STOMP STONE STONY STOOD STOOL STOOP STORE STORK STORM STORY STOUT STOVE STRAP STRAW STRAY STRIP STRUT STUCK STUDY STUFF STUMP STUNG STUNK STUNT STYLE SUAVE SUGAR SUING SUITE SULKY SULLY SUMAC SUNNY SUPER SURER SURGE SURLY SUSHI SWAMI SWAMP SWARM SWASH SWATH SWEAR SWEAT SWEEP SWEET SWELL SWEPT SWIFT SWILL SWINE SWING SWIRL SWISH SWOON SWOOP SWORD SWORE SWORN SWUNG SYNOD SYRUP TABBY TABLE TABOO TACIT TACKY TAFFY TAINT TAKEN TAKER TALLY TALON TAMER TANGO TANGY TAPER TAPIR TARDY TAROT TASTE TASTY TATTY TAUNT TAWNY TEACH TEARY TEASE TEDDY TEETH TEMPO TENET TENOR TENSE TENTH TEPEE TEPID TERRA TERSE TESTY THANK THEFT THEIR THEME THERE THESE THETA THICK THIEF THIGH THING THINK THIRD THONG THORN THOSE THREE THREW THROB THROW THRUM THUMB THUMP THYME TIARA TIBIA TIDAL TIGER TIGHT TILDE TIMER TIMID TIPSY TITAN TITHE TITLE TOAST TODAY TODDY TOKEN TONAL TONGA TONIC TOOTH TOPAZ TOPIC TORCH TORSO TORUS TOTAL TOTEM TOUCH TOUGH TOWEL TOWER TOXIC TOXIN TRACE TRACK TRACT TRADE TRAIL TRAIN TRAIT TRAMP TRASH TRAWL TREAD TREAT TREND TRIAD TRIAL TRIBE TRICE TRICK TRIED TRIPE TRITE TROLL TROOP TROPE TROUT TROVE TRUCE TRUCK TRUER TRULY TRUMP TRUNK TRUSS TRUST TRUTH TRYST TUBAL TUBER TULIP TULLE TUMOR TUNIC TURBO TUTOR TWANG TWEAK TWEED TWEET TWICE TWINE TWIRL TWIST TWIXT TYING UDDER ULCER ULTRA UMBRA UNCLE UNCUT UNDER UNDID UNDUE UNFED UNFIT UNIFY UNION UNITE UNITY UNLIT UNMET UNSET UNTIE UNTIL UNWED UNZIP UPPER UPSET URBAN URINE USAGE USHER USING USUAL USURP UTILE UTTER VAGUE VALET VALID VALOR VALUE VALVE VAPID VAPOR VAULT VAUNT VEGAN VENOM VENUE VERGE VERSE VERSO VERVE VICAR VIDEO VIGIL VIGOR VILLA VINYL VIOLA VIPER VIRAL VIRUS VISIT VISOR VISTA VITAL VIVID VIXEN VOCAL VODKA VOGUE VOICE VOILA VOMIT VOTER VOUCH VOWEL VYING WACKY WAFER WAGER WAGON WAIST WAIVE WALTZ WARTY WASTE WATCH WATER WAVER WAXEN WEARY WEAVE WEDGE WEEDY WEIGH WEIRD WELCH WELSH WHACK WHALE WHARF WHEAT WHEEL WHELP WHERE WHICH WHIFF WHILE WHINE WHINY WHIRL WHISK WHITE WHOLE WHOOP WHOSE WIDEN WIDER WIDOW WIDTH WIELD WIGHT WILLY WIMPY WINCE WINCH WINDY WISER WISPY WITCH WITTY WOKEN WOMAN WOMEN WOODY WOOER WOOLY WOOZY WORDY WORLD WORRY WORSE WORST WORTH WOULD WOUND WOVEN WRACK WRATH WREAK WRECK WREST WRING WRIST WRITE WRONG WROTE WRUNG WRYLY YACHT YEARN YEAST YIELD YOUNG YOUTH ZEBRA ZESTY ZONAL" # constant

class Test_betterOf(unittest.TestCase):
 def test_betterOf(self: Test_betterOf) -> None:
  possAnswers = list[str]() # variable definition
  b2 = WordCount("B", 2) # variable definition
  a3 = WordCount("A", 3) # variable definition
  a2 = WordCount("A", 2) # variable definition
  self.assertEqual(betterOf(a3, b2, possAnswers), b2)
  self.assertEqual(betterOf(b2, a3, possAnswers), b2)
  self.assertEqual(betterOf(b2, a2, possAnswers), b2)
  self.assertEqual(betterOf(a2, b2, possAnswers), a2)
  possAnswers2 = ["B"] # variable definition
  self.assertEqual(betterOf(a2, b2, possAnswers2), b2)
  possAnswers3 = ["B", "A"] # variable definition
  self.assertEqual(betterOf(a2, b2, possAnswers3), b2)
  self.assertEqual(betterOf(b2, a2, possAnswers3), a2)
# end test

class Test_bestAttempt(unittest.TestCase):
 def test_bestAttempt(self: Test_bestAttempt) -> None:
  possAnswers = ["ABCDE", "ABBBB", "EDCBA"] # variable definition
  self.assertEqual(bestAttempt(possAnswers), "EDCBA")
  possAnswers2 = ["ABCDE", "ABBBB", "BCDEA"] # variable definition
  self.assertEqual(bestAttempt(possAnswers2), "BCDEA")
# end test

class Test_Wordcount(unittest.TestCase):
 def test_Wordcount(self: Test_Wordcount) -> None:
  wc = WordCount("ABCDE", 3) # variable definition
  self.assertEqual(wc.word, "ABCDE")
  self.assertEqual(wc.count, 3)
  self.assertEqual(wc.toString(), "ABCDE 3")
# end test

class Test_isGreen(unittest.TestCase):
 def test_isGreen(self: Test_isGreen) -> None:
  self.assertEqual(isGreen("ABCDE", "A____", 0), True)
  self.assertEqual(isGreen("ABCDE", "____E", 4), True)
  self.assertEqual(isGreen("ABCDE", "_A___", 1), False)
  self.assertEqual(isGreen("BABBB", "B____", 1), False)
# end test

class Test_setChar(unittest.TestCase):
 def test_setChar(self: Test_setChar) -> None:
  self.assertEqual(setChar("ABCDE", 0, "_"), "_BCDE")
  self.assertEqual(setChar("ABCDE", 4, "_"), "ABCD_")
# end test

class Test_setAttemptIfGreen(unittest.TestCase):
 def test_setAttemptIfGreen(self: Test_setAttemptIfGreen) -> None:
  self.assertEqual(setAttemptIfGreen("ABCDE", "ABCDE", 0), "*BCDE")
  self.assertEqual(setAttemptIfGreen("ABCDE", "ABCDE", 4), "ABCD*")
  self.assertEqual(setAttemptIfGreen("BBCDE", "ABCDE", 0), "BBCDE")
  self.assertEqual(setAttemptIfGreen("ABCDE", "AACDE", 0), "*BCDE")
# end test

class Test_setTargetIfGreen(unittest.TestCase):
 def test_setTargetIfGreen(self: Test_setTargetIfGreen) -> None:
  self.assertEqual(setTargetIfGreen("ABCDE", "ABCDE", 0), ".BCDE")
  self.assertEqual(setTargetIfGreen("ABCDE", "ABCDE", 4), "ABCD.")
  self.assertEqual(setTargetIfGreen("BBCDE", "ABCDE", 0), "ABCDE")
  self.assertEqual(setTargetIfGreen("ABCDE", "AACDE", 0), ".ACDE")
# end test

class Test_evaluateGreens(unittest.TestCase):
 def test_evaluateGreens(self: Test_evaluateGreens) -> None:
  self.assertEqual(evaluateGreens("ABCDE", "AXXXX"), ["*BCDE", ".XXXX"])
  self.assertEqual(evaluateGreens("ABCDE", "XXXXE"), ["ABCD*", "XXXX."])
  self.assertEqual(evaluateGreens("ABCDE", "ABCDE"), ["*****", "....."])
  self.assertEqual(evaluateGreens("AACDE", "AXXXX"), ["*ACDE", ".XXXX"])
  self.assertEqual(evaluateGreens("ABCDE", "AAXXX"), ["*BCDE", ".AXXX"])
# end test

class Test_isYellow(unittest.TestCase):
 def test_isYellow(self: Test_isYellow) -> None:
  self.assertEqual(isYellow("ABCDE", "____A", 0), True)
  self.assertEqual(isYellow("ABCDE", "____A", 4), False)
  self.assertEqual(isYellow("ABCDE", "___AA", 0), True)
  self.assertEqual(isYellow("AACDE", "_A___", 1), True)
  self.assertEqual(isYellow("AACDE", "__A__", 1), True)
# end test

class Test_setAttemptIfYellow(unittest.TestCase):
 def test_setAttemptIfYellow(self: Test_setAttemptIfYellow) -> None:
  self.assertEqual(setAttemptIfYellow("ABCDE", "EABCD", 0), "+BCDE")
  self.assertEqual(setAttemptIfYellow("ABCDE", "EABCD", 4), "ABCD+")
  self.assertEqual(setAttemptIfYellow("ABCDE", "BAAAA", 0), "+BCDE")
  self.assertEqual(setAttemptIfYellow("AAAAB", "EABBB", 4), "AAAA+")
# end test

class Test_isAlreadyMarkedGreen(unittest.TestCase):
 def test_isAlreadyMarkedGreen(self: Test_isAlreadyMarkedGreen) -> None:
  self.assertEqual(isAlreadyMarkedGreen("AB*DE", 2), True)
  self.assertEqual(isAlreadyMarkedGreen("AB*DE", 0), False)
  self.assertEqual(isAlreadyMarkedGreen("AB*DE", 4), False)
  self.assertEqual(isAlreadyMarkedGreen("*BCD*", 2), False)
  self.assertEqual(isAlreadyMarkedGreen("*BCD*", 0), True)
  self.assertEqual(isAlreadyMarkedGreen("*BCD*", 4), True)
# end test

class Test_setTargetIfYellow(unittest.TestCase):
 def test_setTargetIfYellow(self: Test_setTargetIfYellow) -> None:
  self.assertEqual(setTargetIfYellow("ABCDE", "EABCD", 0), "E.BCD")
  self.assertEqual(setTargetIfYellow("ABCDE", "EABCD", 4), ".ABCD")
  self.assertEqual(setTargetIfYellow("ABCDE", "BAAAA", 0), "B.AAA")
  self.assertEqual(setTargetIfYellow("AAAAB", "EABEA", 4), "EA.EA")
  self.assertEqual(setTargetIfYellow("AAAAB", "EABBB", 4), "EA.BB")
  self.assertEqual(setTargetIfYellow("*BCDE", "*BCDA", 4), "*BCDA")
# end test

class Test_evaluateYellows(unittest.TestCase):
 def test_evaluateYellows(self: Test_evaluateYellows) -> None:
  self.assertEqual(evaluateYellows("ABCDE", "XAXXX"), ["+____", "X.XXX"])
  self.assertEqual(evaluateYellows("ABCDE", "XXXXA"), ["+____", "XXXX."])
  self.assertEqual(evaluateYellows("ABCDE", "XXXXE"), ["____+", "XXXX."])
  self.assertEqual(evaluateYellows("ABCDE", "XAAXX"), ["+____", "X.AXX"])
  self.assertEqual(evaluateYellows("AACDE", "XAXXX"), ["+____", "X.XXX"])
  self.assertEqual(evaluateYellows("ABCDE", "BCDEA"), ["+++++", "....."])
# end test

class Test_markAttempt(unittest.TestCase):
 def test_markAttempt(self: Test_markAttempt) -> None:
  self.assertEqual(markAttempt("ABCDE", "XXXXX"), "_____")
  self.assertEqual(markAttempt("ABCDE", "BCDEA"), "+++++")
  self.assertEqual(markAttempt("ABCDE", "ABCDE"), "*****")
  self.assertEqual(markAttempt("SAINT", "LADLE"), "_*___")
  self.assertEqual(markAttempt("IDEAL", "LADLE"), "_++++")
  self.assertEqual(markAttempt("CABAL", "RECAP"), "+__*_")
  self.assertEqual(markAttempt("CABAL", "RECAP"), "+__*_")
  self.assertEqual(markAttempt("COLON", "GLORY"), "_++__")
# end test

class Test_possibleAnswersAfterAttempt(unittest.TestCase):
 def test_possibleAnswersAfterAttempt(self: Test_possibleAnswersAfterAttempt) -> None:
  prior = ["ABCDE", "BCDEA", "CDEAB", "DEABC", "EABCD"] # variable definition
  self.assertEqual(possibleAnswersAfterAttempt(prior, "AAAAA", "*____"), ["ABCDE"])
  self.assertEqual(possibleAnswersAfterAttempt(prior, "AXXXX", "+____"), ["BCDEA", "CDEAB", "DEABC", "EABCD"])
  self.assertEqual(possibleAnswersAfterAttempt(prior, "AXXBX", "+__+_"), ["BCDEA", "CDEAB", "EABCD"])
# end test

class Test_maxWordCountRemainingAfterAttempt(unittest.TestCase):
 def test_maxWordCountRemainingAfterAttempt(self: Test_maxWordCountRemainingAfterAttempt) -> None:
  prior = ["ABCDE", "BCDEA", "CDEAB", "DEABC", "EABCD"] # variable definition
  d = Dictionary[str, int]() # variable definition
  self.assertEqual(maxWordCountRemainingAfterAttempt(prior, "AAAAA"), 1)
  self.assertEqual(maxWordCountRemainingAfterAttempt(prior, "AXXXX"), 4)
  self.assertEqual(maxWordCountRemainingAfterAttempt(prior, "XXXXX"), 5)
# end test

class Test_allRemainingWordCounts(unittest.TestCase):
 def test_allRemainingWordCounts(self: Test_allRemainingWordCounts) -> None:
  possAnswers = ["ABCDE", "BCDEA", "CDEAB", "DEABC", "EABCD"] # variable definition
  wordcounts = allRemainingWordCounts(possAnswers) # variable definition
  self.assertEqual(wordcounts.toString(), "[ABCDE 4, BCDEA 4, CDEAB 4, DEABC 4, EABCD 4]")
# end test

main()
