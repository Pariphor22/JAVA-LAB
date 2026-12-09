class Person {
    String name;
    int age;

    void displayPerson() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Student extends Person {
    int rollNo;
    String course;

    void displayStudent() {
        displayPerson();
        System.out.println("Roll No: " + rollNo);
        System.out.println("Course: " + course);
    }
}

public class Question5 {
    public static void main(String[] args) {
        Student student = new Student();
        student.name = "Riya";
        student.age = 19;
        student.rollNo = 12;
        student.course = "BCA";
        student.displayStudent();
    }
}
