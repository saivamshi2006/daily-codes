// Apply a discount based on the shopping amount.
import java.util.Scanner;

class Day9_ShoppingDiscount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter shopping amount: ");
        double amount = sc.nextDouble();

        if (amount < 0) {
            System.out.println("Invalid amount");
        } else {
            double discountRate;

            if (amount >= 5000) {
                discountRate = 0.20;
            } else if (amount >= 2000) {
                discountRate = 0.10;
            } else {
                discountRate = 0;
            }

            double discount = amount * discountRate;
            double finalAmount = amount - discount;

            System.out.printf("Discount: Rs. %.2f%n", discount);
            System.out.printf("Final amount: Rs. %.2f%n", finalAmount);
        }
        sc.close();
    }
}

// Sample input: 3000
// Output: Discount: Rs. 300.00 / Final amount: Rs. 2700.00
