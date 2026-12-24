# =====================================================================
# PYTHON BASICS FOR INTERVIEWS - ONE FILE, FULL COMMENTS
# =====================================================================
# HOW TO RUN:   python python_basics_interview.py
#
# HOW TO READ THIS FILE:
#   - Each SECTION has a title box.
#   - "#" starts a comment. Python IGNORES comments. They are for YOU.
#   - Read a section, run the file, then change a value and run again.
#   - Lines that start with  print(...)  show the result on the screen.
#
# PYTHON BASICS, IN ONE LINE EACH:
#   * Python reads code top to bottom.
#   * Indentation (4 spaces) is how Python knows what is inside what.
#     No { } braces like Java or C.
#   * Python is "dynamically typed": you do NOT declare int/String.
#     The value decides the type.
#   * Names are case-sensitive:  Name and name are different.
# =====================================================================


# =====================================================================
# SECTION 1: PRINT (show things on the screen)
# =====================================================================
# print() shows text or values in the terminal.
# Java equivalent: System.out.println()

print("Shshi")                  # text inside "" or '' is a STRING
print("Hello", "World")         # several values: Python puts a space between them
print("Line one")
print("Line two")               # each print() starts a NEW line by default


# =====================================================================
# SECTION 2: VARIABLES (boxes that hold values)
# =====================================================================
# A variable is a NAME that points to a VALUE.
# You create it by assigning with  =  (no "int x;" declaration needed).
# Java equivalent: int x = 1;  but Python does not need the "int" part.

x = 1                       # x holds the number 1
if x == 1:                  # == means "is equal to" (comparison)
    print("x is equal to 1")    # this line runs only because the IF is True
                                # NOTE: one "=" assigns, two "==" compares. Very common mistake!

ans = float(3)              # float(...) converts 3 into a decimal number
print(ans)                  # prints 3.0  (a float always shows a dot)

mystring = 'hello'          # single quotes and double quotes are the same
print(mystring)
mystring = "hello"          # now the variable holds this new value (old one is gone)
print(mystring)
mystring = "Don't worry about apostrophes"   # use "" when the text has a '
print(mystring)


# =====================================================================
# SECTION 3: MULTIPLE ASSIGNMENT (many variables in one line)
# =====================================================================
# Left side names, right side values, in the SAME order.
a, s, d, f, g, h = 1, 2, 3, 4, 5, 6
print(a, s, d, f, g, h)     # prints: 1 2 3 4 5 6

# A famous trick: swap two variables WITHOUT a third variable.
p, q = 10, 20
p, q = q, p                 # right side is built first, then assigned
print("swapped:", p, q)     # prints: swapped: 20 10


# =====================================================================
# SECTION 4: DATA TYPES  (what KIND of value is it?)
# =====================================================================
# str   = text            "hello"
# int   = whole number    20
# float = decimal number  10.0
# bool  = True or False
# list  = ordered, changeable collection   [1, 2, 3]
# tuple = ordered, NOT changeable          (1, 2, 3)
# dict  = key -> value pairs               {"name": "Rae"}
# set   = unique items, no order           {1, 2, 3}
# None  = "nothing" (like Java null)

mystring = "hello"
myfloat = 10.0
myint = 20
print(type(mystring))       # <class 'str'>
print(type(myfloat))        # <class 'float'>
print(type(myint))          # <class 'int'>
print(type(True))           # <class 'bool'>

# isinstance(value, type) checks the type. Returns True or False.
if mystring == "hello":
    print("String: %s" % mystring)              # %s = put a string here
if isinstance(myfloat, float) and myfloat == 10.0:
    print("Float: %f" % myfloat)                # %f = put a float here
if isinstance(myint, int) and myint == 20:
    print("Integer: %d" % myint)                # %d = put an integer here

# Type conversion: change one type into another
print(int("42") + 1)        # "42" is text; int() makes it 42; +1 gives 43
print(str(99) + "!")        # 99 is a number; str() makes it "99"; add "!" -> "99!"
print(float("3.5") * 2)     # 7.0
print(int(3.9))             # 3  (int() cuts off the decimal part, it does NOT round)


# =====================================================================
# SECTION 5: LISTS (a box with many items, in order)
# =====================================================================
# A list keeps items in order. Items can be any type. Lists CAN change.
# Index starts at 0 (the first item is index 0, NOT 1).
# Negative index counts from the end: -1 is the last item.

mylist = []                 # [] = an EMPTY list
mylist.append(1)            # append() adds an item at the END
mylist.append(2)
mylist.append(3)
print(mylist[0])            # 1  (index 0 = first)
print(mylist[1])            # 2
print(mylist[2])            # 3
print(mylist[-1])           # 3  (last item)
print(len(mylist))          # 3  (how many items)

# Loop: visit every item one by one
for item in mylist:         # "for item in list" = take each item, one at a time
    print(item)             # prints 1, then 2, then 3

# mylist = [1, 2, 3]
# print(mylist[10])         # UNCOMMENT to see the error: IndexError (index does not exist)

# Common list operations you should know for interviews
mylist.insert(0, 99)        # insert 99 at position 0 (the front)
mylist.remove(2)            # remove the FIRST item that equals 2
last = mylist.pop()         # pop() removes and RETURNS the last item
print(mylist, "popped:", last)
print(3 in mylist)          # "in" checks if something is inside: True or False
mylist.sort()               # sort the list in place (changes the list itself)
print("sorted:", mylist)
print("reversed copy:", mylist[::-1])   # [::-1] = reversed copy, original not changed


