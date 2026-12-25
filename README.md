# OOP — Assignment 1

## Overview
This project implements a simple parking management system in Java (Variant 0: `ParkingSpot` and `ParkingLot`). It demonstrates core object-oriented programming concepts: encapsulation, constructors with `this(...)`, static ID generation, input validation with exceptions, array-based container management, and automated testing.

## Project Structure
* `ParkingSpot.java` — main entity class representing a single parking spot (auto-generated ID, code, type, hourly rate, occupation status, and vehicle plate). Includes validation and behaviour methods (`isAvailable`, `parkVehicle`, `releaseSpot`).
* `ParkingLot.java` — container class that stores `ParkingSpot` objects in a fixed-size array. Supports adding, removing by ID, searching by ID/code, handling empty/full states, and calculating statistics (`countAvailableSpots`, `averageHourlyRate`, `getAvailableSpots`).
* `Main.java` — demonstration program that creates objects, calls every method without user input, and handles invalid inputs using `try/catch`.
* `ParkingSpotTest.java` — standalone test class with 9 checks covering normal, boundary, and invalid cases (`PASS` / `FAIL`).
* 
### How to Run
1. Open the project folder in IntelliJ IDEA (`File` -> `Open...` -> select the folder with `.java` files).
2. Wait until IntelliJ IDEA indexes the project and marks the source folder as ready.
3. Open `Main.java` in the editor and click the green **Run** icon (`▶`) next to `main` (or press `Shift + F10` on Windows/Linux, `Ctrl + R` on macOS).
4. Check the **Run** tool window at the bottom to see the demonstration output.
5. Open `ParkingSpotTest.java` and click the green **Run** icon (`▶`) next to `main` to see the `PASS` / `FAIL` test results.
