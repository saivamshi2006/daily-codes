# Check whether a number is Weird or Not Weird

number = int(input("Enter a number: "))

if number % 2 != 0:
    print("Weird")
elif number >= 2 and number <= 5:
    print("Not Weird")
elif number >= 6 and number <= 20:
    print("Weird")
else:
    print("Not Weird")
