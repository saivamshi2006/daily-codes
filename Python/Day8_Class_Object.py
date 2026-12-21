# Day 8: Python OOP - Class, Object and Constructor
# Beginner-friendly example for placement preparation.

class Employee:
    # Constructor runs when an object is created.
    def __init__(self, name, salary):
        self.name = name
        self.salary = salary

    # Displays employee details.
    def display(self):
        print("Name:", self.name)
        print("Salary:", self.salary)


# Creating an Employee object and passing values to the constructor.
employee1 = Employee("Sai", 25000)

# Calling the display method using the object.
employee1.display()

# Output:
# Name: Sai
# Salary: 25000
