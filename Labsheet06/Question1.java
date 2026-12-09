import java.util.Scanner;

public class Question1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try {
            System.out.print("Enter first integer: ");
            int first = input.nextInt();
            System.out.print("Enter second integer: ");
            int second = input.nextInt();
            System.out.println("Result: " + (first / second));
        } catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero.");
        }
        input.close();
    }
}
