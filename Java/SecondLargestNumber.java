// Logic Building: Find the Second Largest Distinct Number
// Find the second largest value without sorting the array.

import java.util.Scanner;

class SecondLargestNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        if (n < 2) {
            System.out.println("Enter at least two numbers.");
            sc.close();
            return;
        }

        int[] numbers = new int[n];

        System.out.println("Enter " + n + " numbers:");
        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }

        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            if (numbers[i] > largest) {
                secondLargest = largest;
                largest = numbers[i];
            } else if (numbers[i] > secondLargest && numbers[i] != largest) {
                secondLargest = numbers[i];
            }
        }

        if (secondLargest == Integer.MIN_VALUE) {
            System.out.println("There is no second largest distinct number.");
        } else {
            System.out.println("Second largest number: " + secondLargest);
        }

        sc.close();
    }
}

/*
Example input:
6
12 35 1 35 20 8

Output:
Second largest number: 20
*/
