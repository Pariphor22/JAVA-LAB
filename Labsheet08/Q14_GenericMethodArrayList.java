// Q14. Generic Method and ArrayList
import java.util.ArrayList;

public class Q14_GenericMethodArrayList {
    public static <T> void displayList(ArrayList<T> list) {
        for (T item : list) {
            System.out.println(item);
        }
    }

    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);

        ArrayList<String> names = new ArrayList<>();
        names.add("Aarav");
        names.add("Diya");
        names.add("Meera");

        System.out.println("Integer list:");
        displayList(numbers);

        System.out.println("String list:");
        displayList(names);
    }
}
