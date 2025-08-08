package org.example;

import java.util.Calendar;

/**
 * An interface demonstrating all valid modifier combinations for an interface
 * and its members.
 *
 * Interface Modifiers:
 * - Access: 'public' or package-private (no modifier).
 * - Other: 'abstract' (always implicit), 'strictfp'.
 *
 * This example is declared as 'public' and 'strictfp'.
 */
public interface InterfacePractice {
    // ================================================================================
    // 1. CONSTANT FIELDS
    // All fields are implicitly `public`, `static`, and `final`.
    // The following declarations are all equivalent.
    // ================================================================================

    int IMPLICIT_CONSTANT = 1; // `public static final` is implied
    public static final int FULLY_EXPLICIT_CONSTANT = 2; // All modifiers stated explicitly
    // Any other permutation of `public`, `static`, `final` is also valid but
    // redundant.
    static final int ANOTHER_CONSTANT = 3;

    // ================================================================================
    // 2. ABSTRACT METHODS
    // Methods without a body are implicitly `public` and `abstract`.
    // ================================================================================

    void implicitAbstractMethod(); // `public abstract` is implied

    public abstract void fullyExplicitAbstractMethod(); // All modifiers stated explicitly

    // `strictfp` can also be applied.
    void strictFpAbstractMethod(double a, double b);

    // ================================================================================
    // 3. DEFAULT METHODS (Java 8+)
    // Allows an interface to provide a default implementation. Implicitly `public`.
    // ================================================================================

    default void defaultMethod() {
        System.out.println("This is a default method.");
        // Default methods can call private helper methods (Java 9+)
        privateHelperForDefault();
    }

    // `public` is redundant. `abstract` or `static` is not allowed with `default`.
    public default void anotherDefaultMethod() {
        System.out.println("This is another default method.");
    }

    // ================================================================================
    // 4. STATIC METHODS (Java 8+)
    // Belong to the interface itself, not an instance. Implicitly `public` unless
    // `private`.
    // ================================================================================

    static void staticMethod() {
        System.out.println("This is a public static method.");
        // Static methods can call private static helper methods (Java 9+)
        privateStaticHelper();
    }

    // `public` is redundant. `abstract` or `default` is not allowed with `static`.
    public static void anotherStaticMethod() {
        System.out.println("This is another public static method.");
    }

    // ================================================================================
    // 5. PRIVATE METHODS (Java 9+)
    // Helper methods to share code within the interface. Cannot be `abstract`.
    // ================================================================================

    private void privateHelperForDefault() {
        System.out.println("Private instance method: only for use by default methods here.");
    }

    private static void privateStaticHelper() {
        System.out.println("Private static method: for use by static or default methods here.");
    }

    // ================================================================================
    // 6. NESTED TYPES
    // All nested types are implicitly `public` and `static`.
    // ================================================================================

    // Nested Interface
    interface NestedInterface {
        void someNestedMethod();
    }

    // Nested Class
    class NestedClass {
        public void display() {
            System.out.println("Message from Nested Class.");
        }
    }

    // Nested Enum
    enum NestedEnum {
        OPTION_A, OPTION_B, OPTION_C;
    }

    // Nested Record (Java 16+)
    record NestedRecord(String id, String value) {
        // Nested records are implicitly static
        //
    }

    // final private void finalPrivateMethod() {
    // System.out.println("This is a final private method in the interface.");
    // }

}

class ChildOfInterface implements InterfacePractice {

    int IMPLICIT_CONSTANT = 1;
    int FULLY_EXPLICIT_CONSTANT = 12;

    void privateHelperForDefault() {
        System.out.println("ChildOfInterface.privateHelperForDefault");
    }

    // Must Override
    @Override
    public void implicitAbstractMethod() {
        System.out.println("ChildOfInterface.implicitAbstractMethod()");
    }

    @Override
    public void fullyExplicitAbstractMethod() {
        System.out.println("ChildOfInterface.fullyExplicitAbstractMethod()");
    }

    @Override
    public void strictFpAbstractMethod(double a, double b) {
        System.out.println("ChildOfInterface.strictFpAbstractMethod()");
    }

    public static void anotherStaticMethod() {
        System.out.println("This is another public static method.");
    }
}

abstract class AbsInterfaceChild implements InterfacePractice {

    int thisMethod = 0;
    int childMethod = 0;

    AbsInterfaceChild() {
        anotherDefaultMethod();
        implicitAbstractMethod();
        callMyMethods();
    }

    private void callMyMethods() {
        System.out.println("AbsInterfaceChild.callMyMethods()");
        implicitAbstractMethod();

        System.out.println("AbsInterfaceChild.callMyMethods()");
        System.out.println("AbsInterfaceChild.callMyMethods()");
        System.out.println("AbsInterfaceChild.callMyMethods()");
        System.out.println("AbsInterfaceChild.callMyMethods()");
        System.out.println("AbsInterfaceChild.callMyMethods()");
        System.out.println("AbsInterfaceChild.callMyMethods()");
    }

    @Override
    public void implicitAbstractMethod() {
        thisMethod += 1;
    }

}

class ChildOfAbstact extends AbsInterfaceChild {


    private void callMyMethods() {
        System.out.println("AbsInterfaceChild.callMyMethods()");
        implicitAbstractMethod();
    }

    @Override
    public void implicitAbstractMethod() {
        childMethod += 1;
        System.out.println("ChildOfAbstact.implicitAbstractMethod()");
    }

    @Override
    public void fullyExplicitAbstractMethod() {
        System.out.println("ChildOfAbstact.fullyExplicitAbstractMethod()");
    }

    @Override
    public void strictFpAbstractMethod(double a, double b) {
        System.out.println("ChildOfAbstact.strictFpAbstractMethod()");
    }

}

class Testa {
    public static void main(String[] args) {
        InterfacePractice ip = new ChildOfInterface();
        ChildOfInterface ch = new ChildOfInterface();
    }
}

class ATest {
    public static void main(String[] args) {
        ChildOfAbstact childOfAbstact = new ChildOfAbstact();
        System.out.println(childOfAbstact.thisMethod);
        System.out.println(childOfAbstact.childMethod);

    }
}
