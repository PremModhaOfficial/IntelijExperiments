package org.example.MultiThreadMe;

import java.util.ArrayList;
import java.util.HashMap;

public class FunThread {

    static final int TOTOAL = 3;
    static int curren = 0;

    public static void main(String[] args) {
        ConsLED cled = new ConsLED();
        cled.addProd(new ProdLED("1"));
        cled.start();

        if (curren < TOTOAL) {
            main(null);
            curren++;
        }

    }

}

class ConsLED extends Thread {
    private HashMap<String, ProdLED> hashMap = new HashMap<>();

    @Override
    public void run() {
        while (true) {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("LOL");
            }

            // System.out.println("-----------------\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
            for (ProdLED val : hashMap.values()) {
                System.out.println(val.toString());
                val.removeStuff();
            }
        }
    }

    public void addProd(ProdLED prodLED) {
        this.hashMap.put(prodLED.getName(), prodLED);
        prodLED.setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() {
            @Override
            public void uncaughtException(Thread t, Throwable e) {
                System.out.printf("%s was stopped due to %s", t.getName(), e.getStackTrace());

            }
        });
        prodLED.start();
    }
}

class ProdLED extends Thread {

    private ArrayList list = new ArrayList();
    private int count = 0;

    public ProdLED(String name) {
        super(name);
    }

    public void removeStuff() {
        list.clear();
    }

    @Override
    public void run() {
        while (true) {
            try {
                Thread.sleep((long) (Math.random() * 1900));
                list.add(count++);
                double random = Math.random();
                if (random < 0.1) {
                    throw new ArithmeticException("Luck is out\n\n\n");
                } else {
                    System.out.printf("Double was %d", random);
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    @Override
    public String toString() {
        return this.getName() + " " + list;
    }
}
