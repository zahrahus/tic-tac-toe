# Tic-Tac-Toe Game – Java

This project is a two-player Tic-Tac-Toe game developed in Java.

The game has two versions: 
a console-based version and a graphical user interface (GUI) built using Java Swing. 
Both allow two players to take turns placing Xs and Os on a 3x3 board until one player wins or the game ends in a draw.

# Features

- **Console Version:** Allows players to enter row and column numbers to place their markers.
- **Graphical Interface:** Provides an interactive 3x3 game board using Java Swing.
- **Turn Management:** Automatically switches between Player X and Player O.
- **Move Validation:** Prevents players from selecting occupied squares or entering invalid coordinates.
- **Win Detection:** Checks all eight possible winning combinations across rows, columns and diagonals.
- **Draw Detection:** Identifies when the board is full and no player has won.
- **JUnit Testing:** Includes eight tests covering all possible winning combinations, with all eight tests passing.

# Technologies Used

- Java
- Java Swing
- JUnit 4
- Object-Oriented Programming
- Model-View-Controller (MVC) design pattern

# Project Structure

| File | Description |
|---|---|
| `TicTacToeModel.java` | Handles the game board, player turns and game logic. |
| `TicTacToeView.java` | Creates the graphical user interface. |
| `TicTacToeController.java` | Handles player interactions and connects the model with the view. |
| `TicTacToeConsole.java` | Runs the console-based version of the game. |
| `TicTacToeModelTest.java` | Contains JUnit tests for the winning conditions. |

## Running the Project

You will need Java installed to run the game.

**Console Version**

Compile the Java files:

```bash
javac TicTacToeModel.java TicTacToeConsole.java
```

Run the game:

```bash
java TicTacToeConsole
```

**Graphical Version**

Compile the Java