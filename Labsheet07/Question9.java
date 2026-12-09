class PriorityWorker extends Thread {
    PriorityWorker(String name, int priority) {
        super(name);
        setPriority(priority);
    }

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(getName() + " (priority " + getPriority()
                    + ") - message " + i);
        }
    }
}

public class Question9 {
    public static void main(String[] args) {
        PriorityWorker[] workers = {
                new PriorityWorker("Worker-1", 1),
                new PriorityWorker("Worker-2", 3),
                new PriorityWorker("Worker-3", 5),
                new PriorityWorker("Worker-4", 7),
                new PriorityWorker("Worker-5", 10)
        };

        for (PriorityWorker worker : workers) {
            worker.start();
        }
    }
}
