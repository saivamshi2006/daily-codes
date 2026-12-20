// HackerRank: Java Loops II
// For each query, print the required series on one line.

import java.util.Scanner;

public class HackerRankJavaLoopsII {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int queries = sc.nextInt();

        for (int i = 0; i < queries; i++) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            int n = sc.nextInt();

            int sum = a;

            for (int j = 0; j < n; j++) {
                sum = sum + (int) Math.pow(2, j) * b;
                System.out.print(sum + " ");
            }

            System.out.println();
        }

        sc.close();
    }
}
