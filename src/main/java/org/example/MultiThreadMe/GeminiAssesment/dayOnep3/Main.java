
package org.example.MultiThreadMe.GeminiAssesment.dayOnep3;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        List<Task> tasks = new ArrayList<>();

        for (int i = 0; i < 20; i++) {
            tasks.add(new NamedTask(String.format("T-%d", i + 1)));
        }

        TaskQueue tQueue = new TaskQueue();

        Thread producer = new Thread(() -> {
            for (Task task : tasks) {
                tQueue.Produce(task);
            }
        }, "Assigner");
        WorkerPool w = new WorkerPool(tQueue, 5);
        Thread consumers = new Thread(() -> {
            w.work();
        }, "WorkerPool");

        producer.start();
        consumers.start();

        producer.join();
        consumers.join();

        System.out.println("DONE!");
    }
}
