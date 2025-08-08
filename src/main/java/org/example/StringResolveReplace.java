package org.example;


public class StringResolveReplace  {
    public static void main(String[] args) {
        boolean flag2 = "Java" == "Java".replace("J", "J"); // Line n2
        boolean flag1 = "Java" == "Java".replace('J', 'J'); // Line n1
        String s = new String("Java");

         System.out.println(flag1);
         System.out.println(flag2);
        System.out.println(flag1 && flag2);
    }
}

interface Workable {
    void work();
}

interface Work extends Workable {
    default void work() {
        System.out.println("work");
    }
}