# =====================================================================
# SECTION 6: STRINGS - JOINING AND REPEATING
# =====================================================================
helloworld = "hello" + " " + "world"    # + joins (concatenates) strings
print(helloworld)

lotsofhellos = "hello" * 10             # * repeats the string 10 times
print(lotsofhellos)

# LISTS can be joined and repeated the same way
even_numbers = [2, 4, 6, 8]
odd_numbers = [1, 3, 5, 7]
all_numbers = odd_numbers + even_numbers    # + joins two lists into one new list
print(all_numbers)
print([1, 2, 3] * 3)                        # repeat a list 3 times


# =====================================================================
# SECTION 7: STRING FORMATTING  (put values inside text)
# =====================================================================
# OLD STYLE uses %  (you will see it in old code and in the original notes)
#   %s = string (or anything that can be shown as text, like numbers)
#   %d = whole integer
#   %f = decimal number (float)
#   %.2f = decimal with exactly 2 digits after the dot
#   %x / %X = hex number (lowercase / uppercase)
#
# The value after  %  is put in the place of the % code.
# Several values go in a ( ) tuple, in the same order.

name = "John"
print("Hello, %s!" % name)                  # Hello, John!

age = 23
print("%s is %d years old." % (name, age))  # John is 23 years old.

price = 3.14159
print("Price: %.2f" % price)                # Price: 3.14  (2 digits after dot)

mylist = [1, 2, 3]
print("A list: %s" % mylist)                # %s works with lists too

print("hex of 255: %x" % 255)               # ff

# NEW STYLE (f-strings): the modern way. Start the text with  f  and put
# the variable in { }. Easier to read. Use this in interviews.
print(f"Hello, {name}! You are {age}.")     # Hello, John! You are 23.
print(f"Price rounded: {price:.2f}")        # Price rounded: 3.14


# =====================================================================
# SECTION 8: STRING OPERATIONS (very common interview material)
# =====================================================================
# Strings are SEQUENCES of characters. Each character has an index,
# starting at 0, just like a list.
#
#   H  e  l  l  o     w  o  r  l  d  !
#   0  1  2  3  4  5  6  7  8  9  10 11
#
# Strings CANNOT be changed in place. Methods return a NEW string.

astring = "Hello world!"
astring2 = 'Hello world!'           # same thing, different quotes
print("single quotes are ' '")      # a ' inside "" is fine

print(len(astring))                 # 12 (number of characters, spaces count)
print(astring.index("o"))           # 4  (index of the FIRST "o")
print(astring.count("l"))           # 3  (how many times "l" appears)

# SLICING: take a piece of a string.  text[start:stop]
#   start is INCLUDED, stop is NOT included.
print(astring[3:7])                 # "lo w"  (index 3,4,5,6)
print(astring[3:7:2])               # "l " (every 2nd char from 3 to 6)
print(astring[3:7:1])               # same as [3:7]  (step 1 is the default)
print(astring[:5])                  # "Hello" (start missing = from beginning)
print(astring[6:])                  # "world!" (stop missing = to the end)
print(astring[-6:])                 # "world!" (negative = count from the end)

# REVERSE a string with step -1
print(astring[::-1])                # "!dlrow olleH"

# UPPER and LOWER
print(astring.upper())              # HELLO WORLD!
print(astring.lower())              # hello world!

# CHECK the start or end
print(astring.startswith("Hello"))  # True
print(astring.endswith("asdfasdf")) # False

# SPLIT: cut a string into a LIST of words, at each space by default
afewwords = astring.split(" ")
print(afewwords)                    # ['Hello', 'world!']

# Other very useful string methods
print("  spaces around  ".strip()) # strip() removes spaces at both ends
print("-".join(["a", "b", "c"]))  # join() glues a list together: a-b-c
print("hello".replace("l", "L"))  # replace(old, new): heLLo
print("42".isdigit())             # True if ALL characters are digits
print("abc" in "alphabet")        # True: "in" also works on strings


# =====================================================================
# SECTION 9: TUPLES (like a list that cannot change)
# =====================================================================
# Use a tuple for data that must not change, e.g. coordinates.
point = (10, 20)                    # round brackets ( )
print(point[0])                     # 10
# point[0] = 5                      # UNCOMMENT: TypeError, tuples cannot change

# "Unpacking": split a tuple into separate variables
px, py = point
print(px, py)                       # 10 20


# =====================================================================
# SECTION 10: DICTIONARIES (key -> value)
# =====================================================================
# Like a real dictionary: look up a WORD (key) to find its MEANING (value).
# Java equivalent: HashMap.  Written with { } and  key: value
student = {"name": "Rae", "age": 23, "city": "Ludhiana"}

print(student["name"])              # Rae  (look up by key)
print(student.get("age"))           # 23   (get() is safer: no error if key missing)
print(student.get("phone", "none")) # "none" (second value = default if missing)

student["age"] = 24                 # change a value
student["email"] = "rae@mail.com"   # add a new key
print(student)

for key in student:                 # loop over the KEYS
    print(key, "->", student[key])

for key, value in student.items():  # loop over key AND value together (best way)
    print(key, value)

# Word counting: a very common interview question
words = ["apple", "banana", "apple", "cherry", "apple"]
counts = {}                         # start with an empty dictionary
for w in words:
    counts[w] = counts.get(w, 0) + 1    # get 0 if new, then add 1
print(counts)                       # {'apple': 3, 'banana': 1, 'cherry': 1}


