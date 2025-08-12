package org.example.MultiThreadMe.GeminiAssesment;

import java.util.ArrayList;
import java.util.List;

public class ProducerConsumer {
    private List<Integer> list = new ArrayList<>();
    private final int MAX_SIZE = 5;

    public void produce() throws InterruptedException {
        int value = 0;
        while (true) {
            synchronized (list) {
                while (list.size() >= MAX_SIZE) {
                    list.wait();
                }
                list.addLast(value++);
                System.out.printf("Produced %s", value);
                list.notifyAll();
            }
        }
    }

    public void consume() throws InterruptedException {
        while (true) {
            synchronized (list) {
                while (list.isEmpty()) {
                    list.wait();
                }
                System.out.printf("Produced %s", list.removeFirst());
                list.notifyAll();
            }
        }
    }

    public static void main(String[] args) {
        ProducerConsumer pc = new ProducerConsumer();

        Thread producerThread = new Thread(() -> {
            try {
                pc.produce();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        Thread consumerThread = new Thread(() -> {
            try {
                pc.consume();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        producerThread.start();
        consumerThread.start();
    }
}
