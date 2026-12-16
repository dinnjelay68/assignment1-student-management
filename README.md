# Assignment 1: Object-Oriented Student Management System

## A. Project Overview
This project is a Java console application designed to manage student records and course enrollments using Object-Oriented Programming (OOP) principles. It demonstrates key concepts such as encapsulation, data hiding, constructors, composition between classes, and array processing.

## B. Class Descriptions
* **Student (`Student.java`)**: Represents a single student with private fields (`name`, `id`, `major`, `gpa`, `credits`). It includes a constructor that initializes the student's details (setting initial GPA to `0.0` and credits to `0`), getters and setters for state management, and utility methods (`addCredits()`, `updateGPA()`, `isHonors()`, `toString()`).
* **Course (`Course.java`)**: Demonstrates **composition** by containing an array of `Student` objects (`students[]`) alongside `courseName` and `instructor`. It provides methods to add students (`addStudent()`), calculate the average GPA (`courseAverageGPA()`), find the student with the highest credits (`highestCreditStudent()`), and display a course summary (`toString()`).
* **Main (`Main.java`)**: The driver class that instantiates multiple `Student` objects, updates their GPAs and credits, populates a `Course` object, and processes an array of students using static methods (`getTopStudent()`, `countHonors()`, `totalCredits()`).

## C. Instructions to Compile and Run
To compile and run the project from the terminal, navigate to the `src` directory and execute the following commands:

```bash
javac *.java
java Main
```

## D. Screenshots
Below is the console output demonstrating the functionality of the program:

![Program Output](docs/screenshots/output.png)

## E. Reflection
During this assignment, I learned how to structure a Java project using multiple classes and apply encapsulation to protect data using private fields and public getters/setters. One of the main challenges was handling array boundaries and preventing `NullPointerException` when iterating through the `students[]` array in the `Course` class. Using OOP principles made the code modular, clean, and much easier to maintain compared to writing everything in a single file.
