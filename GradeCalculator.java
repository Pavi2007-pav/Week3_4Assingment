import java.util.Scanner;

// Program to calculate grade based on marks
public class GradeCalculator {

    public static void main(String[] args) {

        // Scanner object for input
        Scanner input = new Scanner(System.in);

        // Variable declaration
        int marks;

        // Get marks from user
        System.out.print("Enter your marks: ");
        marks = input.nextInt();

        // Conditional statements to assign grade
        if (marks >= 90) {
            System.out.println("Grade: A");
        }
        else if (marks >= 75 && marks < 90) {
            System.out.println("Grade: B");
        }
        else if (marks >= 50 && marks < 75) {
            System.out.println("Grade: C");
        }
        else {
            System.out.println("Grade: Fail");
        }

        input.close();
    }
}