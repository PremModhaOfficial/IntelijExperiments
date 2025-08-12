package org.example.COLLECTS.Map;

import java.util.Collection;
import java.util.Set;

public interface Map<K, V> {
    V put(K key, V value);

    V get(Object key);

    V remove(Object key);

    boolean containsKey(Object key);

    boolean containsValue(Object value);

    int size();

    boolean isEmpty();

    // bulk

    void putAll(Map<? extends K, ? extends V> m);

    void clear();

    // colection view
    public interface Entry<K, V> {
        K getKey();

        K getValue();

        K setValue();
    }

    Set<K> keySet();

    Collection<V> values();

    Set<Map.Entry<K, V>> entrySet();
}
