# COS 202 – Laboratory 4: Decision-Making Programs

**Student:** BITRUS ISAAC JOHN  
**Matriculation Number:** CIS/CSS/24/007  
**Department:** CYBER SECURITY SCIENCE  
**Date:** 27 November 2026

## Aim
To practise decision-making in Java using `if`, `if-else`, `else-if` ladders, `switch`, logical operators and input validation.

## Tasks and source files

| Task | Description | Java file |
|---|---|---|
| 4.1 | Pass or fail using pass mark 40 | `PassOrFail.java` |
| 4.2 | Grade calculator and score validation | `GradeCalculator.java` |
| 4.3 | Largest of three integers without `Math.max()` | `LargestOfThree.java` |
| 4.4 | Calculator using `switch` | `SimpleCalculator.java` |
| 4.5 | Triangle validity and classification | `Triangle.java` |
| 4.6 | Login using `String.equals()` | `Login.java` |
| 4.7 | Days in a month with leap-year handling | `DaysInMonth.java` |

## Compile and run

Open PowerShell in this `src` directory. Compile and run each program separately:

```powershell
javac PassOrFail.java
java PassOrFail

javac GradeCalculator.java
java GradeCalculator

javac LargestOfThree.java
java LargestOfThree

javac SimpleCalculator.java
java SimpleCalculator

javac Triangle.java
java Triangle

javac Login.java
java Login

javac DaysInMonth.java
java DaysInMonth
```

## Test evidence recorded

- Pass/fail program was run with scores 50 and 35; the supplied terminal capture showed both inputs but not the printed result lines.
- Grade calculator: 40 → E; 45 → D; 39 → F; 70 → A; 105 → Invalid score. Runs with 60 and 50 were also made, but their output lines were not included in the supplied capture.
- Largest of three: 1, 2, 3 → 3.
- Calculator: 34 × 45 → 1530.0.
- Triangle: 1, 5, 5 → Isosceles; 6, 6, 7 → Isosceles.
- Login: admin/1234 → Access denied; admin/12345 → Access granted.
- Days in month: February 2024 → 29; March 2025 → 31; April 1199 → 30; month 13 in 2026 → Invalid year or month.

Some implemented branches were not included in the terminal evidence supplied: calculator division by zero and unknown operator; triangle equilateral, scalene and invalid triangle cases. Run these additional tests if the lecturer requires evidence for every branch.

## Discussion questions

1. **Why is order important in an else-if ladder?** Java checks conditions from top to bottom and executes the first true condition. If `score >= 40` is checked before `score >= 70`, a score of 80 would be assigned the lower grade E rather than A.

2. **When is switch clearer, and when is it unsuitable?** It is clearer when one value selects among fixed choices, such as operators or month numbers. It is unsuitable for ranges and complex logical conditions.

3. **What does short-circuit evaluation protect against?** With `&&`, Java evaluates the second condition only when the first is true. For example, `number != 0 && 100 / number > 5` avoids division by zero.

4. **Why does `"abc" == new String("abc")` give false?** `==` compares object references rather than text. Use `.equals()` to compare String contents.

## Folder structure

```text
Lab-04-CIS-CSS-24-007/
├── README.md
├── Lab-04-Report.docx
└── src/
    ├── PassOrFail.java
    ├── GradeCalculator.java
    ├── LargestOfThree.java
    ├── SimpleCalculator.java
    ├── Triangle.java
    ├── Login.java
    └── DaysInMonth.java
```

## Conclusion
This lab provided practice with Java selection statements, logical operators and input validation. The programs apply decision-making to grading, calculations, login checks, triangle classification and calendar calculations.
