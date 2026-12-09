class BankAccount {
    private int balance = 10000;

    // Intentionally not synchronized: demonstrates a race condition.
    public void withdraw(int amount) {
        if (balance >= amount) {
            int currentBalance = balance;
            try {
                Thread.sleep(1); // Makes the race easier to observe.
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
            balance = currentBalance - amount;
        }
    }

    public int getBalance() {
        return balance;
    }
}

public class Question10 {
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
        System.out.println("The result may be incorrect because withdraw() is not synchronized.");
    }
}
