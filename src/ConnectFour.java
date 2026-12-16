import java.util.Stack;

public class ConnectFour {

    public static final int CONNECT = 4;

    /** The four directions to check: horizontal, vertical, diagonal /, diagonal \. */
    private static final int[][] DIRECTIONS = { {0, 1}, {1, 0}, {1, 1}, {1, -1} };

    private final Board board;
    private final Player player1;
    private final Player player2;
    private Player currentPlayer;
    private Player winner;
    private boolean draw;
    private final Stack<Integer> undoStack;
    private final Stack<Integer> redoStack;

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
        undoStack = new Stack<>();
        redoStack = new Stack<>();
    }

    public static boolean checkWin(Board board, int col) {
        return false;
    }
}
