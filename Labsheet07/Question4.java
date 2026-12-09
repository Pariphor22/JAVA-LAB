class CountingThread extends Thread {
    CountingThread(String name) {
        super(name);
    }

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(getName() + ": " + i);
        }
    }
}

public class Question4 {
    public static void main(String[] args) {
        CountingThread first = new CountingThread("Thread-One");
        CountingThread second = new CountingThread("Thread-Two");

        first.start();
        second.start();
    }
}
