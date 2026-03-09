import java.util.Scanner;

// Program to check whether a number is even or odd
public class EvenOddChecker {

    public static void main(String[] args) {

        // Create Scanner object to take user input
        Scanner input = new Scanner(System.in);

        // Variable declaration
        int number;

        // Ask user to enter number
        System.out.print("Enter a number: ");
        number = input.nextInt();

        // Boolean expression to check even number
        boolean isEven = (number % 2 == 0);

        // Conditional statement
        if (isEven) {
            System.out.println("The number is Even");
        } else {
            System.out.println("The number is Odd");
        }

        input.close();
    }
}