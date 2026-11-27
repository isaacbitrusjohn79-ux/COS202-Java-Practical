# COS 202 --- Laboratory 5: Loop Patterns and Algorithms

**Student:** BITRUS ISAAC JOHN\
**Matric Number:** CIS/CSS/24/007\
**Department:** CYBER SECURITY SCIENCE\
**Date:** 27 November 2026

## Aim

To practise Java loops and apply them to counting, accumulation,
mathematical calculations, patterns, prime numbers, guessing games and
number sequences.

## Requirements

-   JDK 17 or later (tested with Eclipse Temurin JDK 21.0.13.1)
-   Terminal / PowerShell
-   VS Code or another Java IDE

## Programs

  ----------------------------------------------------------------------------
  Task                    File                         Description
  ----------------------- ---------------------------- -----------------------
  5.1                     `Counting.java`              Counts 1--20 and even
                                                       numbers 20 down to 2

  5.2                     `SumAndAverage.java`         Reads marks until -1
                                                       and calculates summary
                                                       statistics

  5.3                     `FactorialAndPowers.java`    Calculates factorial
                                                       and 2 to the power n
                                                       with a loop

  5.4                     `MultiplicationTable.java`   Prints a multiplication
                                                       table from 1 to 12

  5.5                     `Patterns.java`              Prints right triangle,
                                                       inverted triangle and
                                                       number pyramid

  5.6                     `PrimeNumbers.java`          Prints primes between 1
                                                       and 100

  5.7                     `GuessingGame.java`          Number guessing game
                                                       with hints and attempt
                                                       count

  5.8                     `Fibonacci.java`             Prints first 20
                                                       Fibonacci numbers

  5.8                     `ArmstrongNumbers.java`      Lists three-digit
                                                       Armstrong numbers
  ----------------------------------------------------------------------------

## Compile and run

Open PowerShell in the `src` folder. For each program, use its matching
filename. Example:

``` powershell
javac Counting.java
java Counting
```

Repeat with the required filename, e.g. `javac PrimeNumbers.java`
followed by `java PrimeNumbers`.

## Verified results

-   Counting: printed 1--20 and even numbers 20 down to 2.
-   Sum and Average: processed 8 entered marks; sum 15,609,693; average
    1,951,211.63; highest 7,777,666; lowest 23.
-   Factorial and Powers: input 5 produced 120 and 32.
-   Multiplication Table: input 5 produced the table through 5 × 12 =
    60.
-   Patterns: all three required patterns printed correctly.
-   Prime Numbers: printed 25 primes from 2 through 97.
-   Guessing Game: guessed 31 correctly in 24 attempts.
-   Fibonacci: printed 20 values, ending at 4181.
-   Armstrong Numbers: printed 153, 370, 371 and 407.

## Notes

A test input of 543 in the factorial/power program exceeded the range of
Java `long`, demonstrating integer overflow. The successful verification
input was 5. The guessing-game program follows the basic task and does
not reject guesses outside 1--100.

## Folder structure

``` text
Lab-05-CIS-CSS-24-007/
├── README.md
├── Lab-05-Report.docx
└── src/
    ├── Counting.java
    ├── SumAndAverage.java
    ├── FactorialAndPowers.java
    ├── MultiplicationTable.java
    ├── Patterns.java
    ├── PrimeNumbers.java
    ├── GuessingGame.java
    ├── Fibonacci.java
    └── ArmstrongNumbers.java
```
