// Day 7: Java String Practice
// Demonstrates common String methods used in placement preparation.

public class Day7StringPractice {
    public static void main(String[] args) {
        String text = "Programming";

        System.out.println("Length: " + text.length());
        System.out.println("First character: " + text.charAt(0));
        System.out.println("Uppercase: " + text.toUpperCase());
        System.out.println("Lowercase: " + text.toLowerCase());
        System.out.println("Substring: " + text.substring(0, 4));
        System.out.println("Contains 'gram': " + text.contains("gram"));
        System.out.println("Replace: " + text.replace("m", "M"));

        String first = "Java";
        String second = "java";

        System.out.println("Equals: " + first.equals(second));
        System.out.println("Ignore case: " + first.equalsIgnoreCase(second));
    }
}

// Note: substring(start, end) includes start but excludes end.
