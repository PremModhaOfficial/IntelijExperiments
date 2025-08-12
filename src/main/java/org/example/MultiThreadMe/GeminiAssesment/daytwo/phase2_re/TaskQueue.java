package org.example.MultiThreadMe.GeminiAssesment.daytwo.phase2_re;

import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Semaphore;

public class TaskQueue {

    private static final int MAX_SIZE = 5;
    final private Semaphore semaphore = new Semaphore(MAX_SIZE);
    List<Task> taskQueue;

    public TaskQueue() {
        taskQueue = new LinkedList<>();
    }

    public Task Consume() {
        Task task;
        while (taskQueue.isEmpty()) {
            task = taskQueue.removeFirst();
            semaphore.release();
            return task;
        }
        return null;
    }

    public void Produce(Task task) {
        try {
            semaphore.acquire();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        taskQueue.addLast(task);
    }
}
