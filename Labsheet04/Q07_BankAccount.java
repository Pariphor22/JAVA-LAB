class BankAccount {
 long accountNumber;double balance;static String bankName="State Bank";
 BankAccount(long n,double b){accountNumber=n;balance=b;}
 void deposit(double amount){double depositAmount=amount;if(depositAmount>0){balance+=depositAmount;System.out.println("Deposited: "+depositAmount);}else System.out.println("Enter a positive amount.");}
 void display(){System.out.println("Account: "+accountNumber+" Balance: "+balance+" Bank: "+bankName);}
 public static void main(String[] args){long n=123456789L;double initial=5000,deposit=1500;BankAccount a=new BankAccount(n,initial);a.deposit(deposit);a.display();}
}
