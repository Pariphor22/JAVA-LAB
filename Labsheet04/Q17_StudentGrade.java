class StudentGrade {
 String name;double marks;static double passingMarks=40;
 StudentGrade(String n,double m){name=n;marks=m;}
 void showGrade(){String grade;if(marks<0||marks>100)grade="Invalid marks";else if(marks>=90)grade="A";else if(marks>=75)grade="B";else if(marks>=60)grade="C";else if(marks>=passingMarks)grade="D";else grade="F";System.out.println("Student: "+name+" Grade: "+grade);}
 public static void main(String[] args){String n="Student";double m=82;StudentGrade s=new StudentGrade(n,m);s.showGrade();}
}
