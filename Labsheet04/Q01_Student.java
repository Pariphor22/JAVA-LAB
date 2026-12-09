class Student {
 String name; int age; static int count=0;
 Student(String n,int a){ String localName=n; int localAge=a; name=localName; age=localAge; count++; }
 void display(){ String details="Name: "+name+", Age: "+age; System.out.println(details); }
 public static void main(String[] args){ String n1="Aman",n2="Riya"; int a1=20,a2=19; Student s1=new Student(n1,a1),s2=new Student(n2,a2); s1.display(); s2.display(); System.out.println("Total students: "+count); }
}
