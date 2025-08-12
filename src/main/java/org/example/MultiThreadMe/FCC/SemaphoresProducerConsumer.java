
package org.example.MultiThreadMe.FCC;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Random;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Semaphore;

public class SemaphoresProducerConsumer {
    static class Worker {
        final static int LIMIT = 15;
        final static int CONSUMER_SLOWNESS = 1000, PRODUSOR_SLOWNESS = 10;

        final static List<Integer> container = new ArrayList<>();
        static int counter = 0;
        final static BlockingQueue<String> A_QUEUE = new ArrayBlockingQueue<String>(1);
        final static Semaphore FULL_SEMAPHORE = new Semaphore(0);
        final static Semaphore EMPTY_SEMAPHORE = new Semaphore(LIMIT);
        final static Semaphore MUTEX = new Semaphore(1);
        final static Integer GROVING_FACTOR = 5;

        public void observe() {
            String message;

            Queue<Integer> Full_last_10 = new LinkedList<>();
            Queue<Integer> Empty_last_10 = new LinkedList<>();

            while (true) {
                try {
                    message = A_QUEUE.take();
                    System.out.printf("\n%s [[ %s ]] ((( FULL %s | EMPTY %s )))", message, container.size(),
                            FULL_SEMAPHORE.availablePermits(),
                            EMPTY_SEMAPHORE.availablePermits());
                } catch (InterruptedException e) {
                }

            }
        }

        public void produce() throws InterruptedException {
            Random random = new Random();
            while (true) {
                Thread.sleep(random.nextInt(PRODUSOR_SLOWNESS));
                EMPTY_SEMAPHORE.acquire();
                MUTEX.acquire();
                {
                    A_QUEUE.put(Thread.currentThread().getName() + "|-----------|>" + counter + "::"
                            + container.toString());
                    container.add(counter++);
                    FULL_SEMAPHORE.release();
                }
                MUTEX.release();

            }
        }

        public void consume() throws InterruptedException {
            Random random = new Random();
            while (true) {
                Thread.sleep(random.nextInt(CONSUMER_SLOWNESS));
                FULL_SEMAPHORE.acquire();
                MUTEX.acquire();
                {
                    A_QUEUE.put(Thread.currentThread().getName() + "<|-----------|" + container.removeFirst() + "::"
                            + container.toString());
                    EMPTY_SEMAPHORE.release();
                }
                MUTEX.release();
            }
        }
    }

    final static int TOTOAL_PRODUCERS = 4;

    final static int TOTOAL_CONSUMERS = 4;

    public static void main(String[] args) throws InterruptedException {

        var prods = new Thread(() -> {
            int totoal_producers = 0;
            while (totoal_producers < TOTOAL_PRODUCERS) {
                new Thread(() -> {
                    try {
                        new Worker().produce();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }, Thread.currentThread().getName() + totoal_producers++).start();
            }
        }, "PRODUCER__S");
        var cons = new Thread(() -> {
            int total = 0;
            while (total < TOTOAL_CONSUMERS) {
                new Thread(() -> {
                    try {
                        new Worker().consume();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }, Thread.currentThread().getName() + total++).start();
            }
        }, "CONSUMER__S");

        var observer = new Thread(() -> {
            Worker w = new Worker();
            w.observe();
        });

        prods.start();
        cons.start();
        observer.start();

        prods.join();

    }
}
