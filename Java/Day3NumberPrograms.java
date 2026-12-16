import java.util.Scanner;

public class Day3NumberPrograms {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a positive number: ");
        int number = sc.nextInt();

        // 1. Reverse a number
        int temp = number;
        int reverse = 0;

        while (temp > 0) {
            int digit = temp % 10;
            reverse = reverse * 10 + digit;
            temp = temp / 10;
        }
        System.out.println("Reverse = " + reverse);

        // 2. Check whether the number is a palindrome
        if (number == reverse) {
            System.out.println("Palindrome number");
        } else {
            System.out.println("Not a palindrome number");
        }

        // 3. Find the sum of digits
        temp = number;
        int sum = 0;

        while (temp > 0) {
            int digit = temp % 10;
            sum = sum + digit;
            temp = temp / 10;
        }
        System.out.println("Sum of digits = " + sum);

        // 4. Count the digits
        temp = number;
        int count = 0;

        while (temp > 0) {
            count++;
            temp = temp / 10;
        }
        System.out.println("Number of digits = " + count);

        // 5. Check whether the number is prime
        int factors = 0;

        for (int i = 2; i < number; i++) {
            if (number % i == 0) {
                factors++;
            }
        }

        if (number > 1 && factors == 0) {
            System.out.println("Prime number");
        } else {
            System.out.println("Not a prime number");
        }

        sc.close();
    }
}
