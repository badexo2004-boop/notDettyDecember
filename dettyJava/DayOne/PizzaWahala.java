import java.util.Scanner;

public class PizzaWahala {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Number of People: ");
        int numberOfPeople = input.nextInt();
        input.nextLine();

        System.out.print("Pizza type (Sapa size / Small Money / Big boys / Odogwu): ");
        String pizzaType = input.nextLine();

        int slicesPerBox = 0;
        int pricePerBox = 0;

        if (pizzaType.equals("Sapa size")) {
            slicesPerBox = 4;
            pricePerBox = 2500;
        } else if (pizzaType.equals("Small Money")) {
            slicesPerBox = 6;
            pricePerBox = 2900;
        } else if (pizzaType.equals("Big boys")) {
            slicesPerBox = 8;
            pricePerBox = 4000;
        } else if (pizzaType.equals("Odogwu")) {
            slicesPerBox = 12;
            pricePerBox = 5200;
        }

        int numberOfBoxes = (numberOfPeople + slicesPerBox - 1) / slicesPerBox;
        int leftOver = numberOfBoxes * slicesPerBox - numberOfPeople;
        int price = numberOfBoxes * pricePerBox;

        System.out.println("Number of boxes of pizza to buy = " + numberOfBoxes + " boxes");
        System.out.println("Number left over slices after serving = " + leftOver + " slices");
        System.out.println("Price = " + price);
    }
}
