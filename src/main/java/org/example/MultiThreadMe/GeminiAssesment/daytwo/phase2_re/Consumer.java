
package org.example.MultiThreadMe.GeminiAssesment.daytwo.phase2_re;

import java.util.concurrent.CountDownLatch;

public class Consumer implements Worker, Runnable {
	String name;
	final TaskQueue sharedResource;
	final CountDownLatch cl;
	final Object lock;
	static int staticCounter = 0;

	public Consumer(String name, TaskQueue sharedResource, CountDownLatch cl, Object lock) {
		this.sharedResource = sharedResource;
		this.name = name;
		this.cl = cl;
		this.lock = lock;
	}

	public String getName() {
		return name;
	}

	@Override
	public void doWork() {
		synchronized (lock) {
		}
		consume();
		cl.countDown();
	}

	private void consume() {
		Task task = sharedResource.Consume();
		task.doTask(this);
	}

	@Override
	public void run() {
		doWork();
	}

}
