# COS 202 – Java Programming Fundamentals
## Laboratory 8: Array Algorithms and Matrices

**Student:** BITRUS ISAAC JOHN  
**Matric Number:** CIS/CSS/24/007  
**Department:** CYBER SECURITY SCIENCE  
**Date:** 27 November 2026

### Aim
To practise working with one-dimensional and two-dimensional arrays, perform common array operations, searching and sorting algorithms, analyse data, and solve matrix problems.

### Tasks completed
1. **8.1 Array Basics** – Read ten integers and calculate the sum, average, maximum, minimum, and number of values above average.
2. **8.2 Reverse and Copy** – Display an array in reverse order and create a reversed copy while preserving the original.
3. **8.3 Linear Search** – Implement `indexOf` and test successful and unsuccessful searches.
4. **8.4 Sorting** – Implement bubble sort and selection sort and compare results with `Arrays.sort` on sorted, reversed, and random data.
5. **8.5 Binary Search** – Search a sorted array and count comparisons.
6. **8.6 Dice Frequency** – Generate 60 dice throws and count the frequency of each face.
7. **8.7 Matrix** – Read and display a 3×3 matrix; calculate row sums, column sums, and the main diagonal sum.
8. **8.8 Student Course Marks** – Use a 2D array for five students and four courses; calculate student totals and averages and course averages.

### Source files
- `ArrayBasics.java`
- `ReverseAndCopy.java`
- `LinearSearch.java`
- `Sorting.java`
- `BinarySearch.java`
- `DiceFrequency.java`
- `Matrix.java`
- `StudentCourseMarks.java`

### Compile and run
Open PowerShell in the `src` directory. Compile and run an individual program, for example:

```powershell
javac Matrix.java
java Matrix
```

Repeat with the required `.java` filename for each program.

### Verification notes
- All eight practical tasks were completed and compiled/executed.
- Array basics used the values 1 through 10: sum 55, average 5.50, maximum 10, minimum 1, and five values above average.
- Linear search found 48 at index 3 (position 4) and did not find 100.
- Bubble sort, selection sort, and `Arrays.sort` produced correctly sorted results for the three test arrays.
- Binary search found 56 at index 5 in two comparisons and did not find 100 in four comparisons.
- The dice-frequency run totalled 60 throws; frequencies vary on each run.
- Matrix input used: `123 456 789`, `101 111 123`, `332 444 555`. Row sums: 1368, 335, 1331. Column sums: 556, 1011, 1467. Main diagonal sum: 789.
- Student totals: 330, 270, 350, 250, 330. Student averages: 82.50, 67.50, 87.50, 62.50, 82.50. Course averages: 73.00, 74.00, 79.00, 80.00.

### Discussion
The accompanying `Lab-08-Report.docx` contains the four discussion questions and their answers, detailed task evidence, and the conclusion.
