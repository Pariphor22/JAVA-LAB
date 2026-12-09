class Person {
    String name;
    void displayName() { System.out.println("Name: " + name); }
}

class Employee extends Person {
    int employeeId;
    void displayEmployee() {
        displayName();
        System.out.println("Employee ID: " + employeeId);
    }
}

class Manager extends Employee {
    String department;
    void displayManager() {
        displayEmployee();
        System.out.println("Department: " + department);
    }
}

public class Question8 {
    public static void main(String[] args) {
        Manager manager = new Manager();
        manager.name = "Meera";
        manager.employeeId = 202;
        manager.department = "Finance";
        manager.displayManager();
    }
}
