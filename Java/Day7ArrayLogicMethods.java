// Day 7: Array logic using methods
// Finds element frequencies and sums even and odd elements.

import java.util.Scanner;

public class Day7ArrayLogicMethods {

    static void printFrequency(int[] numbers) {
        boolean[] visited = new boolean[numbers.length];

        for (int i = 0; i < numbers.length; i++) {
            if (visited[i]) {
                continue;
            }

            int count = 1;

            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] == numbers[j]) {
                    count++;
                    visited[j] = true;
                }
            }

            System.out.println(numbers[i] + " occurs " + count + " times");
        }
    }

    static void printEvenOddSums(int[] numbers) {
        int evenSum = 0;
        int oddSum = 0;

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] % 2 == 0) {
                evenSum = evenSum + numbers[i];
            } else {
                oddSum = oddSum + numbers[i];
            }
        }

        System.out.println("Even sum: " + evenSum);
        System.out.println("Odd sum: " + oddSum);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] numbers = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }

        System.out.println("Element frequencies:");
        printFrequency(numbers);

        printEvenOddSums(numbers);
        sc.close();
    }
}
