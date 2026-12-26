// ============================================================
//  OOP BASICS IN JAVA (for interview)
//  Topics: class, object, constructor, method, calling
//  Run:  javac OopBasics.java
//        java OopBasics
// ============================================================


// ---------- LESSON 1: CLASS and OBJECT ----------
// Class  = a design.        Example: design of a phone
// Object = a real thing.    Example: your phone

class Phone {
    String brand = "Samsung";          // a variable inside a class
}


// ---------- LESSON 2: METHOD ----------
// In Java every function is inside a class. It is called a method.
// void = the method returns nothing.

class Person {
    void greet() {
        System.out.println("Lesson 2: I am a method");
    }
}


// ---------- LESSON 3: CONSTRUCTOR ----------
// Same name as the class. NO return type (not even void).
// It runs AUTOMATICALLY when you write "new".

class Student {
    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;              // this.name = object's variable
        this.marks = marks;            // marks = value you passed
    }

    void show() {
        System.out.println("Name: " + name + " | Marks: " + marks);
    }
}


// ---------- LESSON 4: METHOD with input and return ----------
// "int" before the name means it returns a number.

class Calculator {
    int add(int a, int b) {
        return a + b;
    }

    int addAndDouble(int a, int b) {
        int total = add(a, b);         // call a method from the SAME class
        return total * 2;
    }
}


// ---------- LESSON 5: CHANGE values of an object ----------

class BankAccount {
    int balance;

    BankAccount(int balance) {
        this.balance = balance;
    }

    void deposit(int amount) {
        balance = balance + amount;
    }
}


// ---------- LESSON 6: static (no object needed) ----------

class MathHelper {
    static int square(int n) {
        return n * n;
    }
}


// ============================================================
//  MORE MUST-KNOW TOPICS (very common in fresher interviews)
// ============================================================


// ---------- LESSON 7: DEFAULT and PARAMETERIZED constructor ----------
// Two constructors in one class = constructor overloading.
class User {
    String name;                        // object variable

    User() {                            // default: no input
        name = "Guest";
    }

    User(String name) {                 // parameterized: takes input
        this.name = name;
    }
}


// ---------- LESSON 8: INHERITANCE (pillar 1) ----------
// Child class gets the things of the parent class. Use: reuse code.
class Animal {                          // parent class
    void eat() {                        // parent method
        System.out.println("Lesson 8: eating");
    }
}

class Dog extends Animal {              // extends = inherits
    void bark() {                       // Dog's own method
        System.out.println("Lesson 8: woof");
    }
}


// ---------- LESSON 9: POLYMORPHISM (pillar 2) ----------
// Same method name, different work. Two types:
class Printer {
    // OVERLOADING: same name, different inputs (same class)
    void show(int n) {                  // takes a number
        System.out.println("Lesson 9: number " + n);
    }

    void show(String s) {               // takes text
        System.out.println("Lesson 9: text " + s);
    }
}

class Parent {
    void work() {
        System.out.println("Lesson 9: office");
    }
}

class Child extends Parent {
    // OVERRIDING: child writes the parent's method again
    @Override                           // Java checks the name is correct
    void work() {
        System.out.println("Lesson 9: school");
    }
}


// ---------- LESSON 10: ENCAPSULATION (pillar 3) ----------
// Keep data private. Use methods to read or change it.
class Wallet {
    private int money = 0;              // only this class can touch it

    void add(int amount) {              // safe way to change
        if (amount > 0) {               // check before saving
            money = money + amount;
        }
    }

    int getMoney() {                    // getter: safe way to read
        return money;
    }
}


// ---------- LESSON 11: ABSTRACTION (pillar 4) ----------
// Show WHAT to do, hide HOW it is done.
abstract class Payment {                // no object allowed
    abstract void pay();                // no body: child MUST write it
}

class UPI extends Payment {             // child class
    void pay() {                        // here is the real code
        System.out.println("Lesson 11: paid by UPI");
    }
}


// ---------- LESSON 12: INTERFACE (asked a lot in Java) ----------
// Interface = list of methods a class promises to write.
interface Camera {
    void click();                       // no body
}

class Mobile implements Camera {        // implements = keeps the promise
    public void click() {               // must be public
        System.out.println("Lesson 12: photo clicked");
    }
}


// ---------- MAIN: Java starts running from here ----------

public class OopBasics {
    public static void main(String[] args) {

        // Make object:  ClassName objectName = new ClassName();
        Phone p1 = new Phone();
        System.out.println("Lesson 1: " + p1.brand);

        // Call method:  objectName.methodName();
        Person person = new Person();
        person.greet();

        System.out.println("Lesson 3:");
        Student s1 = new Student("Aman", 80);
        Student s2 = new Student("Riya", 90);
        s1.show();
        s2.show();

        Calculator calc = new Calculator();
        int result = calc.add(2, 3);   // save the returned value
        System.out.println("Lesson 4: " + result);
        System.out.println("Lesson 4: " + calc.addAndDouble(2, 3));

        BankAccount account = new BankAccount(100);
        account.deposit(50);
        System.out.println("Lesson 5: " + account.balance);

        // static method:  ClassName.methodName()
        System.out.println("Lesson 6: " + MathHelper.square(4));

        // ----- Run Lessons 7 to 12 -----
        User u1 = new User();                    // default constructor
        User u2 = new User("Aman");              // parameterized constructor
        System.out.println("Lesson 7: " + u1.name + " " + u2.name);

        Dog d = new Dog();                       // child object
        d.eat();                                 // from parent
        d.bark();                                // from child

        Printer pr = new Printer();
        pr.show(5);                              // runs the int one
        pr.show("hi");                           // runs the String one
        new Child().work();                      // prints school

        Wallet w = new Wallet();
        w.add(500);                              // allowed
        System.out.println("Lesson 10: " + w.getMoney());
        // w.money = 100;                        // ERROR: private

        Payment pay = new UPI();                 // parent type, child object
        pay.pay();

        Mobile m = new Mobile();
        m.click();
    }
}


// ---------- COMMON MISTAKES ----------
// 1. Forgetting "new":            Student s1 = Student(...);   WRONG
// 2. Writing void on constructor: void Student(...)            WRONG
// 3. Writing name = name;         WRONG, write this.name = name;
// 4. Forgetting ; at the end of a line


// ---------- INTERVIEW QUESTIONS ----------
// Q: What is a class?        A: A blueprint for creating objects.
// Q: What is an object?      A: An instance of a class.
// Q: What is a constructor?  A: It initializes an object. Same name as
//                               the class, no return type.
// Q: What is "this"?         A: It refers to the current object.
// Q: What is static?         A: It belongs to the class, so no object
//                               is needed to call it.
// Q: If I write no constructor?
// A: Java gives a default constructor automatically.


// Q: What are the 4 pillars of OOP?
// A: Inheritance, polymorphism, encapsulation, abstraction.
//
// Q: What is inheritance?
// A: A child class reuses the parent class.
//
// Q: What is polymorphism?
// A: Same method name, different behaviour.
//
// Q: What is encapsulation?
// A: Keeping data private and using methods to access it.
//
// Q: What is abstraction?
// A: Showing what it does and hiding how it does it.
//
// Q: Overloading vs overriding?
// A: Overloading: same name, different inputs. Overriding: child rewrites parent's method.
//
// Q: Abstract class vs interface?
// A: Abstract class is extended and can hold normal variables. A class can implement many interfaces but extend only one class.
//

// ---------- PRACTICE ----------
// Make a class Car with brand and color.
// Add a constructor and a method start() that prints:
// "<color> <brand> started"
// Make 2 cars in main and call start() on both.
