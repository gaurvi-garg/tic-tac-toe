import java.util.Scanner;

public class UserInput {

    // Method to take slot input
    public static int getPlayerMove() {
        Scanner scanner = new Scanner(System.in);
        int slot;

        while (true) {
            System.out.print("Enter a slot number (1-9): ");

            // Check if input is integer
            if (scanner.hasNextInt()) {
                slot = scanner.nextInt();

                // Validate range
                if (slot >= 1 && slot <= 9) {
                    return slot;
                } else {
                    System.out.println("Invalid input! Enter number between 1 and 9.");
                }
            } else {
                System.out.println("Invalid input! Please enter a number.");
                scanner.next(); // clear invalid input
            }
        }
    }

    public static void main(String[] args) {
        int move = getPlayerMove();
        System.out.println("You selected slot: " + move);
    }
}