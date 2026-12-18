# Day 5: Python methods practice
# This program uses functions to check even/odd and find the largest number.

def check_even_odd(number):
    """Print whether the given number is even or odd."""
    if number % 2 == 0:
        print(number, "is Even")
    else:
        print(number, "is Odd")


def find_largest(first, second):
    """Return the larger number, or either number when they are equal."""
    if first > second:
        return first
    elif second > first:
        return second
    else:
        print("Both numbers are equal")
        return first


# Get input from the user
number = int(input("Enter a number: "))
first = int(input("Enter first number: "))
second = int(input("Enter second number: "))

# Call the functions
check_even_odd(number)

largest = find_largest(first, second)
print("Largest number:", largest)
