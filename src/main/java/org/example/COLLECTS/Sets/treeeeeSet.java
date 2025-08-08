
package org.example.COLLECTS.Sets;

import java.util.*;

public class treeeeeSet {
    public static void main(String[] args) {
        System.out.println("treeeeeSet.main()");


        TreeSet<StringBuilder>  setA = new TreeSet<>();
        setA.add(new StringBuilder(" "));
        setA.add(new StringBuilder("b"));
        setA.add(new StringBuilder("b"));
        setA.add(new StringBuilder("x"));
        setA.add(new StringBuilder("A"));
        setA.add(new StringBuilder("a"));
        setA.add(new StringBuilder("l"));
        setA.add(new StringBuilder("i"));

        TreeSet<StringBuilder>  setB = new TreeSet<>();
        setB.add(new StringBuilder(" "));
        setB.add(new StringBuilder("b"));
        setB.add(new StringBuilder("b"));
        setB.add(new StringBuilder("x"));
        setB.add(new StringBuilder("A"));
        setB.add(new StringBuilder("a"));
        setB.add(new StringBuilder("l"));
        setB.add(new StringBuilder("i"));

        System.out.println(setA.equals(setB));

    }
}
