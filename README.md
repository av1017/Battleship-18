# Battleship-18

A Java implementation of the classic Battleship board game.

## About

Battleship is a strategic guessing game typically played between two players. Each player has a fleet of ships positioned on a grid, and players take turns calling out coordinates to try to "hit" and sink their opponent's ships.

## Project Status

This project is currently in early development. The foundation for ship classes is being built.

## Current Implementation

### Ship Classes

- **Carrier** (`Carrier.java`) - The largest ship in the fleet with dimensions 1 x 5

## Game Rules

In the traditional Battleship game:
- Each player has a fleet of ships of varying sizes
- Ships are placed on a grid (typically 10x10)
- Players take turns guessing coordinates to attack
- The goal is to sink all of the opponent's ships before they sink yours

### Standard Ship Fleet

- **Carrier** - 5 spaces
- **Battleship** - 4 spaces
- **Cruiser** - 3 spaces
- **Submarine** - 3 spaces
- **Destroyer** - 2 spaces

## Getting Started

### Prerequisites

- Java Development Kit (JDK) 8 or higher
- A Java IDE or text editor

### Running the Game

```bash
# Compile Java files
javac *.java

# Run the main game (to be implemented)
java Battleship
```

## Development

This project is under active development. Future implementations will include:
- Complete ship class implementations
- Game board representation
- Player turn management
- Hit/miss detection
- Win condition checking
- User interface (console-based or graphical)

## Contributing

Contributions are welcome! Feel free to submit issues or pull requests.

## License

This project is open source and available for educational purposes.
