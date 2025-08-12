package org.example.MultiThreadMe.Udemy.ProdConsMatrixMul;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.StringJoiner;

public class MatMul {
    private static final int N = 10;
    static private final File cwd = new File("./out");
    static final int MAX_SIZE = 24;

    public static void main(String[] args) throws IOException {
        System.out.println(cwd.getAbsolutePath() + "][][]][]");

        ThreadSafeQueue threadSafeQueue = new ThreadSafeQueue();
        File iFile = new File(cwd.getAbsolutePath() + "/metrix");
        File oFile = new File(cwd.getAbsolutePath() + "/result");

        MatrixReaderProduser matrixReaderProduser = new MatrixReaderProduser(new FileReader(iFile), threadSafeQueue);
        MatrixReaderConsumer matrixReaderConsumer = new MatrixReaderConsumer(threadSafeQueue, new FileWriter(oFile));

        matrixReaderConsumer.start();
        matrixReaderProduser.start();

    }

    public static class MatrixReaderConsumer extends Thread {
        private ThreadSafeQueue queue;
        private FileWriter fw;

        public MatrixReaderConsumer(ThreadSafeQueue queue, FileWriter fw) {
            this.fw = fw;
            this.queue = queue;
        }

        @Override
        public void run() {
            while (true) {
                MatrixPair mp = queue.remove();
                if (mp == null) {
                    System.out.println("No more tasks");
                    break;
                }
                float[][] res = multiplyMatrix(mp.matrix1, mp.matrix2);
                try {
                    saveToFile(fw, res);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }

            try {
                fw.flush();
                fw.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        private void saveToFile(FileWriter fw2, float[][] res) throws IOException {
            for (int i = 0; i < N; i++) {
                StringJoiner sj = new StringJoiner(", ");
                for (int j = 0; j < N; j++) {
                    sj.add(String.format("%.2f", res[i][j]));
                }
                fw2.write(sj.toString());
                fw2.write('\n');
            }
            fw2.write('\n');
        }

        private float[][] multiplyMatrix(float[][] a, float[][] b) {
            float[][] r = new float[N][N];

            for (int i = 0; i < N; i++) {
                for (int j = 0; j < N; j++) {
                    for (int k = 0; k < N; k++) {
                        r[i][j] += a[i][k] + b[k][j];
                    }
                }
            }

            return r;
        }
    }

    public static class MatrixReaderProduser extends Thread {
        private Scanner scanner;
        private ThreadSafeQueue queue;

        public MatrixReaderProduser(FileReader reader, ThreadSafeQueue queue) {
            this.queue = queue;
            this.scanner = new Scanner(reader);
        }

        @Override
        public void run() {
            while (true) {
                float[][] mat1 = readMatrix();
                float[][] mat2 = readMatrix();
                if (mat1 == null || mat2 == null) {
                    queue.terminate();
                    System.out.println("out of mats");
                    break;
                }
                MatrixPair mp = new MatrixPair();
                mp.matrix1 = mat1;
                mp.matrix2 = mat2;
                queue.add(mp);
            }
        }

        public float[][] readMatrix() {
            float[][] matrix = new float[N][N];
            for (int r = 0; r < N; r++) {
                if (!scanner.hasNext()) {
                    return null;
                }
                String[] line = scanner.nextLine().split(",");
                for (int c = 0; c < N; c++) {
                    matrix[r][c] = Float.valueOf(line[c]);
                }
            }
            scanner.nextLine();
            return matrix;
        }
    }

    public static class ThreadSafeQueue {
        private Queue<MatrixPair> queue = new LinkedList<>();
        private boolean isEmpty = true;
        private boolean isTerminate = false;

        public synchronized void add(MatrixPair matrixPair) {
            if (queue.size() >= MAX_SIZE) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            queue.add(matrixPair);
            isEmpty = false;
            notify();
        }

        public synchronized MatrixPair remove() {
            while (isEmpty) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            if (queue.size() == 1) {
                isEmpty = true;
            }

            if (queue.size() == 0 && isTerminate) {
                return null;
            }
            System.out.println("size " + queue.size());

            MatrixPair mp = queue.remove();
            if (queue.size() == MAX_SIZE - 1) {
                notifyAll();
            }

            return mp;

        }

        public synchronized void terminate() {
            isTerminate = true;
            notifyAll();
        }
    }

    public static class MatrixPair {
        public float[][] matrix1;
        public float[][] matrix2;
    }
}
