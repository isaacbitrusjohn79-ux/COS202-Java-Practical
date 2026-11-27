# COS 202 – Laboratory 6: Classes and Objects

**Student:** BITRUS ISAAC JOHN  
**Matric Number:** CIS/CSS/24/007  
**Department:** CYBER SECURITY SCIENCE  
**Date:** 27 November 2026

## Aim
To practise Java classes and objects, constructors, encapsulation, validation, static members, arrays of objects and simple object collaboration.

## Tasks
1. **6.1 Rectangle** – private dimensions, constructor, getters, area and perimeter.
2. **6.2 Student** – Student class with `toString()` and five objects.
3. **6.3 Validation** – setters reject invalid student details and scores.
4. **6.4 BankAccount** – deposit, withdrawal and overdraft prevention.
5. **6.5 Counting Objects** – static counter tracks Student objects created.
6. **6.6 Class List** – array of ten students; highest score and class average.
7. **6.7 Library Management** – Book objects and library borrow/return operations.

## Compile and run
Open PowerShell in this `src` directory. Compile the relevant files before running the class:

```powershell
javac Rectangle.java
java Rectangle

javac Student.java StudentTest.java
java StudentTest

javac Student.java ValidationTest.java
java ValidationTest

javac BankAccount.java
java BankAccount

javac Student.java StudentCounter.java
java StudentCounter

javac Student.java ClassList.java
java ClassList

javac Library.java
java Library
```

## Source files
- `Rectangle.java`
- `Student.java`
- `StudentTest.java`
- `ValidationTest.java`
- `BankAccount.java`
- `StudentCounter.java`
- `ClassList.java`
- `Library.java`

## Notes
- `Student.java` is shared by Tasks 6.2, 6.3, 6.5 and 6.6.
- `Library.java` currently contains the supporting `Book` class and the `Library` class.
- Task 6.5 initially had a missing `getStudentCount()` method; it was added and the program then compiled and ran successfully.
- Task 6.6 uses the `getScore()` accessor in `Student`.

See `Lab-06-Report.docx` for the aim, task descriptions, observed test results, errors and fixes, discussion answers and conclusion.
