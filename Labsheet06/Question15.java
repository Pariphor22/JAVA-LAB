import java.util.Scanner;

class InvalidQuantityException extends Exception {
    InvalidQuantityException(String message) {
        super(message);
    }
}

class InsufficientMedicineStockException extends Exception {
    InsufficientMedicineStockException(String message) {
        super(message);
    }
}

public class Question15 {
    static void processInventory(int available, int required)
            throws InvalidQuantityException, InsufficientMedicineStockException {
        if (available < 0 || required < 0) {
            throw new InvalidQuantityException("Quantities cannot be negative.");
        }
        if (required > available) {
            throw new InsufficientMedicineStockException(
                    "Required quantity is greater than available stock.");
        }
        System.out.println("Inventory transaction successful.");
        System.out.println("Remaining quantity: " + (available - required));
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try {
            System.out.print("Enter medicine name: ");
            String medicineName = input.nextLine();
            System.out.print("Enter available quantity: ");
            int available = Integer.parseInt(input.nextLine());
            System.out.print("Enter required quantity: ");
            int required = Integer.parseInt(input.nextLine());

            System.out.println("Medicine: " + medicineName);
            processInventory(available, required);
        } catch (NumberFormatException e) {
            System.out.println("Error: Enter quantities as valid integers.");
        } catch (InvalidQuantityException e) {
            System.out.println("Quantity error: " + e.getMessage());
        } catch (InsufficientMedicineStockException e) {
            System.out.println("Stock error: " + e.getMessage());
        } finally {
            System.out.println("Inventory transaction completed.");
        }
        input.close();
    }
}
