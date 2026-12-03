import java.util.Scanner;

public class Elements {

    public static int secondLargest(int[] numbers) {
        int largest = numbers[0];
        int secondLargest = numbers[0];

        for (int userInput = 0; userInput < numbers.length; userInput++) {
            int number = numbers[userInput];
            if (number > largest) {
                secondLargest = largest;
                largest = number;
            } else if (number > secondLargest && number != largest) {
                secondLargest = number;
            }
        }
        return secondLargest;
    }

 
    public static int secondLargest(int[] numbers, int length) {
        int largest = numbers[0];
        int secondLargest = numbers[0];

        for (int userInput = 0; userInput < length; userInput++) {
            int number = numbers[userInput];
            if (number > largest) {
                secondLargest = largest;
                largest = number;
            } else if (number > secondLargest && number != largest) {
                secondLargest = number;
            }
        }
        return secondLargest;
    }

    public static int countNegatives(int[] numbers) {
        int count = 0;
        for (int userInput = 0; userInput < numbers.length; userInput++) {
            if (numbers[userInput] < 0) {
                count = count + 1;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int[] numbers = {5, 9, -2, 9, 7, -4};

        System.out.println("Second largest = " + secondLargest(numbers));
        System.out.println("Second largest = " + secondLargest(numbers, numbers.length));
        System.out.println("Number of negatives = " + countNegatives(numbers));
    }
}


