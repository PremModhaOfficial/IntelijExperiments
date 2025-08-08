package org.example.MultiThreadMe.Udemy.latchImpl;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class SimpleCountDownLatch {
	private int count;
	private ReentrantLock rl = new ReentrantLock();
	private Condition condition = rl.newCondition();

	public SimpleCountDownLatch(int count) {
		this.count = count;
		if (count < 0) {
			throw new IllegalArgumentException("count cannot be negative");
		}
	}

	/**
	 * Causes the current thread to wait until the latch has counted down to zero.
	 * If the current count is already zero then this method returns immediately.
	 */
	public void await() throws InterruptedException {
		rl.lock();
		try {
			while (count > 0) {
				condition.await();
			}
		} finally {
			rl.unlock();
		}
	}

	public void countDown() {
		rl.lock();
		try {
			if (count > 0) {
				count--;
				if (count == 0) {
					condition.signalAll();
				}
			}
		} finally {
			count--;
			rl.unlock();
		}
	}

	/**
	 * Returns the current count.
	 */
	public int getCount() {
		rl.lock();
		try {
			return count;
		} finally {
			rl.unlock();
		}
	}
}
