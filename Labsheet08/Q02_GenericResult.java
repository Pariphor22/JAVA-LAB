// Q2. Generic Result
class Result<T> {
    private T marks;

    Result(T marks) {
        this.marks = marks;
    }

    void display() {
        System.out.println("Marks: " + marks);
    }
}

public class Q02_GenericResult {
    public static void main(String[] args) {
        Result<Integer> integerResult = new Result<>(85);
        Result<Double> doubleResult = new Result<>(92.5);

        integerResult.display();
        doubleResult.display();
    }
}
