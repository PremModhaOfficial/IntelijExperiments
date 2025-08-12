
package org.example.MultiThreadMe.GeminiAssesment.daytwo.phase2_re;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;

public class WorkerPool {
	private final List<Thread> workerThreads;

	public WorkerPool(TaskQueue tq, CountDownLatch cLatch, Object lock, int total) {
		this.workerThreads = new ArrayList<>();
		for (int i = 0; i < total; i++) {
			this.workerThreads.add(new Thread(new Consumer("Worker " + i, tq, cLatch, lock)));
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
