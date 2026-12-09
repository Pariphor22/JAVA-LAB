class Person {
    String name;
    void displayName() { System.out.println("Name: " + name); }
}

class Student extends Person {
    String course;
    void study() {
        displayName();
        System.out.println("Course: " + course);
        System.out.println("Student is studying.");
    }
}

class Teacher extends Person {
    String subject;
    void teach() {
        displayName();
        System.out.println("Subject: " + subject);
        System.out.println("Teacher is teaching.");
    }
}

public class Question11 {
    public static void main(String[] args) {
        Student student = new Student();
        student.name = "Aanya";
        student.course = "BCA";

        Teacher teacher = new Teacher();
        teacher.name = "Mr. Sharma";
        teacher.subject = "Java";

        student.study();
        System.out.println();
        teacher.teach();
    }
}
