class StudentMarks {
 double marks1,marks2,marks3;static String universityName="COER University";
 StudentMarks(double a,double b,double c){marks1=a;marks2=b;marks3=c;}
 void average(){double total=marks1+marks2+marks3;double avg=total/3;System.out.println("University: "+universityName+" Average: "+avg);}
 public static void main(String[] args){double a=80,b=75,c=90;StudentMarks s=new StudentMarks(a,b,c);s.average();}
}
