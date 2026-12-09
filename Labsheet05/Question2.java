class BankAccount {
    private String accountNumber;
    private String accountHolder;
    private double balance;

    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }
    public String getAccountHolder() { return accountHolder; }
    public void setAccountHolder(String accountHolder) { this.accountHolder = accountHolder; }
    public double getBalance() { return balance; }

    public void setBalance(double balance) {
        if (balance >= 0) this.balance = balance;
        else System.out.println("Invalid balance.");
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful.");
        } else System.out.println("Invalid deposit: amount must be greater than 0.");
    }

    public void withdraw(double amount) {
        if (amount <= 0) System.out.println("Invalid withdrawal amount.");
        else if (amount > balance) System.out.println("Insufficient balance.");
        else {
            balance -= amount;
            System.out.println("Withdrawal successful.");
        }
    }
}

public class Question2 {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        account.setAccountNumber("AC1001");
        account.setAccountHolder("Aarav");
        account.setBalance(5000);
        account.deposit(1500);
        account.withdraw(2000);
        account.withdraw(10000);
        System.out.println("Account: " + account.getAccountNumber());
        System.out.println("Holder: " + account.getAccountHolder());
        System.out.println("Balance: " + account.getBalance());
    }
}
