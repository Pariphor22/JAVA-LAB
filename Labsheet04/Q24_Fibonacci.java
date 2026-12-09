class Fibonacci {
 static int seriesCount=0;
 void display(int n){seriesCount++;int first=0,second=1;System.out.println("Fibonacci series:");for(int i=1;i<=n;i++){System.out.print(first+" ");int next=first+second;first=second;second=next;}System.out.println();}
 public static void main(String[] args){int n=10;Fibonacci f=new Fibonacci();f.display(n);System.out.println("Series count: "+seriesCount);}
}
