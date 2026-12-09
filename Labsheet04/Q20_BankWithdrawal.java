class BankWithdrawal {
 double balance;static String bankCode="BANK001";
 BankWithdrawal(double b){balance=b;}
 void withdraw(double amount){double withdrawalAmount=amount;if(withdrawalAmount<=0)System.out.println("Enter a positive amount.");else if(withdrawalAmount>balance)System.out.println("Insufficient balance.");else{balance-=withdrawalAmount;System.out.println("Withdrawal successful: "+withdrawalAmount);}System.out.println("Bank code: "+bankCode+" Balance: "+balance);}
 public static void main(String[] args){double balance=5000,amount=1500;BankWithdrawal b=new BankWithdrawal(balance);b.withdraw(amount);}
}
