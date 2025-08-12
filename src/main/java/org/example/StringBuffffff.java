package org.example;

public class StringBuffffff {

    public static void main(String[] args) {
        StringBuilder sb1 = new StringBuilder("Durga");
        String str1 = sb1.toString();
        String str2 = sb1.toString();

        System.out.println(str1==str2);
        System.out.println(sb1.toString()==str2.toString());
        System.out.println(sb1.toString().hashCode()==str2.toString().hashCode());

    }
}
