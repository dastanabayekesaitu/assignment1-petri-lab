# Petri Lab: Grow Your First Colony

## 1. What the program does

This is a Java program which simulates microbes in a petri dish. Each microbe has a name, a species, energy, size and a generation.

During each tick the microbes lose some energy. If they have sufficient energy they will divide and produce a new microbe. If their energy drops to zero they will die.

The petri dish can also feed the microbes, remove the dead ones and give you information about the population.

## 2. How to run the project

The project was created and tested using IntelliJ IDEA.

To run the program:

1. Open the project in IntelliJ IDEA.
2. Make sure Java 17 or a later version is installed.
3. Open the "Main.java" file.
4. Click the green Run button next to the "main()" method.
5. To run the tests, open "PetriTests.java" and click Run.

IntelliJ IDEA will compile and run the files automatically.

## 3. Screenshots

Main program output:

![Main output](docs/screenshots/Main-output.png)

PetriTests output:

![PetriTests output](docs/screenshots/PetriTests-output.png)

The full outputs are also saved in the docs/screenshots/ folder.

## 4. Design questions

### Why are there no setters for species, energy and generation?

I didn't add public setters as those values should only be allowed to change in certain circumstances.

A microbe cannot alter its species once it's been created. It will go through energy changes as it feeds, as it lives and as it divides. The generation is set at the time of its creation and will increase for the new microbes as a result of division.

This keeps the program working properly.

### Why does tick() save the number of microbes prior to the loop?

The `before` variable stores the number of microbes in the dish at the start of a tick.

This is important as new microbes can arise during division. Without that variable, new microbes could also lose energy or divide in the same tick.

By saving the original number, the new microbes only get going on the next tick.

### One bug and how it was fixed

I found a problem with splitting an odd amount of energy.

When a microbe divides both the parent and the daughter should get half the original energy.

I sorted this out by working out half the energy and then assigning that same value to both microbes.

For example if a microbe has 81 energy both microbes will get 40.

## 5. AI use

I used ChatGPT to help me with understanding the assignment, checking the code and spotting any issues. It also helped me to create the test cases, write the README and produce the UML diagram.

AI was used in the development of Microbe.java, PetriDish.java, Main.java, PetriTests.java, README.md and docs/classes.png.

I need to understand how the code works and be able to explain it and make changes to it during the defence.
