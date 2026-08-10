# Student Grade Calculator

A complete Java Swing desktop application for calculating student grades.

## Features
- Modern, clean desktop interface
- Enter student name
- Enter any number of subjects
- Add and remove subjects dynamically
- Marks validation from 0 to 100
- Calculates total marks, average percentage, and grade
- Displays performance message
- Progress bar for average percentage
- Reset button
- No external libraries required

## Grade Scale
| Percentage | Grade |
|---|---|
| 90–100 | A+ |
| 80–89 | A |
| 70–79 | B |
| 60–69 | C |
| 50–59 | D |
| Below 50 | F |

## Requirements
- JDK 21 or later
- VS Code, IntelliJ IDEA, Eclipse, or any Java IDE

## Run in VS Code / Terminal

From the project folder:

```bash
javac -d out src/StudentGradeCalculator.java
java -cp out StudentGradeCalculator
```

## Run in VS Code
Open the `StudentGradeCalculator` folder, open `src/StudentGradeCalculator.java`, and click the Run button.

## Project Structure

```text
StudentGradeCalculator/
├── src/
│   └── StudentGradeCalculator.java
└── README.md
```
