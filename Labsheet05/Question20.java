interface Researcher {
    void conductResearch();
}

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
        if (salary >= 0) this.salary = salary;
        else System.out.println("Salary cannot be negative.");
    }

    void displayDetails() {
        System.out.println("ID: " + employeeId);
        System.out.println("Name: " + employeeName);
        System.out.println("Salary: " + calculateSalary());
    }

    double calculateSalary() { return salary; }
}

class Teacher extends Employee implements Researcher {
    private String subject;

    public void setSubject(String subject) { this.subject = subject; }

    void teach() { System.out.println(getEmployeeName() + " teaches " + subject + "."); }

    @Override
    public void conductResearch() {
        System.out.println(getEmployeeName() + " conducts research.");
    }

    @Override
    double calculateSalary() {
        return super.calculateSalary() + 5000; // Teaching allowance
    }
}

class VisitingTeacher extends Teacher {
    private int hoursWorked;

    public void setHoursWorked(int hoursWorked) {
        if (hoursWorked >= 0) this.hoursWorked = hoursWorked;
    }

    @Override
    double calculateSalary() {
        return hoursWorked * 800.0; // Payment per hour
    }
}

class Admin extends Employee {
    private String department;

    public void setDepartment(String department) { this.department = department; }

    void manageDepartment() {
        System.out.println(getEmployeeName() + " manages " + department + ".");
    }
}

public class Question20 {
    public static void main(String[] args) {
        Teacher teacher = new Teacher();
        teacher.setEmployeeId(1001);
        teacher.setEmployeeName("Anita");
        teacher.setSalary(40000);
        teacher.setSubject("Computer Science");

        VisitingTeacher visitingTeacher = new VisitingTeacher();
        visitingTeacher.setEmployeeId(1002);
        visitingTeacher.setEmployeeName("Rahul");
        visitingTeacher.setHoursWorked(30);

        Admin admin = new Admin();
        admin.setEmployeeId(1003);
        admin.setEmployeeName("Sonia");
        admin.setSalary(35000);
        admin.setDepartment("Admissions");

        System.out.println("TEACHER");
        teacher.displayDetails();
        teacher.teach();
        teacher.conductResearch();

        System.out.println("\\nVISITING TEACHER");
        visitingTeacher.displayDetails();
        visitingTeacher.teach();

        System.out.println("\\nADMIN");
        admin.displayDetails();
        admin.manageDepartment();
    }
}
