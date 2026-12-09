// Q9. Generic ArrayList
import java.util.ArrayList;

public class Q09_GenericArrayList {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);
        numbers.add(60);
        numbers.add(70);
        numbers.add(80);
        numbers.add(90);
        numbers.add(100);

        System.out.println("Numbers in the list:");
        for (int number : numbers) {
            System.out.println(number);
        }
    }
}
