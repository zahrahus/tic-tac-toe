import java.util.Scanner;

public class TicTacToeConsole {
    private char[][] boardDisplay;
    private char currPlayer;
    private Scanner inputScan;
    private int usersRow;
    private int usersCol;
    private TicTacToeModel modelBoard;
    

    public TicTacToeConsole(TicTacToeModel m) {
        modelBoard = m;
        inputScan = new Scanner (System.in);
        boardDisplay = new char[3][3];
    }

    public static void main(String[] args) {
        TicTacToeModel model = new TicTacToeModel();
        TicTacToeConsole console = new TicTacToeConsole(model);
        System.out.println("\n +++ Noughts & Crosses +++");
        console.playTTT();
    }

    public void playTTT() {
    
        showDisplayBoard();

        while (true) {
            currPlayer = modelBoard.getCurrentPlayer();
            System.out.println("Player " + currPlayer + "'s turn");
            // make sure it keeps asking until the move is valid:
            boolean validMove = false;

            while (!validMove) {
            
                try{
                System.out.print("Choose next marker row: ");
                usersRow = inputScan.nextInt();

                System.out.print("Choose next marker col: ");
                usersCol = inputScan.nextInt();
                } catch (Exception e) { // error handling, if user enters letters.
                    System.out.println("Error. Please enter a number.");
                    inputScan.next();
                    continue;
                }
                if (usersRow < 0 || usersRow > 2 || usersCol < 0 || usersCol > 2) {
                    System.out.println("invalid number, row and col number must both be between 0 and 2. Please try again.");
                    continue;
                }
                    validMove = modelBoard.placeMark(usersRow, usersCol);

                if (!validMove) {
                    System.out.println("Error, that square is taken please try again.");
                }
            }
            showDisplayBoard();

            // check if the game is over due to a win.
            if (modelBoard.checkForWin()) {
            System.out.println("Player " + modelBoard.getLastPlayer() + " wins!");
            break;
        }
        // check if the game is over due to a draw.
        if (modelBoard.isBoardFull()) {
            showDisplayBoard();
            System.out.println("It's a draw! Thanks for playing!");
            break;
        }

    }

    }   

    // shows the actual display board, matching the assignment specification.
    public void showDisplayBoard() { 
        System.out.println("Board Display: ");
        for (int row = 0; row < 3; row++) {
            System.out.print(row + " ");
            for (int col = 0; col < 3; col++) {
                boardDisplay[row][col] = modelBoard.getMark(row, col);
                System.out.print("[" + boardDisplay[row][col] + "] ");
            }
            System.out.println();
        }
        System.out.print("   0   1   2");
        System.out.println();
    }
}