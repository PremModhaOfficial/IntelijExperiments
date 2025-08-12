package org.example.MultiThreadMe.GeminiAssesment.daytwo.phase2;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        List<Task> tasks = new ArrayList<>();
        final int TOTAL_TASKS = 20;
        CountDownLatch cLatch = new CountDownLatch(TOTAL_TASKS);

        for (int i = 0; i < TOTAL_TASKS; i++) {
            tasks.add(new NamedTask(String.format("T-%d", i + 1)));
        }

        TaskQueue tQueue = new TaskQueue();
        WorkerPool workerPool = new WorkerPool(tQueue, cLatch, 5);

        Thread producerThread = new Thread(() -> {
            for (Task task : tasks) {
                Thread t = new Thread(() -> {
                    tQueue.Produce(task);
                });
                t.start();
            }
        }, "ProducerThread");

        workerPool.startWorkers(); // Start all consumer threads
        producerThread.start();
        producerThread.join(); // Main thread waits for producer to finish

        System.out.println("Producer has finished. Sending shutdown signal to workers.");
        // A real-world application would have a more complex shutdown
        // For this example, we'll let the threads finish their work.
        // We need a way to wait for them. Let's add that to WorkerPool.

        cLatch.await();
        System.out.println("All workers have finished. Program shutting down.");
    }
}
