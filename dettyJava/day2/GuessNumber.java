mport java.util.Scanner;

public class GuessNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int secretNumber = 7;
        int guess = 0;

        while (guess != secretNumber) {
            System.out.print("Guess a number: ");
            guess = input.nextInt();

            if (guess > secretNumber) {
                System.out.println("Too high");
            } else if (guess < secretNumber) {
                System.out.println("Too low");
            } else {
                System.out.println("Correct! You guessed it");
            }
        }
    }
}
