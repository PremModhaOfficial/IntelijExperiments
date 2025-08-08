
package org.example.MultiThreadMe.GeminiAssesment.staticSync;

public class main {

    public static void main(String[] args) throws InterruptedException {
        Thread staticMethod = new Thread(() -> {
            new Inner().staticMethod();
            Inner.staticMethod();
        });
        Thread instanceMethod = new Thread(() -> {
            new Inner().instanceMethdo();
        });

        staticMethod.start();
        instanceMethod.start();

        staticMethod.join();
        instanceMethod.join();

        System.out.println("fin");

    }

    public static class Inner {
        public Inner() {
            System.out.println("main.Inner.Inner()");
            System.out.println(Thread.currentThread().getName());
        }

        static String name;

        static synchronized void instanceMethdo() {
            System.out.println("main.Inner.instanceMethdo() ... ");
            try {
                Thread.sleep(10000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println("main.Inner.instanceMethdo() fin ");
            return;
        }

        static synchronized void staticMethod() {
            System.out.println("main.Inner.staticMethod() ... ");
            try {
                Thread.sleep(10000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println("main.Inner.staticMethod() fin ");
            return;
        }
    }
}
