# Day 8: Python functions practice - splitting a canteen bill
# The program adds three item prices and divides the bill equally.

def calculate_total(price1, price2, price3):
    return price1 + price2 + price3


def split_bill(total, people):
    if people <= 0:
        return None
    return total / people


print("Canteen Bill Splitter")

first_price = float(input("Enter price of item 1: "))
second_price = float(input("Enter price of item 2: "))
third_price = float(input("Enter price of item 3: "))
people = int(input("Enter number of people: "))

total = calculate_total(first_price, second_price, third_price)
share = split_bill(total, people)

print("Total bill: Rs.", round(total, 2))

if share is None:
    print("Number of people must be greater than zero.")
else:
    print("Each person should pay: Rs.", round(share, 2))


# Sample input:
# 40
# 60
# 50
# 3
#
# Sample output:
# Canteen Bill Splitter
# Total bill: Rs. 150.0
# Each person should pay: Rs. 50.0
