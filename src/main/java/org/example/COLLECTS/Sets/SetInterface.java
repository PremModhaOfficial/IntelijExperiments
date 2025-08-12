package org.example.COLLECTS.Sets;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Spliterator;
import java.util.Spliterators;

public interface SetInterface<E> {

    public boolean add(E elament);

    public boolean remove(E element);

    public boolean contains(E element);

    public int size();

    boolean isEmpty();

    void clear();
}

class Set<E> implements SetInterface<E> {
    HashMap<E, Object> internal;

    final Object PRESENT = new Object();

    public Set() {
        internal = new HashMap<E, Object>();
    }

    @Override
    public boolean add(E element) {
        return this.internal.put(element, PRESENT) == null;
    }

    @Override
    public boolean remove(E element) {
        return this.internal.remove(element) == PRESENT;
    }

    @Override
    public boolean contains(E element) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'contains'");
    }

    @Override
    public int size() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'size'");
    }

    @Override
    public boolean isEmpty() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'isEmpty'");
    }

    @Override
    public void clear() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'clear'");
    }

}
