package org.example.MultiThreadMe.ProduceConsume;

public class PCmain {

    public static void main(String[] args) {
        Producer[] p = new Producer[3];

        Consumer c = new Consumer();
        for (Producer producer : p) {
            producer.acceptVisitor(c);
        }

    }
}
