// OOP practice: each object keeps its own copy of instance variables.
class Student {
    String name;
    int marks;

    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
    }
}

class Main {
    public static void main(String[] args) {
        Student student1 = new Student();
        Student student2 = new Student();

        student1.name = "Sai";
        student1.marks = 85;

        student2.name = "Ravi";
        student2.marks = 72;

        // Updating student1 does not change student2.
        student1.marks = 90;

        student1.displayDetails();
        System.out.println();
        student2.displayDetails();
    }
}

/*
Output:
Name: Sai
Marks: 90

Name: Ravi
Marks: 72
*/
