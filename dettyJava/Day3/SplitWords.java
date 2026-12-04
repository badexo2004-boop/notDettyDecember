import java.util.ArrayList;
import java.util.Scanner;

public class SplitWords {

    public static String[] splitIntoWords(String sentence) {
        Scanner input = new Scanner(sentence);
        ArrayList<String> list = new ArrayList<String>();

        while (input.hasNext()) {
            list.add(input.next());
        }

        String[] result = new String[list.size()];
        for (int index = 0; index < list.size(); index++) {
            result[index] = list.get(index);
        }
        return result;
    }

    public static void main(String[] args) {
        String[] result = splitIntoWords("I love programming");
        for (int index = 0; index < result.length; index++) {
            System.out.println(result[index]);
        }
    }
}
