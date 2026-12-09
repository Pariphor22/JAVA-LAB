class EmployeeSalaryCompare {
 static String organization="ABC Organization";
 static void compare(Employee first,Employee second){double salary1=first.salary,salary2=second.salary;if(salary1>salary2)System.out.println(first.name+" has the higher salary.");else if(salary2>salary1)System.out.println(second.name+" has the higher salary.");else System.out.println("Both salaries are equal.");System.out.println("Organization: "+organization);}
 public static void main(String[] args){Employee e1=new Employee("Employee 1",45000),e2=new Employee("Employee 2",52000);compare(e1,e2);}
}
class Employee {String name;double salary;Employee(String n,double s){name=n;salary=s;}}
