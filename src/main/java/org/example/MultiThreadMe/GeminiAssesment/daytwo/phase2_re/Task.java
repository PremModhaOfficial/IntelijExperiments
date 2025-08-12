package org.example.MultiThreadMe.GeminiAssesment.daytwo.phase2_re;

public class Task {
    static int count = 0;
    private String name;
    private boolean isDone;

    public String getName() {
        return name;
    }

    public boolean isDone() {
        return isDone;
    }

    public Task(String name) {
        this.name = count++ + " Prodused by: [" + name + "]";
        this.isDone = false;
    }

    public void doTask(Consumer w) {
        System.out.println(w.getName() + "is working on " + name);
        try {
            Thread.sleep(10000);
        } catch (Exception e) {
            e.printStackTrace();
        }

        name += String.format(" [%s]", w.getName());

        isDone = true;
    }
}
