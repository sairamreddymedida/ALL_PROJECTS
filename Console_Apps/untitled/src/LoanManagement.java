
import java.util.ArrayList;




import java.util.Scanner;

public class LoanManagement {

    static Scanner sc = new Scanner(System.in);

    static int[]    loanIds     = new int[100];
    static String[] names       = new String[100];
    static double[] principals  = new double[100];
    static double[] rates       = new double[100];
    static int[]    tenures     = new int[100];
    static double[] outstanding = new double[100];
    static int count = 0;
    static int nextId = 101;

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Loan Management ---");
            System.out.println("1. Apply Loan");
            System.out.println("2. Make Payment");
            System.out.println("3. View All Loans");
            System.out.println("4. Exit");
            System.out.print("Choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            if (choice == 1) applyLoan();
            else if (choice == 2) makePayment();
            else if (choice == 3) viewLoans();
            else { System.out.println("Goodbye!"); break; }
        }
    }

    static void applyLoan() {
        System.out.print("Name: ");
        names[count] = sc.nextLine();
        System.out.print("Principal Amount: ");
        principals[count] = Double.parseDouble(sc.nextLine());
        System.out.print("Interest Rate (%): ");
        rates[count] = Double.parseDouble(sc.nextLine());
        System.out.print("Tenure (months): ");
        tenures[count] = Integer.parseInt(sc.nextLine());

        double interest = (principals[count] * rates[count] * (tenures[count] / 12.0)) / 100;
        outstanding[count] = principals[count] + interest;
        loanIds[count] = nextId++;

        System.out.println("Loan approved! ID: " + loanIds[count] +
                " | Total Payable: " + outstanding[count]);
        count++;
    }

    static void makePayment() {
        System.out.print("Enter Loan ID: ");
        int id = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < count; i++) {
            if (loanIds[i] == id) {
                System.out.print("Payment Amount: ");
                double amount = Double.parseDouble(sc.nextLine());
                outstanding[i] -= amount;
                if (outstanding[i] < 0) outstanding[i] = 0;
                System.out.println("Payment done. Outstanding: " + outstanding[i]);
                return;
            }
        }
        System.out.println("Loan ID not found.");
    }

    static void viewLoans() {
        if (count == 0) { System.out.println("No loans found."); return; }
        for (int i = 0; i < count; i++) {
            System.out.println("\nID: " + loanIds[i] + " | Name: " + names[i] +
                    " | Principal: " + principals[i] + " | Outstanding: " + outstanding[i]);
        }
    }
}
