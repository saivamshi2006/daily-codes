# OOP practice: each object stores its own instance variables.

class Student:
    def display_details(self):
        print("Name:", self.name)
        print("Marks:", self.marks)


student1 = Student()
student2 = Student()

student1.name = "Sai"
student1.marks = 85

student2.name = "Ravi"
student2.marks = 72

# Updating one object does not affect the other object.
student1.marks = 90

student1.display_details()
print()
student2.display_details()

# Output:
# Name: Sai
# Marks: 90
#
# Name: Ravi
# Marks: 72
