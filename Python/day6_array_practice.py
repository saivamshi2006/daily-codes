# Day 6: List practice (similar to Java arrays)

def find_sum(numbers):
    total = 0
    for i in range(len(numbers)):
        total = total + numbers[i]
    print("Sum =", total)


def find_largest_and_smallest(numbers):
    largest = numbers[0]
    smallest = numbers[0]

    for i in range(1, len(numbers)):
        if numbers[i] > largest:
            largest = numbers[i]

        if numbers[i] < smallest:
            smallest = numbers[i]

    print("Largest =", largest)
    print("Smallest =", smallest)


def count_even(numbers):
    count = 0
    for i in range(len(numbers)):
        if numbers[i] % 2 == 0:
            count = count + 1

    print("Even numbers count =", count)


# Read five numbers from the user
numbers = []

print("Enter 5 numbers:")
for i in range(5):
    value = int(input())
    numbers.append(value)

find_sum(numbers)
find_largest_and_smallest(numbers)
count_even(numbers)
