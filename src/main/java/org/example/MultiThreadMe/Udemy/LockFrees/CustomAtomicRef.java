
package org.example.MultiThreadMe.Udemy.LockFrees;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;

public class CustomAtomicRef<T> {

	private static class AtomicStack<T> implements Stacked<T> {
		AtomicReference<StackedNode<T>> head = new AtomicReference<>();
		AtomicInteger counter = new AtomicInteger(0);

		public int getCounter() {
			return counter.get();
		}

		private static class StackedNode<T> {
			T value;
			StackedNode<T> next;

			public StackedNode(T value) {
				this.value = value;
			}

		}

		@Override
		public void push(T value) {
			StackedNode<T> newHead = new StackedNode<T>(value);

			while (true) {
				StackedNode<T> currentHead = head.get();
				if (head.compareAndSet(currentHead, newHead)) {
					break;
				} else {
					LockSupport.parkNanos(1);
				}
			}
			counter.incrementAndGet();

		}

		@Override
		public T pop(T value) {
			StackedNode<T> currentHeadNode = head.get();
			StackedNode<T> newHeadNode;

			while (true) {
				newHeadNode = currentHeadNode.next;
				if (head.compareAndSet(currentHeadNode, newHeadNode)) {
					break;
				} else {
					LockSupport.parkNanos(1);
				}
			}

			counter.incrementAndGet();
			return currentHeadNode != null ? currentHeadNode.value : null;
		}

	}
}
