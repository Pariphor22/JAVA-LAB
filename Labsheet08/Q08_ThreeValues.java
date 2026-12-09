// Q8. Generic Method for Three Values
public class Q08_ThreeValues {
    public static <T> void displayThree(T a, T b, T c) {
        System.out.println(a + ", " + b + ", " + c);
    }

    public static void main(String[] args) {
        System.out.println("Integer values:");
        displayThree(10, 20, 30);

        System.out.println("String values:");
        displayThree("Red", "Green", "Blue");

        System.out.println("Double values:");
        displayThree(1.5, 2.5, 3.5);
    }
}
