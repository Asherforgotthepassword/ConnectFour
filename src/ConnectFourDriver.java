import java.util.Random;
import java.util.Scanner;

/**
 * Console program for playing ConnectFour and testing it by hand.
 */
public class ConnectFourDriver {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("  ___  ___  _  _ _  _ ___ ___ _____   ___ ___  _   _ ___ ");
        System.out.println(" / __|/ _ \\| \\| | \\| | __/ __|_   _| | __/ _ \\| | | | _ \\");
        System.out.println("| (__| (_) | .` | .` | _| (__  | |   | _| (_) | |_| |   /");
        System.out.println(" \\___|\\___/|_|\\_|_|\\_|___\\___| |_|   |_| \\___/ \\___/|_|_\\");
        System.out.println();
        System.out.println("Drop tokens into columns 1-7. First to get four in a row wins!");
        System.out.println("Arie = A, Nithya = N");

        while (true) {
            //Menu
            System.out.println("\n1. Two players\n2. Play against the computer\n3. Quit");
            System.out.print("Choose: ");
            String option = sc.hasNextLine() ? sc.nextLine().trim() : "3"; //makes them quit if they don't type anything

            ConnectFour game;
            //have to update HumanPlayer and PLayer Interfaces
            if (option.equals("1")) {
                game = new ConnectFour(new HumanPlayer("Player 1", "Arie", sc), new HumanPlayer("Player 2", "Nithya", sc));
            } else if (option.equals("2")) {
                game = new ConnectFour(new HumanPlayer("You", "Arie", sc), new ComputerPlayer("Nithya", "Arie", new Random()));
            } else if (option.equals("3")) {
                break;
            } else {
                System.out.println("Invalid choice.");
                continue;
            }
            // Play rounds until the user quits or says no to another round
            while (playRound(game)) {
                System.out.print("Play again? (y/n): ");
                String answer = sc.hasNextLine() ? sc.nextLine().trim().toLowerCase() : "n";
                if (!answer.equals("y") && !answer.equals("yes")) break;
                //TODO IMPLEMENT METHOD
                //game.reset();
            }

        }
        System.out.println("Thanks for playing!");
    }


    /**
     * Plays one round until someone wins, it's a draw, or a player quits.
     * Against the computer, undo and redo also undo/redo the computer's move, so it's always the human's turn afterwards.
     * @param game the game to play
     * @return true if the round ended in a win or draw, false if a player quit
     */
    public static boolean playRound(ConnectFour game) {
        while (!game.gameOver()) {
            System.out.println();
            System.out.print(game.getBoard());

            Player player = game.getCurrentPlayer();
            int choice = player.chooseColumn(game.getBoard());

            if (choice == Player.QUIT) {
                System.out.println("Game ended.");
                return false;
            } else if (choice == Player.UNDO) {
                if (!game.undo()) {
                    System.out.println("Nothing to undo.");
                } else {
                    if (game.getCurrentPlayer() instanceof ComputerPlayer) game.undo();
                    System.out.println("Move undone.");
                }
            } else if (choice == Player.REDO) {
                if (!game.redo()) {
                    System.out.println("Nothing to redo.");
                } else {
                    if (!game.gameOver() && game.getCurrentPlayer() instanceof ComputerPlayer) game.redo();
                    System.out.println("Move redone.");
                }
            } else {
                if (player instanceof ComputerPlayer) {
                    System.out.println("Computer drops in column " + (choice + 1) + ".");
                }
                if (game.drop(choice) == ConnectFour.Result.INVALID) {
                    System.out.println("You can't drop there. Try again.");
                }
            }
        }

        // Final board and a boxed result message
        System.out.println();
        System.out.print(game.getBoard());
        Player w = game.getWinner();
        String message = (w != null) ? w.getName() + " (" + w.getTokenName() + ") wins!" : "It's a draw!";
        String stars = "*".repeat(message.length() + 8);
        System.out.println(stars + "\n*** " + message + " ***\n" + stars);
        return true;

    }


}