import java.util.Scanner;

/**
 * A ConnectFour player controlled by a person typing into the console.
 */
public class HumanPlayer implements Player {
    /** Returned by parseInput when the text isn't a column or a command. */
    public static final int INVALID = -3;

    private final String name;
    private final String tokenName;
    private final Scanner scanner;

    public HumanPlayer(String name, String tokenName, Scanner scanner) {
        this.name = name;
        this.tokenName = tokenName;
        this.scanner = scanner;
    }

    /**
     * Prompts until the player types a valid, non-full column or a command.
     * @param board the current board
     * @return a column 0–6, or UNDO or QUIT
     */
    @Override
    public int chooseColumn(Board board) {
        while (true) {
            System.out.print(name + " (" + tokenName + "), choose a column 1-7 "
                    + "[u = undo, q = quit]: ");
            if (!scanner.hasNextLine()) return QUIT;

            int choice = parseInput(scanner.nextLine());

            if (choice == INVALID) {
                System.out.println("Please type a number from 1 to 7, or u, q.");
            } else if (choice >= 0 && board.isColumnFull(choice)) {
                System.out.println("Column " + (choice + 1) + " is full. Pick another one.");
            } else {
                return choice;
            }
        }
    }

    /**
     * Turns one line of typed input into a column index or a command.
     * Kept separate from chooseColumn so it can be tested without typing.
     * @param input the text typed, e.g. "4", "u", "abc"
     * @return 0–6 for "1"–"7", UNDO for "u", QUIT for "q", otherwise INVALID
     */
    public int parseInput(String input) {
        if (input == null) return INVALID;
        String text = input.trim().toLowerCase();

        if (text.equals("u")) return UNDO;
        if (text.equals("q")) return QUIT;

        try {
            int number = Integer.parseInt(text);
            if (number >= 1 && number <= Board.COLS) return number - 1;
            return INVALID;
        } catch (NumberFormatException e) {
            return INVALID;
        }
    }

    /**
     * Returns the player's display name.
     * @return the name
     */
    @Override
    public String getName() { return name; }

    /**
     * Returns the name of the token this player drops ("Arie" or "Nithya").
     * @return the token name
     */
    @Override
    public String getTokenName() { return tokenName; }
}
