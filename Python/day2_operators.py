# Day 2: Practice arithmetic operators in Python

a = int(input("Enter value of a: "))
b = int(input("Enter value of b: "))

print("Addition =", a + b)
print("Subtraction =", a - b)
print("Multiplication =", a * b)

# Check before division to avoid dividing by zero
if b != 0:
    print("Division =", a / b)
    print("Remainder =", a % b)
else:
    print("Division and remainder are not possible when b is 0.")
