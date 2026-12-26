# ============================================================
#  OOP BASICS IN PYTHON (for interview)
#  Topics: class, object, constructor, method, calling
#  Run:  python oop_basics.py
# ============================================================


# ---------- LESSON 1: CLASS and OBJECT ----------
# Class  = a design.        Example: design of a phone
# Object = a real thing.    Example: your phone
# Python reads from top to bottom, so write the class first.

class Phone:
    brand = "Samsung"          # a variable inside a class


p1 = Phone()                   # make an object: ClassName()
print("Lesson 1:", p1.brand)   # read a value: object.variable


# ---------- LESSON 2: METHOD (function inside a class) ----------
# A normal function:   def greet():
# A method:            def greet(self):   <- inside a class

def greet():                   # normal function
    print("Lesson 2: I am a normal function")


class Person:
    def greet(self):           # method
        print("Lesson 2: I am a method")


greet()                        # call function: name()
person = Person()              # first make object
person.greet()                 # call method: object.method()

# What is self?
# self = the object which is calling.
# person.greet() means Python does: Person.greet(person)
# So you do NOT pass self yourself.


# ---------- LESSON 3: CONSTRUCTOR ----------
# Constructor = __init__   (2 underscores on each side)
# It runs AUTOMATICALLY when you make an object.
# Use: give each object its own values.

class Student:
    def __init__(self, name, marks):
        self.name = name       # left: object's variable
        self.marks = marks     # right: value you passed

    def show(self):
        print("Name:", self.name, "| Marks:", self.marks)


print("Lesson 3:")
s1 = Student("Aman", 80)
s2 = Student("Riya", 90)
s1.show()                      # Aman's values
s2.show()                      # Riya's values


# ---------- LESSON 4: METHOD with input and return ----------

class Calculator:
    def add(self, a, b):
        return a + b           # give the answer back

    def add_and_double(self, a, b):
        total = self.add(a, b)     # call a method from the SAME class
        return total * 2


calc = Calculator()
result = calc.add(2, 3)        # save the returned value
print("Lesson 4:", result)
print("Lesson 4:", calc.add_and_double(2, 3))


# ---------- LESSON 5: CHANGE values of an object ----------

class BankAccount:
    def __init__(self, balance):
        self.balance = balance

    def deposit(self, amount):
        self.balance = self.balance + amount


account = BankAccount(100)
account.deposit(50)
print("Lesson 5:", account.balance)


# ============================================================
#  MORE MUST-KNOW TOPICS (very common in fresher interviews)
# ============================================================


# ---------- LESSON 6: DEFAULT value in constructor ----------
class User:
    def __init__(self, name="Guest"):   # if no name is given, use "Guest"
        self.name = name                # save name in this object


u1 = User()                             # no value passed
u2 = User("Aman")                       # value passed
print("Lesson 6:", u1.name, u2.name)    # Guest Aman


# ---------- LESSON 7: CLASS variable vs OBJECT variable ----------
class Employee:
    company = "ABC"                     # class variable: SAME for all objects

    def __init__(self, name):
        self.name = name                # object variable: DIFFERENT for each


e1 = Employee("Aman")                   # first object
e2 = Employee("Riya")                   # second object
print("Lesson 7:", e1.name, e1.company) # Aman ABC
print("Lesson 7:", e2.name, e2.company) # Riya ABC


# ---------- LESSON 8: INHERITANCE (pillar 1) ----------
# Child class gets the things of the parent class. Use: reuse code.
class Animal:                           # parent class
    def eat(self):                      # parent method
        print("Lesson 8: eating")


class Dog(Animal):                      # (Animal) means Dog inherits Animal
    def bark(self):                     # Dog's own method
        print("Lesson 8: woof")


d = Dog()                               # make child object
d.eat()                                 # from parent
d.bark()                                # from child


# ---------- LESSON 9: POLYMORPHISM (pillar 2) ----------
# Same method name, different work.
class Cat:
    def sound(self):                    # method name: sound
        print("Lesson 9: meow")


class Cow:
    def sound(self):                    # same name, different work
        print("Lesson 9: moo")


for animal in [Cat(), Cow()]:           # take objects one by one
    animal.sound()                      # each one does its own work

# Overriding = child writes the parent's method again.
class Parent:
    def work(self):
        print("Lesson 9: office")


class Child(Parent):                    # inherits Parent
    def work(self):                     # same name: replaces parent's
        print("Lesson 9: school")


Child().work()                          # prints school


# ---------- LESSON 10: ENCAPSULATION (pillar 3) ----------
# Keep data private. Use methods to read or change it.
class Wallet:
    def __init__(self):
        self.__money = 0                # __ means private

    def add(self, amount):              # safe way to change
        if amount > 0:                  # check before saving
            self.__money += amount      # add to money

    def get_money(self):                # safe way to read
        return self.__money


w = Wallet()                            # make object
w.add(500)                              # allowed
print("Lesson 10:", w.get_money())      # 500
# print(w.__money)                      # ERROR: it is private


# ---------- LESSON 11: ABSTRACTION (pillar 4) ----------
# Show WHAT to do, hide HOW it is done.
from abc import ABC, abstractmethod     # tools for abstraction


class Payment(ABC):                     # abstract class: no object allowed
    @abstractmethod
    def pay(self):                      # no code here
        pass                            # child MUST write it


class UPI(Payment):                     # child class
    def pay(self):                      # here is the real code
        print("Lesson 11: paid by UPI")


UPI().pay()                             # make object and call


# ---------- COMMON MISTAKES ----------
# 1. Forgetting self:        def show():        WRONG
# 2. Writing name = name     WRONG, write self.name = name
# 3. Calling show() alone    WRONG, write s1.show()
# 4. Writing _init_          WRONG, write __init__


# ---------- INTERVIEW QUESTIONS ----------
# Q: What is a class?
# A: A blueprint for creating objects.
#
# Q: What is an object?
# A: An instance of a class.
#
# Q: What is a constructor?
# A: A method that sets up the object. It runs when the object is created.
#
# Q: What is self?
# A: It refers to the current object.
#
# Q: Function vs method?
# A: A method is a function that belongs to a class.


# Q: What are the 4 pillars of OOP?
# A: Inheritance, polymorphism, encapsulation, abstraction.
#
# Q: What is inheritance?
# A: A child class reuses the parent class.
#
# Q: What is polymorphism?
# A: Same method name, different behaviour.
#
# Q: What is encapsulation?
# A: Keeping data private and using methods to access it.
#
# Q: What is abstraction?
# A: Showing what it does and hiding how it does it.
#
# Q: Overloading vs overriding?
# A: Overloading: same name, different inputs. Overriding: child rewrites parent's method.
#
# Q: Does Python support method overloading?
# A: Not directly. Use default values.
#

# ---------- PRACTICE (write below) ----------
# Make a class Car.
# Constructor takes brand and color.
# Method start() prints: "<color> <brand> started"
# Make 2 cars and call start() on both.
