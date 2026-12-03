import java.util.Scanner;

public class ATMSimulator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int balance = 1000;
        int choice = 0;

        while (choice != 4) {
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = input.nextInt();

            if (choice == 1) {
                System.out.print("Enter amount to deposit: ");
                int amount = input.nextInt();
                balance = balance + amount;
                System.out.println("Deposited. New balance = " + balance);
            } else if (choice == 2) {
                System.out.print("Enter amount to withdraw: ");
                int amount = input.nextInt();
                if (amount > balance) {
                    System.out.println("Not enough balance");
                } else {
                    balance = balance - amount;
                    System.out.println("Withdrawn. New balance = " + balance);
                }
            } else if (choice == 3) {
                System.out.println("Balance = " + balance);
            } else if (choice == 4) {
                System.out.println("Thank you. Bye");
            } else {
                System.out.println("Invalid choice");
            }
        }
    }
}
