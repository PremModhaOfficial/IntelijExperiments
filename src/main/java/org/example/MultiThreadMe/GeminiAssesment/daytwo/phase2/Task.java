package org.example.MultiThreadMe.GeminiAssesment.daytwo.phase2;

public interface Task {
    void executeBy(ConcurrentWorker worker);

    String getName();
}

class NamedTask implements Task {
    private String name;
    private boolean isDone;

    public NamedTask(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "NamedTask{" +
                "name='" + name + '\'' +
                '}';
    }

    @Override
    synchronized public void executeBy(ConcurrentWorker worker) {
        if (isDone) {
            throw new Error("Task Already done");
        }
        isDone = true;
        name = (name + " ::Done By:: " + worker);
        System.out.println(name);
    }
}
