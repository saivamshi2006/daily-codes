# Day 7: Python String Operations
# Practice common string methods used in beginner coding exercises.

text = "Programming"

print("Length:", len(text))
print("Uppercase:", text.upper())
print("Lowercase:", text.lower())
print("First letter capital:", text.capitalize())
print("Replace:", text.replace("m", "M"))
print("Find 'g':", text.find("g"))
print("Count of 'm':", text.count("m"))

name = "  Sai Vamshi  "

print("After strip:", name.strip())
print("Starts with Sai:", name.strip().startswith("Sai"))
print("Ends with Vamshi:", name.strip().endswith("Vamshi"))

word = "banana"
print("Reverse:", word[::-1])
