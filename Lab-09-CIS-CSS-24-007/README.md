# COS 202 – Laboratory 9: Text Processing

**Student:** BITRUS ISAAC JOHN  
**Matric Number:** CIS/CSS/24/007  
**Department:** CYBER SECURITY SCIENCE  
**Date:** 27 November 2026

## Aim
To practise Java text processing using strings, character methods, StringBuilder, arrays and user input.

## Tasks completed
1. **9.1 String Basics** – length, first/last characters, uppercase and lowercase.
2. **9.2 String Comparison** – `equals()`, `equalsIgnoreCase()` and `compareToIgnoreCase()`.
3. **9.3 Character Counts** – vowels, consonants, digits and spaces.
4. **9.4 Palindrome Checker** – ignores case, spaces and punctuation.
5. **9.5 Word Processing** – word count, longest word and one word per line.
6. **9.6 Email Validation** – checks one `@`, a dot after it and no spaces.
7. **9.7 Caesar Cipher** – encrypts and decrypts using a chosen shift.
8. **9.8 Letter Frequency** – counts the 26 letters using `int[26]`.

## Source files
```text
src/
├── StringBasics.java
├── StringComparison.java
├── CharacterCounts.java
├── PalindromeChecker.java
├── WordProcessing.java
├── EmailCheck.java
├── CaesarCipher.java
└── LetterFrequency.java
```

## Compile and run
Open PowerShell in the `src` folder. Compile and run each program separately:

```powershell
javac StringBasics.java
java StringBasics

javac StringComparison.java
java StringComparison

javac CharacterCounts.java
java CharacterCounts

javac PalindromeChecker.java
java PalindromeChecker

javac WordProcessing.java
java WordProcessing

javac EmailCheck.java
java EmailCheck

javac CaesarCipher.java
java CaesarCipher

javac LetterFrequency.java
java LetterFrequency
```

## Testing notes
- String basics tested with `timothy is a baller`.
- String comparison tested with `baller` / `football`, and `john` / `john`.
- Character counts tested with `my mom`.
- Palindrome checker tested with `my baby` and `A man, a plan, a canal: Panama`.
- Word processing tested with `Java programming is interesting and useful`.
- Email checker tested with a valid email, two `@` symbols, and an address containing a space.
- Caesar cipher tested with `Hello World`, shift `3`.
- Letter frequency tested with `Java programming is fun!`.

## Discussion questions
The answers to all four Section 9.10 lecture discussion questions are included in `Lab-09-Report.docx`.

## Error and correction
The Word Processing source file initially had a filename/class-name mismatch (`WordAnalysis.java` containing public class `WordProcessing`). It was renamed to `WordProcessing.java`, after which compilation and execution succeeded.
