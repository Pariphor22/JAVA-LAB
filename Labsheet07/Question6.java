class StatusThread extends Thread {
    @Override
    public void run() {
        try {
            Thread.sleep(500);
            System.out.println("Thread is running.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

public class Question6 {
    public static void main(String[] args) throws InterruptedException {
        StatusThread thread = new StatusThread();

        System.out.println("Before start: " + thread.isAlive());
        thread.start();
        System.out.println("While running: " + thread.isAlive());

        thread.join();
        System.out.println("After finish: " + thread.isAlive());
    }
}
