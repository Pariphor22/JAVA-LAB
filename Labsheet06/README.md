# Java Programming Lab — Lab Sheet 6 (Exception Handling)

This folder contains 15 separate Java programs, one file for each question.

## Files
- `Question1.java` through `Question15.java`
- Each file contains its own public class with a `main()` method.
- Custom exception classes are included in the relevant question files, so each program can be run independently.

## Run in IntelliJ IDEA
1. Open IntelliJ IDEA.
2. Open your Java project.
3. Copy all 15 `.java` files into the project's `src` folder.
4. Open the question you want to execute.
5. Click the green Run icon beside `main()`.

## Run from Terminal
Open Terminal in this folder and run one question at a time:

```bash
javac Question1.java
java Question1
```

Replace `Question1` with the required class name, for example `Question15`.

## Note
Q3 uses an intentionally invalid sample string (`123abc`) to demonstrate `NumberFormatException`.
Q9 intentionally triggers an arithmetic exception so that propagation can be demonstrated and handled in `main()`.
