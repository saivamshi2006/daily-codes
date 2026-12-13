# Simple Interest Calculator
# This program calculates the simple interest using the principal,
# rate of interest, and time entered by the user.

principal = float(input("Enter the principal amount: "))
rate = float(input("Enter the annual rate of interest: "))
time = float(input("Enter the time in years: "))

if principal < 0 or rate < 0 or time < 0:
    print("Please enter values that are zero or greater.")
else:
    simple_interest = (principal * rate * time) / 100
    total_amount = principal + simple_interest

    print("Simple Interest:", simple_interest)
    print("Total Amount:", total_amount)

# Formula: Simple Interest = (Principal * Rate * Time) / 100

"""
Example:
Input:
Enter the principal amount: 1000
Enter the annual rate of interest: 5
Enter the time in years: 2

Output:
Simple Interest: 100.0
Total Amount: 1100.0
"""
