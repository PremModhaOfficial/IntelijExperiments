interface I1 {
    // public static void print(String str) {
    // System.out.println("I1:" + str.toUpperCase());
    // }
}

class C1 implements I1 {
    // This static method HIDES the one in I1
    public static void print(String str) {
        System.out.println("C1:" + str.toLowerCase());
    }
}

 class Test {
    public static void main(String[] args) {
        I1 obj = new C1();
        // COMPILE ERROR! Still trying to call a static method via instance reference.
        // The compiler only looks at the reference type 'I1'.
//        obj.print("Java");
    }
}
