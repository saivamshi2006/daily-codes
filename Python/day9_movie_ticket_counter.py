# Calculate movie ticket cost based on age category.

tickets = int(input("Enter number of tickets: "))

if tickets <= 0:
    print("Enter at least one ticket")
else:
    total = 0

    for i in range(tickets):
        age = int(input("Enter age: "))

        if age < 0:
            print("Invalid age; ticket not counted")
        elif age < 12:
            total += 100
        elif age >= 60:
            total += 120
        else:
            total += 180

    print("Total ticket cost: Rs.", total)

# Sample input: 3 ages: 8, 25, 65
# Output: Total ticket cost: Rs. 400
