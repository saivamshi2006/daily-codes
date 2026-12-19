import java.util.Scanner;

public class OutputFormatting {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("================================");

        for (int i = 0; i < 3; i++) {
            String word = sc.next();
            int number = sc.nextInt();

            // %-15s left-aligns the String in 15 spaces.
            // %03d prints the integer using 3 digits with leading zeroes.
            System.out.printf("%-15s%03d%n", word, number);
        }

        System.out.println("================================");

        sc.close();
    }
}
