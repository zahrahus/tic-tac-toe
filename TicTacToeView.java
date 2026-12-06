import java.awt.*;
import javax.swing.*;

public class TicTacToeView extends JFrame {

    private JLabel statusLabel; // private methods directly from the UML
    private JButton[][] buttons;

    public TicTacToeView() {

        setLayout(new BorderLayout()); // matching the layout in the examples.
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(3, 3));
        buttons = new JButton[3][3];
        statusLabel = new JLabel("Player X's turn");

        add(statusLabel, BorderLayout.SOUTH); // placing the text in the bottom.
        add(buttonPanel, BorderLayout.CENTER); // placing the button in the middle of each square.

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                buttons[row][col] = new JButton("-");
                buttonPanel.add(buttons[row][col]);
                }
        }

        // designing the GUI.
        setTitle("Tic Tac Toe"); 
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // ensures it is fully closed.
        setVisible(true);
    }


    public static void main(String[] args) {
        new TicTacToeView();
    }

    public JButton[][] getButtons() {
        return buttons;
    }
// constructor methods from the UML.
    public void setStatus(String status) {
        statusLabel.setText(status);
    }
}