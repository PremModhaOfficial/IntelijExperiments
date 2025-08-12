package org.example;

public interface ParentWithStatic {
    double p = 19D;
}

class ch implements ParentWithStatic {
    double p = 12D;
}

class TT {
    public static void main(String[] args) {
        ParentWithStatic cha = new ch();
        ch hch = new ch();
        System.out.println(cha.p);
        System.out.println(hch.p);
    }
}