# =====================================================================
# SECTION 11: SETS (unique items only)
# =====================================================================
# A set removes duplicates automatically. No order. Written with { }.
numbers = [1, 2, 2, 3, 3, 3]
unique = set(numbers)               # set() converts a list into a set
print(unique)                       # {1, 2, 3}
print(len(unique))                  # 3

print(1 in unique)                  # True: checking membership is very fast in a set


# =====================================================================
# SECTION 12: IF / ELIF / ELSE (making decisions)
# =====================================================================
# Python checks conditions from top to bottom. The FIRST true branch runs.
# and, or, not  combine conditions.

marks = 72
if marks >= 90:
    print("Grade A")
elif marks >= 75:                   # elif = "else if"
    print("Grade B")
elif marks >= 50:
    print("Grade C")
else:                               # runs if nothing above was True
    print("Grade F")

age = 20
has_id = True
if age >= 18 and has_id:            # BOTH must be true
    print("Entry allowed")
if not (age < 18):                  # not flips True and False
    print("Not a minor")

# A ONE-LINE if (ternary). Reads: value_if_true  if condition  else value_if_false
status = "adult" if age >= 18 else "minor"
print(status)                       # adult


# =====================================================================
# SECTION 13: LOOPS
# =====================================================================
# for = repeat for each item in something
# while = repeat while a condition is True

# range(start, stop, step) makes numbers. stop is NOT included.
for i in range(3):                  # 0, 1, 2
    print("range:", i)
for i in range(1, 10, 3):           # 1, 4, 7
    print("step:", i)

# break = leave the loop now.  continue = skip to the next round.
for i in range(10):
    if i == 2:
        continue                    # skip 2
    if i == 5:
        break                       # stop completely at 5
    print("loop:", i)               # prints 0, 1, 3, 4

count = 0
while count < 3:                    # repeat while count is less than 3
    print("while:", count)
    count += 1                      # count += 1 means count = count + 1

# enumerate: get the index AND the item together
for index, fruit in enumerate(["apple", "banana"]):
    print(index, fruit)             # 0 apple, then 1 banana


# =====================================================================
# SECTION 14: FUNCTIONS (reusable blocks of code)
# =====================================================================
# def = define a function.  return = send a value back.
# Java equivalent: a method, but no type or access word needed.

def add(a, b):
    """Docstring: a short explanation, written just under def. Good habit!"""
    return a + b

print(add(2, 3))                    # 5

# DEFAULT values: used when the caller does not give a value
def greet(name, greeting="Hello"):
    return f"{greeting}, {name}!"

print(greet("Rae"))                 # Hello, Rae!
print(greet("Rae", "Hi"))           # Hi, Rae!
print(greet(name="Rae"))            # keyword argument: name the parameter

# *args = any number of values (collected as a tuple)
def total(*numbers):
    return sum(numbers)             # sum() adds everything in a list or tuple

print(total(1, 2, 3, 4))            # 10

# **kwargs = any number of named values (collected as a dict)
def show_profile(**details):
    for key, value in details.items():
        print(key, "=", value)

show_profile(name="Rae", city="Ludhiana")

# A function can return MORE THAN ONE value (returned as a tuple)
def min_and_max(values):
    return min(values), max(values)

low, high = min_and_max([4, 9, 1])  # unpack the two values
print(low, high)                    # 1 9

# LAMBDA = a tiny one-line function with no name. Often used with sort.
square = lambda n: n * n
print(square(5))                    # 25

people = [("Sam", 30), ("Ana", 25)]
people.sort(key=lambda p: p[1])     # sort by the 2nd item (the age)
print(people)                       # [('Ana', 25), ('Sam', 30)]


# =====================================================================
# SECTION 15: LIST COMPREHENSION (build a list in ONE line)
# =====================================================================
# Pattern:  [what_to_keep  for item in list  if condition]
squares = [n * n for n in range(1, 6)]          # [1, 4, 9, 16, 25]
evens = [n for n in range(10) if n % 2 == 0]    # [0, 2, 4, 6, 8]
print(squares)
print(evens)

# Same idea for dictionaries: {key: value for ...}
name_lengths = {w: len(w) for w in ["cat", "horse"]}
print(name_lengths)                             # {'cat': 3, 'horse': 5}


# =====================================================================
# SECTION 16: TRY / EXCEPT (handling errors)
# =====================================================================
# When code can fail, wrap it in try. If an error happens, except catches it
# so the program does not crash.
# Java equivalent: try { } catch (Exception e) { }

try:
    number = int("abc")             # "abc" is not a number -> ValueError
    print(number)
except ValueError:
    print("That was not a number!")

try:
    result = 10 / 0                 # division by zero -> ZeroDivisionError
except ZeroDivisionError as error:  # "as error" gives you the error object
    print("Error:", error)

try:
    print("everything ok")
except Exception:                   # catches almost any error
    print("something went wrong")
else:
    print("else runs only if NO error happened")
finally:
    print("finally ALWAYS runs (good for cleanup)")

# Raise your OWN error:
def set_age(age):
    if age < 0:
        raise ValueError("age cannot be negative")   # stop and report the problem
    return age

try:
    set_age(-5)
except ValueError as e:
    print("Caught:", e)


# =====================================================================
# SECTION 17: CLASSES AND OBJECTS (the big one for interviews)
# =====================================================================
# THE IDEA:
#   CLASS  = a BLUEPRINT (the plan for a thing).     Example: "Car" design.
#   OBJECT = a REAL thing made from the blueprint.   Example: MY red car.
#   You can make MANY objects from ONE class.
#
# Java comparison:  class Car { ... }   Car myCar = new Car();
#                   Python:  class Car: ...   my_car = Car()   (no "new")
#
# THE CONSTRUCTOR: a special method named  __init__
#   - It runs AUTOMATICALLY when you create an object.
#   - Its job: set up the object's starting values.
#   - Java equivalent: the constructor Car(String color) { ... }
#
# THE  self  WORD:
#   - self = "this object itself". Java uses "this".
#   - It is the FIRST parameter of every method.
#   - You write  self.name = name  to store a value INSIDE the object.
#   - Python fills in self for you when you call a method.

