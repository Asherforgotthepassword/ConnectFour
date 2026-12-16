import java.util.Stack;

public class ConnectFour {

    public static final int CONNECT = 4;

    /** What happened after a drop. */
    public enum Result { CONTINUE, WIN, DRAW, INVALID }

    /** The four directions to check: horizontal, vertical, diagonal /, diagonal \. */
    private static final int[][] DIRECTIONS = { {0, 1}, {1, 0}, {1, 1}, {1, -1} };

    private final Board board;
    private final Player player1;
    private final Player player2;
    private Player currentPlayer;
    private Player winner;
    private boolean draw;
    private final Stack<Integer> undoStack = new Stack<>();
    private final Stack<Integer> redoStack = new Stack<>();

    /**
     * Creates a new game.
     * @param first the player who moves first
     * @param second the player who moves second
     */
    public ConnectFour(Player first, Player second) {
        board = new Board();
        player1 = first;
        player2 = second;
        currentPlayer = first;
    }

    /**
     * Drops the current player's token into a column. Records the move for undo,
     * clears the redo history, checks for a win or draw, and switches turns.
     * @param column the column 0–6
     * @return CONTINUE, WIN, DRAW, or INVALID (nothing changes on INVALID)
     */
    public Result drop(int column) {
        if (gameOver() || board.isColumnFull(column)) return Result.INVALID;  // also rejects -1, 7, ...
        redoStack.clear();          // a new move makes old redos meaningless
        return place(column);
    }

    /**
     * Places the current player's token without touching redoStack. Shared by drop and redo.
     * @param column a column already known to be open
     * @return CONTINUE, WIN, or DRAW
     */
    private Result place(int column) {
        board.push(column, currentPlayer.getTokenName());
        undoStack.push(column);

        if (checkWin(board, column)) {
            winner = currentPlayer;     // turn does not switch after a win
            return Result.WIN;
        }
        if (board.isFull()) {
            draw = true;
            return Result.DRAW;
        }
        currentPlayer = (currentPlayer == player1) ? player2 : player1;
        return Result.CONTINUE;
    }

    /**
     * Takes back the last move and gives the turn back to whoever made it.
     * Also works after a win or draw, which reopens the game.
     * @return true if a move was undone, {@code false} if there was nothing to undo
     */
    public boolean undo() {
        if (undoStack.isEmpty()) return false;

        int column = undoStack.pop();
        board.pop(column);
        redoStack.push(column);

        if (gameOver()) {
            // After a win or draw the turn never switched, so the mover is still current.
            winner = null;
            draw = false;
        } else {
            currentPlayer = (currentPlayer == player1) ? player2 : player1;
        }
        return true;
    }

    /**
     * Replays the most recently undone move.
     * @return true if a move was redone, {@code false} if there was nothing to redo
     */
    public boolean redo() {
        if (redoStack.isEmpty() || gameOver()) return false;
        place(redoStack.pop());
        return true;
    }


    /**
     * Checks whether the top token of a column is part of CONNECT or more in a row.
     * @param board the board
     * @param column the column of the last move
     * @return true if that token wins
     */
    public static boolean checkWin(Board board, int column) {
        int row = board.getHeight(column) - 1;
        if (row < 0) return false;          // empty or invalid column
        String name = board.getToken(row, column).getName();

        for (int[] d : DIRECTIONS) {
            int count = 1;                  // the token itself
            for (int sign = -1; sign <= 1; sign += 2) {     // look both ways: -1 then +1
                int r = row + sign * d[0];
                int c = column + sign * d[1];
                while (board.getToken(r, c) != null && board.getToken(r, c).getName().equals(name)) {
                    count++;
                    r += sign * d[0];
                    c += sign * d[1];
                }
            }
            if (count >= CONNECT) return true;
        }
        return false;
    }

    /** @return true once there is a winner or a draw */
    public boolean gameOver() { return winner != null || draw; }

    /** Clears the board, both stacks, and the result; player 1 goes first again. */
    public void reset() {
        board.clear();
        undoStack.clear();
        redoStack.clear();
        winner = null;
        draw = false;
        currentPlayer = player1;
    }

    /** @return the player whose turn it is */
    public Player getCurrentPlayer() { return currentPlayer; }

    /** @return the winner, or null if there isn't one (a draw if gameOver() is true) */
    public Player getWinner() { return winner; }

    /** @return the board */
    public Board getBoard() { return board; }



}
