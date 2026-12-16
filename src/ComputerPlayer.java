import java.util.*;

/**
 * Computer that plays against a HumanPlayer.
 */
public class ComputerPlayer implements Player {
    private final String tokenName;
    private final String opponentTokenName;
    private final Random random;

    public ComputerPlayer(String tokenName, String opponentTokenName, Random random) {
        this.tokenName = tokenName;
        this.opponentTokenName = opponentTokenName;
        this.random = random;
    }

    /**
     * Picks a column using the win → block → random strategy. Leaves the board unchanged.
     * @param board the current board
     * @return a column 0–6 that isn't full, or -1 if the board is full
     */
    @Override
    public int chooseColumn(Board board) {
        int win = findWinningColumn(board, tokenName);
        if (win != -1) return win;

        int block = findWinningColumn(board, opponentTokenName);
        if (block != -1) return block;

        List<Integer> open = new ArrayList<>();
        for (int col = 0; col < Board.COLS; col++) {
            if (!board.isColumnFull(col)) open.add(col);
        }
        return open.isEmpty() ? -1 : open.get(random.nextInt(open.size()));
    }

    /**
     * Finds a column where dropping the named token wins immediately.
     * Tries each column: push, check for a win, then pop so the board is unchanged.
     * @param board the board
     * @param name the token name to test
     * @return the leftmost winning column, or -1 if there is none
     */
    public int findWinningColumn(Board board, String name) {
        for (int col = 0; col < Board.COLS; col++) {
            if (board.push(col, name)) {
                boolean wins = ConnectFour.checkWin(board, col);
                board.pop(col);
                if (wins) return col;
            }
        }
        return -1;
    }

    /**
     * Returns the player's display name.
     * @return the name
     */
    @Override
    public String getName() { return "Computer"; }

    /**
     * Returns the name of the token this player drops.
     * @return the token name
     */
    @Override
    public String getTokenName() { return tokenName; }
}
