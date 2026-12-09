// Q15. Mini Generic Student Management Program
import java.util.ArrayList;
import java.util.Scanner;

class Student<T, U, V> {
    private T studentId;
    private U studentName;
    private V marks;

    Student(T studentId, U studentName, V marks) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.marks = marks;
    }

    T getStudentId() {
        return studentId;
    }

    void display() {
        System.out.println("ID: " + studentId
                + ", Name: " + studentName
                + ", Marks: " + marks);
    }
}

public class Q15_StudentManagement {
    public static void main(String[] args) {
        ArrayList<Student<Integer, String, Double>> students =
                new ArrayList<>();

        students.add(new Student<>(101, "Aarav", 88.5));
        students.add(new Student<>(102, "Diya", 92.0));
        students.add(new Student<>(103, "Kabir", 79.5));
        students.add(new Student<>(104, "Meera", 85.0));
        students.add(new Student<>(105, "Rohan", 90.5));

        System.out.println("All students:");
        for (Student<Integer, String, Double> student : students) {
            student.display();
        }

        Scanner scanner = new Scanner(System.in);
        System.out.print("\\nEnter student ID to search: ");
        Integer searchId = scanner.nextInt();

        boolean found = false;
        for (Student<Integer, String, Double> student : students) {
            if (student.getStudentId().equals(searchId)) {
                System.out.println("Student found:");
                student.display();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student ID not found.");
        }

        System.out.println("Total students: " + students.size());
        System.out.println("Does the list contain the first student? "
                + students.contains(students.get(0)));

        // Type safety: this list accepts only Student<Integer, String, Double>.
        // For example, a String cannot be used as the student ID here.
        // students.add(new Student<>("ABC", "Wrong Type", 70.0)); // Compile-time error

        scanner.close();
    }
}