class Student:
    """A Student has a name and an age, and can say hello."""

    # CLASS ATTRIBUTE: shared by ALL students (one copy for the whole class)
    school = "Central High"

    # CONSTRUCTOR: runs when we write  Student("Rae", 23)
    def __init__(self, name, age):
        # INSTANCE ATTRIBUTES: each student has their OWN name and age
        self.name = name            # store the name inside THIS object
        self.age = age              # store the age inside THIS object

    # METHOD: a function that belongs to the class. Uses self.
    def greet(self):
        return f"Hi, I am {self.name} and I am {self.age}."

    def birthday(self):
        self.age += 1               # change THIS student's age
        return self.age

    # SPECIAL METHOD: decides what print(student) shows
    def __str__(self):
        return f"Student({self.name}, {self.age})"


# CREATE objects (instances) from the class. Each has its own data.
rae = Student("Rae", 23)            # __init__ runs with name="Rae", age=23
sam = Student("Sam", 19)            # a second, separate object

print(rae.name)                     # Rae      (read an attribute with a dot)
print(sam.name)                     # Sam      (sam is different from rae)
print(rae.greet())                  # Hi, I am Rae and I am 23.
print(rae.birthday())               # 24       (rae's age changed)
print(sam.age)                      # 19       (sam's age did NOT change)
print(rae)                          # uses __str__ -> Student(Rae, 24)
print(Student.school)               # Central High  (class attribute, via the class name)
print(rae.school)                   # Central High  (also works via an object)


# INHERITANCE: a new class gets everything from an old class.
# "Dog IS an Animal" -> Dog inherits from Animal.
class Animal:
    def __init__(self, name):
        self.name = name

    def speak(self):
        return "Some sound"

class Dog(Animal):                  # (Animal) = Dog inherits from Animal
    def __init__(self, name, breed):
        super().__init__(name)      # super() = call the parent's __init__ first
        self.breed = breed          # then add what only Dog has

    def speak(self):                # OVERRIDE: replace the parent's method
        return "Woof!"

buddy = Dog("Buddy", "Labrador")
print(buddy.name, buddy.breed)      # Buddy Labrador
print(buddy.speak())                # Woof!  (Dog's version, not Animal's)
print(isinstance(buddy, Animal))    # True: a Dog is also an Animal

# ENCAPSULATION idea: a leading underscore _ means "please do not touch from outside"
class BankAccount:
    def __init__(self, owner, balance=0):
        self.owner = owner
        self._balance = balance     # _ = "internal, use the methods instead"

    def deposit(self, amount):
        if amount <= 0:
            raise ValueError("Deposit must be positive")
        self._balance += amount

    def balance(self):
        return self._balance

account = BankAccount("Rae", 100)
account.deposit(50)
print(account.balance())            # 150


# =====================================================================
# SECTION 18: READING AND WRITING FILES
# =====================================================================
# "with" opens a file and CLOSES it for you automatically.
with open("demo_notes.txt", "w") as f_out:      # "w" = write (creates or overwrites)
    f_out.write("line one\nline two\n")         # \n = new line

with open("demo_notes.txt", "r") as f_in:       # "r" = read
    lines = f_in.readlines()                    # read all lines into a list
print(lines)                                    # ['line one\n', 'line two\n']

import os
os.remove("demo_notes.txt")                     # delete the demo file (clean up)


# =====================================================================
# SECTION 19: INTERVIEW PRACTICE (short answers you should know)
# =====================================================================

# Q1. Reverse a string
def reverse_string(text):
    return text[::-1]                           # slicing with step -1
print(reverse_string("hello"))                  # olleh

# Q2. Palindrome (same forwards and backwards)
def is_palindrome(text):
    cleaned = "".join(ch.lower() for ch in text if ch.isalnum())   # keep letters/digits only
    return cleaned == cleaned[::-1]
print(is_palindrome("Race car"))                # True

# Q3. Count vowels
def count_vowels(text):
    vowels = "aeiouAEIOU"
    count = 0
    for ch in text:
        if ch in vowels:                        # "in" checks membership
            count += 1
    return count
print(count_vowels("Hello World"))              # 3

# Q4. FizzBuzz (classic)
for n in range(1, 16):
    if n % 15 == 0:
        print("FizzBuzz")
    elif n % 3 == 0:
        print("Fizz")
    elif n % 5 == 0:
        print("Buzz")
    else:
        print(n)

# Q5. Find the largest number in a list (without max())
def find_largest(numbers):
    largest = numbers[0]                        # assume the first is the biggest
    for n in numbers:
        if n > largest:
            largest = n
    return largest
print(find_largest([3, 9, 2, 7]))               # 9

# Q6. Remove duplicates but KEEP the order
def remove_duplicates(items):
    seen = set()                                # a set remembers what we already saw
    result = []
    for item in items:
        if item not in seen:
            seen.add(item)
            result.append(item)
    return result
print(remove_duplicates([1, 3, 3, 2, 1]))       # [1, 3, 2]

# Q7. Are two words anagrams? (same letters, different order)
def is_anagram(a, b):
    return sorted(a.lower()) == sorted(b.lower())   # sorted() gives letters in order
