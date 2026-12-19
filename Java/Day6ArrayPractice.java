import java.util.Scanner;

public class Day6ArrayPractice {

    // Find the sum of all array elements
    static void findSum(int[] a) {
        int sum = 0;

        for (int i = 0; i < a.length; i++) {
            sum = sum + a[i];
        }

        System.out.println("Sum = " + sum);
    }

    // Find the largest and smallest elements
    static void findLargestAndSmallest(int[] a) {
        int max = a[0];
        int min = a[0];

        for (int i = 1; i < a.length; i++) {
            if (a[i] > max) {
                max = a[i];
            }

            if (a[i] < min) {
                min = a[i];
            }
        }

        System.out.println("Largest = " + max);
        System.out.println("Smallest = " + min);
    }

    // Count even numbers in the array
    static void countEven(int[] a) {
        int count = 0;

        for (int i = 0; i < a.length; i++) {
            if (a[i] % 2 == 0) {
                count++;
            }
        }

        System.out.println("Even numbers count = " + count);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = new int[5];

        System.out.println("Enter 5 array elements:");
        for (int i = 0; i < a.length; i++) {
            a[i] = sc.nextInt();
        }

        findSum(a);
        findLargestAndSmallest(a);
        countEven(a);

        sc.close();
    }
}
