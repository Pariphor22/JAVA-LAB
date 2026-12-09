# Java Programming Lab — Lab Sheet 7 (Multithreading)

This folder contains 15 separate Java programs, one file for each question.

## Files
- `Question1.java` through `Question15.java`
- Each question has its own public class and `main()` method.
- Every file is standalone and can be run separately.

## Run in IntelliJ IDEA
1. Open IntelliJ IDEA and your Java project.
2. Copy all 15 `.java` files into the project's `src` folder.
3. Open the question file you want to execute.
4. Click the green Run icon beside `main()`.

## Run from Terminal
Open Terminal in this folder and run one question at a time:

```bash
javac Question1.java
java Question1
```

Replace `Question1` with the class name you want to run.

## Important notes
- Q4 and Q9 can produce a different interleaving of output on different runs. Thread priorities do not guarantee execution order.
- Q10 intentionally uses an unsynchronized shared balance and may show an incorrect result because of a race condition.
- Q11 and Q12 synchronize access and should produce the expected final balance of 8000.
- Q14 intentionally creates a deadlock and may not terminate. Stop it manually in IntelliJ when you have observed the deadlock.
- Q15 assumes the missing end of the supplied question means both threads should acquire the locks in the same fixed order. Consistent lock ordering prevents deadlock.
- Use the name "Pari" in Q1 and Q2 if that is the name you want printed; change it in the source if needed.
