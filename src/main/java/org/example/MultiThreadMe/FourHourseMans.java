
package org.example.MultiThreadMe;

public class FourHourseMans {
}

class Consumer implements Runnable {
    private final String name;
    public Object sharedResource;

    public String getName() {
        return name;
    }

    public Object getSharedResource() {
        return sharedResource;
    }

    public Consumer(String name) {
        this.name = name;
    }

    @Override
    public void run() {
        System.out.println(name + " is consuming.");
        // Simulate consuming
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println(name + " finished consuming.");
    }

    public synchronized void setSharedResource(Object sharedResource) {
        this.sharedResource = sharedResource;
    }
}

class Producer implements Runnable {
    private final String name;
    public Object sharedResource;

    public String getName() {
        return name;
    }

    public Object getSharedResource() {
        return sharedResource;
    }

    synchronized public void setSharedResource(Object sharedResource) {
        this.sharedResource = sharedResource;
    }

    public Producer(String name) {
        this.name = name;
    }

    @Override
    public void run() {
        System.out.println(name + " is producing.");
        // Simulate producing
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println(name + " finished producing.");
    }
}

class Main {
    public static void main(String[] args) {
        System.out.println(new Main().getClass());
        Consumer consumer = new Consumer("PREM");
        Producer producer = new Producer("Restaurant");

        consumer.setSharedResource(new Object());
        producer.setSharedResource(consumer.sharedResource);

        Thread consumerThread = new Thread(consumer);
        Thread producerThread = new Thread(producer);

        consumerThread.start();
        producerThread.start();

        System.out.println("DONE");
    }
}
