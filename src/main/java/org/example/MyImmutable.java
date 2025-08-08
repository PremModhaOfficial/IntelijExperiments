package org.example;

final public class MyImmutable<T> {
    final T k;

    public MyImmutable(T k) {
        this.k = k;
    }

    public MyImmutable modify(T k) {
        if (this.k.equals(k)) {
            return this;
        }

        return new MyImmutable(k);

    }

}
