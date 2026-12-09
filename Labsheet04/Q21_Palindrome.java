class Palindrome {
 static int countChecks=0;
 boolean isPalindrome(int number){countChecks++;int original=number,temp=Math.abs(number);long reverse=0;while(temp>0){reverse=reverse*10+temp%10;temp/=10;}return number>=0&&reverse==original;}
 public static void main(String[] args){int n=121;Palindrome p=new Palindrome();System.out.println(n+(p.isPalindrome(n)?" is":" is not")+" a palindrome.");System.out.println("Checks: "+countChecks);}
}
