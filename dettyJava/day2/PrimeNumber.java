import java.util.Scanner;

public class PrimeNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        int count = 0;
        for (int userInput = 1; userInput <= number; userInput++) {
            if (number % userInput == 0) {
                count = count + 1;
            }
        }

        if (count == 2) {
            System.out.println(number + " is a prime number");
        } else {
            System.out.println(number + " is not a prime number");
        }

        System.out.println("Prime numbers between 1 and " + number + ":");
        for (int num = 2; num <= number; num++) {
            int factors = 0;
            for (int userInput = 1; userInput <= num; userInput++) {
                if (num % userInput == 0) {
                    factors = factors + 1;
                }
            }
            if (factors == 2) {
                System.out.println(num);
            }
        }
    }
}
