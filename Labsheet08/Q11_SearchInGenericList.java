// Q11. Search in Generic List
import java.util.ArrayList;
import java.util.Scanner;

public class Q11_SearchInGenericList {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();

        for (int i = 1; i <= 10; i++) {
            numbers.add(i * 10);
        }

        Scanner scanner = new Scanner(System.in);
        System.out.println("Numbers: " + numbers);
        System.out.print("Enter a number to search: ");
        int searchNumber = scanner.nextInt();

        if (numbers.contains(searchNumber)) {
            System.out.println(searchNumber + " exists in the list.");
        } else {
            System.out.println(searchNumber + " does not exist in the list.");
        }

        scanner.close();
    }
}
