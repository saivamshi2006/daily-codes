// Day 8: Java OOP - Class, Object, Constructor and this keyword
// Beginner-friendly example for placement preparation.

class Employee {
    String name;
    int salary;

    // Constructor initializes the object when it is created.
    Employee(String name, int salary) {
        this.name = name;       // this.name refers to the instance variable.
        this.salary = salary;
    }

    // Displays employee details.
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}

class Main {
    public static void main(String[] args) {
        // Creating an Employee object and passing values to the constructor.
        Employee employee1 = new Employee("Sai", 25000);

        // Calling the display method using the object.
        employee1.display();
    }
}

/*
Output:
Name: Sai
Salary: 25000
*/
