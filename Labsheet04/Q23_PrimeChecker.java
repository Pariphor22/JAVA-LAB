class PrimeChecker {
 static int totalPrimeChecks=0;
 boolean isPrime(int n){totalPrimeChecks++;if(n<=1)return false;for(int d=2;d<=n/d;d++)if(n%d==0)return false;return true;}
 public static void main(String[] args){int n=29;PrimeChecker p=new PrimeChecker();System.out.println(n+(p.isPrime(n)?" is prime.":" is not prime."));System.out.println("Checks: "+totalPrimeChecks);}
}
