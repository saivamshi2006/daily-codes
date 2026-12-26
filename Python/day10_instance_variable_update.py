# OOP practice: updating an object's instance variable.

class A:
    def __init__(self):
        self.b = 2


# Create an object.
c = A()

# Change the object's b value from 2 to 5.
c.b = 5

print(c.b)

# Output:
# 5
