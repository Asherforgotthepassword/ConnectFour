import java.util.*;

/**
 * Simulates a ConnectFour board, allowing tokens to be inserted and removed from the top and checking for status of columns.
 */
public class Board {
    public static final int COLS = 7;
    private List<Stack<Token>> board;

    public Board() { clear(); }

    /**
     * Returns {@code true} if the board is completely filled.
     * @return {@code true} if the board is completely filled, {@code false} otherwise
     */
    public boolean isFull() {
        for (int i = 0; i < board.size(); i++) { if (!isColumnFull(i)) return false; }
        return true;
    }

    /**
     * Adds token of specified name to top of specified column.
     * @param col the column where the token is going to be placed
     * @param name the name of the token ("Arie" or "Nithya")
     * @return {@code true} if push was successful, {@code false} otherwise
     */
    public boolean push(int col, String name) {
        if (isColumnFull(col)) return false;
        board.get(col).push(new Token(name));
        return true;
    }

    /**
     * Removes topmost token from specified column.
     * @param col the column where the token is going to be removed
     * @return removed token if pop was successful, {@code null} otherwise
     */
    public Token pop(int col){
        if (!board.get(col).isEmpty()) {
            return board.get(col).pop();
        }
        return null;
    }

    /**
     * Returns Token from the specified row and column.
     * @param row the row of target token
     * @param col the column of target token
     * @return the token at the specified row and column
     */
    public Token getToken(int row, int col){ return board.get(col).elementAt(row); }

    /**
     * Returns {@code true} if the specified column is full.
     * @param col the column being checked
     * @return {@code true} if the specified column is full, {@code false} otherwise
     */
    public boolean isColumnFull(int col) { return board.get(col).size() == 6; }

    /**
     * Initializes or clears the board.
     */
    public void clear(){
        board = new ArrayList<>();
        for (int i = 0; i < 7; i++) { board.add(new Stack<Token>()); }
    }

    /**
     * Returns a string representation of the board in its current state.
     * @return a string representation of the board
     */
    @Override
    public String toString(){
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < board.getFirst().size(); i++) {
            for (Stack<Token> tokens : board) { result.append(tokens.elementAt(i)).append(" "); }
            result.append("\n");
        }
        /**
         *   ___  ___  _  _ _  _ ___ ___ _____   ___ ___  _   _ ___
         *  / __|/ _ \| \| | \| | __/ __|_   _| | __/ _ \| | | | _ \
         * | (__| (_) | .` | .` | _| (__  | |   | _| (_) | |_| |   /
         *  \___|\___/|_|\_|_|\_|___\___| |_|   |_| \___/ \___/|_|_\
         *
         * Drop tokens into columns 1-7. First to get four in a row wins!
         * Arie = A, Nithya = N
         *
         * +---+---+---+---+---+---+---+
         * |   |   |   |   |   |   |   |
         * +---+---+---+---+---+---+---+
         * |   |   |   |   |   |   |   |
         * +---+---+---+---+---+---+---+
         * | A |   |   |   |   |   |   |
         * +---+---+---+---+---+---+---+
         * | A | N |   |   |   |   |   |
         * +---+---+---+---+---+---+---+
         * | A | N |   |   |   |   |   |
         * +---+---+---+---+---+---+---+
         * | A | N |   |   |   |   |   |
         * +---+---+---+---+---+---+---+
         *   1   2   3   4   5   6   7
         * *****************************
         * *** Player 1 (Arie) wins! ***
         * *****************************
         */

        return result.toString();
    }
}
