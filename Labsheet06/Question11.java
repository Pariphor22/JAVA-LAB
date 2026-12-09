import java.util.Scanner;

class InsufficientBalanceException extends Exception {
    InsufficientBalanceException(String message) {
        super(message);
    }
}

public class Question11 {
    static void withdraw(double balance, double amount)
            throws InsufficientBalanceException {
        if (amount < 0) {
            throw new IllegalArgumentException("Withdrawal cannot be negative.");
        }
        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient account balance.");
        }
        System.out.println("Withdrawal successful.");
        System.out.println("Remaining balance: " + (balance - amount));
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try {
            System.out.print("Enter account balance: ");
            double balance = Double.parseDouble(input.nextLine());
            System.out.print("Enter withdrawal amount: ");
            double amount = Double.parseDouble(input.nextLine());
            withdraw(balance, amount);
        } catch (NumberFormatException e) {
            System.out.println("Error: Enter valid numeric values.");
        } catch (InsufficientBalanceException e) {
            System.out.println("Transaction error: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Transaction error: " + e.getMessage());
        } finally {
            System.out.println("Bank transaction completed.");
        }
        input.close();
    }
}
