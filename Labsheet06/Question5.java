import java.util.Scanner;

public class Question5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try {
            System.out.print("Enter numerator: ");
            int first = input.nextInt();
            System.out.print("Enter denominator: ");
            int second = input.nextInt();
            System.out.println("Result: " + (first / second));
        } catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero.");
        } finally {
            System.out.println("Program execution completed.");
        }
        input.close();
    }
}
