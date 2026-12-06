import static org.junit.Assert.*;
import org.junit.Test;
import org.junit.Before; 


// JUnit test class for the TicTacToeModel. Task 1.2
// This will test all 8 winning conditions for checkForWin().


public class TicTacToeModelTest {
    private TicTacToeModel model;

    @Before
    public void TestSetUp() {
        model = new TicTacToeModel();
        System.out.println("\nTest set up Complete.");
    }

    @Test
    public void TestWinRow0() { // This condition will check the win with 3 Xs along the 0 row (top row).
    System.out.println("\n Test 1 - Row 0.");
    model.placeMark(0, 0); // X goes here.
    model.placeMark(1, 0); // O goes here.
    model.placeMark(0, 1); // X goes here.
    model.placeMark(1, 1); // O goes here.
    model.placeMark(0, 2); // X goes here.
    System.out.println("checkForWin() returned: " + model.checkForWin());
    assertTrue(model.checkForWin());
    System.out.println("Row 0 PASSED. \n");
    }

    @Test
    public void TestWinRow1() {
        System.out.println("Test 2 - Row 1."); // This condition checks the win with 3 Xs along row 1.
        model.placeMark(1, 0); // X goes here.
        model.placeMark(2, 0); // O goes here.
        model.placeMark(1, 1); // X goes here.
        model.placeMark(2, 1); // O goes here.
        model.placeMark(1, 2); // X goes here.
        System.out.println("checkForWin() returned: " + model.checkForWin());
        assertTrue(model.checkForWin());
        System.out.println("Row 1 PASSED. \n");
    }

    @Test
    public void TestWinRow2() { // This condition checks the win with 3 Xs along row 2.
        System.out.println("Test 3 - Row 2.");
        model.placeMark(2, 0); // X goes here.
        model.placeMark(1, 0); // O goes here.
        model.placeMark(2, 1); // X goes here.
        model.placeMark(1, 1); // O goes here.
        model.placeMark(2, 2); // X goes here.
        System.out.println("checkForWin() returned: " + model.checkForWin());
        assertTrue(model.checkForWin());
        System.out.println("Row 2 PASSED.\n ");
    }

    @Test
    public void TestWinColumn0() {
        System.out.println("Test 4 - Column 0."); // Checks the wins with 3 Xs down column 0.
        model.placeMark(0, 0); // X goes here.
        model.placeMark(0, 1); // O goes here.
        model.placeMark(1, 0); // X goes here.
        model.placeMark(1, 1); // O goes here.
        model.placeMark(2, 0); // X goes here.
        System.out.println("checkForWin() returned: " + model.checkForWin());
        assertTrue(model.checkForWin());
        System.out.println("Column 0 PASSED. \n");
    }


    @Test
    public void TestWinColumn1() {
        System.out.println("Test 5 - Column 1."); // Checks the wins with 3 Xs down column 1.
        model.placeMark(0, 1); // X goes here.
        model.placeMark(0, 0); // O goes here.
        model.placeMark(1, 1); // X goes here.
        model.placeMark(1, 0); // O goes here.
        model.placeMark(2, 1); // X goes here.
        System.out.println("checkForWin() returned: " + model.checkForWin());
        assertTrue(model.checkForWin());
        System.out.println("Column 1 PASSED. \n");
    }

    @Test
    public void TestWinColumn2() {
        System.out.println("Test 6 - Column 2."); // Checks the wins with 3 Xs down column 2.
        model.placeMark(0, 2); // X goes here.
        model.placeMark(0, 0); // O goes here.
        model.placeMark(1, 2); // X goes here.
        model.placeMark(1, 0); // O goes here.
        model.placeMark(2, 2); // X goes here.
        System.out.println("checkForWin() returned: " + model.checkForWin());
        assertTrue(model.checkForWin());
        System.out.println("Column 2 PASSED. \n");
    }

    @Test
    public void TestWinDiagonalTopLeftToBottomRight() { // This diagonal crosses from the top left to bottom right.
        System.out.println("Test 7 - Diagonal Top Left to Bottom Right.");
        model.placeMark(0, 0); // X goes here.
        model.placeMark(0, 1); // O goes here.
        model.placeMark(1, 1); // X goes here.
        model.placeMark(0, 2); // O goes here.
        model.placeMark(2, 2); // X goes here.
        System.out.println("checkForWin() returned: " + model.checkForWin());
        assertTrue(model.checkForWin());
        System.out.println("Diagonal Top Left to Bottom Right. PASSED. \n");
    }

    @Test
    public void TestWinDiagonalTopRightToBottomLeft() { // This diagonal crosses from the top right to the bottom left.
        System.out.println("Test 8 - Diagonal Top Right to Bottom Left.");
        model.placeMark(0, 2); // X goes here.
        model.placeMark(0, 0); // O goes here.
        model.placeMark(1, 1); // X goes here.
        model.placeMark(1, 2); // O goes here.
        model.placeMark(2, 0); // X goes here.
        System.out.println("checkForWin() returned: " + model.checkForWin());
        assertTrue(model.checkForWin());
        System.out.println("Diagonal Top Right to Bottom Left. PASSED. \n");
    }

public static void main(String[] args) {
    org.junit.runner.JUnitCore.main("TicTacToeModelTest");
} // by adding a main method like this, it will call this main method in the terminal. Instead of running the TicTacToeConsole().

}
