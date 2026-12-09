import java.util.Scanner;

class InvalidPatientAgeException extends Exception {
    InvalidPatientAgeException(String message) {
        super(message);
    }
}

public class Question12 {
    static void validateAge(int age) throws InvalidPatientAgeException {
        if (age < 0 || age > 120) {
            throw new InvalidPatientAgeException("Patient age must be between 0 and 120.");
        }
        System.out.println("Patient age is valid.");
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try {
            System.out.print("Enter patient name: ");
            String name = input.nextLine();
            System.out.print("Enter patient age: ");
            int age = Integer.parseInt(input.nextLine());
            validateAge(age);
            System.out.println("Patient registered: " + name);
        } catch (NumberFormatException e) {
            System.out.println("Error: Age must be a numeric value.");
        } catch (InvalidPatientAgeException e) {
            System.out.println("Registration error: " + e.getMessage());
        }
        input.close();
    }
}
