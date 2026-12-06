import javax.swing.*;
import java.awt.event.*;

public class TicTacToeController {

    private TicTacToeModel model; // private attributes.
    private TicTacToeView view;
    

    public TicTacToeController(TicTacToeModel m, TicTacToeView v) {
        model = m;
        view = v;
        hookupListeners();
        view.setStatus("Player" + model.getCurrentPlayer() + "'s turn"); // shows which players turn it is.

    }

    private void hookupListeners() { // the constructor as per the UML.
        JButton[][] buttons = view.getButtons();

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                int r = row;
                int c = col;

                buttons[row][col].addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) { // only does something if the square is empty.
                        if (model.placeMark(r, c)) {
                            buttons[r][c].setText(String.valueOf(model.getLastPlayer())); // showing either X or O on the button.

                            if (model.checkForWin()) {
                                view.setStatus("Player" + model.getLastPlayer() + "wins");
                                disableButton(); // if a player wins the game ends.
                            }
                            else if (model.isBoardFull()){
                                view.setStatus("It's a draw");
                                disableButton();
                            }
                            else { // else if the game is still going, tells the next player its their turn.
                                view.setStatus("player" + model.getCurrentPlayer() + "'s turn");
                            }
                        }
                    }
                });
            }
        }
    }
   

    private void disableButton() { // following UML. Ensuring no more moves are made.
        JButton[][] buttons = view.getButtons();

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                buttons[row][col].setEnabled(false);
            }
        }
    }

    public static void main(String[] args) { // calling the main method. Creating the model, view, controller.
        TicTacToeView view = new TicTacToeView();
        TicTacToeModel model = new TicTacToeModel();

        TicTacToeController controller = new TicTacToeController(model, view); // used to start the application
    }
}