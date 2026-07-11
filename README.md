# RoomPaintCalculator
A small java program I came up with, when we had to calculate with a friend how much paint we needed for his house.

I have added in this repository both a .jar file and an installer for an .exe if you don't have java installed.

## Commands for a new build

1. Run the following commands to remove previous jar and installer :

- Remove-Item -Recurse -Force out
- Remove-Item -Recurse -Force installer
- Remove-Item HousePaintCalculator.jar

2. Compile the program by running : 

- javac -d out src/*.java

3. Create the .jar file : 

- jar cfe HousePaintCalculator.jar src.IntroMenu -C out .

4. Create the .exe installer : 

- jpackage --type app-image --name HousePaintCalculator --input . --main-jar HousePaintCalculator.jar --main-class src.IntroMenu --icon assets/brushIcon.ico --dest installer

