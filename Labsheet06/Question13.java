import java.util.Scanner;

class InvalidDosageException extends Exception {
    InvalidDosageException(String message) {
        super(message);
    }
}

public class Question13 {
    static void validateDosage(double dosage) throws InvalidDosageException {
        if (dosage < 1 || dosage > 1000) {
            throw new InvalidDosageException("Dosage must be between 1 mg and 1000 mg.");
        }
        System.out.println("Dosage is valid.");
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try {
            System.out.print("Enter patient name: ");
            String patientName = input.nextLine();
            System.out.print("Enter drug name: ");
            String drugName = input.nextLine();
            System.out.print("Enter dosage in mg: ");
            double dosage = Double.parseDouble(input.nextLine());

            validateDosage(dosage);
            System.out.println("Patient: " + patientName);
            System.out.println("Drug: " + drugName);
        } catch (NumberFormatException e) {
            System.out.println("Error: Dosage must be numeric.");
        } catch (InvalidDosageException e) {
            System.out.println("Validation error: " + e.getMessage());
        } finally {
            System.out.println("Dosage validation completed.");
        }
        input.close();
    }
}
