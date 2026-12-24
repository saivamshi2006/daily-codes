# Count letters, digits, spaces, and other characters in a line.

text = input("Enter a sentence: ")

letters = 0
digits = 0
spaces = 0
others = 0

for character in text:
    if character.isalpha():
        letters += 1
    elif character.isdigit():
        digits += 1
    elif character.isspace():
        spaces += 1
    else:
        others += 1

print("Letters:", letters)
print("Digits:", digits)
print("Spaces:", spaces)
print("Other characters:", others)

# Sample input: Hello Sai 123!
# Output: Letters 8, Digits 3, Spaces 2, Other characters 1
