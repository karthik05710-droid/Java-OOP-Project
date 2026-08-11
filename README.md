# Java OOP Project

A simple Java academic project built to practically apply the core concepts of Object-Oriented Programming (OOP).

## Description

This project demonstrates how real Java programs are structured using classes and objects. It covers how data can be protected using encapsulation, how existing code can be reused and extended through inheritance, how the same method can behave differently using polymorphism, and how complex logic can be simplified using abstraction. Basic exception handling is also included to make the program more stable.

## Technologies Used

- Java
- Object-Oriented Programming (OOP)

## Key Concepts Implemented

- **Classes and Objects** – `Student` and `Employee` objects created from their respective classes
- **Encapsulation** – Private fields with public getter/setter methods in `Person.java`
- **Inheritance** – `Student` and `Employee` classes extend the `Person` class
- **Polymorphism** – Method overriding (`displayInfo()`) and method overloading (`displayInfo(String)`)
- **Abstraction** – Abstract class `Person` with abstract method `displayRole()`
- **Exception Handling** – Custom exception `InvalidAgeException` for invalid age input

## Project Structure

```
JavaOOPProject/
├── src/
│   ├── Person.java              # Abstract parent class
│   ├── Student.java             # Child class (inherits Person)
│   ├── Employee.java            # Child class (inherits Person)
│   ├── InvalidAgeException.java # Custom exception class
│   └── Main.java                # Main class to run the program
└── README.md
```

## How to Run

1. Clone this repository
   ```
   git clone <your-repo-link>
   ```
2. Navigate to the `src` folder
   ```
   cd JavaOOPProject/src
   ```
3. Compile the Java files
   ```
   javac *.java
   ```
4. Run the program
   ```
   java Main
   ```

## What I Learned

Working on this project helped me understand how the four pillars of OOP work together to create clean, organized, and reusable code. It improved my logical thinking, problem-solving approach, and my ability to structure a Java program the right way.
