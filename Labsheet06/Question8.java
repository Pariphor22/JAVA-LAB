import java.util.Scanner;

public class Question8 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] values = {5, 10, 15, 20, 25};

        try {
            System.out.print("Enter numerator: ");
            int numerator = input.nextInt();
            System.out.print("Enter denominator: ");
            int denominator = input.nextInt();
            System.out.println("Division result: " + (numerator / denominator));

            try {
                System.out.print("Enter array index (0-4): ");
                int index = input.nextInt();
                System.out.println("Array element: " + values[index]);
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Inner error: Invalid array index.");
            }
        } catch (ArithmeticException e) {
            System.out.println("Outer error: Cannot divide by zero.");
        }
        input.close();
    }
}
