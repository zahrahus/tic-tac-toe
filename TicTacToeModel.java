public class TicTacToeModel {

    private char[][] board; // private attributes
    private char currentPlayer;
    private char lastplayer;

    public TicTacToeModel() {
        board = new char [3][3]; //create the 3x3 board.
        currentPlayer = 'X';
        initialiseBoard();
    }

    public char getCurrentPlayer(){
        return currentPlayer;
    }
    public void switchPlayer() { // switching the players from X to O or O to X.
        if (currentPlayer == 'X') {
            currentPlayer = 'O';
        } else {
             currentPlayer = 'X';
        }
    }
    public char getMark(int row, int col) {
        return board [row] [col];
    }
    
    private void initialiseBoard() { // fill every space with a '-'
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                board[row][col] = '-';
            }
        }
    }
    
    public boolean placeMark (int row, int col) { // places the player's mark on the board.
        if (board[row][col] == '-') {
            board[row][col] = currentPlayer;
            lastplayer = currentPlayer; // remembering which player just played.
            switchPlayer();
            return true; // true if the move was valid.
        } else {
            return false; // false if the square was taken.
        }
    }

    public char getLastPlayer() {
        return lastplayer;
    } // ensures the correct win message is printed.


   public boolean checkForWin() { // checking all winning conditions.
    return checkRows() || checkColumns() || checkDiagonals();
   }
   
   private boolean checkRows() { // checking if any row has 3 matching Xs or Os.
    for (int row = 0; row < 3; row++) {
        if (board[row][0] != '-' &&
            board[row][0] == board[row][1] &&
            board[row][1] == board[row][2]) {
                return true;
            }
        }
        return false;
   }

   private boolean checkColumns() { // checking if any column has 3 matching Xs or Os.
    for (int col = 0; col < 3; col++) {
        if (board[0][col] != '-' &&
            board[0][col] == board[1][col] &&
            board[1][col] == board[2][col]) {
                return true;
            }
        }
        return false;
   }

   private boolean checkDiagonals() { // checking if either diagonals have 3 matching Xs or Os.
    if (board[0][0] != '-' &&
            board[0][0] == board[1][1] &&
            board[1][1] == board[2][2]) {
                return true;
            }

            if (board[0][2] != '-' &&
                board[0][2] == board[1][1] &&
                board[1][1] == board[2][0]) {
                    return true;
                }
        
        return false;
   }

   public void resetBoard() { // resetting the board back for a new game.
    currentPlayer = 'X';
    initialiseBoard();
   }

   public boolean isBoardFull() { // checking if board is full.
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                if (board[row][col] == '-') {
                    return false; // false if an empty square is found. '-'
                }
            }
        }
        return true; // otherwise true.
    }
}
