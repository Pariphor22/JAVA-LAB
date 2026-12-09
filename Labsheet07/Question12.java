class BankAccount {
    private int balance = 10000;
    private final Object lock = new Object();

    public void withdraw(int amount) {
        synchronized (lock) {
            if (balance >= amount) {
                balance -= amount;
            }
        }
    }

    public int getBalance() {
        synchronized (lock) {
            return balance;
        }
    }
}

public class Question12 {
    public static void main(String[] args) throws InterruptedException {
        BankAccount account = new BankAccount();

        Runnable withdrawalTask = () -> {
            for (int i = 0; i < 1000; i++) {
                account.withdraw(1);
            }
        };

        Thread first = new Thread(withdrawalTask, "Withdrawer-1");
        Thread second = new Thread(withdrawalTask, "Withdrawer-2");

        first.start();
        second.start();
        first.join();
        second.join();

        System.out.println("Expected balance: 8000");
        System.out.println("Actual balance: " + account.getBalance());
    }
}
