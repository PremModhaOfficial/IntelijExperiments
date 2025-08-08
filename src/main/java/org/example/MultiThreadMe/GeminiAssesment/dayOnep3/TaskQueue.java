package org.example.MultiThreadMe.GeminiAssesment.dayOnep3;

import java.util.LinkedList;
import java.util.List;

public class TaskQueue {

    private static final int MAX_SIZE = 5;
    List<Task> taskQueue;
    private final Object lock = new Object();

    public TaskQueue() {
        taskQueue = new LinkedList<>();
    }

    public Task Consume() {
        Task task;
        synchronized (lock) {
            while (taskQueue.isEmpty()) {
                try {
                    lock.wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            task = taskQueue.removeFirst();
            lock.notifyAll();
        }
        return task;
    }

    public void Produce(Task task) {
        synchronized (lock) {
            while (taskQueue.size() >= MAX_SIZE) {
                try {
                    lock.wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            taskQueue.addLast(task);
            lock.notifyAll();
        }
    }
}
