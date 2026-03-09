// Program to demonstrate continue statement
public class SkipMultiplesOfThree {

    public static void main(String[] args) {

        for (int i = 1; i <= 20; i++) {

            // Skip multiples of 3
            if (i % 3 == 0) {
                continue;
            }

            System.out.println(i);
        }
    }
}