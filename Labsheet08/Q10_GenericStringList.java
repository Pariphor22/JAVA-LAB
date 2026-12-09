// Q10. Generic String List
import java.util.ArrayList;

public class Q10_GenericStringList {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();

        students.add("Aarav");
        students.add("Diya");
        students.add("Kabir");
        students.add("Meera");
        students.add("Rohan");

        System.out.println("Original list: " + students);
        System.out.println("Name at index 1: " + students.get(1));

        students.set(1, "Anaya");
        System.out.println("After set(): " + students);

        students.remove("Kabir");
        System.out.println("After remove(): " + students);

        System.out.println("List size: " + students.size());
    }
}
