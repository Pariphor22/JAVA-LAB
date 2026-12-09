class Employee {
    String employeeName;
    int employeeId;

    void displayEmployee() {
        System.out.println("Name: " + employeeName);
        System.out.println("Employee ID: " + employeeId);
    }
}

class Developer extends Employee {
    String programmingLanguage;
    void writeCode() {
        displayEmployee();
        System.out.println("Programming Language: " + programmingLanguage);
        System.out.println("Developer is writing code.");
    }
}

class Manager extends Employee {
    String department;
    void conductMeeting() {
        displayEmployee();
        System.out.println("Department: " + department);
        System.out.println("Manager is conducting a meeting.");
    }
}

public class Question12 {
    public static void main(String[] args) {
        Developer developer = new Developer();
        developer.employeeName = "Dev";
        developer.employeeId = 301;
        developer.programmingLanguage = "Java";

        Manager manager = new Manager();
        manager.employeeName = "Neha";
        manager.employeeId = 302;
        manager.department = "Development";

        developer.writeCode();
        System.out.println();
        manager.conductMeeting();
    }
}
