// Q12. Generic Container
class Container<T> {
    private T item;

    void add(T item) {
        this.item = item;
    }

    T get() {
        return item;
    }
}

public class Q12_GenericContainer {
    public static void main(String[] args) {
        Container<Integer> intContainer = new Container<>();
        intContainer.add(50);
        System.out.println("Integer: " + intContainer.get());

        Container<String> stringContainer = new Container<>();
        stringContainer.add("Hello");
        System.out.println("String: " + stringContainer.get());

        Container<Double> doubleContainer = new Container<>();
        doubleContainer.add(75.5);
        System.out.println("Double: " + doubleContainer.get());
    }
}
