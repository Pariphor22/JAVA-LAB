import java.util.Random;

class MessageThread extends Thread {
    private final Random random = new Random();

    MessageThread(String name) {
        super(name);
    }

    @Override
    public void run() {
        try {
            Thread.sleep(random.nextInt(501));
            System.out.println(getName() + ": Message from " + getName());
        } catch (InterruptedException e) {
            System.out.println(getName() + " was interrupted.");
            Thread.currentThread().interrupt();
        }
    }
}

public class Question5 {
    public static void main(String[] args) {
        new MessageThread("Reader").start();
        new MessageThread("Writer").start();
        new MessageThread("Logger").start();
    }
}
