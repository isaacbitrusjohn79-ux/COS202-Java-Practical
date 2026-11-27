# COS 202 — Laboratory 3: Interactive Programs and Files

**Name:** BITRUS ISAAC JOHN  
**Matriculation Number:** CIS/CSS/24/007  
**Department:** CYBER SECURITY SCIENCE  
**Date:** 27 November 2026

## Aim
Practise keyboard input, formatted output, reading and writing text files, and handling file-related errors in Java.

## Folder structure

```text
Lab-03-CIS-CSS-24-007/
├── README.md
├── Lab-03-Report.docx
└── src/
    ├── Greeting.java
    ├── Average.java
    ├── NewlineTrap.java
    ├── BillFormatter.java
    ├── FileTotals.java
    ├── ReportFile.java
    ├── scores.txt
    └── names.txt
```

## Compile and run

Open PowerShell in the `src` folder.

```powershell
javac Greeting.java
java Greeting

javac Average.java
java Average

javac NewlineTrap.java
java NewlineTrap

javac BillFormatter.java
java BillFormatter

javac FileTotals.java
java FileTotals

javac ReportFile.java
java ReportFile
```

## Supporting text files

### scores.txt
The file contains ten integer scores, one per line:

```text
45
67
89
56
78
92
34
81
73
65
```

### names.txt
The report program creates this file after collecting five names. The user's completed test produced:

```text
1. bitrus
2. john
3. isaac
4. mark
5. luke
```

## Task completion

- [x] 3.1 Greeting
- [x] 3.2 Average
- [x] 3.3 Newline trap and correction
- [x] 3.4 Bill formatter
- [x] 3.5 File totals
- [x] 3.6 Report file
- [x] 3.7 Robust handling of a missing file

**Note:** Keep `scores.txt` and `names.txt` in the `src` folder when running the file programs from that folder. All nine laboratories will be pushed to GitHub together after completion; do not push this lab separately.
