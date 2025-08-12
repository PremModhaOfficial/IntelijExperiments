package org.example.MultiThreadMe.Assesment;

import java.util.ArrayList;
import java.util.List;

public class MultiExecutor {
    List<Runnable> tasks;

    // Add any necessary member variables here

    /*
     * @param tasks to executed concurrently
     */
    public MultiExecutor(List<Runnable> tasks) {
        // Complete your code here
        this.tasks = tasks;
    }

    /**
     * Starts and executes all the tasks concurrently
     */
    public void executeAll() {
        tasks.forEach((r) -> new Thread(r).start());
    }
}