print(is_anagram("listen", "silent"))           # True

# Q8. Two Sum: find two numbers that add up to a target
def two_sum(numbers, target):
    seen = {}                                   # number -> its index
    for i, n in enumerate(numbers):
        need = target - n                       # the partner we still need
        if need in seen:
            return (seen[need], i)              # found both indexes
        seen[n] = i
    return None
print(two_sum([2, 7, 11, 15], 9))               # (0, 1)  because 2 + 7 = 9

# Q9. Count how many times each word appears
def word_count(sentence):
    counts = {}
    for word in sentence.lower().split():       # split into words
        counts[word] = counts.get(word, 0) + 1
    return counts
print(word_count("the cat and the hat"))        # {'the': 2, 'cat': 1, 'and': 1, 'hat': 1}


# =====================================================================
# SECTION 20: INTERVIEW THEORY (say these out loud)
# =====================================================================
# Q: What is Python?              A high-level, readable language. Interpreted, dynamic typing.
# Q: List vs tuple?               List: changeable, [ ].  Tuple: fixed, ( ).
# Q: List vs set vs dict?         List: ordered, duplicates ok. Set: unique, no order.
#                                 Dict: key -> value, fast lookup.
# Q: What is self?                The object itself. First parameter of every method.
# Q: What is __init__?            The constructor. Runs when an object is created.
# Q: Class vs object?             Class = blueprint. Object = one real thing from it.
# Q: What is inheritance?         A child class gets the parent's methods and attributes.
# Q: What is super()?             Calls the parent's method (often __init__).
# Q: What is a lambda?            A tiny unnamed function:  lambda x: x * 2
# Q: == vs is?                    == compares VALUES. is compares the SAME object in memory.
# Q: What is None?                Python's "no value", like Java null.
# Q: Mutable vs immutable?       Lists/dicts/sets change in place. Strings/tuples/numbers do not.
# Q: What does  __name__ == "__main__"  mean?   The code under it runs only when this file
#                                 is started directly, not when it is imported.
#
# Common mistakes that cost marks:
#   - forgetting self in a method or  self.  before attributes
#   - using = instead of ==  inside an if
#   - indexes: the first item is index 0, and range(5) stops at 4
#   - changing a list while looping over it
#   - mutable default argument:  def f(items=[])  (use None instead)


# =====================================================================
# SECTION 21: MORE LIST METHODS (easy, very common)
# =====================================================================
nums = [5, 3, 8]
nums.extend([10, 1])        # extend() adds ALL items of another list at the end
print(nums)                 # [5, 3, 8, 10, 1]
print(nums.index(8))        # 2  -> position of the FIRST 8
print(nums.count(3))        # 1  -> how many times 3 appears
nums.reverse()              # reverse() flips the list IN PLACE (changes it)
print(nums)                 # [1, 10, 8, 3, 5]
del nums[0]                 # del removes the item at index 0
print(nums)                 # [10, 8, 3, 5]
print(min(nums), max(nums), sum(nums))   # smallest, biggest, total
print(sorted(nums))         # sorted() returns a NEW sorted list, original stays the same
print(nums)                 # still [10, 8, 3, 5]
nums.clear()                # clear() empties the list
print(nums)                 # []


# =====================================================================
# SECTION 22: SLICING WITH LISTS (same rules as strings)
# =====================================================================
letters = ["a", "b", "c", "d", "e"]
print(letters[1:4])         # ['b', 'c', 'd']  (stop 4 is NOT included)
print(letters[:2])          # ['a', 'b']       (start missing = beginning)
print(letters[3:])          # ['d', 'e']       (stop missing = end)
print(letters[::2])         # ['a', 'c', 'e']  (every 2nd item)
print(letters[::-1])        # ['e', 'd', 'c', 'b', 'a']  (reversed copy)

# Slices make a COPY. Changing the copy does not change the original.
copy_of_letters = letters[:]    # [:] = copy the whole list
copy_of_letters.append("z")
print(len(letters), len(copy_of_letters))   # 5 6


# =====================================================================
# SECTION 23: NESTED LISTS AND DICTIONARIES (lists inside lists)
# =====================================================================
# A 2D grid is a list of lists. Row first, then column.
grid = [
    [1, 2, 3],              # row 0
    [4, 5, 6],              # row 1
]
print(grid[1][2])           # 6  -> row 1, column 2
for row in grid:            # loop over each row
    for value in row:       # loop over each value in that row
        print(value, end=" ")   # end=" " keeps the printing on one line
print()                     # empty print() just moves to a new line

# A list of dictionaries: very common in real data (like JSON from an API)
students = [
    {"name": "Rae", "score": 90},
    {"name": "Sam", "score": 72},
]
for s in students:
    print(s["name"], "scored", s["score"])
print([s["name"] for s in students if s["score"] > 80])   # ['Rae']


# =====================================================================
# SECTION 24: MORE DICTIONARY METHODS
# =====================================================================
person = {"name": "Rae", "age": 23}
print(person.keys())        # dict_keys(['name', 'age'])
print(person.values())      # dict_values(['Rae', 23])
print(person.items())       # dict_items([('name', 'Rae'), ('age', 23)])
print("name" in person)     # True -> "in" on a dict checks the KEYS
print("city" in person)     # False

person.update({"city": "Ludhiana"})   # add or change several keys at once
print(person)

removed = person.pop("age") # pop() removes a key AND returns its value
print("removed:", removed, person)

del person["city"]          # del removes a key
print(person)

