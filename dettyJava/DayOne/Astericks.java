import java.util.Scanner;

public class Astericks {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] numbers = new int[100];
        int Numbers = 0;
        int number = 0;

        System.out.println("Enter numbers from 1 to 15");

        while (number != 22) {
            number = input.nextInt();

            if (number != 22) {
                if (number >= 1 && number <= 15) {
                    numbers[Numbers] = number;
                    Numbers = Numbers + 1;
                } else {
                    System.out.println("Please enter 1 to 15");
                }
            }
        }

        System.out.println("DONE");

        for (int position = 0; position < Numbers; position++) {
            for (int Astericks= 0; Astericks< numbers[position]; Astericks++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
