
package org.example.MultiThreadMe.GeminiAssesment.threadGroup;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;

public class main {

    public static void main(String[] args) {
        ThreadGroup tg = new ThreadGroup("prem");

        Runnable preinName = () -> System.out.println(Thread.currentThread().getName());
        Thread t = new Thread(tg, preinName);

        tg.setMaxPriority(11);

        tg.list();
    }
}
