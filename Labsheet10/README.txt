JAVA LABSHEET 10 - FILE HANDLING

This folder contains 10 separate Java programs, one for each question.

REQUIREMENTS
- JDK 19 or higher
- VS Code, Eclipse, or IntelliJ IDEA

HOW TO RUN
1. Extract this ZIP file.
2. Open the Java_LabSheet_10 folder in your IDE.
3. Open the Java file for the question you want to run.
4. Compile and execute that file.

Command-line example:
    javac Q01_CreateAndWriteFile.java
    java Q01_CreateAndWriteFile

IMPORTANT NOTES
- Run Q1 before Q2 because Q2 reads student.txt created by Q1.
- Q3, Q5, Q6 and Q8 create example input files if those files do not
  already exist, so each program can be tested independently.
- Q4 appends to students.txt and does not erase existing content.
- Q9 asks for details of five students and saves them in student_records.txt.
- Q10 asks for one employee record, saves it in employees.txt, and then
  searches by Employee ID. Run it again to add more employee records.
- Q3 counts characters including spaces but excluding line-break characters.
- Q6 searches for a whole word, ignoring letter case and surrounding punctuation.
- Each program handles common file I/O errors using try/catch and
  try-with-resources to close files safely.
