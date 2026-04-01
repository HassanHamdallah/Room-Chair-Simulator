# Room & Chair Simulator

A Java OOP simple project that models a set of rooms, each containing a randomly generated array of chairs. Displays a summary table with chair color counts per room.

---

## Classes

### `Chair`
Represents a chair with the following attributes:

| Field | Type | Description |
|-------|------|-------------|
| `weight` | `double` | Weight of the chair (default: 5.5) |
| `distanceFromFrontWall` | `double` | Distance from the front wall |
| `color` | `String` | Color: `"red"`, `"yellow"`, or `"white"` |
| `dateManufactured` | `Date` | Manufacturing date (default: Oct 10, 2010) |

Key methods:
- `moveChairForward(double distance)` — decreases distance from front wall
- `moveChairBackward(double distance)` — increases distance from front wall
- Full getters and setters

### `Room`
Represents a room containing an array of chairs.

| Field | Type | Description |
|-------|------|-------------|
| `number` | `int` | Room number |
| `length` | `double` | Room length |
| `width` | `double` | Room width |
| `chairs` | `Chair[]` | Array of chairs in the room |

Key method:
- `displayRoomInfo()` — prints room number, dimensions, total chairs, and count of each color

### `Driver`
Entry point. Uses a seeded `Random` (seed = `10`) to generate 3 rooms with:
- **20–50 chairs** per room
- Room **length**: 30–50, **width**: 20–30 (random doubles)
- Room numbers starting at **201**
- Each chair assigned a random color and a random distance from the front wall

---

## Package

```
Assignment2
```

---

## How to Run

```bash
# Compile
javac Assignment2/*.java

# Run
java Assignment2.Driver
```

---

## Sample Output

```
number    length    width    total chairs    red    yellow    white

  201      45.23    28.14        38         13        12        13

  202      31.07    22.89        44         16        14        14

  203      48.91    25.67        29          9        10        10
```

---

## UML — Room Class

```
+--------------------------------------------------+
|                      Room                        |
+--------------------------------------------------+
| - number: int                                    |
| - length: double                                 |
| - width: double                                  |
| - chairs: Chair[]                                |
+--------------------------------------------------+
| + Room(number, length, width, chairs)            |
| + getNumber(): int                               |
| + setNumber(number: int): void                   |
| + getLength(): double                            |
| + setLength(length: double): void                |
| + getWidth(): double                             |
| + setWidth(width: double): void                  |
| + getChairs(): Chair[]                           |
| + setChairs(chairs: Chair[]): void               |
| + displayRoomInfo(): void                        |
+--------------------------------------------------+
```