# Merge two dictionaries (Python 3.9+): the right side wins on same keys
a = {"x": 1, "y": 2}
b = {"y": 99, "z": 3}
print(a | b)                # {'x': 1, 'y': 99, 'z': 3}


# =====================================================================
# SECTION 25: SET OPERATIONS (like math sets)
# =====================================================================
s1 = {1, 2, 3, 4}
s2 = {3, 4, 5, 6}
print(s1 | s2)              # union: everything in either -> {1, 2, 3, 4, 5, 6}
print(s1 & s2)              # intersection: in BOTH -> {3, 4}
print(s1 - s2)              # difference: in s1 but NOT s2 -> {1, 2}
print(s1 ^ s2)              # symmetric difference: in ONE of them only -> {1, 2, 5, 6}

s1.add(10)                  # add one item
s1.discard(1)               # remove an item (no error if it is missing)
print(s1)


# =====================================================================
# SECTION 26: MORE STRING METHODS (easy ones)
# =====================================================================
text = "python is fun"
print(text.capitalize())    # Python is fun        (first letter capital)
print(text.title())         # Python Is Fun        (every word capital)
print(text.find("is"))      # 7   (index where "is" starts; -1 if not found)
print(text.find("java"))    # -1  (not found)
print("123".zfill(5))       # 00123  (pad with zeros on the left)
print("abc".center(9, "*"))   # ***abc***
print("hello".isalpha())    # True  (only letters, no digits or spaces)
print("hello1".isalnum())   # True  (letters or digits only)
print("   ".isspace())      # True  (only spaces)
print("a,b,,c".split(","))  # ['a', 'b', '', 'c']  (empty piece is kept)
print(" ".join(["Hello", "there"]))   # Hello there
print("Hello"[0], "Hello"[-1])        # H o  (first and last letter)
print(ord("A"), chr(66))              # 65 B  (ord = letter to number, chr = number to letter)


