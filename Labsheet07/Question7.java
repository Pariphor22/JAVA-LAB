class CalculationThread extends Thread {
    @Override
    public void run() {
        long sum = 0;
        for (int i = 1; i <= 10000; i++) {
            sum += i;
        }
        System.out.println("Sum: " + sum);
    }
}

public class Question7 {
    public static void main(String[] args) throws InterruptedException {
        CalculationThread task = new CalculationThread();
        task.start();

        task.join();
        System.out.println("Task finished");
    }
}
