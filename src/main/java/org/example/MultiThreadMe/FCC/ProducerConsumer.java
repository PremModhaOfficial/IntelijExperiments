
package org.example.MultiThreadMe.FCC;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class ProducerConsumer {
    static class Worker {

        final static Integer TOP = 10;
        final static Integer BOTTOM = 0;
        final static List<Integer> sharedList = new ArrayList<>();
        final static Object LOCK = new Object();
        static int counter = 0;
        final static BlockingQueue<String> A_QUEUE = new ArrayBlockingQueue<String>(1);

        public void observe() {
            String message = null;
            ;
            try {
                message = A_QUEUE.take();
                System.out.printf("\n %s [[ %s ]]\n",
                        message,
                        sharedList.size());
            } catch (Exception e) {
            } finally {

            }

        }

        public void produce() throws InterruptedException {
            while (true) {
                Thread.sleep(1000);
                synchronized (LOCK) {
                    if (sharedList.size() < TOP) {
                        sharedList.add(counter++);
                        System.out.println(counter + " added");
                        A_QUEUE.put("PRODUCER");
                        LOCK.notifyAll();
                    } else {
                        System.out.println("producer waiting");
                        LOCK.wait();
                        System.out.println("producer runns");
                    }

                }
            }
        }

        public void consume() throws InterruptedException {
            while (true) {
                Thread.sleep(10);
                synchronized (LOCK) {
                    if (sharedList.size() > BOTTOM) {
                        if (sharedList.size() == TOP) {
                            System.out.println("(consumer consumed) -> " + sharedList.removeFirst());
                            A_QUEUE.put("CONSUMER");
                            LOCK.notifyAll();
                        }
                    } else {
                        System.out.println("consumer waiting");
                        LOCK.wait();
                        System.out.println("consumer runns");
                    }

                }
            }
        }
    }

    final static int TOTOAL_PRODUCERS = 4;

    final static int TOTOAL_CONSUMERS = 4;

    public static void main(String[] args) {

        var prods = new Thread(() -> {
            int totoal_producers = 0;
            while (totoal_producers < TOTOAL_PRODUCERS) {
                try {
                    new Worker().produce();
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                totoal_producers++;
            }
        });
        var cons = new Thread(() -> {
            int totoal_consumers = 0;
            while (totoal_consumers < TOTOAL_CONSUMERS) {
                try {
                    new Worker().consume();
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                totoal_consumers++;
            }
        });

        var observer = new Thread(() -> {
            Worker w = new Worker();
            while (true) {
                w.observe();

            }
        });

        observer.start();

        prods.start();
        cons.start();

    }
}
