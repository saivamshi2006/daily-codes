import java.util.Scanner;

// Day 2: Practice arithmetic operators in Java
class Day2Operators {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value of a: ");
        int a = sc.nextInt();

        System.out.print("Enter value of b: ");
        int b = sc.nextInt();

        System.out.println("Addition = " + (a + b));
        System.out.println("Subtraction = " + (a - b));
        System.out.println("Multiplication = " + (a * b));

        // Check before division to avoid dividing by zero
        if (b != 0) {
            System.out.println("Division = " + (a / b));
            System.out.println("Remainder = " + (a % b));
        } else {
            System.out.println("Division and remainder are not possible when b is 0.");
        }

        sc.close();
    }
}
