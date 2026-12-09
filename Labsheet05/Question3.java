class Employee {
    private int employeeId;
    private String employeeName;
    private double salary;

    public int getEmployeeId() { return employeeId; }
    public void setEmployeeId(int employeeId) { this.employeeId = employeeId; }
    public String getEmployeeName() { return employeeName; }
    public void setEmployeeName(String employeeName) { this.employeeName = employeeName; }
    public double getSalary() { return salary; }

    public void setSalary(double salary) {
        if (salary >= 0 && salary <= 1_000_000) {
            this.salary = salary;
            System.out.println("Salary accepted.");
        } else {
            System.out.println("Invalid salary. Enter a value from 0 to 1,000,000.");
        }
    }

    public void displayDetails() {
        System.out.println("ID: " + employeeId);
        System.out.println("Name: " + employeeName);
        System.out.println("Salary: " + salary);
    }
}

public class Question3 {
    public static void main(String[] args) {
        Employee employee = new Employee();
        employee.setEmployeeId(501);
        employee.setEmployeeName("Riya");
        employee.setSalary(650000);   // Valid
        employee.setSalary(1200000);  // Invalid
        employee.displayDetails();
    }
}
