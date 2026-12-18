# Assignment 1: Classes and Methods (CS 2155)

Variant **0** — Parking Management System (`ParkingSpot` and `ParkingLot`).

## Project Structure
- `src/ParkingSpot.java` — main entity with static ID generator, overloaded constructors using `this(...)`, validation with `IllegalArgumentException`, getters/setters, `parkVehicle`, `releaseSpot`, `isAvailable`, and `toString()`.
- `src/ParkingLot.java` — container managing `ParkingSpot[]` with add, remove by ID, search, availability/average rate statistics, and empty/full array handling.
- `src/Main.java` — demonstration of all features and `try/catch` validation checks without user input.
- `src/ParkingLotTest.java` — automated checks covering normal, boundary, and invalid cases.

## How to Run
Open the project in IntelliJ IDEA and run `Main` or `ParkingLotTest`.