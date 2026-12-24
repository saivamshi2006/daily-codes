// Calculate a simple electricity bill using unit slabs.
import java.util.Scanner;

class Day9_ElectricityBillCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter units used: ");
        int units = sc.nextInt();

        if (units < 0) {
            System.out.println("Units cannot be negative");
        } else {
            double bill;

            if (units <= 100) {
                bill = units * 1.5;
            } else if (units <= 200) {
                bill = (100 * 1.5) + (units - 100) * 2.5;
            } else {
                bill = (100 * 1.5) + (100 * 2.5) + (units - 200) * 4;
            }

            System.out.printf("Electricity bill: Rs. %.2f%n", bill);
        }
        sc.close();
    }
}

// Sample input: 250
// Output: Electricity bill: Rs. 450.00
