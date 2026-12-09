// Q4. Generic Pair
class Pair<T, U> {
    private T first;
    private U second;

    Pair(T first, U second) {
        this.first = first;
        this.second = second;
    }

    void display() {
        System.out.println("Employee ID: " + first);
        System.out.println("Employee Name: " + second);
    }
}

public class Q04_GenericPair {
    public static void main(String[] args) {
        Pair<Integer, String> employee = new Pair<>(501, "Aarav");
        employee.display();
    }
}
