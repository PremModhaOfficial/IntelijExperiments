
package org.example.MultiThreadMe.GeminiAssesment.threadGroup;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;

public class main {

    public static void main(String[] args) {
        ThreadGroup tg = new ThreadGroup("prem");

        Callable<Integer> callable = new Callable<>() {
            @Override
            public Integer call() throws Exception {
                return 0;
            }
        };

        Runnable r = new Runnable() {
            @Override
            public void run() {
                System.out.println("main.run");
            }
        };


        System.out.println("main.run");
        Runnable preinName = () -> System.out.println(Thread.currentThread().getName());
        Thread t = new Thread(tg, preinName);

        tg.setMaxPriority(11);

        tg.list();
    }
}
