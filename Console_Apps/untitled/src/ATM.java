
import java.util.Scanner;

public class ATM {

    static String[] accNumbers = {"1001", "1002", "1003"};
    static String[] pins       = {"1234", "5678", "9999"};
    static String[] names      = {"Ravi", "Priya", "Arjun"};
    static double[] balances   = {50000, 75000, 30000};

    static Scanner sc = new Scanner(System.in);
    static int loggedIn = -1;

    public static void main(String[] args) {
        System.out.println("=== ATM Machine ===");
        System.out.println("Demo: 1001/1234 | 1002/5678 | 1003/9999");

        if (!login()) {
            System.out.println("Too many wrong attempts. Exiting.");
            return;
        }

        System.out.println("Welcome, " + names[loggedIn] + "!");

        while (true) {
            System.out.println("\n1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            if (choice == 1) {
                System.out.println("Balance: Rs. " + balances[loggedIn]);
            } else if (choice == 2) {
                System.out.print("Enter amount: ");
                double amount = Double.parseDouble(sc.nextLine());
                balances[loggedIn] += amount;
                System.out.println("Deposited. New Balance: Rs. " + balances[loggedIn]);
            } else if (choice == 3) {
                System.out.print("Enter amount: ");
                double amount = Double.parseDouble(sc.nextLine());
                if (amount > balances[loggedIn]) {
                    System.out.println("Insufficient balance.");
                } else {
                    balances[loggedIn] -= amount;
                    System.out.println("Withdrawn. New Balance: Rs. " + balances[loggedIn]);
                }
            } else {
                System.out.println("Thank you. Goodbye!");
                break;
            }
        }

        sc.close();
    }

    static boolean login() {
        for (int attempt = 0; attempt < 3; attempt++) {
            System.out.print("Account Number: ");
            String acc = sc.nextLine();
            System.out.print("PIN: ");
            String pin = sc.nextLine();

            for (int i = 0; i < accNumbers.length; i++) {
                if (accNumbers[i].equals(acc) && pins[i].equals(pin)) {
                    loggedIn = i;
                    return true;
                }
            }
            System.out.println("Wrong credentials. Attempts left: " + (2 - attempt));
        }
        return false;
    }
}
