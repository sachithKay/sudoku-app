# Sudoku CLI Game

A production-ready command-line Sudoku game implemented in Java.

## Features
- **Puzzle Generation**: Generates a valid Sudoku puzzle with 30 pre-filled numbers.
- **User Interaction**: Enter numbers using row/column coordinates (e.g., `A3 4`).
- **Validation**:
    - Prevents modification of pre-filled cells.
    - Validates input range (1-9).
    - Checks for rule violations (row, column, and subgrid duplicates).
- **Hints**: Reveal one correct number for an empty cell.
- **Clear**: Clear a previously entered number.
- **Victory Detection**: Automatically detects when the puzzle is correctly completed.

## Environment Requirements
- **Java**: JDK 11 or higher.
- **Build Tool**: Maven 3.x.
- **OS**: Windows, Linux, or macOS.

## Project Structure
```text
src/main/java/com/sudoku/app/
├── App.java                 # Entry point
├── controller/              # Orchestrates game (Manages user inputs and game flow)
├── service/                 # Business logic (Generator, Validator, Parser)
├── model/                   # Domain entities (Board, Cell)
├── view/                    # Console rendering
└── error/                   # Custom domain exceptions
src/main/resources/
└── messages.properties      # Localized user messages
```

## Setup and Running

### Build the project
```bash
mvn clean install
```

### Run tests
```bash
mvn test
```

### Run the game
You can run the game either through Maven or directly using the generated JAR:

**Using Maven:**
```bash
mvn exec:java -Dexec.mainClass="com.sudoku.app.App"
```

**Using the JAR:**
```bash
java -jar target/sudoku-game-1.0.jar
```

## How to Play
When the game starts, you will see a 9x9 grid. Rows are labeled **A-I** and columns are labeled **1-9**.

### Commands:
- **Place a number**: `[Coordinate] [Value]` (example: `A3 4`).
- **Clear a cell**: `[Coordinate] clear` (example: `A2 clear`).
- **Hint**: `hint` - reveals a correct value for an empty cell.
- **Check Validity**: `check` - audits the current grid for rule violations.
- **Quit**: `quit` - exits the game.

## Design and Assumptions
- **MVC + Service Architecture**: Separates domain logic from console interaction.
- **Localization**: Uses `ResourceBundle` and `MessageService` for all user-facing strings, allowing easy translation.
- **Immutability**: Pre-filled cells are protected.
- **Backtracking Algorithm**: The generator uses a recursive backtracking approach to ensure 100% valid, solvable puzzles.
