class SingleSlotBuffer {
    private int value;
    private boolean available = false;

    public synchronized void put(int number) throws InterruptedException {
        while (available) {
            wait();
        }
        value = number;
        available = true;
        System.out.println("Produced: " + number);
        notifyAll();
    }

    public synchronized int get() throws InterruptedException {
        while (!available) {
            wait();
        }
        int number = value;
        available = false;
        System.out.println("Consumed: " + number);
        notifyAll();
        return number;
    }
}

public class Question13 {
    public static void main(String[] args) {
        SingleSlotBuffer buffer = new SingleSlotBuffer();

        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 10; i++) {
                    buffer.put(i);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "Producer");

        Thread consumer = new Thread(() -> {
            try {
                for (int i = 1; i <= 10; i++) {
                    buffer.get();
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "Consumer");

        producer.start();
        consumer.start();
    }
}
