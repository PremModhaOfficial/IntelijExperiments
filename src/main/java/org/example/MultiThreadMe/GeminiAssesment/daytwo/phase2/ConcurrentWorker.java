package org.example.MultiThreadMe.GeminiAssesment.daytwo.phase2;

import java.util.concurrent.CountDownLatch;

public class ConcurrentWorker implements Runnable {
    private final TaskQueue sharedQue;
    private String name;
    final CountDownLatch cLatch;

    public ConcurrentWorker(String name, TaskQueue sharedQue, CountDownLatch cLatch) {
        this.name = name;
        this.sharedQue = sharedQue;
        this.cLatch = cLatch;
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
        cLatch.countDown();
    }
}
