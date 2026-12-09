import java.util.Scanner;

class InvalidExamMarksException extends Exception {
    InvalidExamMarksException(String message) {
        super(message);
    }
}

public class Question14 {
    static void evaluateMarks(int marks) throws InvalidExamMarksException {
        if (marks < 0 || marks > 100) {
            throw new InvalidExamMarksException("Marks must be between 0 and 100.");
        }

        if (marks >= 40) {
            System.out.println("PASS");
        } else {
            System.out.println("FAIL");
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try {
            System.out.print("Enter student's marks: ");
            int marks = Integer.parseInt(input.nextLine());
            evaluateMarks(marks);
        } catch (NumberFormatException e) {
            System.out.println("Error: Enter marks as a number.");
        } catch (InvalidExamMarksException e) {
            System.out.println("Evaluation error: " + e.getMessage());
        } finally {
            System.out.println("Exam evaluation completed.");
        }
        input.close();
    }
}
