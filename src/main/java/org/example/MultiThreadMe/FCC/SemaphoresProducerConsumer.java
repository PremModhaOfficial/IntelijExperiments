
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
    final static int CONSUMER_SLOWNESS = 3 * 100, PRODUSOR_SLOWNESS = 1 * 300;
    final static int MIN_CONSUMER = CONSUMER_SLOWNESS / 100, MIN_PRODUCERS = PRODUSOR_SLOWNESS / 100;

    static class Worker {
        public boolean isExtra = false;
        final static int LIMIT = 15;
        final static int CONSUMER_SLOWNESS = 3 * 100, PRODUSOR_SLOWNESS = 1 * 300;
        final static int MIN_CONSUMER = CONSUMER_SLOWNESS / 100, MIN_PRODUCERS = PRODUSOR_SLOWNESS / 100;

        final static List<Integer> container = new ArrayList<>();
        static int counter = 0;
        final static BlockingQueue<String> A_QUEUE = new ArrayBlockingQueue<String>(1);
        final static Semaphore FULL_SEMAPHORE = new Semaphore(0);
        final static Semaphore EMPTY_SEMAPHORE = new Semaphore(LIMIT);
        final static Semaphore MUTEX = new Semaphore(1);
        final static Integer GROVING_FACTOR = 11;
        boolean extended = false;
        boolean needLessConsumers = false;

        public void observe() {
            String message;

            Queue<Integer> Full_last_10 = new LinkedList<>();
            Queue<Integer> Empty_last_10 = new LinkedList<>();
            final Object LOCK = new Object();

            Runnable checkTheAvgs = () -> {
                var fullAvg = Full_last_10.stream().reduce((a, b) -> a + b);

                List<Thread> workers = new ArrayList<>();

                if (fullAvg.isPresent()) {
                    if (fullAvg.get() > LIMIT - 2) {
                        if (extended) {
                            return;
                        } else {
                            extended = true;
                        }
                        System.out.println("NEED MORE CONSUMERS");

                        for (int i = 0; i < GROVING_FACTOR; i++) {
                            Worker w = new Worker();
                            w.isExtra = true;
                            workers.add(new Thread(() -> {
                                try {
                                    w.consume();
                                } catch (InterruptedException e) {
                                    e.printStackTrace();
                                }
                            }));

                        }
                        for (Thread t : workers) {
                            t.start();
                        }
                    }
                }

                var emptyAvg = Empty_last_10.stream().reduce((a, b) -> a + b);
                if (emptyAvg.isPresent()) {
                    if (emptyAvg.get() <= 2) {
                        System.out.println("NEED Less CONSUMERS");

                        var working = workers.iterator();

                        while (working.hasNext()) {
                            var worker = working.next();
                            worker.interrupt();
                            worker.stop();
                            working.remove();
                        }
                    }
                }
            };

            /// can be fast
            Runnable scaler = () -> {

                Thread atlast = new Thread(checkTheAvgs, "auto scale");

                Runnable r1, r2;
                r1 = () -> {
                    synchronized (LOCK) {
                        while (Full_last_10.size() > 10)
                            Full_last_10.poll();

                    }
                };
                r2 = () -> {
                    synchronized (LOCK) {
                        while (Empty_last_10.size() > 10)
                            Empty_last_10.poll();
                    }
                };

                new Thread(r1).start();
                new Thread(r2).start();
                atlast.start();

            };

            while (true) {
                int full_awail = FULL_SEMAPHORE.availablePermits();
                int empty_awail = EMPTY_SEMAPHORE.availablePermits();

                Full_last_10.add(full_awail);
                Empty_last_10.add(empty_awail);

                new Thread(scaler, "scaler").start();

                try {
                    message = A_QUEUE.take();
                    System.out.printf("\n%s [[ %s ]] ((( FULL %s | EMPTY %s )))", message, container.size(),
                            full_awail, empty_awail);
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

                if (isExtra) {
                    System.out.println("EXTRA AT WORK -> " + Thread.currentThread().getName());
                }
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

    public static void main(String[] args) throws InterruptedException {

        var prods = new Thread(() -> {
            int totoal_producers = 0;
            while (totoal_producers < MIN_PRODUCERS) {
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
            while (total < MIN_CONSUMER) {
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
