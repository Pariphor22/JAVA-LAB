class Factorial {
 static int totalCalls=0;
 long calculate(int n){totalCalls++;if(n<0||n>20)return -1;long result=1;for(int i=1;i<=n;i++)result*=i;return result;}
 public static void main(String[] args){int n=5;Factorial f=new Factorial();long result=f.calculate(n);if(result<0)System.out.println("Enter a number from 0 to 20.");else System.out.println("Factorial: "+result);System.out.println("Total calls: "+totalCalls);}
}
