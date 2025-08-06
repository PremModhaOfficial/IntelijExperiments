
package org.example.MultiThreadMe.GeminiAssesment.dayOnep3;

import java.util.ArrayList;
import java.util.List;

public class WorkerPool {

    List<ConcurrentWorker> workers;

    public WorkerPool(TaskQueue tq, int total) {
        workers = new ArrayList<>();
        for (int i = 0; i < total; i++) {
            workers.add(new ConcurrentWorker("Worker " + i, tq));
        }
    }

    public void startWorkers() {
        for (ConcurrentWorker c : workers) {

        }
    }

    public void work() {

        var threads = workers.parallelStream().map(r -> {
            Thread t = new Thread(r);
            t.start();
            return t;
        });

        threads.forEach(t -> {
            try {
                t.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });
    }

}
