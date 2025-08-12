package org.example.MultiThreadMe;

import java.util.Scanner;

public class LectureOne {

    private static final Object lock1 = new Object();
    private static final Object lock2 = new Object();

    public static void main(String[] args) {
        System.out.println("Lecture_1.main()");

        try (Scanner scanner = new Scanner(System.in)) {

            Thread thread1 = new Thread(() -> {
                synchronized (lock1) {
                    System.out.println("Thread1 acquired lock1");

                    try {
                        Thread.sleep(100);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }

                    synchronized (lock2) {
                        System.out.println("Thread1 acquired lock2");
                    }
                }
            });
            Thread thread3 = new Thread(() -> {
                synchronized (lock1) {
                    System.out.println("Thread1 acquired lock1");

                    try {
                        Thread.sleep(100);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }

                    synchronized (lock2) {
                        System.out.println("Thread1 acquired lock2");
                    }
                }
            });

            Thread thread2 = new Thread(() -> {
                synchronized (lock1) {
                    System.out.println("Thread2 acquired lock2");

                    try {
                        Thread.sleep(100);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }

                    synchronized (lock2) {
                        System.out.println("Thread2 acquired lock1");
                    }
                }
            });

            thread3.start();
            thread2.start();
            thread1.start();
        }
    }
}
