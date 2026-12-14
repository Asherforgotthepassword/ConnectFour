import java.util.Scanner;

public class ConnectFourDriver {
    private static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        ConnectFour cf = new ConnectFour();
        String option;
        while(!cf.gameOver()) {
            showMenu();
            option = sc.nextLine();
        }

        System.out.println("driver");
    }

    public static void showMenu() {
        System.out.println("This is going to be the menu.");
    }
}
