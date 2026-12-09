class Employee {
    private String name;
    private int employeeId;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getEmployeeId() { return employeeId; }
    public void setEmployeeId(int employeeId) { this.employeeId = employeeId; }

    void displayEmployee() {
        System.out.println("Name: " + getName());
        System.out.println("Employee ID: " + getEmployeeId());
    }
}

interface Programmer {
    void writeCode();
}

interface Researcher {
    void conductResearch();
}

class Developer extends Employee implements Programmer, Researcher {
    @Override
    public void writeCode() { System.out.println("Developer is writing code."); }

    @Override
    public void conductResearch() { System.out.println("Developer is conducting research."); }
}

public class Question19 {
    public static void main(String[] args) {
        Developer developer = new Developer();
        developer.setName("Aarav");
        developer.setEmployeeId(901);
        developer.displayEmployee();
        developer.writeCode();
        developer.conductResearch();
    }
}
