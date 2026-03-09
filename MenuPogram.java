import java.util.Scanner;

// Simple menu using switch statement
public class MenuProgram {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int choice;

        System.out.println("1. Pizza");
        System.out.println("2. Burger");
        System.out.println("3. Pasta");

        System.out.print("Enter your choice: ");
        choice = input.nextInt();

        switch (choice) {

            case 1:
                System.out.println("You selected Pizza");
                break;

            case 2:
                System.out.println("You selected Burger");
                break;

            case 3:
                System.out.println("You selected Pasta");
                break;

            default:
                System.out.println("Invalid choice");
        }

        input.close();
    }
}