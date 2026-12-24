import sys

sys.setrecursionlimit(5000)

# Printing the pattern 1
# -----------------------------------------------------------------------
print("Printing the pattern 1")
rows = 5
for i in range(1, rows + 1):
    for j in range(1, i + 1):
        print("*", end="")
    print()
print()

# Printing the pattern 2
# -----------------------------------------------------------------------
print("Printing the pattern 2")
for i in range(rows, 0, -1):
    for j in range(1, i + 1):
        print("*", end="")
    print()
print()

# Printing the pattern 3
# -----------------------------------------------------------------------
print("Printing the pattern 3")
for i in range(1, rows + 1):
    for j in range(1, i + 1):
        print(j, end=" ")
    print()
print()

# Printing the pattern 4
# -----------------------------------------------------------------------
print("Printing the pattern 4")
for i in range(1, rows + 1):
    for j in range(1, rows - i + 1):
        print(" ", end="")
    for k in range(1, 2 * i - 1 + 1):
        print("*", end="")
    print()
print()

# Reverse a string
# -----------------------------------------------------------------------
print("Reverse a string")
str1 = "Shashi"
rev = ""
for i in range(len(str1) - 1, -1, -1):
    rev = rev + str1[i]
print("Original String: " + str1)
print("Reversed String: " + rev)
print()

# Swapping two Strings with using third variable
# -----------------------------------------------------------------------
print("Swapping two Strings with using third variable")
a = "Shashi"
b = "Rae"
temp = a
a = b
b = temp
print("a: " + a)
print("b: " + b)


# swapping two Strings with out using third variable
# ------------------------------------------------------------------------
print("Swapping two Strings without using third variable")
x = "Shashi"
y = "Rae"
x = x + y  # ShashiRae
y = x[0:len(x) - len(y)]  # Shashi
x = x[len(y):]  # Rae
print("x: " + x)
print("y: " + y)
print()

# Fibonacci series
# ------------------------------------------------------------------------
print("Printing fibonacci series")
a1 = 0
b1 = 1
n = 10
for i in range(n):
    print(a1, end=" ")
    c1 = a1 + b1
    a1 = b1
    b1 = c1
print()
print()

# Sum of digits
# -----------------------------------------------------------------------
print("Sum of digits")
num = 123456
total = 0
while num > 0:
    total += num % 10
    num //= 10
print("Sum of digits: " + str(total))
print()

# Count the number of occurrences of each character in a string
# -----------------------------------------------------------------------
print("Count the number of occurrences of each character in a string")
sttr = "programing"
for i in range(len(sttr)):
    ch = sttr[i]
    count = 0
    for j in range(len(sttr)):
        if sttr[j] == ch:
            count += 1
    if count > 1:
        print(ch + " = " + str(count))
print()

# Swapping two numbers without using third variable
# -----------------------------------------------------------------------
numA = 5
numB = 10
print("Swapping two numbers without using third variable")
print("Before swapping: numA = " + str(numA) + ", numB = " + str(numB))
numA = numA + numB  # numA becomes 15
numB = numA - numB  # numB becomes 5
numA = numA - numB  # numA becomes 10
print("After swapping: numA = " + str(numA) + ", numB = " + str(numB))
print()

