package org.example.COLLECTS.MyArraylist;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.util.*;

public class MyArraylist {
    public static void main(String[] args) {
        ArrayList<? super Object> list = new ArrayList<>();

        list.add(Integer.valueOf(10)); // This will cause a compile-time error
        list.add(Long.valueOf(10)); // This will cause a compile-time error
        list.add(Float.valueOf(10)); // This will cause a compile-time error
        list.add((Object) ("PREM")); // This will cause a compile-time error
        list.add(null);

        System.out.println(list);

        System.out.println("With Collection");
        ArrayList a = new ArrayList();
        System.out.println(a.size());
        System.out.println(list.size() + " is the size of list");

        ArrayList<Object> obs = new ArrayList<>(list);
        System.out.println(obs.size());
        obs.ensureCapacity(22);
        System.out.println(obs.size());

        // Using reflection to get capacity (not recommended for general use)
        Field elementDataField = null;

        System.out.println(obs instanceof RandomAccess);
        System.out.println(obs instanceof Cloneable);
        System.out.println(obs instanceof Collection);
        System.out.println(obs instanceof Serializable);

        List l = Collections.synchronizedList(new ArrayList());


    }
}
