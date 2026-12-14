// Program to calculate a student's total, average, and percentage.

import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        System.out.print("Enter first subject marks: ");
        int s1 = sc.nextInt();

        System.out.print("Enter second subject marks: ");
        int s2 = sc.nextInt();

        System.out.print("Enter third subject marks: ");
        int s3 = sc.nextInt();

        int total = s1 + s2 + s3;
        double average = total / 3.0;
        double percentage = (total / 300.0) * 100;

        System.out.println("\n----- Student Result -----");
        System.out.println("Name: " + name);
        System.out.println("Total Marks: " + total);
        System.out.println("Average: " + average);
        System.out.println("Percentage: " + percentage + "%");

        sc.close();
    }
}
