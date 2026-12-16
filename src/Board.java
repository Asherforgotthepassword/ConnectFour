import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;

/**
 * Simulates a ConnectFour board, allowing tokens to be inserted and removed from the top
 * and checking for status of columns.
 * The board is an ArrayList of 7 Stacks, one per column. Index 0 of each stack is the
 * bottom row, and the top of the stack is the highest token in that column.
 */
public class Board implements Iterable<Stack<Token>> {
    public static final int ROWS = 6;
    public static final int COLS = 7;

    private List<Stack<Token>> board;

    /** Creates an empty board. */
    public Board() { clear(); }

    /**
     * Returns true if nothing can be dropped in the column: it is full or doesn't exist.
     * @param col the column being checked
     * @return true if the column is full or invalid, {@code false} otherwise
     */
    public boolean isColumnFull(int col) {
        return col < 0 || col >= COLS || board.get(col).size() >= ROWS;
    }

    /**
     * Returns true if the board is completely filled.
     * @return true if every column is full, {@code false} otherwise
     */
    public boolean isFull() {
        for (int i = 0; i < COLS; i++) {
            if (!isColumnFull(i)) return false;
        }
        return true;
    }

    /**
     * Returns how many tokens are in a column. This is also the row the next token lands in.
     * @param col the column being checked
     * @return the number of tokens, or 0 for an invalid column
     */
    public int getHeight(int col) {
        return (col < 0 || col >= COLS) ? 0 : board.get(col).size();
    }

    /**
     * Adds token of specified name to top of specified column.
     * @param col the column where the token is going to be placed
     * @param name the name of the token ("Arie" or "Nithya")
     * @return true if push was successful, false if the column is invalid or full
     */
    public boolean push(int col, String name) {
        if (isColumnFull(col)) return false;
        board.get(col).push(new Token(name));
        return true;
    }

    /**
     * Removes topmost token from specified column.
     * @param col the column where the token is going to be removed
     * @return removed token if pop was successful, null if the column is invalid or empty
     */
    public Token pop(int col) {
        return (getHeight(col) == 0) ? null : board.get(col).pop();
    }

    /**
     * Returns Token from the specified row and column.
     * @param row the row of target token (0 = bottom)
     * @param col the column of target token
     * @return the token, or null if the cell is empty or off the board
     */
    public Token getToken(int row, int col) {
        return (row < 0 || row >= getHeight(col)) ? null : board.get(col).elementAt(row);
    }

    /** Initializes or clears the board. */
    public final void clear() {
        board = new ArrayList<>();
        for (int i = 0; i < COLS; i++) { board.add(new Stack<Token>()); }
    }

    /**
     * Returns an iterator over the columns, left to right.
     * @return an iterator of column stacks
     */
    @Override
    public Iterator<Stack<Token>> iterator() { return board.iterator(); }

    /**
     * Returns ASCII art of the board in its current state
     * @return ASCII art of the board
     */
    @Override
    public String toString() {
        String border = "+" + "---+".repeat(COLS) + "\n";
        StringBuilder result = new StringBuilder(border);

        for (int row = ROWS - 1; row >= 0; row--) {
            result.append("|");
            for (int col = 0; col < COLS; col++) {
                Token t = getToken(row, col);
                result.append(" ").append(t == null ? " " : t.toString()).append(" |");
            }
            result.append("\n").append(border);
        }
        for (int col = 1; col <= COLS; col++) { result.append("  ").append(col).append(" "); }
        return result.append("\n").toString();
    }
}
