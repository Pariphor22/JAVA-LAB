// Q3. Generic Student
class Student<T> {
    private T studentId;

    Student(T studentId) {
        this.studentId = studentId;
    }

    void display() {
        System.out.println("Student ID: " + studentId);
    }
}

public class Q03_GenericStudent {
    public static void main(String[] args) {
        Student<Integer> student = new Student<>(101);
        student.display();
    }
}
