class Employee {
    private String name;
    private double salary;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getSalary() { return salary; }
    public void setSalary(double salary) {
        if (salary >= 0) this.salary = salary;
        else System.out.println("Salary cannot be negative.");
    }
}

class Manager extends Employee {
    private String department;

    public void setDepartment(String department) { this.department = department; }

    public void displayManager() {
        System.out.println("Name: " + getName());
        System.out.println("Salary: " + getSalary());
        System.out.println("Department: " + department);
    }
}

public class Question6 {
    public static void main(String[] args) {
        Manager manager = new Manager();
        manager.setName("Karan");
        manager.setSalary(75000);
        manager.setDepartment("IT");
        manager.displayManager();
    }
}
