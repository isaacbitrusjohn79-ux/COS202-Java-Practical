# COS 202 — Laboratory 1: Environment and First Programs

**Student:** BITRUS ISAAC JOHN  
**Matriculation Number:** CIS/CSS/24/007  
**Department:** Cyber Security Science  
**JDK:** Eclipse Temurin 21.0.13.1  
**IDE:** Visual Studio Code  
**Date:** 27 November 2026

## Aim

To install and configure the Java development environment, compile and execute Java programs, understand basic Java syntax, identify common programming errors, and practise displaying formatted output.

## Laboratory Tasks

| Task | Description | Source file | Status |
|---|---|---|---|
| 1.1 | Set up the JDK and IDE; verify `java` and `javac` | — | Completed |
| 1.2 | Hello program | `src/Hello.java` | Completed |
| 1.3 | Personal card | `src/PersonalCard.java` | Completed |
| 1.4 | Error hunt: four deliberate syntax errors | `src/ErrorHunt.java` | Completed |
| 1.5 | Shape printer using `println` statements only | `src/ShapePrinter.java` | Completed |
| 1.6 | Seven-day timetable using `\t` and `\n` | `src/WeeklyTimetable.java` | Completed |

## Project Structure

```text
Lab-01-CIS-CSS-24-007/
├── README.md
├── Lab-01-Report.docx
└── src/
    ├── Hello.java
    ├── PersonalCard.java
    ├── ErrorHunt.java
    ├── ShapePrinter.java
    └── WeeklyTimetable.java
```

## Requirements

- Java Development Kit (JDK) 17 or later
- Visual Studio Code or another Java IDE
- A terminal or command prompt

The programs in this laboratory were compiled and run using Eclipse Temurin JDK 21.0.13.1.

Verify Java installation:

```powershell
java -version
javac -version
```

## Compile and Run the Programs

Open a terminal in the `src` directory:

```powershell
cd src
```

Compile and run each program separately:

```powershell
javac Hello.java
java Hello
```

```powershell
javac PersonalCard.java
java PersonalCard
```

```powershell
javac ErrorHunt.java
java ErrorHunt
```

```powershell
javac ShapePrinter.java
java ShapePrinter
```

```powershell
javac WeeklyTimetable.java
java WeeklyTimetable
```

Run one program at a time so that its output can be checked independently.

## Key Concepts Practised

- Java class structure and the `main` method
- Compiling source code with `javac`
- Running compiled Java classes with `java`
- Displaying output with `System.out.println()`
- Java case sensitivity
- Semicolons, braces and quotation marks
- Recognising syntax errors from compiler messages
- Using `\t` for horizontal tab spacing
- Using `\n` for a new line

## Error Hunt Findings

The following errors were deliberately introduced one at a time, compiled, recorded and then corrected:

| Error introduced | Compiler message observed |
|---|---|
| Missing semicolon | `';' expected` |
| `System` written as `system` | `package system does not exist` |
| Missing class closing brace | `reached end of file while parsing` |
| Unclosed string | `unclosed string literal` |

The final `ErrorHunt.java` file was restored to a correct version and compiled and executed successfully.

## Evidence and Report

The successful terminal outputs and the compiler messages observed during the error-hunt exercise were used as the practical evidence for this laboratory.

The detailed laboratory report is provided in `Lab-01-Report.docx`. It contains the task objectives, source code, observed outputs, error messages, corrections, summary and conclusion.

## Completion

All six tasks in Laboratory 1 were completed and the five Java source files were compiled and executed successfully.

---

**COS 202 — Java Programming Fundamentals**  
**Laboratory 1: Environment and First Programs**
