package org.example;

public abstract class ParentConstChaindMethods {
    private String privateString;
    public String publicString;
    String defaultString;
    protected String protectedString;

    public ParentConstChaindMethods(String protectedString, String privateString, String publicString,
            String defaultString) {

        this.protectedString = protectedString;
        this.privateString = privateString;
        this.publicString = publicString;
        this.defaultString = defaultString;
    }

    public ParentConstChaindMethods() {
        System.out.println("ParentConstChaindMethods.ParentConstChaindMethods()");
        firstMethod();
        second();
        third();
        forth();
    }

    public void forth() {
        System.out.println("ParentConstChaindMethods.forth()");
    }

//    public void third() {
//        System.out.println("ParentConstChaindMethods.third()");
//    }
    public abstract void third();

    public void second() {
        System.out.println("ParentConstChaindMethods.second()");
    }

    public void firstMethod() {
        System.out.println("ParentConstChaindMethods.enclosing_method()");
    }

}

class Child extends ParentConstChaindMethods {

    @Override
    public void firstMethod() {
        System.out.println("Child.firstMethod()");
    }

//    @Override
//    public void forth() {
//        System.out.println("Child.forth()");
//    }
//
//    @Override
//    public void second() {
//        System.out.println("Child.second()");
//    }
//
    @Override
    public void third() {
        System.out.println("Child.third()");
    }

}

class Test {
    public static void main(String[] args) {
        ParentConstChaindMethods p = new Child();
        Child c = new Child();
    }
}