# Check whether a number is prime or not
# -----------------------------------------------------------------------
print("Check whether a number is prime or not")
number = 29
isPrime = True
for i in range(2, number // 2 + 1):
    if number % i == 0:
        isPrime = False
        break
if number < 2:
    isPrime = False
if isPrime:
    print(str(number) + " is a prime number")
else:
    print(str(number) + " is not a prime number")
print()

# Count the number of characters in a String
# -----------------------------------------------------------------------
print("Count the number of characters in a String")
word = "Shashi"
charCount = 0
for ch in word:
    charCount += 1
print("Number of characters: " + str(charCount))
print()

# Numbers and Arrays
# Swap two numbers
# -----------------------------------------------------------------------
print("Swap two numbers")
p = 7
q = 3
print("Before swapping: p = " + str(p) + ", q = " + str(q))
t = p
p = q
q = t
print("After swapping: p = " + str(p) + ", q = " + str(q))
print()

# Array-based coding questions
# Reverse an Array
# -----------------------------------------------------------------------
print("Reverse an Array")
arr = [1, 2, 3, 4, 5]
left = 0
right = len(arr) - 1
while left < right:
    t = arr[left]
    arr[left] = arr[right]
    arr[right] = t
    left += 1
    right -= 1
print("Reversed array: " + str(arr))
print()

# Find the longest consecutive occurrence of integers in an array
# -----------------------------------------------------------------------
print("Find the longest consecutive occurrence of integers in an array")
arr = [100, 4, 200, 1, 3, 2]
sortedArr = sorted(set(arr))
longest = 1
current = 1
for i in range(1, len(sortedArr)):
    if sortedArr[i] == sortedArr[i - 1] + 1:
        current += 1
    else:
        current = 1
    if current > longest:
        longest = current
print("Longest consecutive length: " + str(longest))
print()

# Generate aabbbcccc from input a2b3c4
# -----------------------------------------------------------------------
print("Generate aabbbcccc from input a2b3c4")
inp = "a2b3c4"
output = ""
for i in range(0, len(inp), 2):
    ch = inp[i]
    times = int(inp[i + 1])
    for k in range(times):
        output = output + ch
print("Output: " + output)
print()

# Print the product of an array except self
# -----------------------------------------------------------------------
print("Print the product of an array except self")
arr = [1, 2, 3, 4]
result = [1] * len(arr)
leftProduct = 1
for i in range(len(arr)):
    result[i] = leftProduct
    leftProduct *= arr[i]
rightProduct = 1
for i in range(len(arr) - 1, -1, -1):
    result[i] *= rightProduct
    rightProduct *= arr[i]
print("Product except self: " + str(result))
print()

# Reverse a number using Stack
# -----------------------------------------------------------------------
print("Reverse a number using Stack")
numStack = 12345
stack = []
while numStack > 0:
    stack.append(numStack % 10)
    numStack //= 10
reversedNum = 0
place = 1
while len(stack) > 0:
    reversedNum += stack.pop() * place  # pops 1, 2, 3, 4, 5 in order
    place *= 10
print("Reversed number: " + str(reversedNum))
print()

# Find the maximum consecutive ones in an array
# -----------------------------------------------------------------------
print("Find the maximum consecutive ones in an array")
arr = [1, 1, 0, 1, 1, 1, 0, 1]
maxOnes = 0
currentOnes = 0
for i in range(len(arr)):
    if arr[i] == 1:
        currentOnes += 1
        if currentOnes > maxOnes:
            maxOnes = currentOnes
    else:
        currentOnes = 0
print("Maximum consecutive ones: " + str(maxOnes))
print()

# Find the first and last position of a number in an array
# -----------------------------------------------------------------------
print("Find the first and last position of a number in an array")
arr = [1, 3, 5, 3, 7, 3]
target = 3
first = -1
last = -1
for i in range(len(arr)):
    if arr[i] == target:
        if first == -1:
            first = i
        last = i
print("First position: " + str(first))
print("Last position: " + str(last))
print()

# Print numbers 1 to 100 without any loop
# -----------------------------------------------------------------------
print("Print numbers 1 to 100 without any loop")


def printNumbers(k):
    if k > 100:
        return
    print(k, end=" ")
    printNumbers(k + 1)


printNumbers(1)
print()
print()

# Shift all zeros to the right
# -----------------------------------------------------------------------
print("Shift all zeros to the right")
arr = [0, 1, 0, 3, 12]
pos = 0
for i in range(len(arr)):
    if arr[i] != 0:
        t = arr[pos]
        arr[pos] = arr[i]
        arr[i] = t
        pos += 1
print("After shifting zeros: " + str(arr))
print()

# Remove duplicates from an array
# -----------------------------------------------------------------------
print("Remove duplicates from an array")
arr = [1, 2, 2, 3, 1, 4]
unique = []
for i in range(len(arr)):
    isDuplicate = False
    for j in range(len(unique)):
        if unique[j] == arr[i]:
            isDuplicate = True
            break
    if not isDuplicate:
        unique.append(arr[i])
print("Array without duplicates: " + str(unique))
print()

# Check whether two Strings are anagrams
# -----------------------------------------------------------------------
print("Check whether two Strings are anagrams")
s1 = "listen"
s2 = "silent"
if sorted(s1) == sorted(s2):
    print(s1 + " and " + s2 + " are anagrams")
else:
    print(s1 + " and " + s2 + " are not anagrams")
print()

# Remove spaces from a String
# -----------------------------------------------------------------------
print("Remove spaces from a String")
spaced = "S h a s h i"
noSpaces = ""
for ch in spaced:
    if ch != " ":
        noSpaces = noSpaces + ch
print("Without spaces: " + noSpaces)
print()

# Find the smallest number in an array
# -----------------------------------------------------------------------
print("Find the smallest number in an array")
arr = [7, 2, 9, 1, 5]
smallest = arr[0]
for i in range(1, len(arr)):
    if arr[i] < smallest:
        smallest = arr[i]
print("Smallest number: " + str(smallest))
print()

# Find the largest and smallest numbers together
# -----------------------------------------------------------------------
print("Find the largest and smallest numbers together")
arr = [7, 2, 9, 1, 5]
largest = arr[0]
smallest = arr[0]
for i in range(1, len(arr)):
    if arr[i] > largest:
        largest = arr[i]
    if arr[i] < smallest:
        smallest = arr[i]
print("Largest number: " + str(largest))
print("Smallest number: " + str(smallest))
print()

# Find common elements in two arrays
# -----------------------------------------------------------------------
print("Find common elements in two arrays")
arr1 = [1, 2, 3, 4, 5]
arr2 = [4, 5, 6, 7, 1]
print("Common elements: ", end="")
for i in range(len(arr1)):
    for j in range(len(arr2)):
        if arr1[i] == arr2[j]:
            print(arr1[i], end=" ")
print()
print()

# Rotate an array to the right by one position
# -----------------------------------------------------------------------
print("Rotate an array to the right by one position")
arr = [1, 2, 3, 4, 5]
lastElement = arr[len(arr) - 1]
for i in range(len(arr) - 1, 0, -1):
    arr[i] = arr[i - 1]
arr[0] = lastElement
print("Rotated array: " + str(arr))
print()

# Find pairs whose sum equals a target
# -----------------------------------------------------------------------
print("Find pairs whose sum equals a target")
arr = [2, 8, 3, 7, 5, 5]
targetSum = 10
for i in range(len(arr)):
    for j in range(i + 1, len(arr)):
        if arr[i] + arr[j] == targetSum:
            print("(" + str(arr[i]) + ", " + str(arr[j]) + ")")
print()

# Check whether a number is even or odd
# -----------------------------------------------------------------------
print("Check whether a number is even or odd")
check = 7
if check % 2 == 0:
    print(str(check) + " is even")
else:
    print(str(check) + " is odd")
print()