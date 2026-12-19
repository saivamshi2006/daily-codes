import java.util.Scanner;

public class StdinStdout {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int number = sc.nextInt();
        double decimal = sc.nextDouble();
        sc.nextLine(); // Clear the pending newline
        String text = sc.nextLine();

        System.out.println("String: " + text);
        System.out.println("Double: " + decimal);
        System.out.println("Int: " + number);

        sc.close();
    }
}
