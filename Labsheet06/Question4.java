import java.util.Scanner;

public class Question4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] numbers = {10, 20, 30, 40, 50};

        try {
            System.out.print("Enter first number: ");
            int first = Integer.parseInt(input.nextLine());
            System.out.print("Enter second number: ");
            int second = Integer.parseInt(input.nextLine());
            System.out.println("Division result: " + (first / second));

            System.out.print("Enter array index (0-4): ");
            int index = Integer.parseInt(input.nextLine());
            System.out.println("Array element: " + numbers[index]);
        } catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero.");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Invalid array index.");
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter valid integers.");
        }
        input.close();
    }
}
