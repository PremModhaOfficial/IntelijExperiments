package org.example.MultiThreadMe.interrupt;

import java.math.BigInteger;

public class Main {

    public static void main(String[] args) {

    }

    private static class LongComputationTask implements Runnable {
        @Override
        public void run() {
            System.out.println("Main.LongComputationTask.run()");
        }

        private BigInteger pow(BigInteger base, BigInteger power) {
            BigInteger result = BigInteger.ONE;
            for (BigInteger i = BigInteger.ZERO; i.compareTo(power) < 0; i = i.add(BigInteger.ONE)) {
                result = result.multiply(base);
                try {
                    Thread.sleep(100); // Simulate a long computation
                } catch (InterruptedException e) {
                    System.out.println("Computation interrupted");
                    Thread.currentThread().interrupt(); // Restore interrupted status
                    break;
                }
            }
            return result;
        }

    }

}
