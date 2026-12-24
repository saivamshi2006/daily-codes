// Calculate a student's attendance percentage and check eligibility.
import java.util.Scanner;

class Day9_StudentAttendanceReport {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter total classes: ");
        int total = sc.nextInt();

        System.out.print("Enter classes attended: ");
        int attended = sc.nextInt();

        if (total <= 0 || attended < 0 || attended > total) {
            System.out.println("Invalid attendance details");
        } else {
            double percentage = (attended * 100.0) / total;
            System.out.printf("Attendance: %.2f%%%n", percentage);

            if (percentage >= 75) {
                System.out.println("Eligible for exams");
            } else {
                System.out.println("Not eligible for exams");
            }
        }
        sc.close();
    }
}

// Sample: total=40, attended=32
// Output: Attendance: 80.00% / Eligible for exams
