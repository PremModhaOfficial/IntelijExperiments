package org.example.MultiThreadMe.GeminiAssesment.dayOnep3;

public class ConcurrentWorker implements Runnable {
    private final TaskQueue sharedQue;
    private String name;

    public ConcurrentWorker(String name, TaskQueue sharedQue) {
        this.name = name;
        this.sharedQue = sharedQue;
    }

    @Override
    public void run() {
        try {
            while (true) {
                Task t = sharedQue.Consume();
                work(t);
            }
        } catch (InterruptedException e) {
            System.out.printf("Worker %s interrupted, shutting down.%n", name);
        }
    }

    private void work(Task t) throws InterruptedException {
        t.executeBy(this);
    }
}
