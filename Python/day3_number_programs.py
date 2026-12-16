# Day 3: Number logic practice
# Enter a positive number to test all five programs.

number = int(input("Enter a positive number: "))

# 1. Reverse a number
temp = number
reverse = 0

while temp > 0:
    digit = temp % 10
    reverse = reverse * 10 + digit
    temp = temp // 10

print("Reverse =", reverse)

# 2. Check whether the number is a palindrome
if number == reverse:
    print("Palindrome number")
else:
    print("Not a palindrome number")

# 3. Find the sum of digits
temp = number
total = 0

while temp > 0:
    digit = temp % 10
    total = total + digit
    temp = temp // 10

print("Sum of digits =", total)

# 4. Count the digits
temp = number
count = 0

while temp > 0:
    count = count + 1
    temp = temp // 10

print("Number of digits =", count)

# 5. Check whether the number is prime
factors = 0

for i in range(2, number):
    if number % i == 0:
        factors = factors + 1

if number > 1 and factors == 0:
    print("Prime number")
else:
    print("Not a prime number")
