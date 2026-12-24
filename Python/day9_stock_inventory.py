# Update stock after a sale and show the remaining quantity.

stock = int(input("Enter available stock: "))
sold = int(input("Enter quantity sold: "))

if stock < 0 or sold < 0:
    print("Stock and sold quantity cannot be negative")
elif sold > stock:
    print("Not enough stock")
else:
    remaining = stock - sold
    print("Remaining stock:", remaining)

    if remaining == 0:
        print("Item is out of stock")
    elif remaining <= 5:
        print("Low stock: reorder soon")
    else:
        print("Stock level is good")

# Sample input: stock=20, sold=7
# Output: Remaining stock: 13 / Stock level is good
