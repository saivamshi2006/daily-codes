// A small menu-driven bank account example.
import java.util.Scanner;

class Day9_BankAccountMenu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double balance = 1000;

        System.out.println("1. Check balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.print("Choose option: ");
        int choice = sc.nextInt();

        if (choice == 1) {
            System.out.printf("Balance: Rs. %.2f%n", balance);
        } else if (choice == 2) {
            System.out.print("Enter deposit amount: ");
            double amount = sc.nextDouble();
            if (amount > 0) {
                balance += amount;
                System.out.printf("Updated balance: Rs. %.2f%n", balance);
            } else {
                System.out.println("Enter a valid amount");
            }
        } else if (choice == 3) {
            System.out.print("Enter withdrawal amount: ");
            double amount = sc.nextDouble();
            if (amount > 0 && amount <= balance) {
                balance -= amount;
                System.out.printf("Updated balance: Rs. %.2f%n", balance);
            } else {
                System.out.println("Invalid amount or insufficient balance");
            }
        } else {
            System.out.println("Invalid option");
        }
        sc.close();
    }
}

// Sample: choose 2, deposit 500
// Output: Updated balance: Rs. 1500.00
