# oopsj-microproject-68


# Student Result Management System

**Statement Number:** 68  
**Course:** Object Oriented Programming with Java

## Team Members

| Name | USN | GitHub Username |
|---|---|---|
| Md sameer khazi | 2BL25CS054 | mdsameerkhazi |


## Problem Statement

The Student Result Management System is a Java-based application used to manage student details, courses, marks and academic results.

The system allows users to add students, create courses, assign marks, calculate GPA and generate a merit list. It also validates marks and handles errors such as invalid marks and missing student records.

The project uses Object-Oriented Programming concepts to organize the application into different classes and packages.

## Objectives

- Manage student details and course information.
- Assign and validate student marks.
- Calculate grades and GPA based on course credits.
- Display student results and pass/fail status.
- Generate a merit list based on GPA.
- Demonstrate Java OOP concepts and exception handling.

## OOP Concepts Used

| Concept | Implementation |
|---|---|
| Abstraction | Person.java |
| Inheritance | Student.java extends Person |
| Encapsulation | Private fields in Student, Course and Grade |
| Polymorphism | Overridden displayDetails() method |
| Packages | model, service, exception, util and main |
| Custom Exceptions | InvalidMarksException.java and StudentNotFoundException.java |
| Collections | ArrayList and List |
| Sorting | Comparator in MeritService.java |

## Project Structure

- model: Contains Student, Person, Course and Grade classes.
- service: Contains application operations.
- exception: Contains custom exceptions.
- util: Contains GPA calculation.
- main: Contains the main application.

## GPA Calculation

GPA is calculated using:

GPA = Sum of (Grade Point × Course Credits) / Total Course Credits.

The grading scale used in this project is illustrative.

## Technologies Used

- Java
- Object-Oriented Programming
- Java Collections Framework
- Git and GitHub
- VS Code

## Compilation and Execution

Open the terminal in the project root directory.

Compile:

```bash
javac -d out src/model/*.java src/exception/*.java src/util/*.java src/service/*.java src/main/*.java
```

Run:

```bash
java -cp out main.Main
```

## Sample Features

1. Add Student
2. Add Course
3. View Students
4. View Courses
5. Assign Marks
6. View Student Result
7. Display Merit List

## Limitations

- Data is stored in memory and is not permanently saved.
- GPA grading rules are illustrative.
- The application uses a console-based interface.

## Future Enhancement

The application can be extended with database connectivity, semester-wise results and a graphical user interface.

## Conclusion

This project helped us understand how Java OOP concepts can be used to develop a modular application. It also provided practical experience with packages, inheritance, polymorphism, collections and exception handling.