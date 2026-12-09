// Q13. Generic Class with Three Parameters
class Student<T, U, V> {
    private T id;
    private U name;
    private V marks;

    Student(T id, U name, V marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    void display() {
        System.out.println("ID: " + id + ", Name: " + name + ", Marks: " + marks);
    }
}

public class Q13_ThreeTypeParameters {
    public static void main(String[] args) {
        Student<Integer, String, Double> s1 =
                new Student<>(1, "Aarav", 88.5);
        Student<Integer, String, Double> s2 =
                new Student<>(2, "Diya", 91.0);
        Student<Integer, String, Double> s3 =
                new Student<>(3, "Kabir", 79.5);

        s1.display();
        s2.display();
        s3.display();
    }
}
