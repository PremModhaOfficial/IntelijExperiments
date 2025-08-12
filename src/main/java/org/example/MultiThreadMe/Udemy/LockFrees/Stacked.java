package org.example.MultiThreadMe.Udemy.LockFrees;

import io.vertx.core.impl.VertxThread;

public interface Stacked<T> {
	void push(T value);

	T pop(T value);
}
