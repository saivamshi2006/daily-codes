# Store daily expenses and display a simple monthly summary.

expenses = []

days = int(input("How many expenses do you want to enter? "))

for i in range(days):
    amount = float(input("Enter expense amount: "))
    if amount >= 0:
        expenses.append(amount)
    else:
        print("Negative expense ignored")

if len(expenses) > 0:
    total = sum(expenses)
    average = total / len(expenses)

    print("Total expenses:", total)
    print("Average expense:", round(average, 2))
    print("Highest expense:", max(expenses))
else:
    print("No valid expenses entered")

# Sample input: 3, then 100, 250, 150
# Output: Total 500.0, Average 166.67, Highest 250.0
