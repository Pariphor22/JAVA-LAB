// Q7. Generic Method
public class Q07_GenericMethod {
    public static <T> void display(T value) {
        System.out.println("Value: " + value);
    }

    public static void main(String[] args) {
        display(25);
        display(45.75);
        display("Java Generics");
        display('A');
    }
}
