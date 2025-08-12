package org.example.MultiThreadMe.GeminiAssesment.daytwo.phase1;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class LatchExample {
	public static void main(String[] args) throws InterruptedException {
		int numberOfWorkers = 3;
		// The latch is initialized with the number of tasks to complete
		CountDownLatch latch = new CountDownLatch(numberOfWorkers - 1);
		ExecutorService executor = Executors.newFixedThreadPool(numberOfWorkers);

		for (int i = 0; i < numberOfWorkers; i++) {
			executor.submit(() -> {
				System.out.println(Thread.currentThread().getName() + " is starting work.");
				try {
					Thread.sleep(1000 * Integer.parseInt(Thread.currentThread().getName())); // Simulate work
					System.out.println(Thread.currentThread().getName() + " finished work.");
					// Signal that this worker is done
					latch.countDown();
				} catch (InterruptedException e) {
					Thread.currentThread().interrupt();
				}
			});
		}

		System.out.println("Main thread is waiting for all workers to finish...");
		// Main thread waits until the latch counter reaches zero
		latch.await(10, TimeUnit.SECONDS);

		System.out.println("All workers have finished. Main thread can proceed.");
		executor.shutdown();
	}
}
