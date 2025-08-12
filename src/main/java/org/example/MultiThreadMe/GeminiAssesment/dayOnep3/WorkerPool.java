package org.example.MultiThreadMe.GeminiAssesment.dayOnep3;

import java.util.ArrayList;
import java.util.List;

public class WorkerPool {
    private final List<Thread> workerThreads;

    public WorkerPool(TaskQueue tq, int total) {
        this.workerThreads = new ArrayList<>();
        for (int i = 0; i < total; i++) {
            this.workerThreads.add(new Thread(new ConcurrentWorker("Worker " + i, tq)));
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
