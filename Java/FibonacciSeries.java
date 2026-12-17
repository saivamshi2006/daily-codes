// Logic Building: Fibonacci Series
// Print the first n terms of the Fibonacci series.

import java.util.Scanner;

class FibonacciSeries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of terms: ");
        int n = sc.nextInt();

        int first = 0;
        int second = 1;

        if (n <= 0) {
            System.out.println("Please enter a positive number.");
        } else {
            System.out.print("Fibonacci series: ");

            for (int i = 1; i <= n; i++) {
                System.out.print(first + " ");

                int next = first + second;
                first = second;
                second = next;
            }
        }

        sc.close();
    }
}

/*
Example input:
7

Output:
Fibonacci series: 0 1 1 2 3 5 8
*/
