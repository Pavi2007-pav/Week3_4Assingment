import java.util.Scanner;

// Simple number guessing game
public class NumberGuessGame {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Fixed number
        int secretNumber = 7;

        // Variable for user guess
        int guess = 0;

        // While loop runs until correct guess
        while (guess != secretNumber) {

            System.out.print("Guess the number between 1 and 10: ");
            guess = input.nextInt();

            if (guess == secretNumber) {
                System.out.println("Correct! You guessed the number.");
            }
            else {
                System.out.println("Wrong guess. Try again.");
            }
        }

        input.close();
    }
}