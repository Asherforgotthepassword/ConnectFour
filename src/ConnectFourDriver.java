import java.util.Random;
import java.util.Scanner;

/**
 * Console program for playing ConnectFour and testing it by hand.
 */
public class ConnectFourDriver {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Connect Four ===");

        while (true) {
            int mode = showMenu();
            if (mode == 0) break;

            ConnectFour game = setupGame(mode);
            if (game == null) {
                System.out.println("Invalid choice.");
                continue;
            }

            boolean keepPlaying = true;
            while (keepPlaying) {
                boolean finished = playRound(game);
                if (!finished) break;            // player quit back to the menu
                keepPlaying = askPlayAgain();
                //game.reset(); --> need to add method
            }
        }
        System.out.println("Thanks for playing!");
    }

    /**
     * Prints the menu and reads a choice.
     * @return 1 = two players, 2 = vs computer, 0 = quit, -1 = invalid
     */
    public static int showMenu() {
        System.out.println();
        System.out.println("1. Two players");
        System.out.println("2. Play against the computer");
        System.out.println("0. Quit");
        System.out.print("Choose: ");
        if (!sc.hasNextLine()) return 0;
        String option = sc.nextLine().trim();

        switch (option) {
            case "1": return 1;
            case "2": return 2;
            case "0": return 0;
            default:  return -1;
        }
    }

    /**
     * Creates the players for the chosen mode.
     * @param mode 1 = two players, 2 = vs computer
     * @return a new game, or {@code null} for an invalid mode
     */
    public static ConnectFour setupGame(int mode) {
        //TODO
        return null;
    }

    /**
     * Plays one round until someone wins, it's a draw, or a player quits.
     * @param game the game to play
     * @return {@code true} if the round ended in a win or draw, {@code false} if a player quit
     */
    public static boolean playRound(ConnectFour game) {
        //TODO
        return true;
    }

    /**
     * Undoes one move. Against the computer, also undoes the computer's move
     * so it's the human's turn again.
     */
    private static void handleUndo(ConnectFour game) {
        //TODO
    }

    /**
     * Redoes one move. Against the computer, also redoes the computer's move if possible.
     */
    private static void handleRedo(ConnectFour game) {
        //TODO
    }

    /**
     * Asks whether to play another round.
     * @return {@code true} if the user types y or yes
     */
    public static boolean askPlayAgain() {
        System.out.print("Play again? (y/n): ");
        if (!sc.hasNextLine()) return false;
        String answer = sc.nextLine().trim().toLowerCase();
        return answer.equals("y") || answer.equals("yes");
    }
}