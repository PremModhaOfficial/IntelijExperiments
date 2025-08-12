package org.example.MultiThreadMe.Udemy.LockFrees;

public class Custome {

	private static class LinkedStack<T> {
		StackNode<T> head;
		private int counter = 0;

		private static class StackNode<T> {
			T value;
			StackNode<T> next;

			public StackNode(T value) {
				this.value = value;
			}
		}

		public synchronized StackNode<T> pop(T value) {
			counter++;
			StackNode<T> currentHead = null;
			if (head == null) {
				return null;
			}
			currentHead = head;
			head = head.next;

			return currentHead;
		}

		public synchronized void push(T value) {
			counter++;
			StackNode<T> lastHead = null;
			if (head != null) {
				lastHead = head;
			}

			head = new StackNode<T>(value);
			head.next = lastHead;
		}
	}
}
