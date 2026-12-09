class Armstrong {
 static int totalChecks=0;
 boolean isArmstrong(int n){totalChecks++;if(n<0)return false;int temp=n,digits=String.valueOf(n).length(),sum=0;while(temp>0){int digit=temp%10;sum+=(int)Math.pow(digit,digits);temp/=10;}return sum==n;}
 public static void main(String[] args){int n=153;Armstrong a=new Armstrong();System.out.println(n+(a.isArmstrong(n)?" is":" is not")+" an Armstrong number.");System.out.println("Checks: "+totalChecks);}
}
