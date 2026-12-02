import java.util.Scanner;

public class UpperCase {

    public static void main(String[] args) {
        Scanner inputCollector = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String input = inputCollector.nextLine();

        String smallLetters = "abcdefghijklmnopqrstuvwxyz";
        String bigLetters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";

        String result = "";

        for (int count = 0; count < input.length(); count++) {
            char letter = input.charAt(count);

            int position = smallLetters.indexOf(letter);

            if (position != -1) {
                result = result + bigLetters.charAt(position);
            } else {
                result = result + letter;
            }
        }

        System.out.println(result);
    }
}

