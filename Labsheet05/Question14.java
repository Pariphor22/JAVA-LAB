class Employee {
    double calculateSalary() {
        return 30000;
    }
}

class Manager extends Employee {
    @Override
    double calculateSalary() {
        return 50000 + 10000; // Basic salary + allowance
    }
}

public class Question14 {
    public static void main(String[] args) {
        Employee employee = new Employee();
        Manager manager = new Manager();

        System.out.println("Employee salary: " + employee.calculateSalary());
        System.out.println("Manager salary: " + manager.calculateSalary());
    }
}
