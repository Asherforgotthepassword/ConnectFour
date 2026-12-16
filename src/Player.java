/**
 * Defines a player of ConnectFour.
 * ConnectFour only talks to this interface, so human and computer players are interchangeable.
 */
public interface Player {
    //special values
    /** Returned by chooseColumn to take back the last move. */
    int UNDO = -1;
    /** Returned by chooseColumn to replay the last undone move. */
    int REDO = -2;
    /** Returned by chooseColumn to quit the current game. */
    int QUIT = -3;

    /**
     * Simulates a player's actions when it is their turn: picks a column.
     * @param board the current board (look at it, don't change it)
     * @return a column 0–6, or UNDO, REDO, or QUIT
     */
    int chooseColumn(Board board);

    /**
     * Returns the player's display name.
     * @return the name
     */
    String getName();

    /**
     * Returns the name of the token this player drops ("Arie" or "Nithya").
     * @return the token name
     */
    String getTokenName();
}