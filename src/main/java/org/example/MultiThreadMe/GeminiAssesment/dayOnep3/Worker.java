package org.example.MultiThreadMe.GeminiAssesment.dayOnep3;

import java.util.List;

public interface Worker extends Runnable {
    public void work(Task task);

}

class NamedWorker implements Worker {
    private String name;
    private List<Task> tasksDone;

    public List<Task> getTasksDone() {
        return tasksDone;
    }

    public NamedWorker(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "NamedWorker{" +
                "name='" + name + '\'' +
                '}';
    }

    @Override
    public void work(Task task) {
        task.executeBy(this);
    }

    @Override
    public void run() {
        throw new UnsupportedOperationException("Unimplemented method 'run'");
    }
}

class ConcurrentWorker extends NamedWorker implements Runnable {
    private TaskQueue sharedQue;

    public TaskQueue getSharedQue() {
        return sharedQue;
    }

    public void setSharedQue(TaskQueue sharedQue) {
        this.sharedQue = sharedQue;
    }

    public ConcurrentWorker(String name) {
        super(name);
    }

    public ConcurrentWorker(String name, TaskQueue sharedQue) {
        this(name);
        setSharedQue(sharedQue);
    }

    @Override
    public String toString() {
        return "ConcurrentWorker{" +
                "name='" + getName() + '\'' +
                '}';
    }

    @Override
    public void run() {
        try {

            while (true) {
                Task t = sharedQue.Consume();
                work(t);
            }
        } catch (Exception e) {
            System.out.printf("Workewrs interupted...");
        }
    }
}
