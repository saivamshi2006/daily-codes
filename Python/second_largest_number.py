# Logic Building: Find the Second Largest Distinct Number
# Find the second largest value without sorting the list.

n = int(input("Enter array size: "))

if n < 2:
    print("Enter at least two numbers.")
else:
    numbers = []

    print("Enter", n, "numbers:")
    for i in range(n):
        numbers.append(int(input()))

    largest = None
    second_largest = None

    for number in numbers:
        if largest is None or number > largest:
            second_largest = largest
            largest = number
        elif number != largest and (
            second_largest is None or number > second_largest
        ):
            second_largest = number

    if second_largest is None:
        print("There is no second largest distinct number.")
    else:
        print("Second largest number:", second_largest)

"""
Example input:
6
12
35
1
35
20
8

Output:
Second largest number: 20
"""
