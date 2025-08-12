package org.example;

public class AutocastingFailure {
    public void calculate(Byte num1, Object num2) {
        System.out.println("Method called: (OO)");
    }

    public static void main(String[] args) {
        AutocastingFailure obj = new AutocastingFailure();
        obj.calculate((byte) 12, 12L);
    }
}
