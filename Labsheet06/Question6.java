import java.util.Scanner;

public class Question6 {
    static void validateMarks(int marks) {
        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException("Marks must be between 0 and 100.");
        }
        System.out.println("Valid marks: " + marks);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try {
            System.out.print("Enter student marks: ");
            int marks = input.nextInt();
            validateMarks(marks);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        input.close();
    }
}
