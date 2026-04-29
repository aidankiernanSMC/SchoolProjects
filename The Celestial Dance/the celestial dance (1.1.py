# the celestial dance (1.1.9)
import turtle as trtl
import random
import math

turtle_Static = trtl.Turtle()

# the void
trtl.bgcolor("black")
turtle_Static.speed(0)
turtle_Static.pensize(2)
turtle_Static.color('white')

#######################################################################
# new star functions
######### white
def starWhiteSmall():
    turtle_Static.pencolor("white")
    turtle_Static.setheading(72)
    turtle_Static.pensize(2)
    for star in range(5):
        turtle_Static.forward(5)
        turtle_Static.right(144)

def starWhiteMed():
    turtle_Static.pencolor("white")
    turtle_Static.setheading(72)
    turtle_Static.pensize(2)
    for star in range(5):
        turtle_Static.forward(10)
        turtle_Static.right(144)
    
def starWhiteBig():
    turtle_Static.pencolor("white")
    turtle_Static.setheading(72)
    turtle_Static.pensize(3)
    for star in range(5):
        turtle_Static.forward(15)
        turtle_Static.right(144)

########### red

def starRedSmall():
    turtle_Static.pencolor("Red")
    turtle_Static.setheading(72)
    turtle_Static.pensize(2)
    for star in range(5):
        turtle_Static.forward(5)
        turtle_Static.right(144)

def starRedMed():
    turtle_Static.pencolor("Red")
    turtle_Static.setheading(72)
    turtle_Static.pensize(2)
    for star in range(5):
        turtle_Static.forward(10)
        turtle_Static.right(144)
    
def starRedBig():
    turtle_Static.pencolor("Red")
    turtle_Static.setheading(72)
    turtle_Static.pensize(3)
    for star in range(5):
        turtle_Static.forward(15)
        turtle_Static.right(144)

########### blue

def starBlueSmall():
    turtle_Static.pencolor("Light blue")
    turtle_Static.setheading(72)
    turtle_Static.pensize(2)
    for star in range(5):
        turtle_Static.forward(5)
        turtle_Static.right(144)

def starBlueMed():
    turtle_Static.pencolor("Light blue")
    turtle_Static.setheading(72)
    turtle_Static.pensize(2)
    for star in range(5):
        turtle_Static.forward(10)
        turtle_Static.right(144)
    
def starBlueBig():
    turtle_Static.pencolor("Light blue")
    turtle_Static.setheading(72)
    turtle_Static.pensize(3)
    for star in range(5):
        turtle_Static.forward(15)
        turtle_Static.right(144)

############# orange

def starOrangeSmall():
    turtle_Static.pencolor("#ff531c")
    turtle_Static.setheading(72)
    turtle_Static.pensize(2)
    for star in range(5):
        turtle_Static.forward(5)
        turtle_Static.right(144)

def starOrangeMed():
    turtle_Static.pencolor("#ff531c")
    turtle_Static.setheading(72)
    turtle_Static.pensize(2)
    for star in range(5):
        turtle_Static.forward(10)
        turtle_Static.right(144)
    
def starOrangeBig():
    turtle_Static.pencolor("#ff531c")
    turtle_Static.setheading(72)
    turtle_Static.pensize(3)
    for star in range(5):
        turtle_Static.forward(15)
        turtle_Static.right(144)

###################### yellow

def starYellowSmall():
    turtle_Static.pencolor("yellow")
    turtle_Static.setheading(72)
    turtle_Static.pensize(2)
    for star in range(5):
        turtle_Static.forward(5)
        turtle_Static.right(144)

def starYellowMed():
    turtle_Static.pencolor("yellow")
    turtle_Static.setheading(72)
    turtle_Static.pensize(2)
    for star in range(5):
        turtle_Static.forward(10)
        turtle_Static.right(144)
    
def starYellowBig():
    turtle_Static.pencolor("yellow")
    turtle_Static.setheading(72)
    turtle_Static.pensize(3)
    for star in range(5):
        turtle_Static.forward(15)
        turtle_Static.right(144)

############################################################
# asteroids

##########################
# snipet of code for less walls of text

def fillCircle(size):
    turtle_Static.begin_fill()
    turtle_Static.circle(size)
    turtle_Static.end_fill()


##########################


def asterSmall():
    turtle_Static.color("grey")
    fillCircle(7)
    turtle_Static.left(90)
    turtle_Static.forward(1)
    turtle_Static.right(90)
    turtle_Static.color("#2a2a2a")
    fillCircle(7)
    turtle_Static.left(90)
    turtle_Static.forward(3)
    turtle_Static.right(90)
    turtle_Static.color("#1a1a1a")
    fillCircle(3)

def asterMed():
    turtle_Static.color("grey")
    fillCircle(12)
    turtle_Static.left(90)
    turtle_Static.forward(2)
    turtle_Static.right(90)
    turtle_Static.color("#2a2a2a")
    fillCircle(12)
    turtle_Static.left(90)
    turtle_Static.forward(5)
    turtle_Static.right(90)
    turtle_Static.color("#1a1a1a")
    fillCircle(5)
    
def asterBig():
    turtle_Static.color("grey")
    fillCircle(20)
    turtle_Static.left(90)
    turtle_Static.forward(4)
    turtle_Static.right(90)
    turtle_Static.color("#2a2a2a")
    fillCircle(20)
    turtle_Static.left(90)
    turtle_Static.forward(5)
    turtle_Static.right(90)
    turtle_Static.color("#1a1a1a")
    fillCircle(5)
    turtle_Static.left(60)
    turtle_Static.penup()
    turtle_Static.forward(17)
    turtle_Static.pendown()
    turtle_Static.right(60)
    fillCircle(5)
    turtle_Static.left(180)
    turtle_Static.penup()
    turtle_Static.forward(18)
    turtle_Static.pendown()
    turtle_Static.color("#0a0a0a")
    turtle_Static.right(180)
    fillCircle(8)

#################################################################
# mega star list
starList = [starWhiteSmall, starWhiteSmall, starWhiteSmall, starRedSmall, starRedSmall, starRedSmall, starBlueSmall, starBlueSmall, starBlueSmall, starOrangeSmall, starOrangeSmall, starOrangeSmall, starYellowSmall, starYellowSmall, starYellowSmall, starWhiteMed, starWhiteMed, starRedMed, starRedMed, starBlueMed, starBlueMed, starOrangeMed, starOrangeMed, starYellowMed, starYellowMed, starWhiteBig, starRedBig, starBlueBig, starOrangeBig, starYellowBig]
# begin
turtle_Static.penup()
turtle_Static.goto(-450,380)
turtle_Static.pendown()
# make stars

turtle_Static._tracer(False) # thanks to furas on stack overflow for this nifty trick

while True:
    turtle_Static.pendown()
    randStar = random.randint(0,29)
    starList[randStar]()
    turtle_Static.setheading(0)
    randXMove = random.randint(40,80)
    turtle_Static.penup()
    turtle_Static.forward(randXMove)
    if turtle_Static.xcor() >= 450:
        randYMove = random.randint(40,80)
        turtle_Static.goto(-450, turtle_Static.ycor() - randYMove)
    if turtle_Static.ycor() <= -380:
        break

turtle_Static._update()
turtle_Static._tracer(True)


#################### THE SUN

# sun rays
turtle_Static.goto(0,0)
turtle_Static.pencolor("#e22912")
rayAngle = 0
for sunray in range(16):
    turtle_Static.setheading(rayAngle)
    turtle_Static.pendown()
    turtle_Static.forward(60)
    turtle_Static.penup()
    turtle_Static.goto(0,0)
    rayAngle = rayAngle + 22.5
#sun body

turtle_Static.setheading(270)
turtle_Static.forward(45)
turtle_Static.setheading(0)
turtle_Static.color("#ed6a1c")
fillCircle(45)
turtle_Static.setheading(90)
turtle_Static.forward(5)
turtle_Static.setheading(0)
turtle_Static.color("#ed991c")
fillCircle(40)


################### ASTEROIDS

turtle_Static.goto(0,0)
asterList = [ asterSmall, asterSmall, asterSmall, asterMed, asterMed, asterBig,]
# make the rings
asterAngle = 0
asterMinDist = 300
asterMaxDist = 340

turtle_Static._tracer(False)
for ring in range(2):
    for asteroid in range(46):
        turtle_Static.penup()
        turtle_Static.setheading(asterAngle)
        randAsterPlace = random.randint(asterMinDist,asterMaxDist)
        randAster = random.randint(0,5)
        turtle_Static.forward(randAsterPlace)
        turtle_Static.pendown()
        turtle_Static.right(90)
        asterList[randAster]()
        turtle_Static.penup()
        turtle_Static.goto(0,0)
        asterAngle = asterAngle + 7.82608695652
    asterMinDist = asterMinDist + 40
    asterMaxDist = asterMaxDist + 40


turtle_Static._update()
turtle_Static._tracer(True)



########################################################################################################################################
#################### DYNAMIC ####################

mercury = trtl.Turtle()
venus = trtl.Turtle()
earth = trtl.Turtle()
mars = trtl.Turtle()
jupiter = trtl.Turtle()

trtl.addshape("mercury.gif")
mercury.shape("mercury.gif")
trtl.addshape("venus.gif")
venus.shape("venus.gif")
trtl.addshape("earth.gif")
earth.shape("earth.gif")
trtl.addshape("mars.gif")
mars.shape("mars.gif")
trtl.addshape("jupiter.gif")
jupiter.shape("jupiter.gif")

#####################################
# convenience

def allPenup():
    mercury.penup()
    earth.penup()
    mars.penup()
    jupiter.penup()
    venus.penup()

def allPendown():
    mercury.pendown()
    earth.pendown()
    mars.pendown()
    jupiter.pendown()
    venus.pendown()

####################################
# set starting position

allPenup()
mercury.setheading(270)
venus.setheading(270)
earth.setheading(270)
mars.setheading(270)
jupiter.setheading(270)

mercury.forward(85)
venus.forward(150)
earth.forward(215)
mars.forward(280)
jupiter.forward(430)

mercury.setheading(0)
venus.setheading(0)
earth.setheading(0)
mars.setheading(0)
jupiter.setheading(0)
allPendown()
mercury.pencolor("white")
venus.pencolor("white")
earth.pencolor("white")
mars.pencolor("white")
jupiter.pencolor("white")


####################################
# start movement

me_orbit = 2*85*math.pi/360
v_orbit = 2*150*math.pi/360
e_orbit = 2*215*math.pi/360
ma_orbit = 2*280*math.pi/360
j_orbit = 2*430*math.pi/360

mercury.speed(0)
venus.speed(0)
earth.speed(0)
mars.speed(0)
jupiter.speed(0)

me_rand = random.randint(1,20)
v_rand = random.randint(1,20)
e_rand = random.randint(1,20)
ma_rand = random.randint(1,20)
j_rand = random.randint(1,20) 

while True:
    for speed in range(me_rand):
        mercury.forward(me_orbit)
        mercury.left(1)

    for speed in range(v_rand):
        venus.forward(v_orbit)
        venus.left(1)

    for speed in range(e_rand):
        earth.forward(e_orbit)
        earth.left(1)
 
    for speed in range(ma_rand):
        mars.forward(ma_orbit)
        mars.left(1)
 
    for speed in range(j_rand):
        jupiter.forward(j_orbit)
        jupiter.left(1)



wn = trtl.Screen()
wn.mainloop()