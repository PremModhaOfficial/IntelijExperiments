package org.example;

class Base {
    int id = 1000; // Line n1

    Base() {
        Base(); // Line n2
    }

    void Base() { // Line n3
        System.out.println(++id); // Line n4
    }
}

class Derived extends Base {
    int id = 2000; // Line n5

    Derived() {
        System.out.println("Derived.Derived()");
        System.out.println(id);
        System.out.println("FIRST");
        System.out.println(id);
    } // Line n6

    @Override
    void Base() { // Line n7
        System.out.println(--id); // Line n8
    }
}

public class ConstCalledMethodOverrided {
    public static void main(String[] args) {
        Base base = new Derived(); // Line n9
    }
}
