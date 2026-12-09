class Calculator {
 static int operationsCount=0;
 void add(double a,double b){double result=a+b;operationsCount++;System.out.println("Add: "+result);}
 void subtract(double a,double b){double result=a-b;operationsCount++;System.out.println("Subtract: "+result);}
 void multiply(double a,double b){double result=a*b;operationsCount++;System.out.println("Multiply: "+result);}
 void divide(double a,double b){if(b==0){System.out.println("Cannot divide by zero.");return;}double result=a/b;operationsCount++;System.out.println("Divide: "+result);}
 public static void main(String[] args){double a=20,b=5;Calculator c=new Calculator();c.add(a,b);c.subtract(a,b);c.multiply(a,b);c.divide(a,b);System.out.println("Operations: "+operationsCount);}
}
