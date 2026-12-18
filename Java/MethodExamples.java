// Day 5: Java methods practice
// This program uses methods to check even/odd and find the larger number.

import java.util.Scanner;

class MethodExamples {

    // Method to check whether a number is even or odd
    static void checkEvenOdd(int number) {
        if (number % 2 == 0) {
            System.out.println(number + " is Even");
        } else {
            System.out.println(number + " is Odd");
        }
    }

    // Method that returns the larger number
    static int findLargest(int first, int second) {
        if (first > second) {
            return first;
        } else if (second > first) {
            return second;
        } else {
            System.out.println("Both numbers are equal");
            return first;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        System.out.print("Enter first number: ");
        int first = sc.nextInt();

        System.out.print("Enter second number: ");
        int second = sc.nextInt();

        checkEvenOdd(number);

        int largest = findLargest(first, second);
        System.out.println("Largest number: " + largest);

        sc.close();
    }
}
