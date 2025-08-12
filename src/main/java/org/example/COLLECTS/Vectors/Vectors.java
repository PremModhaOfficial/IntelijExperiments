package org.example.COLLECTS.Vectors;

import java.util.Arrays;
import java.util.Stack;
import java.util.Vector;
import java.util.ArrayList;

public class Vectors {
    public static void main(String[] args) {
        System.out.println("Vectors");
        parent p = new parent();
//
//        Vector v = new Vector();
//        Vector v2 = new Vector(1, -2);
//        ArrayList al = new ArrayList(12);
//
//        for (int i = 0; i < 33; i++) {
//            v2.add(i, i);
//        }
//        System.out.println(v2.capacity());
//
//        Stack stack = new Stack();
    }
}



class parent implements java.io.Serializable {

    child child;

    public parent() {
        System.out.println(this);
    }
    public void add(Vector v) {
        child ch = new child(v);
        System.out.println("Vectors add");
    }

    public class child extends parent {
        Vector v;

        public child(Vector v) {
            this.v = v;
        }

        void circle() {
            v.add(this);
            super.add(v);

        }
    }
}