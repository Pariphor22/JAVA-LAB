class Employee {
 int empId; double salary; static String companyName="ABC Technologies";
 Employee(int id,double s){empId=id;salary=s;}
 void display(){int id=empId;double pay=salary;System.out.println("ID: "+id+" Salary: "+pay+" Company: "+companyName);}
 public static void main(String[] args){int id=101;double pay=45000;Employee e=new Employee(id,pay);e.display();}
}