# =====================================================================
# SECTION 27: NUMBERS AND MATH OPERATORS
# =====================================================================
print(7 + 2)                # 9
print(7 - 2)                # 5
print(7 * 2)                # 14
print(7 / 2)                # 3.5    (/ always gives a float)
print(7 // 2)               # 3      (// = floor division, drop the decimal part)
print(7 % 2)                # 1      (% = remainder)
print(2 ** 3)               # 8      (** = power, 2 to the 3rd)
print(abs(-5))              # 5      (absolute value)
print(round(3.6))           # 4
print(round(3.14159, 2))    # 3.14   (2 digits after the dot)
print(max(4, 9, 2))         # 9
print(min([4, 9, 2]))       # 2

# Big numbers are fine in Python
print(2 ** 100)

# Float surprise: decimals are not always exact
print(0.1 + 0.2)            # 0.30000000000000004  (same in Java!)
print(round(0.1 + 0.2, 2))  # 0.3


# =====================================================================
# SECTION 28: TRUE / FALSE AND "TRUTHY" VALUES
# =====================================================================
# In an if, Python treats some values as False. These are FALSY:
#   0, 0.0, "", [], {}, set(), None, False
# Everything else is TRUTHY.
values = [0, 1, "", "hi", [], [1], None]
for v in values:
    if v:
        print(repr(v), "is truthy")
    else:
        print(repr(v), "is falsy")

# Check "empty" the Pythonic way (not "== []"):
items = []
if not items:
    print("the list is empty")

# None checks: use "is None", not "== None"
result = None
if result is None:
    print("no result yet")


# =====================================================================
# SECTION 29: MORE LOOP TOOLS (zip, map, filter, any, all)
# =====================================================================
names = ["Rae", "Sam"]
ages = [23, 19]
for name, age in zip(names, ages):      # zip = walk two lists TOGETHER
    print(name, age)

doubled = list(map(lambda n: n * 2, [1, 2, 3]))   # map = apply a function to each item
print(doubled)                          # [2, 4, 6]

evens_only = list(filter(lambda n: n % 2 == 0, [1, 2, 3, 4]))   # filter = keep matches
print(evens_only)                       # [2, 4]

print(any([False, True, False]))        # True  -> at least one is True
print(all([True, True, False]))         # False -> every one must be True

# Loop with else: the else runs ONLY if the loop did NOT hit a break
for n in [1, 3, 5]:
    if n % 2 == 0:
        print("found even")
        break
else:
    print("no even number found")       # this line runs


# =====================================================================
# SECTION 30: SCOPE (where a variable can be seen)
# =====================================================================
# A variable made INSIDE a function is LOCAL: only that function sees it.
# A variable made OUTSIDE (at the top of the file) is GLOBAL.
message = "global message"

def show_message():
    local_note = "local note"          # only exists inside this function
    print(message)                     # a function can READ global values
    print(local_note)

show_message()
# print(local_note)                    # UNCOMMENT: NameError, not visible outside

def change_message():
    global message                     # "global" lets us CHANGE the global variable
    message = "changed"

change_message()
print(message)                         # changed


# =====================================================================
# SECTION 31: DEFAULT ARGUMENT TRAP (very common interview trick)
# =====================================================================
# BAD: the default list is created ONCE, and is shared between calls.
def add_bad(item, items=[]):
    items.append(item)
    return items

print(add_bad(1))           # [1]
print(add_bad(2))           # [1, 2]   <- surprise! the old item is still there

# GOOD: use None, and create a new list inside the function
def add_good(item, items=None):
    if items is None:
        items = []
    items.append(item)
    return items

print(add_good(1))          # [1]
print(add_good(2))          # [2]


# =====================================================================
# SECTION 32: MODULES AND IMPORT (using code from the standard library)
# =====================================================================
# A MODULE is a file of ready-made code. "import" brings it in.
# Java equivalent: import java.util.*;

import math                         # import the whole module; use math.<name>
print(math.sqrt(16))                # 4.0
print(math.pi)                      # 3.141592653589793
print(math.floor(4.9), math.ceil(4.1))   # 4 5

from math import factorial          # import ONE thing and use it directly
print(factorial(5))                 # 120

import random
random.seed(42)                     # seed = same "random" numbers every run
print(1 <= random.randint(1, 6) <= 6)   # randint(1, 6) = a die roll, True means it is in range
print(random.choice(["red", "blue"]) in ["red", "blue"])   # True

import datetime
day = datetime.date(2026, 12, 19)   # make a specific date (fixed, so output is always the same)
print(day.year, day.month, day.day)     # 2026 12 19
print(day.strftime("%d-%m-%Y"))         # 19-12-2026  (format it as text)

# import ... as  gives a short nickname
import collections as col
print(col.Counter(["a", "b", "a"]))     # Counter({'a': 2, 'b': 1})
# Counter counts items for you (a dict in disguise)

# Your own module: put functions in  my_tools.py  and write  import my_tools
# Then call  my_tools.add(1, 2).  Keep ONE file here so it is easy to run.


# =====================================================================
# SECTION 33: GENERATORS (yield: produce values one at a time)
# =====================================================================
# yield = "give this value now, then pause and continue from here next time".
# Good for very large data, because we never build the whole list.
def count_up_to(n):
    i = 1
    while i <= n:
        yield i             # pause here and give i
        i += 1

for number in count_up_to(3):
    print("generated:", number)     # 1, 2, 3

squares_gen = (n * n for n in range(4))     # generator expression: like a list comp with ()
print(list(squares_gen))                    # [0, 1, 4, 9]


# =====================================================================
# SECTION 34: DECORATORS (add behaviour to a function, basic)
# =====================================================================
# A decorator is a function that WRAPS another function.
# The @name line above a def is shorthand for:  func = name(func)
def shout(func):
    def wrapper(*args, **kwargs):           # wrapper takes ANY inputs
        result = func(*args, **kwargs)      # call the original function
        return result.upper()               # change its result
    return wrapper

@shout                                      # same as:  say_hi = shout(say_hi)
def say_hi(name):
    return f"hi {name}"

print(say_hi("rae"))                        # HI RAE


# =====================================================================
# SECTION 35: RECURSION (a function that calls itself)
# =====================================================================
# Every recursive function needs:
#   1. a BASE CASE (when to stop)
#   2. a step that moves closer to the base case
def factorial_rec(n):
    if n <= 1:                              # base case
        return 1
    return n * factorial_rec(n - 1)         # step: smaller problem

print(factorial_rec(5))                     # 120

def fibonacci(n):
    """0, 1, 1, 2, 3, 5, 8 ... each number = sum of the two before it."""
    if n < 2:
        return n
    return fibonacci(n - 1) + fibonacci(n - 2)

print([fibonacci(i) for i in range(8)])     # [0, 1, 1, 2, 3, 5, 8, 13]


# =====================================================================
# SECTION 36: MORE CLASS IDEAS (basic and common)
# =====================================================================
class Shape:
    """Parent class: every shape has a name."""
    def __init__(self, name):
        self.name = name

    def area(self):
        return 0                            # a generic shape has no area

    def describe(self):
        return f"{self.name} with area {self.area()}"

class Square(Shape):
    def __init__(self, side):
        super().__init__("Square")          # call the parent's __init__ first
        self.side = side

    def area(self):                         # OVERRIDE the parent's area()
        return self.side * self.side

class Circle(Shape):
    def __init__(self, radius):
        super().__init__("Circle")
        self.radius = radius

    def area(self):
        return round(3.14159 * self.radius ** 2, 2)

# POLYMORPHISM: same method name, different behaviour per object
for shape in [Square(3), Circle(1)]:
    print(shape.describe())                 # each one uses ITS OWN area()

# __repr__ = how the object looks in the console (debug text)
# __str__  = how it looks with print()  (we used this already in Section 17)
class Point:
    def __init__(self, x, y):
        self.x = x
        self.y = y

    def __repr__(self):
        return f"Point({self.x}, {self.y})"

    def __eq__(self, other):                # == between two Points
        return self.x == other.x and self.y == other.y

p1 = Point(1, 2)
p2 = Point(1, 2)
print(p1)                                   # Point(1, 2)
print(p1 == p2)                             # True (we defined what equal means)

# @property: use a method like a plain attribute (no brackets)
class Rectangle:
    def __init__(self, w, h):
        self.w = w
        self.h = h

    @property
    def area(self):                         # no () needed when reading it
        return self.w * self.h

rect = Rectangle(4, 5)
print(rect.area)                            # 20  (not rect.area())

# @classmethod: method that works on the CLASS (e.g. an alternative constructor)
# @staticmethod: a function that lives in the class but needs no self or cls
class Temperature:
    def __init__(self, celsius):
        self.celsius = celsius

    @classmethod
    def from_fahrenheit(cls, f):            # cls = the class itself
        return cls((f - 32) * 5 / 9)

    @staticmethod
    def is_freezing(celsius):               # no self, no cls
        return celsius <= 0

t = Temperature.from_fahrenheit(212)
print(t.celsius)                            # 100.0
print(Temperature.is_freezing(-3))          # True

# len() and "in" work on your own class if you define __len__ and __contains__
class Playlist:
    def __init__(self, songs):
        self.songs = songs

    def __len__(self):
        return len(self.songs)

    def __contains__(self, song):
        return song in self.songs

pl = Playlist(["song A", "song B"])
print(len(pl), "song A" in pl)              # 2 True


# =====================================================================
# SECTION 37: CUSTOM EXCEPTIONS (your own error types)
# =====================================================================
class AgeTooLowError(Exception):            # inherit from Exception
    pass

def check_age(age):
    if age < 18:
        raise AgeTooLowError(f"age {age} is too low")
    return "ok"

try:
    check_age(12)
except AgeTooLowError as err:
    print("Custom error:", err)

# Re-raise or add extra info with "finally" for cleanup
def read_number(text):
    try:
        return int(text)
    except ValueError:
        print("bad input:", text)
        return None
    finally:
        print("checked", text)      # runs every time, success or failure

print(read_number("7"))
print(read_number("x"))


# =====================================================================
# SECTION 38: EXTRA INTERVIEW PRACTICE (more coding questions)
# =====================================================================

# Q10. Second largest number
def second_largest(numbers):
    unique = sorted(set(numbers), reverse=True)     # unique, biggest first
    return unique[1] if len(unique) > 1 else None
print(second_largest([10, 20, 4, 20, 45]))          # 20

# Q11. Is a number prime?
def is_prime(n):
    if n < 2:
        return False
    for i in range(2, int(n ** 0.5) + 1):           # only check up to square root
        if n % i == 0:
            return False
    return True
print([n for n in range(20) if is_prime(n)])        # [2, 3, 5, 7, 11, 13, 17, 19]

# Q12. Sum of digits
def sum_digits(n):
    return sum(int(d) for d in str(n))              # turn number into text, add each digit
print(sum_digits(1234))                             # 10

# Q13. Count the frequency of each character
def char_frequency(text):
    freq = {}
    for ch in text:
        freq[ch] = freq.get(ch, 0) + 1
    return freq
print(char_frequency("banana"))                     # {'b': 1, 'a': 3, 'n': 2}

# Q14. First non-repeating character
def first_unique_char(text):
    freq = char_frequency(text)                     # reuse Q13
    for ch in text:
        if freq[ch] == 1:
            return ch
    return None
print(first_unique_char("swiss"))                   # w

# Q15. Flatten a list of lists
def flatten(nested):
    flat = []
    for item in nested:
        flat.extend(item)
    return flat
print(flatten([[1, 2], [3], [4, 5]]))              # [1, 2, 3, 4, 5]

# Q16. Merge two sorted lists
def merge_sorted(a, b):
    result = []
    i = j = 0                                       # two pointers
    while i < len(a) and j < len(b):
        if a[i] <= b[j]:
            result.append(a[i])
            i += 1
        else:
            result.append(b[j])
            j += 1
    result.extend(a[i:])                            # add whatever is left
    result.extend(b[j:])
    return result
print(merge_sorted([1, 4, 9], [2, 3, 10]))         # [1, 2, 3, 4, 9, 10]

# Q17. Check balanced brackets with a stack (a list used as a stack)
def is_balanced(text):
    pairs = {")": "(", "]": "[", "}": "{"}
    stack = []
    for ch in text:
        if ch in "([{":
            stack.append(ch)                        # open bracket: push
        elif ch in pairs:
            if not stack or stack.pop() != pairs[ch]:
                return False                        # wrong or missing opener
    return len(stack) == 0                          # nothing left open
print(is_balanced("{[()]}"), is_balanced("(]"))    # True False

# Q18. Fizz count in a range using a comprehension
print(len([n for n in range(1, 31) if n % 3 == 0])) # 10

# Q19. Remove a key from a dict if it exists (safe)
config = {"debug": True}
config.pop("verbose", None)                         # None = no error if missing
print(config)                                       # {'debug': True}

# Q20. Count vowels AND consonants
def vowels_and_consonants(text):
    letters = [c.lower() for c in text if c.isalpha()]
    vowels = sum(1 for c in letters if c in "aeiou")
    return vowels, len(letters) - vowels
print(vowels_and_consonants("Hello World"))        # (3, 7)


# =====================================================================
# SECTION 39: MORE THEORY (say these out loud)
# =====================================================================
# Q: What is a module?              A .py file with code you can import.
# Q: import math vs from math import sqrt?   The first needs math.sqrt; the second uses sqrt.
# Q: What is a generator?           A function with yield. Makes values one at a time.
# Q: What is a decorator?           A function that wraps another function (@name).
# Q: What is recursion?             A function calling itself, with a base case to stop.
# Q: What is a class method vs static method?
#                                   classmethod gets cls (the class). staticmethod gets nothing extra.
# Q: What is __repr__ vs __str__?   repr = developer view. str = user-friendly view.
# Q: What is @property?             Read a method like an attribute, without ().
# Q: What is polymorphism?          Same method name, different behaviour per class.
# Q: What is a shallow copy?        A new outer list/dict, but inner items are shared.
#                                   Use copy.deepcopy() if you need full independence.
# Q: What is pass?                  A statement that does nothing. Used as a placeholder.
# Q: Is Python compiled or interpreted?   Interpreted (run line by line by the interpreter).
# Q: What is PEP 8?                 The official Python style guide (naming, spacing).

# Naming habits interviewers like:
#   variables and functions: snake_case         (total_price)
#   classes:                 PascalCase         (BankAccount)
#   constants:               UPPER_CASE         (MAX_SIZE = 10)


# =====================================================================
# END OF FILE
# =====================================================================
if __name__ == "__main__":
    print("\nAll sections ran. Now change values and run again!")