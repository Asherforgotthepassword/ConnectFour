import java.util.Stack;

public class ConnectFour {

    public static final int CONNECT = 4;

    public static final int CONTINUE = 0, WIN = 1, DRAW = 2, INVALID = -1;

    private static final int[][] DIRECTIONS = { {0, 1}, {1, 0}, {1, 1}, {1, -1} };

    private final Board board;
    private final Player player1;
    private final Player player2;
    private Player currentPlayer;
    private Player winner;
    private boolean draw;
    private final Stack<Integer> undoStack = new Stack<>();

    public ConnectFour(Player first, Player second) {
        board = new Board();
        player1 = first;
        player2 = second;
        currentPlayer = first;
    }

    /**
     * Drops the current player's token into a column, checks for a win or draw, and switches turns.
     * @param column the column 0–6
     * @return CONTINUE, WIN, DRAW, or INVALID (nothing changes on INVALID)
     */
    public int drop(int column) {
        if (gameOver() || board.isColumnFull(column)) return INVALID;
        board.push(column, currentPlayer.getTokenName());
        undoStack.push(column);

        if (checkWin(board, column)) {
            winner = currentPlayer;
            return WIN;
        }
        if (board.isFull()) {
            draw = true;
            return DRAW;
        }
        currentPlayer = (currentPlayer == player1) ? player2 : player1;
        return CONTINUE;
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

        if (gameOver()) {
            winner = null;
            draw = false;
        } else {
            currentPlayer = (currentPlayer == player1) ? player2 : player1;
        }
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
        if (row < 0) return false;
        String name = board.getToken(row, column).getName();

        for (int[] d : DIRECTIONS) {
            int count = 1;
            for (int sign = -1; sign <= 1; sign += 2) {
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

    /**
     * Checks whether the game has ended.
     * @return true once there is a winner or a draw
     */
    public boolean gameOver() { return winner != null || draw; }

    /**
     * Clears the board and undo history and the result; player 1 goes first again.
     */
    public void reset() {
        board.clear();
        undoStack.clear();
        winner = null;
        draw = false;
        currentPlayer = player1;
    }

    /**
     * Returns the player whose turn it is.
     * @return the player whose turn it is
     */
    public Player getCurrentPlayer() { return currentPlayer; }

    /**
     * Returns the winner of the game, if any.
     * @return the winner, or null if there isn't one (a draw if gameOver() is true)
     */
    public Player getWinner() { return winner; }

    /**
     * Returns the board this game is played on.
     * @return the board
     */
    public Board getBoard() { return board; }



}
