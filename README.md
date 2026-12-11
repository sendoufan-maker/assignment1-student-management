# Assignment 1: Object-Oriented Student Management System

## Project Overview

This Java project demonstrates object-oriented programming through a simple student
management system. It uses encapsulation to protect student and course state,
constructors to initialize objects, getters and setters for controlled access,
arrays of objects for collection management, and composition to associate
students with a course.

The program creates five students, updates their academic information, displays
their details, calculates aggregate statistics, and adds them to a course.

## Class Descriptions

### `Student`

The `Student` class stores a student's name, ID, major, GPA, and earned credits.
Its constructor initializes GPA to `0.0` and credits to `0`. Getters and setters
provide encapsulated access, while `addCredits`, `updateGPA`, and `isHonors`
implement student-specific behavior. `toString()` provides a readable textual
representation.

### `Course`

The `Course` class stores a course name, instructor, and an array of `Student`
objects. This is a composition relationship because the course owns its student
collection. The class inserts students at specified indexes, calculates the
average GPA, identifies the student with the most credits, and summarizes the
course through `toString()`.

### `Main`

`Main` is the driver program. It creates five students, modifies their GPAs and
credits, and demonstrates all required array-processing methods:

- `getTopStudent(Student[] arr)`
- `countHonors(Student[] arr)`
- `totalCredits(Student[] arr)`

It also creates a course, adds the students, and prints the course average and
highest-credit student.

## Compile and Run

From the `src` directory:

```bash
javac *.java
java Main
```

## Screenshots

The program output is captured in
[docs/screenshots/program-output.svg](docs/screenshots/program-output.svg).

## Reflection

This assignment reinforced how classes, objects, constructors, methods, and
arrays work together in a structured Java application. Implementing validation
also demonstrated that encapsulation is not only about private fields, but also
about protecting object state from invalid values.

The main challenge was coordinating calculations across two related classes while
handling empty array positions and invalid input consistently. Encapsulation and
OOP principles made the code easier to understand and maintain by keeping state
and behavior together and exposing only the operations that other classes need.

## Repository Structure

```text
assignment1-student-management/
├── src/
│   ├── Student.java
│   ├── Course.java
│   └── Main.java
├── docs/
│   └── screenshots/
│       └── program-output.svg
├── README.md
└── .gitignore
```
