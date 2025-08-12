package org.example.MultiThreadMe.GeminiAssesment.daytwo.phase2;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;

public class WorkerPool {
    private final List<Thread> workerThreads;

    public WorkerPool(TaskQueue tq, CountDownLatch cLatch, int total) {
        this.workerThreads = new ArrayList<>();
        for (int i = 0; i < total; i++) {
            this.workerThreads.add(new Thread(new ConcurrentWorker("Worker " + i, tq, cLatch)));
        }
    }

    public void startWorkers() {
        for (Thread worker : workerThreads) {
            worker.start();
        }
    }

    public void joinWorkers() throws InterruptedException {
        for (Thread worker : workerThreads) {
            worker.join();
        }
    }
}
